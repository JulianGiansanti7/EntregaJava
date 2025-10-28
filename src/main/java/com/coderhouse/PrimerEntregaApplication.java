package com.coderhouse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.coderhouse.dao.DaoFactory;
import com.coderhouse.models.Cliente;
import com.coderhouse.models.Producto;


@SpringBootApplication
public class PrimerEntregaApplication implements CommandLineRunner {

	@Autowired 
	private DaoFactory dao;
	
	public static void main(String[] args) {
		SpringApplication.run(PrimerEntregaApplication.class, args);
		
	}
	
	@Override
	public void run(String... args) throws Exception {
		
		try {
			
			Cliente cliente1 = new Cliente("Yamir", "Gonzalez", "yamir@mail.com", 333444558);
			Cliente cliente2 = new Cliente("Brandon", "Gutierrez", "bgutierrez@mail.com", 555333116);
			Cliente cliente3 = new Cliente("Ludmila", "Giansanti", "ludgsanti@mail.com", 1233456711);
			Cliente cliente4 = new Cliente("Julian", "Ramos", "juramos@mail.com", 329136197);
			Cliente cliente5 = new Cliente("Pilar", "Solis", "pilisolis@mail.com", 219837189);
			
			dao.persistirCliente(cliente1);
			dao.persistirCliente(cliente2);
			dao.persistirCliente(cliente3);
			dao.persistirCliente(cliente4);
			dao.persistirCliente(cliente5);
			
			Producto producto1 = new Producto("Laptop", 2500, 50);
			Producto producto2 = new Producto("Celular", 1000, 200);
			Producto producto3 = new Producto("Tablet", 750, 150);
			Producto producto4 = new Producto("Auriculares", 200, 300);
			Producto producto5 = new Producto("Placa de Audio", 450, 100);
			
			dao.persistirProducto(producto1);
			dao.persistirProducto(producto2);
			dao.persistirProducto(producto3);
			dao.persistirProducto(producto4);
			dao.persistirProducto(producto5);
			
			
		} catch (Exception err) {
			err.getMessage();
		}
		
	}

}
