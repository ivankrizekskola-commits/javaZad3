public class Pravokutnik extends Oblik {

    private final double sirina;
    private final double visina;

    public Pravokutnik(String naziv, double sirina, double visina) {
        super(naziv);
        this.sirina = provjeriDimenziju(sirina, "Širina");
        this.visina = provjeriDimenziju(visina, "Visina");
    }

    public double getSirina() {
        return sirina;
    }

    public double getVisina() {
        return visina;
    }

    public boolean jeLezeci() {
        return sirina > visina;
    }

    @Override
    public double povrsina() {
        return sirina * visina;
    }

    @Override
    public double opseg() {
        return 2 * (sirina + visina);
    }

    @Override
    public String toString() {
        return "Pravokutnik[naziv=" + getNaziv() + ", sirina=" + sirina + ", visina=" + visina + "]";
    }
}
