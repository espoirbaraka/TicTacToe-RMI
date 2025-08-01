package com.mycompany.rmi_project;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Interface RMI pour le jeu de Tic-Tac-Toe
 */
public interface GameInterface extends Remote {
    
    /**
     * Fait un mouvement sur le plateau
     * @param row ligne (0-2)
     * @param col colonne (0-2)
     * @param player joueur ('X' ou 'O')
     * @return true si le mouvement est valide, false sinon
     * @throws RemoteException
     */
    boolean makeMove(int row, int col, char player) throws RemoteException;
    
    /**
     * Récupère l'état actuel du plateau
     * @return le plateau sous forme de tableau 2D
     * @throws RemoteException
     */
    char[][] getBoard() throws RemoteException;
    
    /**
     * Vérifie si le jeu est terminé
     * @return true si le jeu est terminé, false sinon
     * @throws RemoteException
     */
    boolean isGameOver() throws RemoteException;
    
    /**
     * Vérifie s'il y a un gagnant
     * @return true s'il y a un gagnant, false sinon
     * @throws RemoteException
     */
    boolean hasWinner() throws RemoteException;
    
    /**
     * Récupère le joueur gagnant
     * @return le joueur gagnant ('X' ou 'O') ou ' ' s'il n'y a pas de gagnant
     * @throws RemoteException
     */
    char getWinner() throws RemoteException;
    
    /**
     * Vérifie si le plateau est plein (match nul)
     * @return true si le plateau est plein, false sinon
     * @throws RemoteException
     */
    boolean isFull() throws RemoteException;
    
    /**
     * Réinitialise le jeu
     * @throws RemoteException
     */
    void resetGame() throws RemoteException;
    
    /**
     * Récupère le joueur actuel
     * @return le joueur actuel ('X' ou 'O')
     * @throws RemoteException
     */
    char getCurrentPlayer() throws RemoteException;
} 