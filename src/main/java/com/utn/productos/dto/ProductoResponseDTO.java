package com.utn.productos.dto;

import com.utn.productos.model.Categoria;
import com.utn.productos.model.Producto;

/**
 * DTO de tipo record para las respuestas de productos.
 * Es inmutable y de solo lectura, ideal para enviar datos al cliente.
 * Incluye el ID del producto.
 */
public record ProductoResponseDTO(
        Long id,
        String nombre,
        String descripcion,
        Double precio,
        Integer stock,
        Categoria categoria
) {
    /**
     * Convierte una entidad Producto a un ProductoResponseDTO.
     *
     * @param producto La entidad Producto a convertir.
     * @return Un ProductoResponseDTO con los datos de la entidad.
     */
    public static ProductoResponseDTO desdeEntidad(Producto producto) {
        return new ProductoResponseDTO(
                producto.getId(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getPrecio(),
                producto.getStock(),
                producto.getCategoria()
        );
    }
}
