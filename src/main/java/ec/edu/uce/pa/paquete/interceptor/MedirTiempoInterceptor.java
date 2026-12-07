package ec.edu.uce.pa.paquete.interceptor;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor 
@MedirTiempo 
@Priority(Interceptor.Priority.APPLICATION +20)
public class MedirTiempoInterceptor {

    @AroundInvoke 
    public Object invocar(InvocationContext context) throws Exception{

        long ini = System.currentTimeMillis();

        Object resultado = context.proceed();

        long fin = System.currentTimeMillis();

        System.out.println("TiempoMedido: " + (fin-ini));

        return resultado;
    }

}
