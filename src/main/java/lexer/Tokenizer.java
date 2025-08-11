package lexer;

import common.tokens.EofToken;
import common.tokens.Token;
import lexer.rules.LexingRule;

import java.util.List;

public class Tokenizer {

    private final Scanner scanner;

    private final List<LexingRule> rules;

    private Token look;

    public Tokenizer(String src, List<LexingRule> rules) {
        this.scanner = new Scanner(src);
        this.rules = List.copyOf(rules);
    }


    public Token peek() {
        if (look == null) look = readNext();
        return look;
    }


    public Token next() {
        Token t = peek();
        look = null;
        return t;
    }

    public boolean isEof() {
        return peek() instanceof EofToken;
    }

    private Token readNext() {
        skipTrivial();
        if (isEndOfInput()) {
            return getEofToken();
        }

        String rem = scanner.remaining();
        var start = scanner.pos();

        BestMatch best = chooseBestMatch(rem);
        if (best.len > 0) return buildAndAdvance(best, start);

        return unexpectedCharError();

    }

    private BestMatch chooseBestMatch(String rem) {
        int bestLen = 0;
        LexingRule bestRule = null;
        for (LexingRule r : rules) {
            int len = r.matchLength(rem);
            if (len > bestLen) { bestLen = len; bestRule = r; }
        }
        return new BestMatch(bestRule, bestLen);
    }

    private Token buildAndAdvance(BestMatch best, Position start) {
        String rem = scanner.remaining();
        String lex = rem.substring(0, best.len);
        scanner.advance(best.len);
        return best.rule.build(lex, new Span(start, scanner.pos()));
    }

    private Token unexpectedCharError() {
        char bad = scanner.peek();
        Position s = scanner.pos();
        scanner.advance(1); // evita loops si alguien captura la excepción
        throw new LexerException("Símbolo inesperado: '" + bad + "'", new Span(s, scanner.pos()));
    }

    private boolean isEndOfInput() {
        return scanner.eof();
    }

    private EofToken getEofToken() {
        var p = scanner.pos();
        return new EofToken(new Span(p, p));
    }


    private void skipTrivial() {
        while (!scanner.eof()) {
            char c = scanner.peek();
            if (Character.isWhitespace(c)) {
                scanner.next();
                continue;
            }
            // Comentario de línea //
            if (c == '/' && scanner.remaining().startsWith("//")) {
                while (!scanner.eof() && scanner.peek() != '\n') scanner.next();
                continue;
            }
            break;
        }
    }

    private record BestMatch(LexingRule rule, int len) {}



}
