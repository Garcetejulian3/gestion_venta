package com.gestion_ventas.gestion_ventas.dto;

import java.util.List;

import com.gestion_ventas.gestion_ventas.models.Venta;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VentaFechaTotal {

    private Double sumatoriaTotal;
    private List<Venta> listaVentasFecha;
}
