import java.util.Objects;

public class Mechanic {
    private Integer id;
    private String name;
    private Marque marque;

    public Mechanic() {
    }

    public Mechanic(Integer id, Marque marque, String name) {
        this.id = id;
        this.marque = marque;
        this.name = name;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Mechanic mechanic)) return false;
        return Objects.equals(getId(), mechanic.getId()) && Objects.equals(getName(), mechanic.getName()) && getMarque() == mechanic.getMarque();
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getName(), getMarque());
    }

    @Override
    public String toString() {
        return "Mechanic{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", marque=" + marque +
                '}';
    }
}
