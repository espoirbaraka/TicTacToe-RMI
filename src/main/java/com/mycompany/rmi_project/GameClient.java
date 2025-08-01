package com.mycompany.rmi_project;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

/**
 * Client RMI pour le jeu de Tic-Tac-Toe
 */
public class GameClient {
    
    private GameInterface gameServer;
    private Scanner scanner;
    
    /**
     * Constructeur du client
     * @param host l'adresse du serveur
     * @param port le port du serveur
     */
    public GameClient(String host, int port) {
        try {
            // Se connecter au registre RMI
            Registry registry = LocateRegistry.getRegistry(host, port);
            
            // Récupérer la référence du serveur
            gameServer = (GameInterface) registry.lookup("GameServer");
            
            scanner = new Scanner(System.in);
            
            System.out.println("Connecté au serveur de jeu sur " + host + ":" + port);
            
        } catch (Exception e) {
            System.err.println("Erreur de connexion au serveur: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Affiche le plateau de jeu
     */
    private void printBoard() {
        try {
            char[][] board = gameServer.getBoard();
            
            System.out.println("\nPlateau actuel:");
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.print(board[i][j]);
                    if (j < 2) {
                        System.out.print("|");
                    }
                }
                System.out.println();
                if (i < 2) {
                    System.out.println("-+-+-");
                }
            }
            System.out.println();
            
        } catch (Exception e) {
            System.err.println("Erreur lors de l'affichage du plateau: " + e.getMessage());
        }
    }
    
    /**
     * Fait jouer un joueur
     * @param player le joueur ('X' ou 'O')
     */
    private void playTurn(char player) {
        try {
            System.out.println("C'est au tour du joueur " + player);
            System.out.print("Entrez la ligne (0-2): ");
            int row = scanner.nextInt();
            
            System.out.print("Entrez la colonne (0-2): ");
            int col = scanner.nextInt();
            
            // Faire le mouvement
            boolean success = gameServer.makeMove(row, col, player);
            
            if (!success) {
                System.out.println("Mouvement invalide! Veuillez réessayer.");
                playTurn(player); // Rejouer le tour
            }
            
        } catch (Exception e) {
            System.err.println("Erreur lors du mouvement: " + e.getMessage());
        }
    }
    
    /**
     * Lance le jeu
     */
    public void startGame() {
        try {
            System.out.println("=== JEU DE TIC-TAC-TOE RMI ===");
            System.out.println("Instructions:");
            System.out.println("- Les coordonnées vont de 0 à 2");
            System.out.println("- Format: ligne colonne (ex: 1 1)");
            System.out.println("- Joueur X commence\n");
            
            // Boucle principale du jeu
            while (!gameServer.isGameOver()) {
                printBoard();
                
                char currentPlayer = gameServer.getCurrentPlayer();
                playTurn(currentPlayer);
                
                // Vérifier si le jeu est terminé
                if (gameServer.isGameOver()) {
                    printBoard();
                    
                    if (gameServer.hasWinner()) {
                        char winner = gameServer.getWinner();
                        System.out.println("Le joueur " + winner + " a gagné!");
                    } else {
                        System.out.println("Match nul!");
                    }
                    
                    // Demander si on veut rejouer
                    System.out.print("Voulez-vous rejouer? (o/n): ");
                    String answer = scanner.next();
                    
                    if (answer.toLowerCase().startsWith("o")) {
                        gameServer.resetGame();
                        System.out.println("Nouvelle partie!");
                    } else {
                        System.out.println("Merci d'avoir joué!");
                        break;
                    }
                }
            }
            
        } catch (Exception e) {
            System.err.println("Erreur dans le jeu: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Méthode principale pour démarrer le client
     * @param args arguments de ligne de commande
     */
    public static void main(String[] args) {
        String host = "localhost";
        int port = 1099;
        
        // Permettre de spécifier l'hôte et le port en ligne de commande
        if (args.length >= 1) {
            host = args[0];
        }
        if (args.length >= 2) {
            port = Integer.parseInt(args[1]);
        }
        
        GameClient client = new GameClient(host, port);
        client.startGame();
    }
} 