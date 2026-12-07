package ec.edu.uce.pa.paquete.interceptor;

import ec.edu.uce.pa.paquete.Envio;
import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor 
@ValorPositivo 
@Priority(Interceptor.Priority.APPLICATION +10)
public class ValorPositivoInterceptor {

    @AroundInvoke 
    public Object invocar(InvocationContext context) throws Exception{

        Envio envio = (Envio) context.getParameters()[0];
        if (envio.getTotal() < 0) {
            System.out.println("El valor del Total no debe ser menor a cero");
        }

        Object resultado = context.proceed();

        return resultado;

    }

}
