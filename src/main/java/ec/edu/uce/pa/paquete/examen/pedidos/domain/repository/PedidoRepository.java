package ec.edu.uce.pa.paquete.examen.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.examen.pedidos.domain.model.Pedido;

public interface PedidoRepository {

    public void created(Pedido pedido);

    public List<Pedido> readAll();

    public Optional<Pedido> read(int id);

    public Optional<Pedido> readById(int id);

    public void update(Pedido pedido);

    public void delete(int id);

    public Long count();

    public Double maxPrice();

    public Double minsPrice();

    public Double promedioPrice();

    public Double sumPrice();

    public List<Pedido> readByNombre(String nombre);

    public List<Pedido> minMaxPrice(Double minimo, Double maximo);

    public List<Pedido> readByProducto(String producto);

    public List<Pedido> readByLike(Double precio, Integer cantidad);
}
