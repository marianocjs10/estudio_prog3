package managers;

import jakarta.persistence.EntityManager;
import org.example.JpaUtil;

public class FacturaManager {
    private EntityManager em;

    //Abre un Entity manager atraves de JpaUtil
    public FacturaManager() {
        this.em = JpaUtil.getEntityManager(); // obtiene uno nuevo cada vez que se instancia
    }
    //Cierra un Entity manager atraves de JpaUtil
    public void close() {
        if (em.isOpen()) em.close();
    }
    //------ Métodos ------//

}
