package com.farmacia.servicio;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.farmacia.modelo.TblProductoCereal;
import com.farmacia.repositorio.IProductoRepositorioCereal;

@Service
public class ProdCerealServicioImplem  implements IProdCerealServicio{
	
      //aplicamos la inyeccion de dependencia....
	@Autowired
	private IProductoRepositorioCereal iproductorepositoriocereal;
	
	@Override
	public void registrarProdCereal(TblProductoCereal cereal) {
		// invocamos el metodo save...
		iproductorepositoriocereal.save(cereal);
		
	} //fin del metodo....

	@Override
	public void eliminarProdCereal(int id) {
		//invocamos el metodo eliminar(deleteById)...
		iproductorepositoriocereal.deleteById(id);
		
	} //fin del metodo....

	@Override
	public TblProductoCereal buscarProdCereal(int id) {
		//invocamos el metodo buscar(findById)....	
		return iproductorepositoriocereal.findById(id).orElse(null);
	} //fin del metodo....

	@Override
	public List<TblProductoCereal> listadoProdCereal() {
		//invocamos el metodo listado(findAll())
		return (List<TblProductoCereal>) iproductorepositoriocereal.findAll();
	} //fin del metodo....

} //fin de la clase....
