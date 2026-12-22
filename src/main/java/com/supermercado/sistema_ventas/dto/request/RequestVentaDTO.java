package com.supermercado.sistema_ventas.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RequestVentaDTO {

    private Long id;
    private LocalDate fecha;
    private Long idSucursal;

}
