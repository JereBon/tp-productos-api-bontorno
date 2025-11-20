package com.utn.productos.service;

import com.utn.productos.dto.ProductoDTO;
import com.utn.productos.dto.ProductoResponseDTO;
import com.utn.productos.exception.ProductoNotFoundException;
import com.utn.productos.exception.StockInsuficienteException;
import com.utn.productos.model.Categoria;
import com.utn.productos.model.Producto;
import com.utn.productos.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service para la logica de negocio de Productos.
 * Conecta el Controller con el Repository.
 *
 * Se utiliza Lombok @RequiredArgsConstructor para la inyeccion de dependencias.
 */
@Service
@Transactional
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;

    /**
     * Guarda un producto nuevo en la base de datos.
     *
     * @param productoDTO DTO con la informacion para crear el producto.
     * @return DTO con la informacion del producto creado.
     */
    public ProductoResponseDTO crearProducto(ProductoDTO productoDTO) {
        // Convertimos el DTO a una entidad Producto
        Producto producto = productoDTO.aProducto();

        // Guardamos la entidad en la base de datos
        producto = productoRepository.save(producto);

        // Convertimos la entidad guardada a un DTO de respuesta y lo retornamos
        return ProductoResponseDTO.desdeEntidad(producto);
    }

    /**
     * Devuelve una lista con todos los productos.
     *
     * @return Lista de DTOs de productos.
     */
    @Transactional(readOnly = true)
    public List<ProductoResponseDTO> obtenerTodos() {
        return productoRepository.findAll().stream()
                .map(ProductoResponseDTO::desdeEntidad)
                .collect(Collectors.toList());
    }

    /**
     * Busca un producto por su ID.
     *
     * @param id El ID del producto a buscar.
     * @return DTO con los datos del producto.
     * @throws ProductoNotFoundException Si no se encuentra el producto.
     */
    @Transactional(readOnly = true)
    public ProductoResponseDTO obtenerPorId(Long id) {
        Producto productoEncontrado = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));

        return ProductoResponseDTO.desdeEntidad(productoEncontrado);
    }

    /**
     * Devuelve una lista de productos filtrados por categoria.
     *
     * @param categoria Categoria para filtrar los productos.
     * @return Lista de DTOs de productos.
     */
    @Transactional(readOnly = true)
    public List<ProductoResponseDTO> obtenerPorCategoria(Categoria categoria) {
        return productoRepository.findByCategoria(categoria).stream()
                .map(ProductoResponseDTO::desdeEntidad)
                .collect(Collectors.toList());
    }

    /**
     * Actualiza un producto existente.
     *
     * @param id ID del producto a actualizar.
     * @param productoDTO DTO con los nuevos datos.
     * @return DTO con el producto actualizado.
     * @throws ProductoNotFoundException Si no se encuentra el producto.
     */
    public ProductoResponseDTO actualizarProducto(Long id, ProductoDTO productoDTO) {
        // Se busca el producto para verificar que existe
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));

        // Se actualizan los datos
        productoDTO.actualizarProductoExistente(producto);

        // Se guardan los cambios
        Producto productoActualizado = productoRepository.save(producto);

        return ProductoResponseDTO.desdeEntidad(productoActualizado);
    }

    /**
     * Actualiza el stock de un producto.
     *
     * @param id ID del producto.
     * @param nuevoStock El nuevo stock.
     * @return DTO con el producto actualizado.
     * @throws ProductoNotFoundException Si no se encuentra el producto.
     */
    public ProductoResponseDTO actualizarStock(Long id, Integer nuevoStock) {
        // Se busca el producto para verificar que existe
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));

        // Se actualiza el stock
        producto.setStock(nuevoStock);

        // Se guardan los cambios
        Producto productoActualizado = productoRepository.save(producto);

        return ProductoResponseDTO.desdeEntidad(productoActualizado);
    }

    /**
     * Elimina un producto.
     *
     * REGLA DE NEGOCIO ADICIONAL:
     * No se permite eliminar productos con stock > 0.
     *
     * @param id ID del producto a eliminar.
     * @throws ProductoNotFoundException Si no se encuentra el producto.
     * @throws StockInsuficienteException Si el producto tiene stock.
     */
    public void eliminarProducto(Long id) {
        // Se busca el producto para verificar que existe
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));

        // Regla de negocio: no se puede eliminar un producto si tiene stock.
        if (producto.getStock() > 0) {
            throw new StockInsuficienteException(
                    "Error: El producto " + producto.getNombre() +
                    " no se puede borrar porque aún tiene " + producto.getStock() + " unidades en stock."
            );
        }

        // Se elimina el producto.
        productoRepository.deleteById(id);
    }
}
