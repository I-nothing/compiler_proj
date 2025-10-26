package org.example.lexer;

public enum TokenType {
    VOID, // void
    INT, // int
    IF, // "if"
    ELSE, // "else"
    WHILE, // "while"
    BREAK, // "break"
    CONTINUE, // "continue"
    RETURN, // return
    COMMA, // ,
    LBRACE, // {
    RBRACE, // }
    LPAREN, // (
    RPAREN, // )
    LBRACK, // [
    RBRACK, // ]
    SEMICOLON, // ;
    ASSIGN, // =
    OR, // "||"
    AND, // "&&"
    EQ, // "=="
    NE, // "!="
    GT, // ">"
    GE, // ">="
    LT, // "<"
    LE, // "<="
    ADD, // "+"
    SUB, // "-"
    MUL, // "*"
    DIV, // "/"
    MOD, // "%"
    BANG, // "!"
    ID, // identifier
    NUMBER,
    EOF,
}