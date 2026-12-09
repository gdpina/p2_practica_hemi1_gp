package ec.edu.uce.pa.paquete.examen.pedidos;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.examen.pedidos.application.PedidoService;
import ec.edu.uce.pa.paquete.examen.pedidos.domain.model.Pedido;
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
        Pedido pedido = new Pedido();
        pedido.setNombre("Gabriel");
        pedido.setProducto("Tablet");
        pedido.setCantidad(3);
        pedido.setPrecio(1200.00);
        pedidoService.guardar(pedido);

        List<Pedido> pedido1 = this.pedidoService.listarTodo();
        pedido1.forEach(System.out::println);

        Optional<Pedido> pedido2 = this.pedidoService.buscarPorId(2);
        if (pedido2.isPresent()) {
            Pedido pedido5 = pedido2.get();
            System.out.println("Pedido encontrado: " + pedido5);
            pedido5.setProducto("Samsung Galaxy S26");
            pedido5.setCantidad(5);
            pedido5.setPrecio(1500.00);
            this.pedidoService.actualizar(pedido5);
            System.out.println("Pedido actualizado...");
        }else{
            System.out.println("Pedido no encontrado...");
        }

        

        this.pedidoService.eliminar(2);
        System.out.println("Se elimino el producto");

        List<Pedido> pedido = this.pedidoService.listarTodo();
        pedido.forEach(System.out::println);
        

        Optional<Pedido> pedido = this.pedidoService.buscarPorId(100);
        if (pedido.isPresent()) {
            System.out.println("Pedido encontrado.." + pedido.get());
        } else { 
            System.out.println("Pedido no encontrado...");
        }

        Long total = this.pedidoService.contar();
        System.out.println("Total de pedido: " + total);
        

        Double max = this.pedidoService.maxPrice();
        System.out.println("El precio maximo es: " + max);

        Double min = this.pedidoService.minPrice();
        System.out.println("\nEL precio menor es: " + min);

        

        Double promedio = this.pedidoService.promedioPrice();
        System.out.println("Promedio de precio: " + promedio);
        

        Double suma = this.pedidoService.sumPrice();
        System.out.println("Suma de precio: " + suma);

        List<Pedido> pedido = this.pedidoService.buscarPorNombre("Gabriel");
        pedido.forEach(System.out::println);

        List<Pedido> pedido = this.pedidoService.minMaxPrice(1200.00, 1300.00);
        pedido.forEach(System.out::println);
        

        List<Pedido> producto = this.pedidoService.readByProducto("Samsung");
        producto.forEach(System.out::println);
        */

        List<Pedido> like = this.pedidoService.readByLike(1200.00, 5);
        like.forEach(System.out::println);

        return 0;
    }

    
}
