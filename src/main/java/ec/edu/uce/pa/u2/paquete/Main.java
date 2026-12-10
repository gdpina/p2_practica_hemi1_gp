package ec.edu.uce.pa.u2.paquete;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.u2.paquete.pedidos.application.PedidoService;
import ec.edu.uce.pa.u2.paquete.pedidos.domain.model.Pedido;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication{

    @Inject
    private PedidoService pedidoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class,args);
    }

    @Override
    public int run(String... args) throws Exception {
        /* 
        Pedido pedido = new Pedido();
        pedido.setNumero("PD-001");
        pedido.setProducto("Mouse");
        pedido.setPrecio(15.00);
        pedido.setFecha(LocalDateTime.now());
        this.pedidoService.guardar(pedido);

        Pedido pedido1 = new Pedido();
        pedido1.setNumero("PD-002");
        pedido1.setProducto("Pollo Asado");
        pedido1.setPrecio(35.00);
        pedido1.setFecha(LocalDateTime.now());
        this.pedidoService.guardar(pedido1);

        Optional<Pedido> pedd1 = this.pedidoService.buscarPorNumero("PD-001");
        if (pedd1.isPresent()) {
            System.out.println("Pedido encontrado: " + pedd1.get());        
        }else {
            System.out.println("Pedido no encontrado...");
        }

        List<Pedido> pedd2 = this.pedidoService.readbyPrecioC(10.00);
        pedd2.forEach(System.out::println);
        
        Long contar = this.pedidoService.count();
        System.out.println("Cantidad de pedidos: " + contar);

        pedido.setPrecio(17.00);
        this.pedidoService.actualizar(pedido);
        System.out.println("Pedido actualizado: " + pedido.getPrecio());

        this.pedidoService.eliminar(2);
        System.out.println("Pedido Eliminado....");
        */

        Pedido pedido = new Pedido();
        pedido.setNumero("PD-003");
        pedido.setProducto("Samsung");
        pedido.setPrecio(230.00);
        pedido.setFecha(LocalDateTime.now());
        this.pedidoService.guardar(pedido);

        pedido.setPrecio(235.00);
        this.pedidoService.actualizar(pedido);
        System.out.println("Pedido actualizado: " + pedido.getPrecio());

        this.pedidoService.eliminar(2);
        System.out.println("Pedido eliminado...");

        return 0;
    }

    
}
