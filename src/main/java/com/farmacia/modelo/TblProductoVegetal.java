package com.farmacia.modelo;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.Data;

@Data    //lombok
@Entity   //jpa
@Table(name="tbl_prod_vegetal")  //jpa
@PrimaryKeyJoinColumn(name="idprodvegetal") //jpa
public class TblProductoVegetal extends TblProducto {

	//declaramos los atributos
	private String requiererefrigeracion;
	private Date fechaingreso;
	
}  //fin de la clase....
