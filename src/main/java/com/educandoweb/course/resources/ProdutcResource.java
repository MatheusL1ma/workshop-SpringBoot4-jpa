package com.educandoweb.course.resources;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.educandoweb.course.entidades.Product;
import com.educandoweb.course.services.ProductService;

@RestController//CLASSE CONTROLADOR, RECEBE REAQUISICOES HTTP E DEVOLVE RESPOSTAS
@RequestMapping(value = "/products")//ENDERECO BASE QUE A CLASSE VAI ATENDER
public class ProdutcResource {
	
	
	@Autowired
	private ProductService service;
	
	
	@GetMapping//INDICA QUE ESSA METODO SERA EXECUTADO QUANDO CHEGAR REQUISICAO HTTP DO TIPO GET
	public ResponseEntity<List<Product>> findAll(){
		List<Product> list = service.findAll();//CONTROLLER CHAMA O SERVICE
		return ResponseEntity.ok().body(list);//RESPOSTA AO HTTP, CUJO BODY CONTEM UMA LISTA
	}
	@GetMapping(value = "/{id}")//METODO QUE RESPONDE QUANDO TEM UM ID NA URL
	public ResponseEntity<Product> findById(@PathVariable Long id){//@PATHVARIABLE PEGA O VALOR DA URL E COLOCA DENTRO DO PARAMETRO ID DESSE METODO
		Product obj = service.findById(id);//CHAMANDO O SERVICE PARA PROCURAR O ID DA URL
		return ResponseEntity.ok().body(obj);
	}

}
