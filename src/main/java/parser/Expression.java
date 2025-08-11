package parser;

public sealed interface Expression permits LiteralString, LiteralNumber, Variable, Binary, Grouping {
}
