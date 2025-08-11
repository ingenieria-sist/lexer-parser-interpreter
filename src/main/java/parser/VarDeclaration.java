package parser;

import common.Type;

import java.util.Optional;

public record VarDeclaration(String name, Type type, Optional<Expression> initializer) implements Statement {

}