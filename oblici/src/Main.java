public class Main {

    public static void main(String[] args) {
        Oblik[] oblici = {
                new Krug("kotač", 0.35),
                new Pravokutnik("ekran", 1.6, 0.9),
                new Pravokutnik("vrata", 0.9, 2.1),
                new Kvadrat("pločica", 0.3),
                new Trokut("jedro", 3, 4, 5),
                new Krug("stol", 0.6)
        };

        System.out.println("=== Oblici ===");
        for (Oblik oblik : oblici) {
            System.out.printf("%s  površina = %.2f, opseg = %.2f%n",
                    oblik, oblik.povrsina(), oblik.opseg());
        }

        double ukupnaPovrsina = 0;
        for (Oblik oblik : oblici) {
            ukupnaPovrsina += oblik.povrsina();
        }
        System.out.printf("%nUkupna površina svih oblika: %.2f%n", ukupnaPovrsina);

        Oblik najveci = oblici[0];
        for (Oblik oblik : oblici) {
            if (oblik.opseg() > najveci.opseg()) {
                najveci = oblik;
            }
        }
        System.out.printf("Oblik s najvećim opsegom: %s (opseg = %.2f)%n", najveci, najveci.opseg());

        System.out.println("\n=== Posebni podaci ===");
        for (Oblik oblik : oblici) {
            if (oblik instanceof Krug krug) {
                System.out.printf("Krug %s: promjer = %.2f%n", krug.getNaziv(), krug.promjer());
            } else if (oblik instanceof Pravokutnik pravokutnik && !(oblik instanceof Kvadrat)) {
                System.out.printf("Pravokutnik %s: %s%n", pravokutnik.getNaziv(),
                        pravokutnik.jeLezeci() ? "ležeći" : "nije ležeći");
            }
        }
    }
}
