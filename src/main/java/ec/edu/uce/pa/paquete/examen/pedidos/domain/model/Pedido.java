package ec.edu.uce.pa.paquete.examen.pedidos.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity 
@Table(name = "pedidos")
public class Pedido {

    @Id 
    @SequenceGenerator(name = "pedido_seq", sequenceName = "pedido_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "pedido_seq")
    @Column(name = "pedd_id")
    private Integer id;

    @Column(name = "pedd_nombre")
    private String nombre;

    @Column(name = "pedd_producto")
    private String producto;

    @Column(name = "pedd_cantidad")
    private Integer cantidad;

    @Column(name = "pedd_precio")
    private Double precio;

    @Override
    public String toString() {
        return "Pedido [id=" + id + ", nombre=" + nombre + ", producto=" + producto + ", cantidad=" + cantidad
                + ", precio=" + precio + "]";
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    

}
