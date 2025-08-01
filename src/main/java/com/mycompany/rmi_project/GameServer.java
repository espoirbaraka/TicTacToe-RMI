package com.mycompany.rmi_project;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

/**
 * Serveur RMI pour le jeu de Tic-Tac-Toe
 */
public class GameServer extends UnicastRemoteObject implements GameInterface {
    
    // Le plateau de jeu
    private char[][] grid = new char[3][3];
    
    // Les joueurs
    private static final char PLAYER_X = 'X';
    private static final char PLAYER_O = 'O';
    
    // Le joueur actuel
    private char currentPlayer = PLAYER_X;
    
    /**
     * Constructeur du serveur
     * @throws RemoteException
     */
    public GameServer() throws RemoteException {
        super();
        resetGame();
    }
    
    @Override
    public boolean makeMove(int row, int col, char player) throws RemoteException {
        // Vérifier que c'est le bon joueur
        if (player != currentPlayer) {
            return false;
        }
        
        // Vérifier que les coordonnées sont valides
        if (row < 0 || row >= 3 || col < 0 || col >= 3) {
            return false;
        }
        
        // Vérifier que la case est vide
        if (grid[row][col] != ' ') {
            return false;
        }
        
        // Faire le mouvement
        grid[row][col] = player;
        
        // Changer de joueur
        currentPlayer = (currentPlayer == PLAYER_X) ? PLAYER_O : PLAYER_X;
        
        return true;
    }
    
    @Override
    public char[][] getBoard() throws RemoteException {
        return grid;
    }
    
    @Override
    public boolean isGameOver() throws RemoteException {
        return hasWinner() || isFull();
    }
    
    @Override
    public boolean hasWinner() throws RemoteException {
        // Vérifier les lignes
        for (int i = 0; i < 3; i++) {
            if (isRowWin(i)) {
                return true;
            }
        }
        
        // Vérifier les colonnes
        for (int i = 0; i < 3; i++) {
            if (isColWin(i)) {
                return true;
            }
        }
        
        // Vérifier les diagonales
        if (isDiag1Win() || isDiag2Win()) {
            return true;
        }
        
        return false;
    }
    
    @Override
    public char getWinner() throws RemoteException {
        if (!hasWinner()) {
            return ' ';
        }
        
        // Vérifier les lignes
        for (int i = 0; i < 3; i++) {
            if (isRowWin(i)) {
                return grid[i][0];
            }
        }
        
        // Vérifier les colonnes
        for (int i = 0; i < 3; i++) {
            if (isColWin(i)) {
                return grid[0][i];
            }
        }
        
        // Vérifier les diagonales
        if (isDiag1Win()) {
            return grid[0][0];
        }
        if (isDiag2Win()) {
            return grid[0][2];
        }
        
        return ' ';
    }
    
    @Override
    public boolean isFull() throws RemoteException {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grid[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
    
    @Override
    public void resetGame() throws RemoteException {
        // Initialiser le plateau avec des espaces vides
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grid[i][j] = ' ';
            }
        }
        currentPlayer = PLAYER_X;
    }
    
    @Override
    public char getCurrentPlayer() throws RemoteException {
        return currentPlayer;
    }
    
    // Méthodes privées pour vérifier les conditions de victoire
    private boolean isRowWin(int row) {
        return (grid[row][0] != ' ' && grid[row][0] == grid[row][1] && grid[row][1] == grid[row][2]);
    }
    
    private boolean isColWin(int col) {
        return (grid[0][col] != ' ' && grid[0][col] == grid[1][col] && grid[1][col] == grid[2][col]);
    }
    
    private boolean isDiag1Win() {
        return (grid[0][0] != ' ' && grid[0][0] == grid[1][1] && grid[1][1] == grid[2][2]);
    }
    
    private boolean isDiag2Win() {
        return (grid[0][2] != ' ' && grid[0][2] == grid[1][1] && grid[1][1] == grid[2][0]);
    }
    
    /**
     * Méthode principale pour démarrer le serveur
     * @param args arguments de ligne de commande
     */
    public static void main(String[] args) {
        try {
            // Créer l'instance du serveur
            GameServer server = new GameServer();
            
            // Créer le registre RMI
            Registry registry = LocateRegistry.createRegistry(1099);
            
            // Enregistrer le serveur dans le registre
            registry.rebind("GameServer", server);
            
            System.out.println("Serveur de jeu démarré sur le port 1099");
            System.out.println("En attente de connexions clients...");
            
        } catch (Exception e) {
            System.err.println("Erreur lors du démarrage du serveur: " + e.getMessage());
            e.printStackTrace();
        }
    }
} 