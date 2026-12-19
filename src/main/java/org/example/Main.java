package org.example;


import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("==================");
        System.out.println("BULLET HEAVEN JAVA");
        System.out.println("==================");

        Scanner scan = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Digite o nome do seu personagem: ");
        String nome = scan.nextLine();
        int vida = 100;
        int nivel = 1;
        int xp = 0;
        int armadura = 0;
        int xpPorInimigo = 10;

        mostrarFicha(nome, vida, nivel, xp, armadura, xpPorInimigo);

        int inimigos = 1;
        int onda = 1;


        while (vida > 0) {
            System.out.println("ONDA " + onda + " COMEÇOU!");
            int bonus = random.nextInt(0 , 3);
            inimigos = onda * 3 + bonus;

            while (inimigos > 0 && vida > 0) {
                 int dano = random.nextInt(5) + 1;
                 xp += xpPorInimigo;
                 inimigos--;

                 if (armadura >= dano) {
                     vida -= 1;
                 } else {
                     vida -= dano - armadura;
                 }


            }
            if (vida > 0) {
                System.out.println("ONDA " + onda + " CONCLUÍDA!");
                System.out.println("Pressione Enter para a próxima onda");
                scan.nextLine();
                onda++;
            } else {
                System.out.println("GAME OVER!");
                System.out.println("Você sobreviveu a " + (onda - 1) + " ondas.");
                vida = 0;
            }
        }

        mostrarFicha(nome, vida, nivel, xp, armadura, xpPorInimigo);
    }

    public static void mostrarFicha(String nome, int vida, int nivel, int xp, int armadura, int xpPorInimigo) {
        System.out.println("==========");
        System.out.println("Ficha: ");
        System.out.println("Nome: " + nome);
        System.out.println("Vida: " + vida);
        System.out.println("Nível: " + nivel);
        System.out.println("XP: " + xp);
        System.out.println("Armadura: " + armadura);
        System.out.println("XP por inimigo: " + xpPorInimigo);
        System.out.println("==========");
    }
}