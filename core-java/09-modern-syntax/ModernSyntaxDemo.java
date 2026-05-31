// ModernSyntaxDemo.java — switch expressions, pattern matching, text blocks, var.
public class ModernSyntaxDemo {
    // A sealed expression tree: only these three implementations are allowed.
    sealed interface Expr permits Num, Add, Mul {}
    record Num(double v) implements Expr {}
    record Add(Expr l, Expr r) implements Expr {}
    record Mul(Expr l, Expr r) implements Expr {}

    // Pattern-matching switch with record deconstruction.
    // Exhaustive because Expr is sealed -> no 'default' needed.
    static double eval(Expr e) {
        return switch (e) {
            case Num(double v)       -> v;
            case Add(Expr l, Expr r) -> eval(l) + eval(r);
            case Mul(Expr l, Expr r) -> eval(l) * eval(r);
        };
    }

    public static void main(String[] args) {
        Expr e = new Mul(new Add(new Num(2), new Num(3)), new Num(4));  // (2 + 3) * 4
        System.out.println("eval = " + eval(e));

        // text block + .formatted
        String json = """
            {
              "result": %s
            }""".formatted(eval(e));
        System.out.println(json);

        // enhanced instanceof + var
        Object o = "hello world";
        if (o instanceof String s && s.contains(" ")) {
            var words = s.split(" ");
            System.out.println("word count: " + words.length);
        }
    }
}
