package ec.edu.uce.pa.u2.paquete.pedidos.domain.repository;

import ec.edu.uce.pa.u2.paquete.pedidos.domain.model.Auditoria;

public interface AuditoriaRepository {

    public void created(Auditoria auditoria);
    
}
