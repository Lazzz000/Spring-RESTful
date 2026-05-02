package com.farmacia.servicio;

import java.util.List;

import com.farmacia.modelo.TblProductoCereal;

public interface IProdCerealServicio {
	//declaramos los metodos....
	void registrarProdCereal(TblProductoCereal cereal);
	void eliminarProdCereal(int id);
	TblProductoCereal buscarProdCereal(int id);
	List<TblProductoCereal> listadoProdCereal();

} //fin de la interface.....
