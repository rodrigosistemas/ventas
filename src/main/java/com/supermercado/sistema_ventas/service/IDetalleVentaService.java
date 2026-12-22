package com.supermercado.sistema_ventas.service;

import com.supermercado.sistema_ventas.dto.DetalleVentaDTO;
import com.supermercado.sistema_ventas.model.entities.DetalleVenta;
import java.util.List;

public interface IDetalleVentaService {

    DetalleVentaDTO save(DetalleVentaDTO detalleVentaDTO);

    DetalleVentaDTO update(DetalleVenta detalleVenta, Long detalleVentaId);

    void delete(Long detalleVentaId);

}
