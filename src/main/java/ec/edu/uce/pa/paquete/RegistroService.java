package ec.edu.uce.pa.paquete;

import ec.edu.uce.pa.paquete.extension.AuditoriaPorEmailExtension;
import ec.edu.uce.pa.paquete.extension.AuditoriaPorSmsExtension;
import ec.edu.uce.pa.paquete.interceptor.Auditoria;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped 
public class RegistroService {

    @Inject 
    private AuditoriaPorEmailExtension auditoriaPorEmailExtension;

    @Inject 
    private AuditoriaPorSmsExtension auditoriaPorSmsExtension;

    @Auditoria 
    public void imprimir(Usuario usuario, String evento){

        System.out.println("Regitrando evento: " + evento);
        auditoriaPorEmailExtension.imprimir(usuario);
        auditoriaPorSmsExtension.imprimir(usuario);

    }
}
