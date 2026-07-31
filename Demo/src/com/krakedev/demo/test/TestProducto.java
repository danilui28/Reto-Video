package com.krakedev.demo.test;

import com.krakedev.demo.*;

public class TestProducto {

	public static void main(String[] args) {
		
		Producto m1 = new Producto(1, "Carne");
		m1.setDescripcion("Un comestible de mucha proteina");
		m1.setPeso(2.50);
		
		System.out.println("------- Producto 1 --------");
		System.out.println("Código: "+ m1.getCodigo());
		System.out.println("Nombre: "+ m1.getNombre());
		System.out.println("Descripcion: "+ m1.getDescripcion());
		System.out.println("Peso: "+ m1.getPeso() + "Kg");

	}

}
