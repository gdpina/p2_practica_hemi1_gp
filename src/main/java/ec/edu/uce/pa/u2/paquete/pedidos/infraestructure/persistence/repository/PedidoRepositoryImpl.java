package ec.edu.uce.pa.u2.paquete.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;
import jakarta.persistence.criteria.Predicate;

import ec.edu.uce.pa.u2.paquete.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.u2.paquete.pedidos.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

@ApplicationScoped
public class PedidoRepositoryImpl implements PedidoRepository{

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
    public void update(Pedido pedido) {
        this.entityManager.merge(pedido);
    }

    @Override
    public void delete(Integer id) {
        Optional<Pedido> pedido = this.read(id);
        pedido.ifPresent(this.entityManager::remove);
    }

    @Override
    public Optional<Pedido> readByNumero(String numero) {
        TypedQuery<Pedido> query = this.entityManager.createQuery("SELECT p FROM Pedido p WHERE p.numero = :numero", Pedido.class);
        query.setParameter("numero", numero);
        Pedido pedido = null;
        if (!query.getResultList().isEmpty()) {
            pedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public List<Pedido> readbyPrecioC(Double precio) {

        CriteriaBuilder builder = this.entityManager.getCriteriaBuilder();

        CriteriaQuery<Pedido> query = builder.createQuery(Pedido.class);

        Root <Pedido> entidad = query.from(Pedido.class);

        Predicate condicion = builder.greaterThanOrEqualTo(entidad.get("precio"), precio);

        query.select(entidad).where(condicion);

        TypedQuery<Pedido> myQuery = this.entityManager.createQuery(query);

        return myQuery.getResultList();

    }

    @Override
    public Long count() {
        TypedQuery<Long> query = this.entityManager.createQuery("SELECT COUNT(p) FROM Pedido p", Long.class);
        return query.getSingleResult();
    }
}
