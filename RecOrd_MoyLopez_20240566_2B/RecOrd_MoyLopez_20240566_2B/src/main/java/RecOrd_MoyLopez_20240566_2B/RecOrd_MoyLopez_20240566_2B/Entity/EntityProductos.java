package RecOrd_MoyLopez_20240566_2B.RecOrd_MoyLopez_20240566_2B.Entity;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Entity
@Table(name = "TBPRODUCTOS")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class EntityProductos {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_PRODUCTOS")
    @SequenceGenerator(sequenceName = "SEQ_PRODUCTOS", name = "SEQ_PRODUCTOS", allocationSize = 1)
    @Column(name = "PRODUCTOID")
    private Long id;
    @Column(name = "NOMBRE")
    private String nombre;
    @Column(name = "DESCRIPCION")
    private String descripcion;
    @Column(name = "PRECIO")
    private double precio;
    @Column(name = "STOCK")
    private int stock;
    @Column(name = "CATEGORIA")
    private Long categoria;
    @Column(name = "FECHACREACION")
    private LocalDate fechacreacion;


    public EntityProductos orElseThrow(Object nOSeEncontro) {
        return null;
    }

    public Long getCategoriaId() {
        return null;
    }
}
