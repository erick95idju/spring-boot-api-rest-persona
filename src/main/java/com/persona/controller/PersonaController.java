package com.persona.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.persona.modelo.Persona;
import com.persona.service.IPersonaService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@CrossOrigin (origins = "http://localhost:4200", maxAge = 3600)
@RestController
@RequestMapping({ "/personas/v1" })
@RequiredArgsConstructor
public class PersonaController {
	private final IPersonaService service;
	//EndPoint recurso get: http ://local host
	@GetMapping("/listar")
	public ResponseEntity <List<Persona>> listPersonas() {
		List<Persona> personas = (List<Persona>) service.listaPersona();
		return ResponseEntity.ok(personas);
	}
	@GetMapping("/{id}")
	public ResponseEntity<Persona> getPersonaById(@PathVariable int id){
		Optional<Persona> personaOptional = service.getPersonaById(id);
		if (personaOptional.isPresent()) {
			return ResponseEntity.ok(personaOptional.get());
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PostMapping
	public ResponseEntity<Persona> agregarPersona(@RequestBody Persona persona) {
		//TODO: process POST request
		persona = service.savePersona(persona);
		
		return new ResponseEntity<>(persona, HttpStatus.CREATED);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Persona>modificarPersona(@RequestBody Persona persona,
		@PathVariable int id){
			persona.setId(id);
			persona = service.savePersona(persona);
			
			return new ResponseEntity<>(persona,HttpStatus.CREATED);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity <Void> eliminarPersona(@PathVariable int id){
		Optional<Persona> persona = service.getPersonaById(id);
		if (persona.isPresent()) {
			service.deletePersona(id);
			return ResponseEntity.ok().build();
			
		}else {
			return ResponseEntity.notFound().build();
		}
				
	}
	
	

}