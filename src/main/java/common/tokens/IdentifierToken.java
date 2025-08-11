package common.tokens;

import lexer.Span;

public record IdentifierToken(String identifier, Span span) implements Token {

    @Override
    public String toString() { return "ID(" + identifier + ")"; }

    @Override
    public boolean isKeyword() {
        return false;
    }
}
