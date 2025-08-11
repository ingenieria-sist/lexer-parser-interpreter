package common.tokens;

import common.Operator;
import lexer.Span;

public record OperatorToken(Operator operator, Span span) implements Token {
    @Override
    public String toString() { return "OP(" + operator + ")"; }

    @Override
    public boolean isKeyword() {
        return false;
    }
}
