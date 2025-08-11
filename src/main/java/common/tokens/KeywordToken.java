package common.tokens;

import common.Keyword;
import lexer.Span;

public record KeywordToken(Keyword kind, Span span) implements Token {
    @Override
    public String toString() {
        return "KW(" + kind + ")";
    }

    @Override
    public boolean isKeyword() {
        return true;
    }

}
