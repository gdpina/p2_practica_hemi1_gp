package ec.edu.uce.pa.paquete.extension;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped 
public class NotificacionPorEmail implements Notificacion {

    @Override
    public void enviar(String mensaje, String destinario) {
        System.out.println("Enviando Notificacion: ");
        System.out.println("Mensaje: " + mensaje);
        System.out.println("A: " + destinario);
        System.out.println("Correo enviado con Exito...");
    }

    

}
