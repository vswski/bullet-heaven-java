package org.example;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("==================");
        System.out.println("BULLET HEAVEN JAVA");
        System.out.println("==================");

        Scanner scan = new Scanner(System.in);

        System.out.print("Digite o nome do seu personagem: ");
        String nome = scan.nextLine();
        int vida = 100;
        int nivel = 1;
        int xp = 0;

        mostrarFicha(nome, vida, nivel, xp);

        System.out.println("ONDA 1 COMEÇOU!");
        int inimigos = 5;

        while (inimigos > 0) {
            xp += 10;
            vida -= 5;
            inimigos--;

            if (inimigos > 0) {
                System.out.println("Você derrotou um inimigo! Restam " + inimigos + ".");
            } else {
                System.out.println("Você derrotou o último inimigo!");
            }
        }

        System.out.println("ONDA 1 CONCLUÍDA!");

        mostrarFicha(nome, vida, nivel, xp);
    }

    public static void mostrarFicha(String nome, int vida, int nivel, int xp) {
        System.out.println("==========");
        System.out.println("Ficha: ");
        System.out.println("Nome: " + nome);
        System.out.println("Vida: " + vida);
        System.out.println("Nível: " + nivel);
        System.out.println("XP: " + xp);
        System.out.println("==========");
    }
}