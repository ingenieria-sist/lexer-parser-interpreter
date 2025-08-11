package lexer;


public class LexerException extends RuntimeException {
    private final Span span;

    public LexerException(String message, Span span) {
        super(message);
        this.span = span;
    }

    public Span span() {
        return span;
    }
}