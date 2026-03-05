import java.util.Objects;

public class ModeleVoiture {
    private Integer id;
    private Marque marque;
    private Modele modele;

    public ModeleVoiture() {
    }

    public ModeleVoiture(Integer id, Marque marque, Modele modele) {
        this.id = id;
        this.marque = marque;
        this.modele = modele;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ModeleVoiture that)) return false;
        return Objects.equals(getId(), that.getId()) && getMarque() == that.getMarque() && getModele() == that.getModele();
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getMarque(), getModele());
    }

    @Override
    public String toString() {
        return "ModeleVoiture{" +
                "id=" + id +
                ", marque=" + marque +
                ", modele=" + modele +
                '}';
    }
}
