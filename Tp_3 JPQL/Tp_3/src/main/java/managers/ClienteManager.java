package managers;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import org.example.Cliente;
import org.example.JpaUtil;

import java.util.List;

public class ClienteManager {
    private EntityManager em;

    //Abre un Entity manager atraves de JpaUtil
    public ClienteManager() {
        this.em = JpaUtil.getEntityManager(); // obtiene uno nuevo cada vez que se instancia
    }
    //Cierra un Entity manager atraves de JpaUtil
    public void close() {
        if (em.isOpen()) em.close();
    }
    //------ Métodos ------//
    public List<Cliente> getClientes(){
        String jpql = "Select c From Cliente c";
        Query query = em.createQuery(jpql);
        List<Cliente>clientes = query.getResultList();
        return clientes;
    }

}

