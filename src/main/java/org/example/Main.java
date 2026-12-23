package org.example;


import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("==================");
        System.out.println("BULLET HEAVEN JAVA");
        System.out.println("==================");

        ArrayList<String> upgrades = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Digite o nome do seu personagem: ");
        String name = scanner.nextLine();
        int health = 100;
        int level = 1;
        int xp = 0;
        int armor = 0;
        int xpPerEnemy = 10;


        showStats(name, health, level, xp, armor, xpPerEnemy);

        int enemies = 1;
        int wave = 1;

        while (health > 0) {
            System.out.println("ONDA " + wave + " COMEÇOU!");
            int bonus = random.nextInt(0, 3);
            enemies = wave * 3 + bonus;

            while (enemies > 0 && health > 0) {
                int damage = random.nextInt(5) + 1;
                xp += xpPerEnemy;
                enemies--;

                if (xp >= level * 50) {
                    level++;
                    System.out.println("LEVEL UP! Você chegou ao nível " + level);
                    xp = 0;

                    while (true) {
                        System.out.println("Escolha um upgrade:");
                        System.out.println("1 - Cura: recupera 30 de vida");
                        System.out.println("2 - Armadura: +1 de armadura");
                        System.out.println("3 - Sabedoria: +5 de XP por inimigo");
                        String choice = scanner.nextLine();

                        if (choice.equals("1")) {
                            health += 30;
                            upgrades.add("Cura");
                            break;
                        } else if (choice.equals("2")) {
                            armor += 1;
                            upgrades.add("Armadura");
                            break;
                        } else if (choice.equals("3")) {
                            xpPerEnemy += 5;
                            upgrades.add("Sabedoria");
                            break;
                        } else {
                            System.out.println("Você não escolheu um número certo.");
                        }
                    }
                }

                if (armor >= damage) {
                    health -= 1;
                } else {
                    health -= damage - armor;
                }
            }

            if (health > 0) {
                System.out.println("ONDA " + wave + " CONCLUÍDA!");
                System.out.println("Pressione Enter para a próxima onda");
                scanner.nextLine();
                wave++;
            } else {
                System.out.println("GAME OVER!");
                System.out.println("Você sobreviveu a " + (wave - 1) + " ondas.");
                health = 0;
            }
        }

        showStats(name, health, level, xp, armor, xpPerEnemy);
        showUpgrades(upgrades);
    }

    public static void showStats(String name, int health, int level, int xp, int armor, int xpPerEnemy) {
        System.out.println("==========");
        System.out.println("Ficha: ");
        System.out.println("Nome: " + name);
        System.out.println("Vida: " + health);
        System.out.println("Nível: " + level);
        System.out.println("XP: " + xp);
        System.out.println("Armadura: " + armor);
        System.out.println("XP por inimigo: " + xpPerEnemy);


        System.out.println("==========");
    }

    public static void showUpgrades(ArrayList<String> upgrades) {

        System.out.println("Upgrades escolhidos: (" + upgrades.size() + ")" );

        for (String upgrade : upgrades) {
            System.out.println("- " + upgrade);
        }
    }
}