import java.util.List;

public class EstadoControl {
    private long id;
    private Boolean aprobado;
    private List<Control> controles;

    public EstadoControl(long id, Boolean aprobado) {
        this.id = id;
        this.aprobado = aprobado;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Boolean getAprobado() {
        return aprobado;
    }

    public void setAprobado(Boolean aprobado) {
        this.aprobado = aprobado;
    }
}
