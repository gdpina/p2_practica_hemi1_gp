package ec.edu.uce.pa.u2.paquete.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.u2.paquete.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.u2.paquete.pedidos.domain.repository.PedidoRepository;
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
    public Optional<Pedido> read(Integer id) {
        Pedido pedido = this.entityManager.find(Pedido.class, id);
        return Optional.ofNullable(pedido);
    }

    @Override
    public Optional<Pedido> readPorNumero(String numero) {
       TypedQuery<Pedido> query = this.entityManager.createQuery("SELECT p FROM Pedido p WHERE p.numero = :numero",Pedido.class);
       query.setParameter("numero", numero);
       Pedido pedido = null;
       if (!query.getResultList().isEmpty()) {
        pedido = query.getResultList().get(0);
       }
       return Optional.ofNullable(pedido);
    }

    @Override
    public void update(Pedido pedido) {
       this.entityManager.merge(pedido);
    }

    @Override
    public void delete(Integer id) {
        Optional <Pedido> pedido = this.read(id);
        pedido.ifPresent(this.entityManager::remove);
    }

    @Override
    public List<Pedido> readByPrecio(Double precio) {
       TypedQuery <Pedido> query = this.entityManager.createQuery("SELECT p FROM Pedido p WHERE p.precio >= :precio",Pedido.class);
       query.setParameter("precio", precio);
       return query.getResultList();
    }

    @Override
    public Optional<Pedido> readPorTxt(String producto) {
        TypedQuery<Pedido> query = this.entityManager.createQuery("SELECT p FROM Pedido p WHERE LOWER(p.producto) LIKE LOWER(:producto)", Pedido.class);
        query.setParameter("producto", "%" + producto + "%");
        Pedido pedido = null;
        if (!query.getResultList().isEmpty()) {
            pedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public List<Pedido> readByRango(Double minimo, Double maximo) {
        TypedQuery<Pedido> query = this.entityManager.createQuery("SELECT p FROM Pedido p WHERE p.precio BETWEEN :minimo AND :maximo", Pedido.class);
        query.setParameter("minimo", minimo);
        query.setParameter("maximo", maximo);
        return query.getResultList();
    }

    @Override
    public List<Pedido> readByCliente(String cliente) {
        TypedQuery<Pedido> query = this.entityManager.createNamedQuery("Pedido.buscarPorCliente",Pedido.class);
        query.setParameter("cliente","%" + cliente + "%");
        return query.getResultList();
    }

    @Override
    public List<Pedido> readByPrecioN(Double precio) {
        TypedQuery<Pedido> query = this.entityManager.createNativeQuery("SELECT * FROM pedidos p WHERE p.pedd_precio > :precio", Pedido.class);
        query.setParameter("precio", precio);
        return query.getResultList();
    }

    @Override
    public List<Pedido> readByProducto(String producto) {
        TypedQuery<Pedido> query = this.entityManager.createNamedQuery("Pedido.buscarPorProducto", Pedido.class);
        query.setParameter("producto", "%" + producto + "%");
        return query.getResultList();
    }

    @Override
    public Long count() {
        TypedQuery<Long> query = this.entityManager.createQuery("SELECT COUNT(p) FROM Pedido p", Long.class);
        return query.getSingleResult();
    }

    @Override
    public Double avg() {
        TypedQuery <Double> query = this.entityManager.createQuery("SELECT AVG(p.precio) FROM Pedido p", Double.class);
        return query.getSingleResult(); 
    }

    @Override
    public Double suma() {
        TypedQuery <Double> query = this.entityManager.createQuery("SELECT SUM(p.precio) FROM Pedido p",Double.class);
        return query.getSingleResult();
    }

    @Override
    public Double min() {
        TypedQuery<Double> query = this.entityManager.createQuery("SELECT MIN(p.precio) FROM Pedido p",Double.class);
        return query.getSingleResult();
    }

    
}
