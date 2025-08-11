package lexer.rules;

import common.Keyword;
import lexer.Span;
import common.Type;
import common.tokens.IdentifierToken;
import common.tokens.KeywordToken;
import common.tokens.Token;
import common.tokens.TypeToken;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public record IdentifierOrKeywordRule(Map<String, Keyword> keywords, Map<String, Type> types) implements LexingRule {

    public IdentifierOrKeywordRule {
        keywords = Map.copyOf(keywords);
        types = Map.copyOf(types);
    }

    private static final Pattern pattern = Pattern.compile("[A-Za-z_][A-Za-z0-9_]*");

    @Override
    public int matchLength(String string) {
        Matcher matcher = pattern.matcher(string);
        return matcher.lookingAt() ? matcher.end() : 0;
    }

    @Override
    public Token build(String lexeme, Span span) {
        if (types.containsKey(lexeme)) {
            return new TypeToken(types.get(lexeme), span);
        }
        if (keywords.containsKey(lexeme)) {
            return new KeywordToken(keywords.get(lexeme), span);
        }
        return new IdentifierToken(lexeme, span);
    }
}

