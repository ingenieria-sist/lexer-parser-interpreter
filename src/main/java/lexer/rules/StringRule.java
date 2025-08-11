package lexer.rules;

import lexer.Span;
import common.tokens.StringLiteralToken;
import common.tokens.Token;

public record StringRule() implements LexingRule {
    @Override
    public int matchLength(String string) {

        if (string.isEmpty()) return 0;
        if (!startsWithSingleOrDoubleInvCommas(string)) return 0; // Ver despues como hacer que no este atado a esto
        char quote = string.charAt(0);

        int i = 1;
        while (i < string.length()) {
            char c = string.charAt(i);
            if (c == '\\') {
                i += 2;
                continue;
            }
            if (c == quote) return i + 1;
            i++;
        }
        return 0; // sin cierre → no matchea (dejar que el main.java.lexer.parser reporte mejor)
    }

    @Override
    public Token build(String lexeme, Span span) {
        String content = lexeme.substring(1, lexeme.length() - 1);
        return new StringLiteralToken(content, span);
    }

    private boolean startsWithSingleOrDoubleInvCommas(String lexeme) {
        char quote = lexeme.charAt(0);
        return (quote == '"' || quote == '\'');
    }
}
