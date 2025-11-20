package com.utn.productos.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO para actualizar unicamente el stock de un producto.
 * Utilizado en operaciones PATCH.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ActualizarStockDTO {

    @NotNull(message = "El campo 'stock' no puede ser nulo.")
    @Min(value = 0, message = "El stock no puede ser un número negativo.")
    private Integer stock;
}
