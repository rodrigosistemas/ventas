package com.supermercado.sistema_ventas.service;

import com.supermercado.sistema_ventas.dto.DetalleVentaDTO;
import com.supermercado.sistema_ventas.mapper.IDetalleVentaMapper;
import com.supermercado.sistema_ventas.model.entities.DetalleVenta;
import com.supermercado.sistema_ventas.model.repository.IDetalleVentaRepository;
import org.springframework.stereotype.Service;

@Service
public class DetalleVentaServiceImpl implements IDetalleVentaService {

    private IDetalleVentaRepository repository;

    @Override
    public DetalleVentaDTO save(DetalleVentaDTO detalleVentaDTO) {
        DetalleVenta detalleVenta = IDetalleVentaMapper.mapper.dtoToDetalleVenta(detalleVentaDTO);
        DetalleVenta detalleSaved = repository.save(detalleVenta);
        return IDetalleVentaMapper.mapper.detalleVentaToDTO(detalleSaved);
    }

    @Override
    public DetalleVentaDTO update(DetalleVenta detalleVenta, Long detalleVentaId) {
        return null;
    }

    @Override
    public void delete(Long detalleVentaId) {

    }
}
