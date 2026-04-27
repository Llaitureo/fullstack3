package cl.inventario.inv_service.dto;

import java.math.BigDecimal;

import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class InvDTO {
    public static InvDTO invDTO;

    private Long id;

    @NotBlank(message = "El nombre no puede estar vacío")
    @Length(max = 50, min = 2, message = "El nombre no puede tener más de 50 caracteres y menos de 2.")
    private String nombre;

    @NotBlank(message = "La descripción no puede estar vacía")
    @Length(max = 200, min = 5, message = "La descripción no puede tener más de 200 caracteres y menos de 5.")
    private String descripcion;
    
    @NotNull(message = "El precio no puede estar vacío")
    @Positive(message = "El precio debe ser un número positivo")
    private Integer cantidad;
    
    @NotNull(message = "El precio no puede estar vacío")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser un número positivo")
    private BigDecimal precio;
}
