package ec.edu.uce.pa.paquete;

import ec.edu.uce.pa.paquete.extension.DescuentoBlack;
import ec.edu.uce.pa.paquete.extension.DescuentoNormal;
import ec.edu.uce.pa.paquete.extension.DescuentoVIP;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain 
public class Main implements QuarkusApplication {

    @Inject 
    private PedidoService pedidoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        
        System.out.println("INICIO_EVALUACION");
        Pedido pedido = new Pedido("P001", "Laptop", 1000.00, "vip");
        pedidoService.realizarPedido(pedido);
        Pedido pedido1 = new Pedido("P002", "Mouse", 100.00, "normal");
        pedidoService.realizarPedido(pedido1);
        Pedido pedido2 = new Pedido("P003", "Teclado", 200.00, "vip");
        pedidoService.realizarPedido(pedido2);
        System.out.println("FIN_EVALUACION");

        return 0;
    }

    
}
