package br.com.testes.controllers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import br.com.testes.domains.Palavra;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.com.testes.domains.Fruta;

@RestController
@RequestMapping("/sorting")
public class TesteSortingController {

	@GetMapping("/retorna-frutas")
	public ResponseEntity<List<Fruta>> obtemArrayFrutas(){
		Fruta t1 = new Fruta("maça","doce");
		Fruta t2 = new Fruta("uva","ácido");
		Fruta t3 = new Fruta("limão","azedo");

		List<Fruta> frutas = new ArrayList<>();

		frutas.add(t1);
		frutas.add(t3);
		frutas.add(t2);

		return ResponseEntity.ok(frutas);
	}

	@GetMapping("/retorna-array")
	public ResponseEntity<List<Palavra>> obtemArrayPalavras(){
		Palavra t1 = new Palavra("maça");
		Palavra t2 = new Palavra("dinossauro");
		Palavra t3 = new Palavra("escola");

		List<Palavra> palavras = new ArrayList<>();

		palavras.add(t1);
		palavras.add(t3);
		palavras.add(t2);

		return ResponseEntity.ok(palavras);
	}

	@PostMapping("/teste-ordenacao")
	public ResponseEntity<List<String>> ordenandoStringsSemComparable1(@RequestBody List<Fruta> lista){
		
		List<String> termos = new ArrayList<String>();
		
		System.out.println("Antes da ordenação");
		
		for (Fruta fruta : lista) {
			
			System.out.println(fruta.getNome());
			
			termos.add(fruta.getNome());
		}
		
		System.out.println("Depois de ordenar");
		
		Collections.sort(termos);
		
		for (String string : termos) {
			System.out.println(string);
		}
		
		return ResponseEntity.ok(termos);
	}
	@PostMapping("/teste-ordenacao-palavras")
	public ResponseEntity<List<String>> ordenandoStringsSemComparable(@RequestBody List<Palavra> lista){

		List<String> termos = new ArrayList<String>();

		System.out.println("Antes da ordenação");

		for (Palavra fruta : lista) {

			System.out.println(fruta.getTermo());

			termos.add(fruta.getTermo());
		}

		System.out.println("Depois de ordenar");

		Collections.sort(termos);

		for (String string : termos) {
			System.out.println(string);
		}

		return ResponseEntity.ok(termos);
	}
}
