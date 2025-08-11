package lexer.rules;

import lexer.Span;
import common.tokens.NumberLiteralToken;
import common.tokens.Token;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public record NumberRule() implements LexingRule {

    private static final Pattern P = Pattern.compile("\\d+(?:\\.\\d+)?");

    @Override
    public int matchLength(String string) {
        Matcher matcher = P.matcher(string);
        return matcher.lookingAt() ? matcher.end() : 0;
    }

    @Override
    public Token build(String lexeme, Span span) {
        return new NumberLiteralToken(lexeme, span); // chequear si esta bien que conozca a qn crea
    }
}
