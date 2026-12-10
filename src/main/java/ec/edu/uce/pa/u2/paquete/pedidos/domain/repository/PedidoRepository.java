package ec.edu.uce.pa.u2.paquete.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.u2.paquete.pedidos.domain.model.Pedido;

public interface PedidoRepository {

    public void created(Pedido pedido);

    public Optional<Pedido> read(Integer id);

    public void update(Pedido pedido);

    public void delete(Integer id);

    public Optional<Pedido> readByNumero(String numero);

    public List<Pedido> readbyPrecioC(Double precio);

    public Long count();
}
