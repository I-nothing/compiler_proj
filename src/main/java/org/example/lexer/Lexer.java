package org.example.lexer;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.util.HashMap;
import java.util.Map;

public class Lexer {
    public Map<String, TokenType> keywords;
    public int eof = -1;
    PushbackInputStream inputStream;

    public Lexer(InputStream is) {
        this.inputStream = new PushbackInputStream(is);
        this.keywords = new HashMap<>();
        this.keywords.put("void", TokenType.VOID);
        this.keywords.put("int", TokenType.INT);
        this.keywords.put("return", TokenType.RETURN);
        this.keywords.put("if", TokenType.IF);
        this.keywords.put("else", TokenType.ELSE);
        this.keywords.put("while", TokenType.WHILE);
        this.keywords.put("break", TokenType.BREAK);
        this.keywords.put("continue", TokenType.CONTINUE);
    }

    private int read_char() {
        try {
            return inputStream.read();
        } catch (IOException e) {
            return eof;
        }
    }

    private void rollback(int ch) {
        try {
            this.inputStream.unread(ch);
        } catch (IOException e) {
            e.printStackTrace(System.out);
        }
    }

    private boolean ident_prefix(int ch) {
        return ch == '_' || Character.isUpperCase(ch) || Character.isLowerCase(ch);
    }

    private boolean ident_suffix(int ch) {
        return ident_prefix(ch) || Character.isDigit(ch);
    }

    public Token next_token() throws Exception {
        int ch = read_char();
        while (Character.isWhitespace(ch)) {
            ch = read_char();
        }
        switch (ch) {
            case ',':
                return new Token(TokenType.COMMA, ",");
            case '{':
                return new Token(TokenType.LBRACE, "{");
            case '}':
                return new Token(TokenType.RBRACE, "}");
            case '(':
                return new Token(TokenType.LPAREN, "(");
            case ')':
                return new Token(TokenType.RPAREN, ")");
            case '[':
                return new Token(TokenType.LBRACK, "[");
            case ']':
                return new Token(TokenType.RBRACK, "]");
            case ';':
                return new Token(TokenType.SEMICOLON, ";");
            case '|': {
                ch = read_char();
                if (ch == '|')
                    return new Token(TokenType.OR, "||");
                else
                    throw new Exception("Error |");
            }
            case '&': {
                ch = read_char();
                if (ch == '&')
                    return new Token(TokenType.AND, "&&");
                else
                    throw new Exception("Error &");
            }
            case '=': {
                ch = read_char();
                if (ch == '=')
                    return new Token(TokenType.EQ, "==");
                else {
                    rollback(ch);
                    return new Token(TokenType.ASSIGN, "=");
                }
            }
            case '!': {
                ch = read_char();
                if (ch == '=')
                    return new Token(TokenType.NE, "!=");
                else {
                    rollback(ch);
                    return new Token(TokenType.BANG, "!");
                }
            }
            case '>': {
                ch = read_char();
                if (ch == '=')
                    return new Token(TokenType.GE, ">=");
                else {
                    rollback(ch);
                    return new Token(TokenType.GT, ">");
                }
            }
            case '<': {
                ch = read_char();
                if (ch == '=')
                    return new Token(TokenType.LE, "<=");
                else {
                    rollback(ch);
                    return new Token(TokenType.LT, "<");
                }
            }
            case '+':
                return new Token(TokenType.ADD, "+");
            case '-':
                return new Token(TokenType.SUB, "-");
            case '*':
                return new Token(TokenType.MUL, "*");
            case '/': {
                ch = read_char();
                switch (ch) {
                    case '*': { /*  */
                        do {
                            ch = read_char();
                            if (ch == '*') {
                                ch = read_char();
                                if (ch == '/') {
                                    break;
                                } else {
                                    rollback(ch);
                                }
                            }
                        } while (ch != eof);
                        return next_token();
                    }
                    case '/': { //
                        do {
                            ch = read_char();
                        } while (ch != '\n' && ch != eof);
                        if (ch == eof)
                            return new Token(TokenType.EOF, "_");
                        else
                            return next_token();
                    }
                    default: { // div
                        rollback(ch);
                        return new Token(TokenType.DIV, "/");
                    }
                }
            }
            case '%':
                return new Token(TokenType.MOD, "%");
            default: {
                if (ident_prefix(ch)) {
                    StringBuilder sb = new StringBuilder();
                    do {
                        sb.append((char) ch);
                        ch = read_char();
                    } while (ident_suffix(ch));
                    rollback(ch);
                    String id_value = sb.toString();
                    if (keywords.containsKey(id_value)) {
                        return new Token(keywords.get(id_value), id_value);
                    } else {
                        return new Token(TokenType.ID, id_value);
                    }
                } else if (Character.isDigit(ch)) {
                    StringBuilder sb = new StringBuilder();
                    do {
                        sb.append((char) ch);
                        ch = read_char();
                    } while (Character.isDigit(ch));
                    rollback(ch);
                    return new Token(TokenType.NUMBER, sb.toString());
                } else if (ch == eof) {
                    return new Token(TokenType.EOF, "_");
                } else {
                    throw new Exception("Error " + (char) ch);
                }
            }
        }
    }
}
