package managers;

import org.example.Cliente;
import org.example.JpaUtil;

import java.util.List;

public class MainJPQL {
    public static void main(String[] args) {
        ClienteManager clienteM = new ClienteManager();
        listarClientes(clienteM); // Punto 1
        JpaUtil.close();
    }
    //Ejercicio 1: Listar todos los clientes
    public static void listarClientes(ClienteManager clienteM){
        try{
            List<Cliente>listaClientes = clienteM.getClientes();
            System.out.println(listaClientes);
        }catch(Exception e){
            e.printStackTrace();
        }finally{
            clienteM.close();
        }
    }
}
