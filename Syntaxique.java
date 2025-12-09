/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package switchcase;


public class Syntaxique {

    private final Lexicale lexer;
    private Token currentToken;

    public Syntaxique(Lexicale lexer) throws Exception {
        this.lexer = lexer;
        this.currentToken = lexer.nextToken();
    }

    private void consume(Token.Type expectedType) throws Exception {
        if (currentToken.type == expectedType) {
            this.currentToken = lexer.nextToken();
        } else {
            throw new Exception("Erreur Syntaxique: Attendu " + expectedType + 
                                ", trouvé " + currentToken.type + " ('" + currentToken.lexeme + "')");
        }
    }

   
    public void parse() throws Exception {
        System.out.println("--- Début de l'analyse (Parser) ---");
        switchStatement();
        consume(Token.Type.EOF); 
        System.out.println("\n✅ RÉSULTAT : La chaîne est ACCEPTÉE (Syntaxe valide).");
    }

    // --- RÈGLES DE GRAMMAIRE DU SWITCH ---
    
    private void switchStatement() throws Exception {
        consume(Token.Type.KEYWORD_SWITCH);
        consume(Token.Type.LEFT_PAREN);
        consume(Token.Type.IDENTIFIER); 
        consume(Token.Type.RIGHT_PAREN);
        consume(Token.Type.LEFT_BRACE);
        switchBlock();
        consume(Token.Type.RIGHT_BRACE);
    }
    
    private void switchBlock() throws Exception {
        boolean caseFound = false;
        while (currentToken.type == Token.Type.KEYWORD_CASE || 
               currentToken.type == Token.Type.KEYWORD_DEFAULT) {
            caseFound = true;
            if (currentToken.type == Token.Type.KEYWORD_CASE) {
                switchCase();
            } else { 
                switchDefault();
                break; 
            }
        }
        if (!caseFound) {
            throw new Exception("Erreur Syntaxique: Bloc switch vide.");
        }
    }

    private void switchCase() throws Exception {
        consume(Token.Type.KEYWORD_CASE);
        if (currentToken.type == Token.Type.LITERAL_INT || currentToken.type == Token.Type.LITERAL_STRING) {
             this.currentToken = lexer.nextToken();
        } else {
            throw new Exception("Erreur Syntaxique: Attendu LITERAL_INT ou LITERAL_STRING après 'case'.");
        }
        consume(Token.Type.COLON);
        statements();
    }
    
    private void switchDefault() throws Exception {
        consume(Token.Type.KEYWORD_DEFAULT);
        consume(Token.Type.COLON);
        statements();
    }

    // --- RÈGLES DES INSTRUCTIONS STRICTEMENT LIMITÉES (Statements) ---

    // Statements ::= Statement+
    private void statements() throws Exception {
        boolean statementFound = false;
        
        while (currentToken.type == Token.Type.KEYWORD_INT ||
               currentToken.type == Token.Type.IDENTIFIER ||
               currentToken.type == Token.Type.KEYWORD_IF ||
               currentToken.type == Token.Type.KEYWORD_BREAK) { 
            statementFound = true;
            statement();
        }
        
        if (!statementFound) {
             throw new Exception("Erreur Syntaxique: Bloc case/default vide.");
        }
    }
    
    // Statement ::= Declaration | AssignmentOrIncDec | IfStatement | BreakStatement
    private void statement() throws Exception {
        if (currentToken.type == Token.Type.KEYWORD_INT) {
            declarationStatement();
        } else if (currentToken.type == Token.Type.IDENTIFIER) {
            assignmentOrIncDecStatement();
        } else if (currentToken.type == Token.Type.KEYWORD_IF) {
            ifStatement();
        } else if (currentToken.type == Token.Type.KEYWORD_BREAK) {
            consume(Token.Type.KEYWORD_BREAK);
            consume(Token.Type.SEMICOLON);
        } else {
            throw new Exception("Erreur Syntaxique: Début d'instruction non valide: " + currentToken.type);
        }
    }
    
    // DeclarationStatement ::= int ID [ = SimpleExpression ] ;
    private void declarationStatement() throws Exception {
        consume(Token.Type.KEYWORD_INT);
        consume(Token.Type.IDENTIFIER);
        
        if (currentToken.type == Token.Type.OP_ASSIGN) {
            consume(Token.Type.OP_ASSIGN);
            simpleExpression(); 
        }
        consume(Token.Type.SEMICOLON);
    }
    
    // AssignmentOrIncDecStatement ::= ID ( OP_ASSIGN SimpleExpression | OP_INCREMENT | OP_DECREMENT ) ;
    private void assignmentOrIncDecStatement() throws Exception {
        consume(Token.Type.IDENTIFIER);

        if (currentToken.type == Token.Type.OP_ASSIGN) {
            consume(Token.Type.OP_ASSIGN);
            simpleExpression(); 
        } else if (currentToken.type == Token.Type.OP_INCREMENT) {
            consume(Token.Type.OP_INCREMENT);
        } else if (currentToken.type == Token.Type.OP_DECREMENT) {
            consume(Token.Type.OP_DECREMENT);
        } else {
            throw new Exception("Erreur Syntaxique: Attendu '=', '++', ou '--'.");
        }
        consume(Token.Type.SEMICOLON);
    }

    // IfStatement ::= if ( Condition ) { Statements } [ else { Statements } ]
    private void ifStatement() throws Exception {
        consume(Token.Type.KEYWORD_IF);
        consume(Token.Type.LEFT_PAREN);
        condition(); 
        consume(Token.Type.RIGHT_PAREN);
        
        block(); 
        
        if (currentToken.type == Token.Type.KEYWORD_ELSE) {
            consume(Token.Type.KEYWORD_ELSE);
            block(); 
        }
    }
    
    // Block ::= { Statements } nom prenom @takorabt rayane
    private void block() throws Exception {
        consume(Token.Type.LEFT_BRACE);
        statements(); 
        consume(Token.Type.RIGHT_BRACE);
    }

    // Condition ::= SimpleExpression OP_RELATIONAL SimpleExpression (Règle de Comparaison)
    private void condition() throws Exception {
        simpleExpression();
        consume(Token.Type.OP_RELATIONAL);
        simpleExpression();
    }
    
    // SimpleExpression ::= ID | LITERAL_INT
    private void simpleExpression() throws Exception {
        if (currentToken.type == Token.Type.IDENTIFIER) {
            consume(Token.Type.IDENTIFIER);
        } else if (currentToken.type == Token.Type.LITERAL_INT) {
            consume(Token.Type.LITERAL_INT);
        } else {
            throw new Exception("Erreur Syntaxique: Attendu un identifiant ou un littéral.");
        }
    }
}