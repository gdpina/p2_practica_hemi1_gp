package ec.edu.uce.pa.paquete.examen.pedidos.infraestructure;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.paquete.examen.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.paquete.examen.pedidos.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;


@ApplicationScoped 
public class PedidoRepositoryImpl implements PedidoRepository {

    @Inject 
    private EntityManager entityManager;
    
    @Override
    public void created(Pedido pedido) {
        this.entityManager.persist(pedido);
    }

    @Override
    public List<Pedido> readAll() {
        TypedQuery<Pedido> pedido = this.entityManager.createQuery("SELECT p FROM Pedido p", Pedido.class);
        return pedido.getResultList();
    }

    @Override
    public Optional<Pedido> readById(int id) {
        Pedido pedido = this.entityManager.find(Pedido.class, id);
        return Optional.ofNullable(pedido);
    }

    @Override
    public void update(Pedido pedido) {
        this.entityManager.merge(pedido);
    }

    @Override
    public void delete(int id) {
        Optional <Pedido> pedido = this.read(id);
        pedido.ifPresent(this.entityManager::remove);

    }

    @Override
    public Optional<Pedido> read(int id) {
        Pedido pedido = this.entityManager.find(Pedido.class, id);
        return Optional.ofNullable(pedido);
    }

    @Override
    public Long count() {
       TypedQuery<Long> query = this.entityManager.createQuery("SELECT COUNT(p) FROM Pedido p", Long.class);
       return query.getSingleResult();
    }

    @Override
    public Double maxPrice() {
        TypedQuery<Double> query = this.entityManager.createQuery("SELECT MAX(p.precio) FROM Pedido p",Double.class);
        return query.getSingleResult();
    }

    @Override
    public Double minsPrice() {
        TypedQuery<Double> query = this.entityManager.createQuery("SELECT MIN(p.precio) FROM Pedido p", Double.class);
        return query.getSingleResult();
    }

    @Override
    public Double promedioPrice() {
        TypedQuery<Double> query = this.entityManager.createQuery("SELECT AVG(p.precio) FROM Pedido p", Double.class);
        return query.getSingleResult();
    }

    @Override
    public Double sumPrice() {
       TypedQuery<Double> query = this.entityManager.createQuery("SELECT SUM(p.precio) FROM Pedido p", Double.class);
       return query.getSingleResult();
    }

    @Override
    public List<Pedido> readByNombre(String nombre) {
        TypedQuery<Pedido> query = this.entityManager.createQuery("SELECT p FROM Pedido p WHERE p.nombre= :nombre", Pedido.class);
        query.setParameter("nombre", nombre);
        return query.getResultList();
    }

    @Override
    public List<Pedido> minMaxPrice(Double minimo, Double maximo) {
        TypedQuery<Pedido> query = this.entityManager.createQuery("SELECT p FROM Pedido p WHERE p.precio BETWEEN :minimo AND :maximo", Pedido.class);
        query.setParameter("minimo", minimo);
        query.setParameter("maximo", maximo);
        return query.getResultList();
    }

    @Override
    public List<Pedido> readByProducto(String producto) {
        TypedQuery<Pedido> query = this.entityManager.createQuery("SELECT p FROM Pedido p WHERE p.producto= :producto", Pedido.class);
        query.setParameter("producto", producto);
        return query.getResultList();
    }

    @Override
    public List<Pedido> readByLike(Double precio, Integer cantidad) {
        TypedQuery<Pedido> query = this.entityManager.createQuery("SELECT p FROM Pedido p WHERE p.precio > :precio AND p.cantidad < :cantidad", Pedido.class);
        query.setParameter("precio", precio);
        query.setParameter("cantidad", cantidad);
        return query.getResultList();
    }
    
    
    

}
