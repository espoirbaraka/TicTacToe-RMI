/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.rmi_project;
import java.util.Scanner;

/**
 *
 * @author espoir
 */
public class RMI_project {

    public static void main(String[] args) {
        System.out.println("=== JEU DE TIC-TAC-TOE RMI ===");
        System.out.println("Choisissez le mode:");
        System.out.println("1. Démarrer le serveur");
        System.out.println("2. Démarrer le client");
        System.out.print("Votre choix (1 ou 2): ");
        
        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();
        
        switch (choice) {
            case 1:
                System.out.println("Démarrage du serveur...");
                GameServer.main(args);
                break;
            case 2:
                System.out.println("Démarrage du client...");
                GameClient.main(args);
                break;
            default:
                System.out.println("Choix invalide!");
                break;
        }
    }
}
