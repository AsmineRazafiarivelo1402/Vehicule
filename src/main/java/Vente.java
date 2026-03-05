import java.time.Instant;
import java.util.Objects;

public class Vente {
    private Integer id;
    private PieceAuto pieceAuto;
    private Integer quantity;
    private Instant date;

    public Vente() {
    }

    public Vente(Instant date, Integer id, PieceAuto pieceAuto, Integer quantity) {
        this.date = date;
        this.id = id;
        this.pieceAuto = pieceAuto;
        this.quantity = quantity;
    }

    public Instant getDate() {
        return date;
    }

    public void setDate(Instant date) {
        this.date = date;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public PieceAuto getPieceAuto() {
        return pieceAuto;
    }

    public void setPieceAuto(PieceAuto pieceAuto) {
        this.pieceAuto = pieceAuto;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Vente vente)) return false;
        return Objects.equals(getId(), vente.getId()) && Objects.equals(getPieceAuto(), vente.getPieceAuto()) && Objects.equals(getQuantity(), vente.getQuantity()) && Objects.equals(getDate(), vente.getDate());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getPieceAuto(), getQuantity(), getDate());
    }

    @Override
    public String toString() {
        return "Vente{" +
                "date=" + date +
                ", id=" + id +

                ", quantity=" + quantity +
                '}';
    }
}
