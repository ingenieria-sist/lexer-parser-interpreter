package lexer.rules;

import common.Separator;
import lexer.Span;
import common.tokens.SeparatorToken;
import common.tokens.Token;

import java.util.Map;

public record SeparatorRule(Map<String, Separator> table) implements LexingRule {

    public SeparatorRule {
        table = Map.copyOf(table);
    }

    @Override
    public int matchLength(String string) {
        int best = 0;
        for (String sep : table.keySet()) {
            if (string.startsWith(sep) && sep.length() > best) best = sep.length();
        }
        return best;
    }

    @Override
    public Token build(String lexeme, Span span) {
        return new SeparatorToken(table.get(lexeme), span);
    }
}
