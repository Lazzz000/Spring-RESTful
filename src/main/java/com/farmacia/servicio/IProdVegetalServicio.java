package com.farmacia.servicio;

import java.util.List;

import com.farmacia.modelo.TblProductoVegetal;

public interface IProdVegetalServicio {
	//declaramos los metodos....
	void registrarProdVegetal(TblProductoVegetal vegetal);
	void eliminarProdVegetal(int id);
	TblProductoVegetal buscarProdVegetal(int id);
	List<TblProductoVegetal> listadoProductoVegetal();

}  //fin de la interface....
