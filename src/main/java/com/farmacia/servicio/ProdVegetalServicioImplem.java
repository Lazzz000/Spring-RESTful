package com.farmacia.servicio;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.farmacia.modelo.TblProductoVegetal;
import com.farmacia.repositorio.IProductoRepositorioVegetal;

@Service
public class ProdVegetalServicioImplem  implements IProdVegetalServicio{
	//aplicar la inyecccion de dependencia....
	@Autowired
	private IProductoRepositorioVegetal iproductorepositoriovegetal;

	@Override
	public void registrarProdVegetal(TblProductoVegetal vegetal) {
		//invocamos el metodo registrar(save)
		iproductorepositoriovegetal.save(vegetal);
		
	} //fin del metodo registrar....

	@Override
	public void eliminarProdVegetal(int id) {
		//invocamos el metodo eliminar(deleteById).....
		iproductorepositoriovegetal.deleteById(id);
		
	} //fin del metodo eliminar...

	@Override
	public TblProductoVegetal buscarProdVegetal(int id) {
		//invocamos el metodo buscar (findById)
		return iproductorepositoriovegetal.findById(id).orElse(null);
	} //fin del metodo buscar.....

	@Override
	public List<TblProductoVegetal> listadoProductoVegetal() {
		//invocamos el metodo listado.....
		return (List<TblProductoVegetal>) iproductorepositoriovegetal.findAll();
	} //fin del metodo lista........

}  //fin de la clase....
