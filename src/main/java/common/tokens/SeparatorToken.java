package common.tokens;

import common.Separator;
import lexer.Span;

public record SeparatorToken(Separator separator, Span span) implements Token {
    @Override
    public String toString() { return "SEP(" + separator + ")"; }

    @Override
    public boolean isKeyword() {
        return false;
    }
}

