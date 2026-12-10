package ec.edu.uce.pa.u2.paquete.pedidos.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.u2.paquete.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.u2.paquete.pedidos.domain.repository.PedidoRepository;
import ec.edu.uce.pa.u2.paquete.pedidos.infraestructure.interceptor.Auditar;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PedidoService {

    @Inject
    private PedidoRepository pedidoRepository;

    @Auditar
    public void guardar(Pedido pedido){
        this.pedidoRepository.created(pedido);
    }

    public Optional<Pedido> buscarPorId(Integer id){
        return this.pedidoRepository.read(id);
    }

    public Optional<Pedido> buscarPorNumero(String numero) {
        return this.pedidoRepository.readPorNumero(numero);
    }

    @Auditar
    public void actualizar(Pedido pedido){
        this.pedidoRepository.update(pedido);
    }

    @Auditar
    public void eliminar(Integer id){
        this.pedidoRepository.delete(id);
    }

    public List<Pedido> buscarPorPrecio(Double precio) {
       return this.pedidoRepository.readByPrecio(precio);
    }

    public Optional<Pedido> buscarPorPalabra(String producto) {
        return this.pedidoRepository.readPorTxt(producto);
    }

    public List<Pedido> readByRango(Double minimo, Double maximo) {
        return this.pedidoRepository.readByRango(minimo, maximo);
    }

    
    public List<Pedido> readByCliente(String cliente) {
        return this.pedidoRepository.readByCliente(cliente);
    }
    
    
    public List<Pedido> readByPrecioN(Double precio) {
        return this.pedidoRepository.readByPrecioN(precio);
    }

    
    public List<Pedido> readByProducto(String producto) {
        return this.pedidoRepository.readByProducto(producto);
    }

    public Long count(){
        return this.pedidoRepository.count();
    }

    public Double avg(){
        return this.pedidoRepository.avg();
    }

    public Double suma(){
        return this.pedidoRepository.suma();
    }

    public Double min(){
        return this.pedidoRepository.min();
    }
}
