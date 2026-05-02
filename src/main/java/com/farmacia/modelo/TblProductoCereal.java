package com.farmacia.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.Data;


@Data   //lombok
@Entity   //jpa
@Table(name="tbl_prod_cereal")  //jpa
@PrimaryKeyJoinColumn(name="idprodcereal") //jpa
public class TblProductoCereal extends TblProducto{
	//declaramos los metodos
	private String sabor;
	private String pesonetokg;
	private String contfibra;
	
}  //fin de la clase.....
