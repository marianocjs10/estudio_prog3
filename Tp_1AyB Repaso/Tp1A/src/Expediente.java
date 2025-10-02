import java.util.ArrayList;
import java.util.List;

public class Expediente {
    private int id;
    private String letra;
    private int numero;
    private String descripcion;
    private String tipo;
    private String ambito;
    private Expediente expedientePadre;
    private List<Expediente> expedientesHijos;
    private List<Control> controles;

    public Expediente(int id, String letra, int numero, String descripcion, String tipo, String ambito) {
        this.id = id;
        this.letra = letra;
        this.numero = numero;
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.ambito = ambito;
        this.expedientesHijos = new ArrayList<>();
        this.expedientePadre = null;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLetra() {
        return letra;
    }

    public void setLetra(String letra) {
        this.letra = letra;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getAmbito() {
        return ambito;
    }

    public void setAmbito(String ambito) {
        this.ambito = ambito;
    }

    public String getCaratulaExpediente(){
        return this.numero+" - "+this.letra+" - "+this.descripcion;
    }

    public void setExpedientePadre(Expediente expedientePadre) {
        this.expedientePadre = expedientePadre;
    }

    public String getControlesObligatorios (){
        String controles="";
        for(Control ctrl : this.controles){
            if(ctrl.getEsObligatorio()){
                controles+=ctrl.getDenomincion()+", ";
            }
        }
        return controles;
    }

    public void addControl(Control control){
        if(this.controles==null)this.controles = new ArrayList<>();
        this.controles.add(control);
        control.addExpediente(this);
    }

    public boolean getEstadoControles(){
        boolean estadoCtrl=false;
        for(Control ctrl : this.controles) {
            if(ctrl.getEsObligatorio()){
                if (ctrl.getEstadoControl().getAprobado()) {
                    estadoCtrl = true;
                }else {
                    return false;
                }
            }
        }
        return estadoCtrl;
    }

    public List<Expediente> listaExpedientes(){
        List<Expediente>expedientesEncontrados=new ArrayList<>();
        return getLista(expedientesEncontrados, 0);
    }

    public List<Expediente> getLista(List<Expediente>expedientesEncontrados, int indice){
        if (indice >= this.expedientesHijos.size()){
            return expedientesEncontrados;
        }else {
            expedientesEncontrados.add(this.expedientesHijos.get(indice));
            indice++;
            return getLista(expedientesEncontrados, indice);
        }
    }

    public void addExpediente(Expediente expedienteHijo){
        expedientesHijos.add(expedienteHijo);
        expedienteHijo.setExpedientePadre(this);
    }

    @Override
    public String toString() {
        return "Expediente{" +
                "id=" + id +
                ", letra='" + letra + '\'' +
                ", numero=" + numero +
                ", descripcion='" + descripcion + '\'' +
                ", tipo='" + tipo + '\'' +
                ", ambito='" + ambito + '\'' +
                ", expedientePadre=" + expedientePadre +
                '}';
    }
}
