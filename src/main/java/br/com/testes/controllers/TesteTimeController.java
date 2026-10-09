package br.com.testes.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@RestController
@RequestMapping("/teste-time")
public class TesteTimeController {

	@GetMapping("/instant-now")
	@ResponseBody
	public ResponseEntity<Instant> retornaInstant(){
		return ResponseEntity.ok(Instant.now());
	}
	
}
