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
public class Main implements QuarkusApplication {

    @Inject
    private PedidoService pedidoService;


    public static void main(String[] args) {
        Quarkus.run(Main.class,args);
    }

    @Override
    public int run(String... args) throws Exception {
        /*
        //Guardar
        Pedido pedido = new Pedido();
        pedido.setNumero("PD-001");
        pedido.setCliente("Gabriel Piña");
        pedido.setProducto("CocaCola");
        pedido.setCantidad(3);
        pedido.setPrecio(0.55);
        pedido.setFecha(LocalDateTime.now());
        this.pedidoService.guardar(pedido);

        Pedido pedido1 = new Pedido();
        pedido1.setNumero("PD-002");
        pedido1.setCliente("Jesus Piña");
        pedido1.setProducto("CocaCola 3Litros");
        pedido1.setCantidad(3);
        pedido1.setPrecio(3.00);
        pedido1.setFecha(LocalDateTime.now());
        this.pedidoService.guardar(pedido1);

        Pedido pedido2 = new Pedido();
        pedido2.setNumero("PD-002");
        pedido2.setCliente("Jesus Piña");
        pedido2.setProducto("CocaCola 3Litros");
        pedido2.setCantidad(3);
        pedido2.setPrecio(3.00);
        pedido2.setFecha(LocalDateTime.now());
        this.pedidoService.guardar(pedido2);
       

        //Buscar por ID
        Optional<Pedido> pedd2 = this.pedidoService.buscarPorId(1);
        if (pedd2.isPresent()) {
            System.out.println("Pedido encontrado: " + pedd2.get());
        }else{
            System.out.println("Pedido no encontrado ");
        }

        //ELiminar
        this.pedidoService.eliminar(3);
        System.out.println("Pedido eliminado");
      
        
        //Buscar por numero
        Optional<Pedido> pedd3 = this.pedidoService.buscarPorNumero("PD-002");
        if (pedd3.isPresent()) {
            System.out.println("Pedido encontrado: " + pedd3.get());
        } else {
            System.out.println("Pedido no encontrado ");
        }

        //Buscar por numero
        Optional<Pedido> pedd6 = this.pedidoService.buscarPorNumero("PD-002");
        if (pedd6.isPresent()) {
            Pedido pedd7 = pedd6.get();
            pedd7.setPrecio(3.50);
            System.out.println("Pedido actualizado: " + pedd7);
        } else {
            System.out.println("Pedido no encontrado ");
        }
    
        //JPQL buscar mayor o igual un precio
        List<Pedido> pedd5 = this.pedidoService.buscarPorPrecio(1.00);
        pedd5.forEach(System.out::println);
        

        //JPQL buscar producto por palabra recibida

        Optional<Pedido> pdd8 = this.pedidoService.buscarPorPalabra("cola");
        if (pdd8.isPresent()) {
            System.out.println("Producto encontrado: " + pdd8.get());
        } else {
            System.out.println("Pedido no encontrado");
        }

        List<Pedido> pdd9 = this.pedidoService.readByRango(0.50, 3.50);
        pdd9.forEach(System.out::println);
       
        List<Pedido> pdd10 = this.pedidoService.readByCliente("piña");
        pdd10.forEach(System.out::println);

        List<Pedido> pdd11 = this.pedidoService.readByPrecioN(2.5);
        pdd11.forEach(System.out::println);

        List<Pedido> pdd12 = this.pedidoService.readByProducto("Cola");
        pdd12.forEach(System.out::println);
        
        Long pedido = this.pedidoService.count();
        System.out.println("Total: " + pedido);
        
        Double pedido = this.pedidoService.avg();
        System.out.println("Promedio: " + pedido);

        Double suma = this.pedidoService.suma();
        System.out.println("Suma: " + suma);
        
        Double min = this.pedidoService.min();
        System.out.println("Minimo: " + min);
        */

        Pedido pedido = new Pedido();
        pedido.setNumero("PD-005");
        pedido.setCliente("Gabriel Piña");
        pedido.setProducto("Iphone");
        pedido.setCantidad(1);
        pedido.setPrecio(1300.00);
        pedido.setFecha(LocalDateTime.now());
        this.pedidoService.guardar(pedido);
        
        pedido.setCantidad(3);
        this.pedidoService.actualizar(pedido);

        this.pedidoService.eliminar(3);
        
        return 0;
    }

    
}
