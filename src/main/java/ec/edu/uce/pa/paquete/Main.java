package ec.edu.uce.pa.paquete;

import ec.edu.uce.pa.paquete.extension.NotificacionPorEmail;
import ec.edu.uce.pa.paquete.extension.NotificacionPorSMS;
import ec.edu.uce.pa.paquete.extension.NotificacionPorWhatsApp;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain 
public class Main implements QuarkusApplication {

    @Inject 
    private DespachoService despachoService;

    @Inject 
    private NotificacionPorEmail notificacionPorEmail;

    @Inject 
    private NotificacionPorSMS notificacionPorSMS;

    @Inject NotificacionPorWhatsApp notificacionPorWhatsApp;

    public static void main(String[] args) {
        Quarkus.run(Main.class,args);
    }

    @Override
    public int run(String... args) throws Exception {
        
        Envio envio = new Envio("Gabriel", "Samsung", -1500.00, "gdpina@uce.edu.ec", "0999920011");
        despachoService.despachar(envio, notificacionPorEmail);
        despachoService.despachar(envio, notificacionPorSMS);
        despachoService.despachar(envio, notificacionPorWhatsApp);

        
        return 0;
    }

    
}
