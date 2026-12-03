public abstract class Oblik {

    private final String naziv;

    protected Oblik(String naziv) {
        if (naziv == null || naziv.isBlank()) {
            throw new IllegalArgumentException("Naziv oblika ne smije biti null ni prazan.");
        }
        this.naziv = naziv;
    }

    public String getNaziv() {
        return naziv;
    }

    public abstract double povrsina();

    public abstract double opseg();

    protected static double provjeriDimenziju(double vrijednost, String opis) {
        if (!(vrijednost > 0) || Double.isInfinite(vrijednost)) {
            throw new IllegalArgumentException(opis + " mora biti pozitivan broj, a zadano je: " + vrijednost);
        }
        return vrijednost;
    }

    @Override
    public String toString() {
        return "Oblik[naziv=" + naziv + "]";
    }
}
