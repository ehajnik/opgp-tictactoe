package sk.spse.tictac;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TextoveUI {

    private Scanner scanner = new Scanner(System.in);;

    // Vypíše pekne formátovanú dosku s vonkajším rámikom.
    public void vypisDosku(char[][] doska) {
        System.out.println();
        System.out.println("    1   2   3");
        System.out.println("  ┌───┬───┬───┐");

        for (int riadok = 0; riadok < 3; riadok++) {
            System.out.print((riadok + 1) + " │");
            for (int stlpec = 0; stlpec < 3; stlpec++) {
                System.out.print(" " + doska[riadok][stlpec] + " ");
                if (stlpec < 2) {
                    System.out.print("│");
                }
            }
            System.out.println("│");

            if (riadok < 2) {
                System.out.println("  ├───┼───┼───┤");
            }
        }
        System.out.println("  └───┴───┴───┘");
        System.out.println();
    }

    public int[] ziskajTahOdHraca() {
        while (true) {
            try {
                System.out.print("Zadaj riadok: ");
                int riadok = scanner.nextInt();

                System.out.print("Zadaj stlpec: ");
                int stlpec = scanner.nextInt();

                if (riadok >= 1 && riadok <= 3 && stlpec >= 1 && stlpec <= 3) {
                    return new int[]{riadok - 1, stlpec - 1};
                }
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("Nesprávny vstup, skúste znova.");
            }
        }
    }

    public void vypisSpravu(String sprava) {
        vypisSpravu(sprava, false);
    }

    public void vypisSpravu(String sprava, boolean chyba) {
        char znak = chyba ? '!' : '-';
        String okraj = String.valueOf(znak).repeat(sprava.length() + 4);

        System.out.println("\n" + okraj);
        System.out.println(znak + " " + sprava + " " + znak);
        System.out.println(okraj + "\n");
    }

    public void vypisSkore(int skoreHraca, int skorePocitaca) {
        System.out.println("\nSkóre: Hráč " + skoreHraca + " : " + skorePocitaca + " Počítač");
    }
}