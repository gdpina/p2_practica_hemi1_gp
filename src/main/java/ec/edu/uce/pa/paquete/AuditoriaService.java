package ec.edu.uce.pa.paquete;

import jakarta.inject.Singleton;

@Singleton 
public class AuditoriaService {

    public void guardarEnLaBaseDeDatos(String cliente, double total, String correo){
        System.out.println("Gurdando en la Base de Datos....");
        System.out.println("Cliente: " + cliente);
        System.out.println("Correo: " + correo);
        System.out.println("Total: " + total);
        System.out.println("Se guardo con exito en la base...");
    }
}
