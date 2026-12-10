package ec.edu.uce.pa.u2.paquete.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.u2.paquete.pedidos.domain.model.Pedido;

public interface PedidoRepository {

    public void created(Pedido pedido);

    public Optional<Pedido> read(Integer id);

    public Optional<Pedido> readPorNumero(String numero);

    public Optional<Pedido> readPorTxt(String producto);

    public void update(Pedido pedido);

    public void delete(Integer id);

    public List<Pedido> readByPrecio(Double precio);

    public List<Pedido> readByRango(Double minimo, Double maximo);

    public List<Pedido> readByCliente(String cliente);

    public List<Pedido> readByPrecioN(Double precio);

    public List<Pedido> readByProducto(String producto);

    public Long count();

    public Double avg();

    public Double suma();

    public Double min();
 


}
