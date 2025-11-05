package RecOrd_MoyLopez_20240566_2B.RecOrd_MoyLopez_20240566_2B.Model;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ProductoDTO {

        private Long id;
        @NotBlank
        private String nombre;
        @NotBlank
        private String descripcion;

        @Positive(message = "El precio debe ser mayor a cero.")
        private double precio;

        @Positive(message = "El stock del producto debe ser positivo")
        private int stock;

        private Long categoriaId;

        @PastOrPresent(message = "La fecha de ingreso debe ser en el pasado o presente")
        private LocalDate fechaIngreso;

}
