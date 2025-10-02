public class Main {
    public static void main(String[] args) {
        EstadoControl estado1 = new EstadoControl(1,true);
        EstadoControl estado2 = new EstadoControl(2,false);
        EstadoControl estado3 = new EstadoControl(3,true);

        Control control1= new Control(1, "abc",true);
        Control control2= new Control(2, "def",false);
        Control control3= new Control(3, "ghi",true);

        control1.setEstadoControl(estado1);
        control2.setEstadoControl(estado2);
        control3.setEstadoControl(estado3);

        Expediente expediente1= new Expediente(1,"A",5,"Hola Mundo","java","utn");
        expediente1.addControl(control1);
        expediente1.addControl(control2);
        expediente1.addControl(control3);

        Expediente expediente2= new Expediente(2,"B",6,"Hola Mundo","java","utn");
        Expediente expediente3= new Expediente(3,"C",7,"Hola Mundo","java","utn");
        expediente1.addExpediente(expediente2);
        expediente1.addExpediente(expediente3);

        System.out.println(expediente1.getControlesObligatorios());
        System.out.println(expediente1.getEstadoControles());
        System.out.println(expediente1.listaExpedientes());
    }
}
