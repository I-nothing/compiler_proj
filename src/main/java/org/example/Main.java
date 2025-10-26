package org.example;

import org.example.lexer.Lexer;
import org.example.lexer.Token;
import org.example.lexer.TokenType;

import java.io.FileInputStream;

public class Main {
    public static void main(String[] args) throws Exception {
         Lexer lexer = new Lexer(System.in);
//        Lexer lexer = new Lexer(inputStream);

        for (int i = 0; true; i += 1) {
            Token token = lexer.next_token();
            if (token.type == TokenType.EOF) {
                break;
            }
            if (token.type == TokenType.ID) {
                System.out.printf("%d:Ident:\"%s\"\n", i, token.lexeme);
            } else if (token.type == TokenType.NUMBER) {
                System.out.printf("%d:IntConst:\"%s\"\n", i, token.lexeme);
            } else {
                System.out.printf("%d:'%s':\"%s\"\n", i, token.lexeme, token.lexeme);
            }
        }
    }
}