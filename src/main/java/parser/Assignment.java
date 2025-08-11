package parser;

public record Assignment(String name, Expression value) implements Statement {
}
