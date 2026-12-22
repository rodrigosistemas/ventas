package com.supermercado.sistema_ventas.model.entities;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.supermercado.sistema_ventas.enums.CategoriaProducto;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombreProducto;
    private CategoriaProducto categoriaProducto;
    private BigDecimal precioActual;

}
