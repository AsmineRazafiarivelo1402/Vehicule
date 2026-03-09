import java.util.Objects;

public class PieceSoldByBrandAndModel {
    private Marque marque;
    private Modele modele;
    private Integer number_sold;

    public PieceSoldByBrandAndModel() {
    }

    public PieceSoldByBrandAndModel(Marque marque, Modele modele, Integer number_sold) {
        this.marque = marque;
        this.modele = modele;
        this.number_sold = number_sold;
    }

    public Marque getMarque() {
        return marque;
    }

    public void setMarque(Marque marque) {
        this.marque = marque;
    }

    public Modele getModele() {
        return modele;
    }

    public void setModele(Modele modele) {
        this.modele = modele;
    }

    public Integer getNumber_sold() {
        return number_sold;
    }

    public void setNumber_sold(Integer number_sold) {
        this.number_sold = number_sold;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PieceSoldByBrandAndModel that)) return false;
        return getMarque() == that.getMarque() && getModele() == that.getModele() && Objects.equals(getNumber_sold(), that.getNumber_sold());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getMarque(), getModele(), getNumber_sold());
    }

    @Override
    public String toString() {
        return "PieceSoldByBrandAndModel{" +
                "marque=" + marque +
                ", modele=" + modele +
                ", number_sold=" + number_sold +
                '}';
    }
}
