package lexer;
import common.Keyword;
import common.Operator;
import common.Separator;
import common.Type;
import lexer.rules.*;

import java.util.List;
import java.util.Map;

public final class PrintScriptMapConfig {

    public Map<String, Keyword> keywords() {
        return Map.of(
                "let", Keyword.LET,
                "println", Keyword.PRINTLN
        );
    }

    public Map<String, Type> types() {
        return Map.of(
                "string", Type.STRING,
                "number", Type.NUMBER
        );
    }

    public Map<String, Operator> operators() {
        return Map.of(
                "=", Operator.ASSIGN,
                "+", Operator.PLUS,
                "-", Operator.MINUS,
                "*", Operator.MULTIPLY,
                "/", Operator.DIVIDE
        );
    }

    public Map<String, Separator> separators() {
        return Map.of(
                "(", Separator.LPAREN,
                ")", Separator.RPAREN,
                ";", Separator.SEMICOLON,
                ":", Separator.COLON
        );
    }

    public List<LexingRule> rules() {
        return List.of(
                new IdentifierOrKeywordRule(keywords(), types()),
                new NumberRule(),
                new StringRule(),
                new OperatorRule(operators()),
                new SeparatorRule(separators())
        );
    }


}
