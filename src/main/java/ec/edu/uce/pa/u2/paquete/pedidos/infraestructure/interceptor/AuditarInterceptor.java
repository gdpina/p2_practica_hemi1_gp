package ec.edu.uce.pa.u2.paquete.pedidos.infraestructure.interceptor;

import java.time.LocalDateTime;
import java.util.Arrays;

import ec.edu.uce.pa.u2.paquete.pedidos.domain.model.Auditoria;
import ec.edu.uce.pa.u2.paquete.pedidos.domain.repository.AuditoriaRepository;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@Auditar
@Priority(Interceptor.Priority.APPLICATION)
public class AuditarInterceptor {

    @Inject
    private AuditoriaRepository auditoriaRepository;

    @AroundInvoke
    public Object invocar(InvocationContext context) throws Exception{

        String nombreMetodo = context.getMethod().getName();

        Long inicio = System.currentTimeMillis();
        Object resultado = context.proceed();
        Long fin = System.currentTimeMillis();
        Long tiempo = (fin - inicio);
        System.out.println("Tiempo de Ejecucion: " + tiempo + " ms" + "Nombre del Medodo:" + nombreMetodo );

        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo(nombreMetodo);
        auditoria.setArgumentos(Arrays.toString(context.getParameters()));
        auditoria.setFechaEjecucion(LocalDateTime.now());
        auditoria.setTiempoEjecucion(tiempo);
        this.auditoriaRepository.created(auditoria);


        return resultado;
    }
    

}
