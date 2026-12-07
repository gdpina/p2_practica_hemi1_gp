package ec.edu.uce.pa.paquete.extension;

import ec.edu.uce.pa.paquete.Pedido;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;

@ApplicationScoped 
@Named("normal")
public class DescuentoNormal implements Descuento {

    @Override
    public double descuento(Pedido pedido) {
    
        return pedido.getValor();
    }

}
