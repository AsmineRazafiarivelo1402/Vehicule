import java.util.Objects;

public class PieceAuto {
//    Piece_auto (id, #id_modele_voiture, numero_serie, prix)
    private Integer id;
    private ModeleVoiture modeleVoiture;
    private String serialNumber;
    private double price;

    public PieceAuto() {
    }

    public PieceAuto(Integer id, ModeleVoiture modeleVoiture, double price, String serialNumber) {
        this.id = id;
        this.modeleVoiture = modeleVoiture;
        this.price = price;
        this.serialNumber = serialNumber;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    @Override
    public boolean equals(Object o) {

        if (!(o instanceof PieceAuto pieceAuto)) return false;
        return Double.compare(getPrice(), pieceAuto.getPrice()) == 0 && Objects.equals(getId(), pieceAuto.getId()) && Objects.equals(getModeleVoiture(), pieceAuto.getModeleVoiture()) && Objects.equals(getSerialNumber(), pieceAuto.getSerialNumber());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getModeleVoiture(), getSerialNumber(), getPrice());
    }

    @Override
    public String toString() {
        return "PieceAuto{" +
                "id=" + id +

                ", serialNumber='" + serialNumber + '\'' +
                ", price=" + price +
                '}';
    }
}

