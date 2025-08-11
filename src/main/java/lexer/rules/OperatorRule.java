package lexer.rules;

import common.Operator;
import lexer.Span;
import common.tokens.OperatorToken;
import common.tokens.Token;

import java.util.Map;

public record OperatorRule(Map<String, Operator> map) implements LexingRule {

    public OperatorRule {
        map = Map.copyOf(map);
    }


    @Override
    public int matchLength(String string) {
        int best = 0; // Por si luego se agrega el == por ej
        for (String op: map.keySet()) {
            if (string.startsWith(op) && op.length() > best) {
                best = op.length();
            }
        }
        return best;
    }

    @Override
    public Token build(String lexeme, Span span) {
        return new OperatorToken(map.get(lexeme), span);
    }
}
