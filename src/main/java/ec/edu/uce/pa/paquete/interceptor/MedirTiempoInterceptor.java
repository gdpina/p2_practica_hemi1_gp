package ec.edu.uce.pa.paquete.interceptor;

import ec.edu.uce.pa.paquete.Pedido;
import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor 
@MedirTiempo 
@Priority(Interceptor.Priority.APPLICATION +10)
public class MedirTiempoInterceptor {

    @AroundInvoke 
    public Object invocar(InvocationContext context) throws Exception{
        Pedido pedido = (Pedido) context.getParameters()[0];
        long ini = System.currentTimeMillis();
        Object resultado = context.proceed();
        long fin = System.currentTimeMillis();

        System.out.println("DURACION: " + pedido.getCodigo() + " | MS: " + (fin-ini));
        System.out.println("TIEMPO: " + pedido.getCodigo() + " | OK");

        return resultado;
    }

}
