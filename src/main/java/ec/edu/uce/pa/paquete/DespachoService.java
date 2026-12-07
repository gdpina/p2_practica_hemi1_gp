package ec.edu.uce.pa.paquete;

import ec.edu.uce.pa.paquete.extension.Notificacion;
import ec.edu.uce.pa.paquete.interceptor.MedirTiempo;
import ec.edu.uce.pa.paquete.interceptor.ValorPositivo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped 
public class DespachoService {

    @Inject 
    private AuditoriaService auditoriaService;

    @ValorPositivo 
    @MedirTiempo 
    public void despachar(Envio envio, Notificacion notificacion){
        
        System.out.println("Realizando el despacho...");
        System.out.println("cliente: "  + envio.getCliente());
        System.out.println("Paquete: " + envio.getPaquete());
        System.out.println("Total: " + envio.getTotal());
        System.out.println("Correo: " + envio.getCorreo());
        System.out.println("Despacho realizado con exito...");

        auditoriaService.guardarEnLaBaseDeDatos(envio.getCliente(), envio.getTotal(), envio.getCorreo());
        notificacion.enviar("Pedido despachado con exito...", envio.getCliente());
    }

}
