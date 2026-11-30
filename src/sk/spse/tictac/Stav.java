package sk.spse.tictac;

public class Stav {

    private char[][] doska;
    private static final char PRAZDNA = ' ';

    public Stav() {
        doska = new char[3][3];
        inicializujDosku();
    }

    public void inicializujDosku() {
        for (int riadok = 0; riadok < 3; riadok++) {
            for (int stlpec = 0; stlpec < 3; stlpec++) {
                doska[riadok][stlpec] = PRAZDNA;
            }
        }
    }

    public char[][] getDoska() {
        return this.doska;
    }

    public boolean vykonajTah(int riadok, int stlpec, char symbol) {
        if (riadok < 0 || riadok > 2 || stlpec < 0 || stlpec > 2) {
            throw new IllegalArgumentException("Neplatne policko.");
        }
        if (symbol != 'X' && symbol != 'O') {
            throw new IllegalArgumentException("Neplatny symbol. Len X alebo O.");
        }
        if (doska[riadok][stlpec] != PRAZDNA) {
            return false;
        }
        doska[riadok][stlpec] = symbol;
        return true;
    }

    public boolean jeDoskaPlna() {
        for (int riadok = 0; riadok < 3; riadok++) {
            for (int stlpec = 0; stlpec < 3; stlpec++) {
                if (doska[riadok][stlpec] == PRAZDNA) {
                    return false;
                }
            }
        }
        return true;
    }

    public int[] najdiOptimalnyTah(char symbolPocitaca, char symbolHraca) {
        int najlepsiVysledok = Integer.MIN_VALUE;
        int[] najlepsiTah = null;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (doska[i][j] == PRAZDNA) {
                    doska[i][j] = symbolPocitaca;
                    int skore = minimax(0, false, symbolPocitaca, symbolHraca);
                    doska[i][j] = PRAZDNA;

                    if (skore > najlepsiVysledok) {
                        najlepsiVysledok = skore;
                        najlepsiTah = new int[]{i, j};
                    }
                }
            }
        }
        return najlepsiTah;
    }

    private int minimax(int hlbka, boolean jeMaximalizujuci, char symbolPocitaca, char symbolHraca) {
        if (skontrolujVyhru(symbolPocitaca)) {
            return 10 - hlbka;
        }
        if (skontrolujVyhru(symbolHraca)) {
            return hlbka - 10;
        }
        if (jeDoskaPlna()) {
            return 0;
        }

        if (jeMaximalizujuci) {
            int najvyssie = Integer.MIN_VALUE;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (doska[i][j] == PRAZDNA) {
                        doska[i][j] = symbolPocitaca;
                        najvyssie = Math.max(najvyssie, minimax(hlbka + 1, false, symbolPocitaca, symbolHraca));
                        doska[i][j] = PRAZDNA;
                    }
                }
            }
            return najvyssie;
        } else {
            int najnizsie = Integer.MAX_VALUE;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (doska[i][j] == PRAZDNA) {
                        doska[i][j] = symbolHraca;
                        najnizsie = Math.min(najnizsie, minimax(hlbka + 1, true, symbolPocitaca, symbolHraca));
                        doska[i][j] = PRAZDNA;
                    }
                }
            }
            return najnizsie;
        }
    }

    public boolean skontrolujVyhru(char symbol) {
        int[][] smery = {{0, 1}, {1, 0}, {1, 1}, {1, -1}};
        int velkost = doska.length;

        for (int r = 0; r < velkost; r++) {
            for (int s = 0; s < velkost; s++) {
                for (int[] smer : smery) {
                    int pocet = 0;
                    for (int k = 0; k < 3; k++) {
                        int riadok = r + k * smer[0];
                        int stlpec = s + k * smer[1];
                        if (riadok >= 0 && riadok < velkost && stlpec >= 0 && stlpec < velkost
                                && doska[riadok][stlpec] == symbol) {
                            pocet++;
                        } else {
                            break;
                        }
                    }
                    if (pocet == 3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
