/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package switchcase;

import java.util.Scanner;

/**
 * Programme principal pour l'analyse d'une instruction switch 
 */
public class Switchcase {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Analyseur Switch ");
        System.out.println("Entrez l'instruction switch à analyser:");
      
        String input = scanner.nextLine();
        scanner.close();

        try {
            Lexicale lexicale = new Lexicale(input);
            Syntaxique syntaxe = new Syntaxique(lexicale);
            syntaxe.parse();
            
        } catch (Exception e) {
            System.err.println("\n------------------------------------------");
            System.err.println(" La chaîne n'est PAS acceptée (Syntaxe invalide) !");
            System.err.println("Détail : " + e.getMessage());
            System.err.println("------------------------------------------");
        }
    }
}