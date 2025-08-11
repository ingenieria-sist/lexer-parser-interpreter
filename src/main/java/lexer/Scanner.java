package lexer;

public class Scanner { // ver tema mutaciones aca + tokenizer
    private final String input;
    private int i = 0, line = 1, column = 1;

    public Scanner(String src) {
        this.input = src;
    }

    public boolean eof() {
        return i >= input.length();
    }

    public char peek() {
        if (eof()) throw new IllegalStateException("EOF");
        return input.charAt(i);
    }

    public char next() {
        char c = peek();
        i++;
        if (c == '\n') { line++; column = 1; } else { column++; }
        return c;
    }

    public void advance(int n) {
        for (int k = 0; k < n; k++) {
            next();
        }
    }

    public String remaining() {
        return eof() ? "" : input.substring(i);
    }

    public Position pos() { return new Position(line, column); }

    public Span spanFrom(Position start) { return new Span(start, pos()); }





}

