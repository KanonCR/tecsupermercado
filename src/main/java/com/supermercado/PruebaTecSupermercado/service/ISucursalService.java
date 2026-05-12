package com.supermercado.PruebaTecSupermercado.service;

import com.supermercado.PruebaTecSupermercado.dto.SucursalDTO;

import java.util.List;

public interface ISucursalService {

   List<SucursalDTO> traerSucursales();
   SucursalDTO crearSucursal(SucursalDTO sucursalDto);
   SucursalDTO actualizarSucursal(Long id, SucursalDTO sucursalDto);
   void eliminarSucursal(Long id);


}//
