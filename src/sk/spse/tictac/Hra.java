package sk.spse.tictac;

public class Hra {

    private Stav stav;
    private TextoveUI ui;
    private int skoreHraca = 0;
    private int skorePocitaca = 0;

    private static final char HRAC = 'X';
    private static final char POCITAC = 'O';
    private static final char PRAZDNE = ' ';

    public Hra() {
        this.stav = new Stav();
        this.ui = new TextoveUI();
    }

    public void spusti() {
        ui.vypisSpravu("=== PIŠKVORKY proti počítaču ===\nTy si X, počítač je O.");

        boolean hraBezi = true;
        boolean tahHraca = true;
        boolean zacinaHrac = true;

        while (skoreHraca < 3 && skorePocitaca < 3) {
            if (!hraBezi) {
                stav.inicializujDosku();
                hraBezi = true;
                tahHraca = zacinaHrac;
            }

            ui.vypisDosku(stav.getDoska());
            ui.vypisSkore(skoreHraca, skorePocitaca);

            if (tahHraca) {
                boolean platnyTah = false;
                while (!platnyTah) {
                    int[] tah = ui.ziskajTahOdHraca();
                    if (tah == null) {
                        ui.vypisSpravu("Nesprávny vstup, skús znova.", true);
                        continue;
                    }
                    try {
                        platnyTah = stav.vykonajTah(tah[0], tah[1], HRAC);
                        if (!platnyTah) {
                            ui.vypisSpravu("Toto políčko je už obsadené. Skús znova.", true);
                        }
                    } catch (IllegalArgumentException e) {
                        ui.vypisSpravu("Neplatné súradnice, skús znova.", true);
                    }
                }

                if (stav.skontrolujVyhru(HRAC)) {
                    ui.vypisDosku(stav.getDoska());
                    ui.vypisSpravu("Vyhral si! Gratulujem!");
                    skoreHraca++;
                    zacinaHrac = false;
                    hraBezi = false;
                } else if (stav.jeDoskaPlna()) {
                    ui.vypisDosku(stav.getDoska());
                    ui.vypisSpravu("Remíza!");
                    hraBezi = false;
                } else {
                    tahHraca = false;
                }

            } else {
                vykonajTahPocitaca();

                if (stav.skontrolujVyhru(POCITAC)) {
                    ui.vypisDosku(stav.getDoska());
                    ui.vypisSpravu("Počítač vyhral!");
                    skorePocitaca++;
                    zacinaHrac = true;
                    hraBezi = false;
                } else if (stav.jeDoskaPlna()) {
                    ui.vypisDosku(stav.getDoska());
                    ui.vypisSpravu("Remíza!");
                    hraBezi = false;
                } else {
                    tahHraca = true;
                }
            }
        }

        if (skoreHraca == 3) {
            ui.vypisSpravu("Gratulujem, vyhral si celý zápas!");
        } else {
            ui.vypisSpravu("Počítač vyhral celý zápas!");
        }
    }

    private void vykonajTahPocitaca() {
        char[][] doska = stav.getDoska();
        int najlepsiVysledok = Integer.MIN_VALUE;
        int najlepsiRiadok = -1;
        int najlepsiStlpec = -1;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (doska[i][j] == PRAZDNE) {
                    doska[i][j] = POCITAC;
                    int skore = minimax(0, false);
                    doska[i][j] = PRAZDNE;

                    if (skore > najlepsiVysledok) {
                        najlepsiVysledok = skore;
                        najlepsiRiadok = i;
                        najlepsiStlpec = j;
                    }
                }
            }
        }

        stav.vykonajTah(najlepsiRiadok, najlepsiStlpec, POCITAC);
    }

    private int minimax(int hlbka, boolean jeMaximalizujuci) {
        if (stav.skontrolujVyhru(POCITAC)) {
            return 10 - hlbka;
        }
        if (stav.skontrolujVyhru(HRAC)) {
            return hlbka - 10;
        }
        if (stav.jeDoskaPlna()) {
            return 0;
        }

        char[][] doska = stav.getDoska();

        if (jeMaximalizujuci) {
            int najvyssie = Integer.MIN_VALUE;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (doska[i][j] == PRAZDNE) {
                        doska[i][j] = POCITAC;
                        najvyssie = Math.max(najvyssie, minimax(hlbka + 1, false));
                        doska[i][j] = PRAZDNE;
                    }
                }
            }
            return najvyssie;
        } else {
            int najnizsie = Integer.MAX_VALUE;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (doska[i][j] == PRAZDNE) {
                        doska[i][j] = HRAC;
                        najnizsie = Math.min(najnizsie, minimax(hlbka + 1, true));
                        doska[i][j] = PRAZDNE;
                    }
                }
            }
            return najnizsie;
        }
    }
}
