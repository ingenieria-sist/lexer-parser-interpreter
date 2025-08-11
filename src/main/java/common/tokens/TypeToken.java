package common.tokens;

import lexer.Span;
import common.Type;

public record TypeToken(Type type, Span span) implements Token {
    @Override
    public String toString() { return "TYPE(" + type + ")"; }

    @Override
    public boolean isKeyword() {
        return false;
    }
}
