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

    @Auditar
    public void actualizar(Pedido pedido){
        this.pedidoRepository.update(pedido);
    }

    @Auditar
    public void eliminar(Integer id){
        this.pedidoRepository.delete(id);
    }

    public Optional<Pedido> buscarPorNumero(String numero){
        return this.pedidoRepository.readByNumero(numero);
    }

    public List<Pedido> readbyPrecioC(Double precio) {
        return this.pedidoRepository.readbyPrecioC(precio);
    }

    public Long count(){
        return this.pedidoRepository.count();
    }
}
