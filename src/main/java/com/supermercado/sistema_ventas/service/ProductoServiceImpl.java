package com.supermercado.sistema_ventas.service;

import com.supermercado.sistema_ventas.dto.ProductoDTO;
import com.supermercado.sistema_ventas.mapper.IProductoMapper;
import com.supermercado.sistema_ventas.model.entities.Producto;
import com.supermercado.sistema_ventas.model.repository.IProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductoServiceImpl implements IProductoService {

    @Autowired
    private IProductoRepository repository;

    @Override
    public ProductoDTO save(ProductoDTO productoDTO) {
        // Convertimos a una entidad el DTO
        Producto producto = IProductoMapper.mapper.productoDTOToProducto(productoDTO);
        // Guardamos la entidad en BD
        Producto productoSaved = repository.save(producto);
        // Devolvemos la entidad como DTO
        return IProductoMapper.mapper.productoToProductDTO(productoSaved);
    }

    @Override
    public List<ProductoDTO> getAll() {
        List<Producto> productos = repository.findAll();
        List<ProductoDTO> productoDTOS = productos.stream()
                .map(producto -> IProductoMapper.mapper.productoToProductDTO(producto))
                .collect(Collectors.toList());
        return productoDTOS;
    }

    @Override
    public ProductoDTO getById(Long productoId) {
        Optional<Producto> productoOpt = repository.findById(productoId);
        if (productoOpt.isPresent()) { // Si el valor está presente; retornamos el valor
            Producto producto = productoOpt.get();
            return IProductoMapper.mapper.productoToProductDTO(producto);
        }
        return null;
    }

    @Override
    public Producto update(ProductoDTO productoDTO, Long productoId) {
        return repository.findById(productoId)
                .map(existingProducto -> {
                    // Mapper here
                    IProductoMapper.mapper.updateProductoFromDto(productoDTO, existingProducto);

                    return repository.save(existingProducto);
                }).orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + productoId));
    }

    @Override
    public void deleteById(Long productoId) {
        repository.deleteById(productoId);
    }
}
