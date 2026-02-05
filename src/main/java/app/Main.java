
    package app;

    import model.*;
    import java.util.Scanner;

    public class Main {

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            Ucilica ucilica = new Ucilica();
            boolean running = true;

            while (running) {
                System.out.println("--- UČILICA ---");
                System.out.println("1. Dodaj trokut");
                System.out.println("2. Dodaj krug");
                System.out.println("3. Dodaj pravokutnik");
                System.out.println("4. Ispiši sve");
                System.out.println("5. Sortiraj po površini");
                System.out.println("6. Obriši lik po indeksu");
                System.out.println("0. Izlaz");
                System.out.print("Odabir: ");

                int izbor = readInt(sc);

                switch (izbor) {
                    case 1 -> {
                        double a = readPositive(sc, "Unesi a: ");
                        double b = readPositive(sc, "Unesi b: ");
                        double c = readPositive(sc, "Unesi c: ");
                        try {
                            ucilica.dodaj(new Trokut(a, b, c));
                            System.out.println("Trokut dodan.");
                        } catch (IllegalArgumentException ex) {
                            System.out.println("Greška: " + ex.getMessage());
                        }
                    }
                    case 2 -> {
                        double r = readPositive(sc, "Unesi radijus: ");
                        try {
                            ucilica.dodaj(new Krug(r));
                            System.out.println("Krug dodan.");
                        } catch (IllegalArgumentException ex) {
                            System.out.println("Greška: " + ex.getMessage());
                        }
                    }
                    case 3 -> {
                        double a = readPositive(sc, "Unesi a: ");
                        double b = readPositive(sc, "Unesi b: ");
                        try {
                            ucilica.dodaj(new Pravokutnik(a, b));
                            System.out.println("Pravokutnik dodan.");
                        } catch (IllegalArgumentException ex) {
                            System.out.println("Greška: " + ex.getMessage());
                        }
                    }
                    case 4 -> {
                        System.out.println("--- SVI LIKOVI ---");
                        ucilica.ispisiSve();
                    }
                    case 5 -> {
                        ucilica.sortirajPoPovrsini();
                        System.out.println("Sortirano po površini (uzlazno).");
                    }
                    case 6 -> {
                        int index = readInt(sc, "Unesi indeks za brisanje: ");
                        if (ucilica.obrisiPoIndeksu(index)) {
                            System.out.println("Lik obrisan.");
                        } else {
                            System.out.println("Neispravan indeks.");
                        }
                    }
                    case 0 -> running = false;
                    default -> System.out.println("Nepoznata opcija.");
                }
            }

            sc.close();
        }

        private static int readInt(Scanner sc) {
            while (true) {
                try {
                    return Integer.parseInt(sc.nextLine().trim());
                } catch (Exception e) {
                    System.out.print("Neispravan unos. Pokušaj ponovno: ");
                }
            }
        }

        private static int readInt(Scanner sc, String prompt) {
            System.out.print(prompt);
            return readInt(sc);
        }

        private static double readPositive(Scanner sc, String prompt) {
            System.out.print(prompt);
            while (true) {
                try {
                    double val = Double.parseDouble(sc.nextLine().trim());
                    if (val > 0) return val;
                } catch (Exception ignored) { }
                System.out.print("Vrijednost mora biti > 0. Pokušaj ponovno: ");
            }
        }
    }
