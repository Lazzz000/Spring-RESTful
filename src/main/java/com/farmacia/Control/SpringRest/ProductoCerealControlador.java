package com.farmacia.Control.SpringRest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.farmacia.modelo.TblProductoCereal;
import com.farmacia.servicio.IProdCerealServicio;

@RestController  //devuelve forma JSON,se utiliza para web service....etc.....
@RequestMapping("WebService")
public class ProductoCerealControlador {

	//aplicamos la inyeccion de dependencia
	@Autowired
	private IProdCerealServicio iprodcerealservicio;
	
	//creamos los respectivos metodos
	  //listado
	@GetMapping("/listadoProductosCereales")
	public List<TblProductoCereal> listadoCereales(){
		
		//retornamos el listado....
		return iprodcerealservicio.listadoProdCereal();
	} //fin del metodo....
	 
	    //registro
	@PostMapping("/registroCereal")
	public String crearCereal(@RequestBody TblProductoCereal cereal) {	
		//invocamos al metodo...
		iprodcerealservicio.registrarProdCereal(cereal);
		//retornamos mensaje
		return "producto registrado en BD......";
		
	} //fin del metodo...
	
	//eliminar
	@DeleteMapping("/eliminarCereal/{id}")
	public String eliminarCereal(@PathVariable int id) {
		//invocamos al metodo
		iprodcerealservicio.eliminarProdCereal(id);
		//enviamos mensaje
		return "producto eliminado de la base de datos";
		
	} //fin del metodo....
	// buscar..
	
	@GetMapping("/buscarCereal/{id}")
	public TblProductoCereal buscarCereal(@PathVariable int id) {
		//invocamos el metodo...
	return 	iprodcerealservicio.buscarProdCereal(id);
		
	} //fin del metodo .....
	
	// actualizar.....
	@PutMapping("/actualizarCereal/{id}")
	public String actualizarCereal(@PathVariable int id,@RequestBody TblProductoCereal cereal) {
		//buscar el registro a actualizar....
		TblProductoCereal bus=iprodcerealservicio.buscarProdCereal(id);
		bus.setContfibra(cereal.getContfibra());
		bus.setPesonetokg(cereal.getPesonetokg());
		bus.setSabor(cereal.getSabor());
		bus.setIdproducto(cereal.getIdproducto());
		
		//actualizar los campos
		iprodcerealservicio.registrarProdCereal(bus);
		return "producto actualizado en BD!!!!!";
		
	} //fin del metodo....
	
} //fin del controlador......
