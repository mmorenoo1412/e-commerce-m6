package com.example.m6l2.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.m6l2.dao.ProductoDAOJdbc;
import com.example.m6l2.modelo.Producto;
import com.example.m6l2.servicio.ProductoService;
import com.example.m6l2.servicio.ProductoServiceImpl;
import com.example.m6l2.servicio.ProductoServiceJPA;

import java.util.ArrayList;

@Controller
@RequestMapping("/")
public class ProductoController {

	@Autowired
	private ProductoServiceImpl productoservice;
	
	@Autowired
	private ProductoDAOJdbc productoDAOJdbc;
	
	@Autowired
	private ProductoServiceJPA productoServiceJPA;

	@GetMapping//("/productos")
	public String listar(Model model) {
		//List<Producto> lista=new ArrayList<Producto>();
		//lista.add(new Producto(1, "Tarjeta Grafica", 250000));
	//System.out.println(lista);
	model.addAttribute("productos", productoservice.listar());
		return "productos";}
	
	@GetMapping("productos/jdbc")
	public String listarJdbc(Model model) {
		model.addAttribute("productos", productoDAOJdbc.listar());
		return "productos/jdbc";
	}
	
	@GetMapping("productos/jpa")
	public String listarJPA(Model model) {
		model.addAttribute("productos", productoServiceJPA.listarConJPA());
		return "productos/jpa";
	}
	
	
}
