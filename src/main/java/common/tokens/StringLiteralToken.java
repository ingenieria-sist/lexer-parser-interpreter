package common.tokens;

import lexer.Span;

public record StringLiteralToken(String literal, Span span) implements Token {
    @Override
    public String toString() { return "STR(\"" + literal + "\")"; }

    @Override
    public boolean isKeyword() {
        return false;
    }
}
