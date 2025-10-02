import java.util.ArrayList;
import java.util.List;

public class Control {
    private int id;
    private String denomincion;
    private Boolean esObligatorio;
    private EstadoControl estadoControl;
    private List<Expediente> expedientes;

    public Control(int id, String denomincion, Boolean esObligatorio) {
        this.id = id;
        this.denomincion = denomincion;
        this.esObligatorio = esObligatorio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDenomincion() {
        return denomincion;
    }

    public void setDenomincion(String denomincion) {
        this.denomincion = denomincion;
    }

    public Boolean getEsObligatorio() {
        return esObligatorio;
    }

    public void setEsObligatorio(Boolean esObligatorio) {
        this.esObligatorio = esObligatorio;
    }

    public EstadoControl getEstadoControl() {
        return estadoControl;
    }

    public void setEstadoControl(EstadoControl estadoControl) {
        this.estadoControl = estadoControl;
    }

    public void addExpediente(Expediente expediente){
        if(this.expedientes==null)this.expedientes=new ArrayList<>();
        this.expedientes.add(expediente);
    }
}
