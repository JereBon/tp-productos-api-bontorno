package com.utn.productos.controller;

import com.utn.productos.dto.ActualizarStockDTO;
import com.utn.productos.dto.ProductoDTO;
import com.utn.productos.dto.ProductoResponseDTO;
import com.utn.productos.model.Categoria;
import com.utn.productos.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestion de productos.
 * Expone endpoints para operaciones CRUD sobre productos.
 */
@RestController
@RequestMapping("/api/productos")
@Tag(name = "Gestión de Productos", description = "Endpoints para administrar los productos de nuestra tienda.")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;

    /**
     * GET /api/productos
     * Obtiene una lista de todos los productos.
     *
     * @return Lista de productos (HTTP 200 OK).
     */
    @Operation(summary = "Ver todos los productos", description = "Recupera una lista completa de todos los productos disponibles.")
    @ApiResponse(responseCode = "200", description = "Lista de productos obtenida con éxito.")
    @GetMapping
    public ResponseEntity<List<ProductoResponseDTO>> listarTodos() {
        List<ProductoResponseDTO> productos = productoService.obtenerTodos();
        return ResponseEntity.ok(productos);
    }

    /**
     * GET /api/productos/{id}
     * Busca un producto por su ID.
     *
     * @param id ID del producto.
     * @return Producto encontrado (HTTP 200 OK) o 404 NOT FOUND.
     */
    @Operation(summary = "Buscar producto por ID", description = "Encuentra un producto específico usando su identificador único.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Producto encontrado."),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado.")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponseDTO> obtenerPorId(
            @Parameter(description = "ID del producto a buscar", required = true, example = "1")
            @PathVariable Long id) {
        ProductoResponseDTO producto = productoService.obtenerPorId(id);
        return ResponseEntity.ok(producto);
    }

    /**
     * GET /api/productos/categoria/{categoria}
     * Filtra productos por categoria.
     *
     * @param categoria Categoria a filtrar.
     * @return Lista de productos de la categoria (HTTP 200 OK).
     */
    @Operation(summary = "Filtrar productos por categoría", description = "Obtiene todos los productos que pertenecen a una categoría específica.")
    @ApiResponse(responseCode = "200", description = "Productos filtrados por categoría obtenidos con éxito.")
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<ProductoResponseDTO>> filtrarPorCategoria(
            @Parameter(description = "Categoría del producto (ELECTRONICA, ROPA, ALIMENTOS, HOGAR, DEPORTES)", required = true)
            @PathVariable Categoria categoria) {
        List<ProductoResponseDTO> productos = productoService.obtenerPorCategoria(categoria);
        return ResponseEntity.ok(productos);
    }

    /**
     * POST /api/productos
     * Crea un nuevo producto.
     *
     * @param productoDTO Datos del producto a crear.
     * @return Producto creado (HTTP 201 CREATED).
     */
    @Operation(summary = "Crear un nuevo producto", description = "Registra un nuevo producto en el sistema con la información proporcionada.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Producto creado exitosamente."),
            @ApiResponse(responseCode = "400", description = "Error de validación en los datos de entrada.")
    })
    @PostMapping
    public ResponseEntity<ProductoResponseDTO> crear(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Datos del nuevo producto a registrar", required = true)
            @Valid @RequestBody ProductoDTO productoDTO) {
        ProductoResponseDTO nuevoProducto = productoService.crearProducto(productoDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoProducto);
    }

    /**
     * PUT /api/productos/{id}
     * Actualiza completamente un producto existente.
     *
     * @param id ID del producto a actualizar.
     * @param productoDTO Nuevos datos del producto.
     * @return Producto actualizado (HTTP 200 OK) o 404 NOT FOUND.
     */
    @Operation(summary = "Actualizar un producto existente", description = "Modifica todos los campos de un producto ya registrado (operación PUT).")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Producto actualizado con éxito."),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado."),
            @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos.")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponseDTO> actualizar(
            @Parameter(description = "ID del producto a modificar", required = true, example = "1")
            @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Nuevos datos para el producto", required = true)
            @Valid @RequestBody ProductoDTO productoDTO) {
        ProductoResponseDTO productoModificado = productoService.actualizarProducto(id, productoDTO);
        return ResponseEntity.ok(productoModificado);
    }

    /**
     * PATCH /api/productos/{id}/stock
     * Actualiza solo el stock de un producto.
     *
     * @param id ID del producto.
     * @param stockDTO Nuevo valor de stock.
     * @return Producto con stock actualizado (HTTP 200 OK).
     */
    @Operation(summary = "Actualizar el stock de un producto", description = "Modifica únicamente la cantidad de stock de un producto específico (operación PATCH).")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Stock del producto actualizado con éxito."),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado."),
            @ApiResponse(responseCode = "400", description = "Valor de stock inválido.")
    })
    @PatchMapping("/{id}/stock")
    public ResponseEntity<ProductoResponseDTO> actualizarStock(
            @Parameter(description = "ID del producto a actualizar el stock", required = true, example = "1")
            @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Nuevo valor de stock para el producto", required = true)
            @Valid @RequestBody ActualizarStockDTO stockDTO) {
        ProductoResponseDTO stockActualizado =
                productoService.actualizarStock(id, stockDTO.getStock());
        return ResponseEntity.ok(stockActualizado);
    }

    /**
     * DELETE /api/productos/{id}
     * Elimina un producto del sistema.
     *
     * @param id ID del producto a eliminar.
     * @return HTTP 204 NO CONTENT si se eliminó, 404 si no existe, o 409 si tiene stock.
     */
    @Operation(summary = "Eliminar un producto", description = "Remueve un producto del sistema, solo si su stock es cero.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Producto eliminado con éxito."),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado."),
            @ApiResponse(responseCode = "409", description = "Conflicto: No se puede eliminar el producto porque tiene stock.")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "ID del producto a eliminar", required = true, example = "1")
            @PathVariable Long id) {
        productoService.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }
}
