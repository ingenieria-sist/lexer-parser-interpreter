package parser;

public sealed interface Statement permits VarDeclaration, Assignment, Println {
}
