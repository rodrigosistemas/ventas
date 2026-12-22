package com.supermercado.sistema_ventas.mapper;

import com.supermercado.sistema_ventas.dto.ProductoDTO;
import com.supermercado.sistema_ventas.model.entities.Producto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper
public interface IProductoMapper {

    IProductoMapper mapper = Mappers.getMapper(IProductoMapper.class);

    ProductoDTO productoToProductDTO(Producto product);

    Producto productoDTOToProducto(ProductoDTO productoDTO);

    // Actualiza la Entidad existente con los datos del DTO
    @Mapping(target = "id", ignore = true) // No copia el valor hacia la Entidad
    void updateProductoFromDto(ProductoDTO dto, @MappingTarget Producto producto);

}
