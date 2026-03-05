import java.util.Objects;

public class Reparation {
    private  Integer id;
    private  Mechanic mechanic;
    private ModeleVoiture modeleVoiture;
    private double price;

    public Reparation() {
    }

    public Reparation(Integer id, Mechanic mechanic, ModeleVoiture modeleVoiture, double price) {
        this.id = id;
        this.mechanic = mechanic;
        this.modeleVoiture = modeleVoiture;
        this.price = price;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Mechanic getMechanic() {
        return mechanic;
    }

    public void setMechanic(Mechanic mechanic) {
        this.mechanic = mechanic;
    }

    public ModeleVoiture getModeleVoiture() {
        return modeleVoiture;
    }

    public void setModeleVoiture(ModeleVoiture modeleVoiture) {
        this.modeleVoiture = modeleVoiture;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Reparation that)) return false;
        return Double.compare(getPrice(), that.getPrice()) == 0 && Objects.equals(getId(), that.getId()) && Objects.equals(getMechanic(), that.getMechanic()) && Objects.equals(getModeleVoiture(), that.getModeleVoiture());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getMechanic(), getModeleVoiture(), getPrice());
    }

    @Override
    public String toString() {
        return "Reparation{" +
                "id=" + id +


                ", price=" + price +
                '}';
    }
}
