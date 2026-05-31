#!/usr/bin/env python3
"""Progress UI server — reads/writes ROADMAP.md and progress-tracker.csv."""

import json, csv, re
from http.server import HTTPServer, BaseHTTPRequestHandler
from pathlib import Path
from urllib.parse import urlparse

ROOT    = Path(__file__).resolve().parent.parent.parent
ROADMAP = ROOT / "ROADMAP.md"
TRACKER = ROOT / "progress-tracker.csv"
UI_DIR  = Path(__file__).resolve().parent

CSV_FIELDS = ['Topic','Phase','Module','Status','FirstDone','ReviewStage','NextReview','Confidence','Notes']


def read_csv():
    with open(TRACKER, newline='', encoding='utf-8') as f:
        return list(csv.DictReader(f))


def write_csv(rows):
    with open(TRACKER, 'w', newline='', encoding='utf-8') as f:
        w = csv.DictWriter(f, fieldnames=CSV_FIELDS)
        w.writeheader()
        w.writerows(rows)


def parse_roadmap():
    lines = ROADMAP.read_text(encoding='utf-8').splitlines()
    sections, cur = [], None

    for i, line in enumerate(lines):
        m = re.match(r'^### (.+)', line)
        if m:
            if cur:
                sections.append(cur)
            header = m.group(1)
            mn = re.search(r'Module (\d+)', header)
            if mn:
                key = mn.group(1)
            elif 'DSA' in header:
                key = 'DSA'
            else:
                key = None
            cur = {'header': header, 'module_key': key, 'line_idx': i, 'items': []}
        elif cur is not None:
            cm = re.match(r'^- \[([ x])\] (.+)', line)
            if cm:
                cur['items'].append({
                    'line_idx': i,
                    'checked': cm.group(1) == 'x',
                    'text': cm.group(2),
                })

    if cur:
        sections.append(cur)
    return sections


def toggle_item(line_idx):
    lines = ROADMAP.read_text(encoding='utf-8').splitlines(keepends=True)
    line = lines[line_idx]
    if '- [ ]' in line:
        lines[line_idx] = line.replace('- [ ]', '- [x]', 1)
    elif '- [x]' in line:
        lines[line_idx] = line.replace('- [x]', '- [ ]', 1)
    ROADMAP.write_text(''.join(lines), encoding='utf-8')


class Handler(BaseHTTPRequestHandler):
    def log_message(self, *_):
        pass

    def _send(self, code, ctype, body):
        if isinstance(body, str):
            body = body.encode('utf-8')
        self.send_response(code)
        self.send_header('Content-Type', ctype)
        self.send_header('Content-Length', len(body))
        self.end_headers()
        self.wfile.write(body)

    def _json(self, data, code=200):
        self._send(code, 'application/json', json.dumps(data, ensure_ascii=False))

    def _body(self):
        n = int(self.headers.get('Content-Length', 0))
        return json.loads(self.rfile.read(n)) if n else {}

    def do_OPTIONS(self):
        self.send_response(200)
        self.end_headers()

    def do_GET(self):
        path = urlparse(self.path).path
        if path in ('/', '/index.html'):
            self._send(200, 'text/html; charset=utf-8', (UI_DIR / 'index.html').read_bytes())
        elif path == '/api/data':
            self._json({'modules': parse_roadmap(), 'tracker': read_csv()})
        else:
            self._send(404, 'text/plain', 'Not found')

    def do_POST(self):
        path = urlparse(self.path).path
        try:
            body = self._body()
            if path == '/api/toggle':
                toggle_item(int(body['line_idx']))
                self._json({'ok': True})
            elif path == '/api/save-row':
                rows = read_csv()
                for r in rows:
                    if r['Topic'] == body['Topic']:
                        r.update({k: body.get(k, r.get(k, '')) for k in CSV_FIELDS})
                        break
                write_csv(rows)
                self._json({'ok': True})
            else:
                self._send(404, 'text/plain', 'Not found')
        except Exception as e:
            self._json({'error': str(e)}, 500)


if __name__ == '__main__':
    port = 8765
    print(f'Progress UI → http://localhost:{port}  (Ctrl+C to stop)')
    HTTPServer(('', port), Handler).serve_forever()
