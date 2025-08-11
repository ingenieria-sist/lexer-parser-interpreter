package parser;

import common.Keyword;
import common.Operator;
import common.Separator;
import common.Type;
import common.tokens.*;
import lexer.Tokenizer;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class Parser {
    // ver de modularizar, ver instance of, etc

    private final Tokenizer tokenizer;
    private Token buffered = null;

    public Parser(Tokenizer tokenizer) {
        this.tokenizer = tokenizer;
    }

    public ProgramNode parseProgram() {
        List<Statement> ss = new ArrayList<>();
        while (!isAtEnd()) {
            ss.add(parseStatement());
        }
        return new ProgramNode(ss);
    }

    private Statement parseStatement() {
        Token t = peek();
        if (t instanceof KeywordToken kt && kt.kind()==Keyword.LET) return parseLet(); // esto podria ser dinamico con un map y un creator de parser pero lo dejo asi solo para tener algo como base y si esta bien avanzamos.
        if (t instanceof KeywordToken kt && kt.kind()==Keyword.PRINTLN) return parsePrintln();
        if (t instanceof IdentifierToken && lookIsAssign()) return parseAssignment();
        throw error("Inicio de sentencia no reconocido", t);
    }

    private boolean isAtEnd() {
        return peek() instanceof EofToken;
    }

    private Token peek() {
        if (buffered != null) return buffered;
        return tokenizer.peek();
    }

    private Token next() {
        if (buffered != null) {
            Token t = buffered;
            buffered = null;
            return t; }
        return tokenizer.next();
    }

    private RuntimeException error(String msg, Token t) {
        return new RuntimeException(msg + " en " + t);
    }

    // expects
    private Token expectKeyword(Keyword keyword) {
        Token token = peek();
        if (token instanceof KeywordToken kt && kt.kind()==keyword) return next();
        throw error("Se esperaba keyword " + keyword, token);
    }

    private Token expectSep(Separator sep) {
        Token t = peek();
        if (t instanceof SeparatorToken st && st.separator()==sep) return next();
        throw error("Se esperaba separador " + sep, t);
    }

    private Token expectOp(Operator o) {
        Token t = peek();
        if (t instanceof OperatorToken ot && ot.operator()==o) return next();
        throw error("Se esperaba operador " + o, t);
    }

    private Expression parseExpression() {
        Expression left = parseTerm();
        while (true) {
            Token token = peek();
            if (token instanceof OperatorToken ot && (ot.operator()==Operator.PLUS || ot.operator()==Operator.MINUS)) {
                next();
                Expression right = parseTerm();
                Operator op = ot.operator();
                left = new Binary(left, right, op);
            } else break;
        }
        return left;
    }

    private Expression parseTerm() {
        Expression left = parseFactor();
        while (true) {
            Token t = peek();
            if (t instanceof OperatorToken ot && (ot.operator()==Operator.MULTIPLY || ot.operator()==Operator.DIVIDE)) {
                next();
                Expression right = parseFactor();
                Operator op = ot.operator();
                left = new Binary(left, right, op);
            } else break;
        }
        return left;
    }

    private Expression parseFactor() {
        Token t = peek();
        switch (t) {
            case NumberLiteralToken n -> { next(); return new LiteralNumber(n.raw()); }
            case StringLiteralToken s -> { next(); return new LiteralString(s.literal()); }
            case IdentifierToken id   -> { next(); return new Variable(id.identifier()); }
            case SeparatorToken st when st.separator()==Separator.LPAREN -> {
                next();
                Expression e = parseExpression();
                expectSep(Separator.RPAREN);
                return new Grouping(e);
            }
            default -> throw error("Expresión inesperada", t);
        }
    }

    private boolean lookIsAssign() {
        Token t1 = next(); // Consume tempp
        Token t2 = peek(); // Mira el siguiente token
        // "des-consumir" t1: guardamos t1 en un buffer simple
        this.buffered = t1;
        return (t2 instanceof OperatorToken ot) && ot.operator()==Operator.ASSIGN;
    }

    private Statement parseLet() {
        expectKeyword(Keyword.LET);
        IdentifierToken name = (IdentifierToken) next();
        expectSep(Separator.COLON);
        TypeToken tt = (TypeToken) next();

        Optional<Expression> init = Optional.empty();
        if (peek() instanceof OperatorToken ot && ot.operator() == Operator.ASSIGN) {
            next();
            init = Optional.of(parseExpression());
        }
        expectSep(Separator.SEMICOLON);
        return new VarDeclaration(name.identifier(), tt.type(), init);
    }

    private Statement parsePrintln() {
        expectKeyword(Keyword.PRINTLN);
        expectSep(Separator.LPAREN);
        Expression e = parseExpression();
        expectSep(Separator.RPAREN);
        expectSep(Separator.SEMICOLON);
        return new Println(e);
    }

    private Statement parseAssignment() {
        IdentifierToken name = (IdentifierToken) next(); // ya sabemos que es IDENT
        expectOp(Operator.ASSIGN);
        Expression val = parseExpression();
        expectSep(Separator.SEMICOLON);
        return new Assignment(name.identifier(), val);
    }

}
