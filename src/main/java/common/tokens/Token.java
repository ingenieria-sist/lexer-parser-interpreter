package common.tokens;

// Despues ver de separar los payload token de los que no.
// De que sirve usar clases para los tokens que por dentro usan un enum.. ? pensar

import lexer.*;

public sealed interface Token permits KeywordToken, TypeToken, OperatorToken, SeparatorToken, IdentifierToken, StringLiteralToken, NumberLiteralToken, EofToken {
    Span span();
    String toString();
    boolean isKeyword();

}
