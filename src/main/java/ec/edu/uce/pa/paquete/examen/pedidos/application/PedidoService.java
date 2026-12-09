package ec.edu.uce.pa.paquete.examen.pedidos.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.examen.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.paquete.examen.pedidos.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped 
@Transactional 
public class PedidoService {

    @Inject 
    private PedidoRepository pedidoRepository;

    public void guardar(Pedido pedido){
        this.pedidoRepository.created(pedido);
    }

    public List<Pedido> listarTodo(){
        return this.pedidoRepository.readAll();
    }

    public Optional<Pedido> buscarPorId(int id){
        return this.pedidoRepository.readById(id);
    }

    public void actualizar(Pedido pedido){
        this.pedidoRepository.update(pedido);
    }

    public void eliminar(int id){
        this.pedidoRepository.delete(id);
    }

    public Long contar(){
        return this.pedidoRepository.count();
    }

    public Double maxPrice(){
        return this.pedidoRepository.maxPrice();
    }

    public Double minPrice(){
        return this.pedidoRepository.minsPrice();
    }

    public Double promedioPrice(){
        return this.pedidoRepository.promedioPrice();
    }

    public Double sumPrice(){
        return this.pedidoRepository.sumPrice();
    }

    public List<Pedido> buscarPorNombre(String nombre){
        return this.pedidoRepository.readByNombre(nombre);
    }

    public List<Pedido> minMaxPrice(Double minimo, Double maximo){
        return this.pedidoRepository.minMaxPrice(minimo, maximo);
    }

    public List<Pedido> readByProducto(String producto){
        return this.pedidoRepository.readByProducto(producto);
    }

    public List<Pedido> readByLike(Double precio, Integer cantidad){
        return  this.pedidoRepository.readByLike(precio, cantidad);
    }
}
