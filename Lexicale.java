/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package switchcase;


public class Lexicale {

    private final String input;
    private int position = 0;
    
    public Lexicale(String input) {
        this.input = input;
    }

    private char peek() {
        if (position < input.length()) return input.charAt(position);
        return '0';
    }
    
    private void ignorerespace() {
        while (position < input.length() && Character.isWhitespace(peek())) {
            position++;
        }
    }

    public Token nextToken() throws Exception {
        ignorerespace();

        if (position >= input.length()) {
            return new Token(Token.Type.EOF, "");
        }

        char c = input.charAt(position++);

        // --- 1. Symboles Uniques ---
        switch (c) {
            case '(': return new Token(Token.Type.LEFT_PAREN, "(");
            case ')': return new Token(Token.Type.RIGHT_PAREN, ")");
            case '{': return new Token(Token.Type.LEFT_BRACE, "{");
            case '}': return new Token(Token.Type.RIGHT_BRACE, "}");
            case ':': return new Token(Token.Type.COLON, ":");
            case ';': return new Token(Token.Type.SEMICOLON, ";");
        }
        
        // --- 2. Opérateurs (logique simple) ---
        if (c == '=') {
            if (peek() == '=') { position++; return new Token(Token.Type.OP_RELATIONAL, "=="); }
            return new Token(Token.Type.OP_ASSIGN, "=");
        }
        if (c == '+') {
            if (peek() == '+') { position++; return new Token(Token.Type.OP_INCREMENT, "++"); }
        }
        if (c == '-') {
            if (peek() == '-') { position++; return new Token(Token.Type.OP_DECREMENT, "--"); }
        }
        if (c == '>' || c == '<') {
            if (peek() == '=') { position++; } 
            return new Token(Token.Type.OP_RELATIONAL, input.substring(position - 1, position));
        }

        // --- 3. Identificateurs et Mots Clés (Classification séquentielle SANS MAP) ---
        if (Character.isLetter(c) || c == '_') {
            int start = position - 1;
            while (position < input.length() && 
                   (Character.isLetterOrDigit(peek()) || peek() == '_')) {
                position++;
            }
            String lexeme = input.substring(start, position);
            
            // Classification des mots-clés par if/else if
            if (lexeme.equals("switch")) return new Token(Token.Type.KEYWORD_SWITCH, lexeme);
            else if (lexeme.equals("case")) return new Token(Token.Type.KEYWORD_CASE, lexeme);
            else if (lexeme.equals("default")) return new Token(Token.Type.KEYWORD_DEFAULT, lexeme);
            else if (lexeme.equals("break")) return new Token(Token.Type.KEYWORD_BREAK, lexeme);
            else if (lexeme.equals("if")) return new Token(Token.Type.KEYWORD_IF, lexeme);
            else if (lexeme.equals("else")) return new Token(Token.Type.KEYWORD_ELSE, lexeme);
            else if (lexeme.equals("int")) return new Token(Token.Type.KEYWORD_INT, lexeme);
            else return new Token(Token.Type.IDENTIFIER, lexeme);
        }

        // --- 4. Littéraux Entiers et Chaînes ---
        if (Character.isDigit(c)) {
            int start = position - 1;
            while (position < input.length() && Character.isDigit(peek())) {
                position++;
            }
            return new Token(Token.Type.LITERAL_INT, input.substring(start, position));
        }
        if (c == '"') {
            int start = position;
            while (position < input.length() && peek() != '"') { position++; }
            if (position < input.length() && peek() == '"') {
                position++; 
                return new Token(Token.Type.LITERAL_STRING, input.substring(start, position - 1));
            }
            throw new Exception("Erreur Lexicale: Chaîne non fermée.");
        }

        throw new Exception("Erreur Lexicale: Caractère non reconnu: '" + c + "'");
    }
}