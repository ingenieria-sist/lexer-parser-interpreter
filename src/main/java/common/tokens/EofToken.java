package common.tokens;

import lexer.Span;

public record EofToken(Span span) implements Token {
    @Override public String toString() { return "EOF"; }

    @Override
    public boolean isKeyword() {
        return false;
    }
}
