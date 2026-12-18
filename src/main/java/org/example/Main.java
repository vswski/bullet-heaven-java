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

        System.out.println("==========");
        System.out.println("Ficha: ");
        System.out.println("Nome: " + nome);
        System.out.println("Vida: " + vida);
        System.out.println("Nível: " + nivel);
        System.out.println("XP: " + xp);
        System.out.println("==========");

    }
}