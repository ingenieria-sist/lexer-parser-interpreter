package common.tokens;

import lexer.Span;

public record NumberLiteralToken(String raw, Span span) implements Token {
    @Override
    public String toString() { return "NUM(" + raw + ")"; }

    @Override
    public boolean isKeyword() {
        return false;
    }
}
