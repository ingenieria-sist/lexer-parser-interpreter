package lexer.rules;

import lexer.Span;
import common.tokens.Token;

public interface LexingRule {
    int matchLength(String string);
    Token build(String lexeme, Span span); // separar luego si matchea de la creacion del token.
}
