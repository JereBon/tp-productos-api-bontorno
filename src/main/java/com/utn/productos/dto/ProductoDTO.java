package com.utn.productos.dto;

import com.utn.productos.model.Categoria;
import com.utn.productos.model.Producto;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO para la creacion y actualizacion de productos.
 * Contiene las validaciones de los campos.
 * No se incluye el ID, ya que es generado por la base de datos.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductoDTO {

    @NotBlank(message = "El campo 'nombre' no puede estar vacío.")
    @Size(min = 3, max = 100, message = "El nombre debe contener entre 3 y 100 caracteres.")
    private String nombre;

    @Size(max = 500, message = "La descripción no debe exceder los 500 caracteres.")
    private String descripcion;

    @NotNull(message = "El precio no puede ser nulo.")
    @DecimalMin(value = "0.01", message = "El precio mínimo es de 0.01.")
    private Double precio;

    @NotNull(message = "El stock no puede ser nulo.")
    @Min(value = 0, message = "El stock no puede ser un número negativo.")
    private Integer stock;

    @NotNull(message = "Debe especificar una categoría.")
    private Categoria categoria;

    /**
     * Crea una nueva entidad Producto a partir de este DTO.
     * Se utiliza al momento de crear un producto nuevo.
     *
     * @return Una nueva instancia de Producto.
     */
    public Producto aProducto() {
        Producto producto = new Producto();
        producto.setNombre(this.nombre);
        producto.setDescripcion(this.descripcion);
        producto.setPrecio(this.precio);
        producto.setStock(this.stock);
        producto.setCategoria(this.categoria);
        return producto;
    }

    /**
     * Actualiza una entidad Producto ya existente con los datos de este DTO.
     * Se utiliza para las operaciones de actualizacion (PUT).
     *
     * @param producto La entidad a actualizar.
     */
    public void actualizarProductoExistente(Producto producto) {
        producto.setNombre(this.nombre);
        producto.setDescripcion(this.descripcion);
        producto.setPrecio(this.precio);
        producto.setStock(this.stock);
        producto.setCategoria(this.categoria);
    }
}
