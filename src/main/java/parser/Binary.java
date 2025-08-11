package parser;

import common.Operator;

public record Binary(Expression left, Expression right, Operator operator) implements Expression{
}
