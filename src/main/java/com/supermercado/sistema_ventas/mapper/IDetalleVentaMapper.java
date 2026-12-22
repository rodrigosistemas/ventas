package com.supermercado.sistema_ventas.mapper;

import com.supermercado.sistema_ventas.dto.DetalleVentaDTO;
import com.supermercado.sistema_ventas.model.entities.DetalleVenta;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface IDetalleVentaMapper {

    IDetalleVentaMapper mapper = Mappers.getMapper(IDetalleVentaMapper.class);

    @Mapping(source = "producto.nombreProducto", target = "nombreProducto")
    DetalleVentaDTO detalleVentaToDTO (DetalleVenta detalleVenta);

    // No copiamos los datos provenientes del dto a la entidad
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "venta", ignore = true)
    @Mapping(target = "cantidad", ignore = true)
    @Mapping(target = "precioUnitario", ignore = true)
    @Mapping(target = "subtotal", ignore = true)
    @Mapping(source = "nombreProducto", target = "producto.nombreProducto")
    DetalleVenta dtoToDetalleVenta(DetalleVentaDTO detalleVentaDTO);

}
