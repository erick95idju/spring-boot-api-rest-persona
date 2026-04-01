package com.persona.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.persona.modelo.Persona;
@SpringBootTest
@AutoConfigureMockMvc
public class PersonaControllerPruebasdeIntegracionTest {
@Autowired
private MockMvc mockMvc;

@Autowired
private ObjectMapper objectMapper;


@Test
void listarPersonas()throws Exception{
	mockMvc.perform(get("/persona/v1/listar")).andExpect(status().isOk());
}

//PRUEBA DE INTEGRACION OBTENER PERSONA POR ID
/*@Test
void obtenerPorIdPersonas()throws Exception{
	
	Persona persona = new Persona();
	persona.setNombre("ana");
	persona.setTelefono("1234156");
	
	String response = mockMvc.perform(post("/persona/v1"))
			
			.contentType(MediaType.APPLICATION_JSON)
			.content(objectMapper.writeValueAsString(persona))
			.andReturn()
			.getResponse()
			,getContetAString();
			)
}*/

	/*void aggregarPersona()throws Exception{
		Persona persona = new Persona();
		persona.setNombre("Juan");
		persona.setTelefono("678910");
		
		mockMvc.perform(post("/persona/v1")
				.content(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(persona))
				.content()
				)
	}*/
	@Test
	@DisplayName("Debe modificar Persona ")
	void modificarPersona() throws Exception{
		
	}



	@Test
	void eliminarPersonas() throws Exception{
		Persona persona = new Persona();
		persona.setNombre("Armando");
		persona.setTelefono("272727");
		
		String response = mockMvc.perform(post("/persona/v1")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(persona)))
				.andReturn()
				.getResponse()
				.getContentAsString();
		Persona creada = objectMapper.readValue(response, Persona.class);
		
		mockMvc.perform(delete("/persona/v1/{id}", creada.getId()))
		.andExpect(status().isOk());
		
		mockMvc.perform(get("/persona/v1/{id}", creada.getId()))
		.andExpect(status().isOk());
	}















}
