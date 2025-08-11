package parser;

import common.tokens.Token;
import lexer.Tokenizer;

public interface ParserValidator {

    Statement validate(Tokenizer tokenizer);

}
