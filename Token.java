/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package switchcase;

/**
 * Analyseur lexical simple. Convertit la chaîne d'entrée en jetons.
 */
/**
 * Représente une unité lexicale (jeton) reconnue par l'analyseur.
 */
/**
 * Représente une unité lexicale (jeton) reconnue par l'analyseur.
 */
public class Token {

    public enum Type {
        // Mots-clés de la Structure de Contrôle
        KEYWORD_SWITCH, KEYWORD_CASE, KEYWORD_DEFAULT, KEYWORD_BREAK,
        KEYWORD_IF, KEYWORD_ELSE, KEYWORD_INT, // Types et if/else
        //nom prenom 
        takorabt , rayane,
        // Opérateurs (Strictement nécessaires)
        OP_ASSIGN, OP_INCREMENT, OP_DECREMENT, OP_RELATIONAL, // =, ++, --, <, > etc.
        
        // Symboles
        SEMICOLON, COLON, LEFT_PAREN, RIGHT_PAREN, LEFT_BRACE, RIGHT_BRACE,
        
        // Types de Valeur
        IDENTIFIER, LITERAL_INT, LITERAL_STRING, EOF, UNKNOWN 
    }

    public final Type type;
    public final String lexeme;

    public Token(Type type, String lexeme) {
        this.type = type;
        this.lexeme = lexeme;
    }

    @Override
    public String toString() {
        return "{" + type + ", '" + lexeme + "'}";
    }
}