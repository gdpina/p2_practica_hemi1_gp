package ec.edu.uce.pa.paquete;

import ec.edu.uce.pa.paquete.extension.DescuentoBlack;
import ec.edu.uce.pa.paquete.extension.DescuentoNormal;
import ec.edu.uce.pa.paquete.extension.DescuentoVIP;
import ec.edu.uce.pa.paquete.interceptor.MedirTiempo;
import ec.edu.uce.pa.paquete.interceptor.Notificacion;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped 
public class PedidoService {

    @Inject 
    private DescuentoBlack descuentoBlack;

    @Inject 
    private DescuentoNormal descuentoNormal;

    @Inject 
    private DescuentoVIP descuentoVIP;


    @Notificacion 
    @MedirTiempo 
    public void realizarPedido(Pedido pedido){

        if (pedido.getTipoCliente().equalsIgnoreCase("VIP") ) {

            System.out.println("PEDIDO: " + pedido.getCodigo() + " | TOTAL: " + descuentoVIP.descuento(pedido));
        }

        if (pedido.getTipoCliente().equalsIgnoreCase("NORMAL")) {

            System.out.println("PEDIDO: " + pedido.getCodigo() + " | TOTAL: " + descuentoNormal.descuento(pedido));
        }

        if (pedido.getTipoCliente().equalsIgnoreCase("BLACK")) {

            System.out.println("PEDIDO: " + pedido.getCodigo() + " | TOTAL: " + descuentoBlack.descuento(pedido));   
        }
        
    }

}
