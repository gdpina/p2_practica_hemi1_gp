package ec.edu.uce.pa.paquete.extension;

import ec.edu.uce.pa.paquete.Pedido;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;

@ApplicationScoped 
@Named("black")
public class DescuentoBlack implements Descuento {

    @Override
    public double descuento(Pedido pedido) {
       
        double descuento = pedido.getValor() * 0.20;

        return pedido.getValor() - descuento;
    }

}
