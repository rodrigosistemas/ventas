package com.supermercado.sistema_ventas.service;

import com.supermercado.sistema_ventas.model.entities.Producto;
import com.supermercado.sistema_ventas.dto.ProductoDTO;

import java.util.List;

public interface IProductoService {

    ProductoDTO save(ProductoDTO productoDTO);

    List<ProductoDTO> getAll();

    ProductoDTO getById(Long productoId);

    Producto update(ProductoDTO productoDTO, Long productoId);

    void deleteById(Long productoId);

}
