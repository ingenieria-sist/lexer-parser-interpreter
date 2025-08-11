package lexer;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class LexerTest {

    private List<String> lexAllToStrings(String src) {
        var tz = new Tokenizer(src, new PrintScriptMapConfig().rules());
        var out = new ArrayList<String>();
        while (!tz.isEof()) out.add(tz.next().toString());
        out.add(tz.next().toString());
        return out;
    }

    @Test
    void let_con_string() {
        String src = "let name: string = \"Joe\";";
        List<String> actual = lexAllToStrings(src);

        List<String> expected = List.of(
                "KW(LET)", "ID(name)", "SEP(COLON)", "TYPE(STRING)",
                "OP(ASSIGN)", "STR(\"Joe\")", "SEP(SEMICOLON)", "EOF"
        );

        assertEquals(expected, actual);
    }

    @Test
    void asignaciones_y_numeros_enteros_y_decimales() {
        var actual = lexAllToStrings("a = 3; b = 3.14;");
        var expected = List.of(
                "ID(a)", "OP(ASSIGN)", "NUM(3)", "SEP(SEMICOLON)",
                "ID(b)", "OP(ASSIGN)", "NUM(3.14)", "SEP(SEMICOLON)", "EOF"
        );
        assertEquals(expected, actual);
    }

    @Test
    void expresion_con_parentesis_y_operadores() {
        var actual = lexAllToStrings("println((a + b) / 2);");
        var expected = List.of(
                "KW(PRINTLN)", "SEP(LPAREN)",
                "SEP(LPAREN)", "ID(a)", "OP(PLUS)", "ID(b)", "SEP(RPAREN)",
                "OP(DIVIDE)", "NUM(2)",
                "SEP(RPAREN)", "SEP(SEMICOLON)", "EOF"
        );
        assertEquals(expected, actual);
    }

    @Test
    void longest_match_identificador_no_keyword() {
        var actual = lexAllToStrings("letX=1;");
        var expected = List.of(
                "ID(letX)", "OP(ASSIGN)", "NUM(1)", "SEP(SEMICOLON)", "EOF"
        );
        assertEquals(expected, actual);
    }

    @Test
    void string_con_comillas_simples() {
        var actual = lexAllToStrings("let s: string = 'hi';");
        var expected = List.of(
                "KW(LET)", "ID(s)", "SEP(COLON)", "TYPE(STRING)",
                "OP(ASSIGN)", "STR(\"hi\")", "SEP(SEMICOLON)", "EOF"
        );
        assertEquals(expected, actual);
    }

    @Test
    void trivia_comentarios_y_espacios() {
        var actual = lexAllToStrings("""
            // comentario
            let a: number = 12;   // otro
            println(a);
            """);
        var expected = List.of(
                "KW(LET)", "ID(a)", "SEP(COLON)", "TYPE(NUMBER)",
                "OP(ASSIGN)", "NUM(12)", "SEP(SEMICOLON)",
                "KW(PRINTLN)", "SEP(LPAREN)", "ID(a)", "SEP(RPAREN)", "SEP(SEMICOLON)",
                "EOF"
        );
        assertEquals(expected, actual);
    }

    @Test
    void simbolo_desconocido_tira_lexerexception() {
        assertThrows(LexerException.class, () -> lexAllToStrings("let x = 5 $;"));
    }

    @Test
    void ejemplo_consiga_1() {
        var actual = lexAllToStrings("""
        let name: string = "Joe";
        let lastName: string = "Doe";
        println(name + " " + lastName);
    """);
        // no assert mega detallado; solo sanity general
        assertTrue(actual.contains("KW(LET)"));
        assertTrue(actual.contains("KW(PRINTLN)"));
        assertEquals("EOF", actual.getLast());
    }


}
