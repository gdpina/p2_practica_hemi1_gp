package ec.edu.uce.pa.paquete.interceptor;

import ec.edu.uce.pa.paquete.Pedido;
import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor 
@Notificacion 
@Priority(Interceptor.Priority.APPLICATION + 20)
public class NotificacionPorEmail {

    @AroundInvoke 
    public Object invocar(InvocationContext context) throws Exception{

        Object resultado = context.proceed();
        Pedido pedido = (Pedido) context.getParameters()[0];
        System.out.println("NOTIFICACION: " + pedido.getCodigo());

        return resultado;

    }

}
