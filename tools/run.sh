#!/usr/bin/env bash
# Run a plain core-java source file with THIS repo's Java 21.
# Your system-wide Java (8) is never touched.
#
# Usage (from the repo root):
#   ./tools/run.sh core-java/01-basics/Fibonacci.java [program args...]
#
# How it works: it reads .sdkmanrc to find the repo's pinned JDK and puts only
# that JDK on PATH for this one command (no global default is changed).

set -euo pipefail

[ "$#" -ge 1 ] || { echo "Usage: $0 <path/to/File.java> [args...]" >&2; exit 1; }

REPO_ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"

# Read the pinned JDK from .sdkmanrc and put ONLY that JDK on PATH for this command.
# (No need to source SDKMAN — we just point JAVA_HOME at the installed candidate.)
if [ -f "$REPO_ROOT/.sdkmanrc" ]; then
  JV="$(grep -E '^java=' "$REPO_ROOT/.sdkmanrc" | head -1 | cut -d= -f2 | tr -d '[:space:]')"
  CAND="$HOME/.sdkman/candidates/java/${JV:-}"
  if [ -n "${JV:-}" ] && [ -d "$CAND" ]; then
    export JAVA_HOME="$CAND"
    export PATH="$CAND/bin:$PATH"
  else
    echo "warning: JDK '$JV' (from .sdkmanrc) not found at $CAND; falling back to default java" >&2
  fi
fi

echo ">> $(java -version 2>&1 | head -1)"
# Single-file source-code launch (Java 11+): compiles in memory and runs main().
exec java "$@"
