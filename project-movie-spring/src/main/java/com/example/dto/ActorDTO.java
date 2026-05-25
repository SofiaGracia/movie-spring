package com.example.dto;

import java.io.Serializable;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.example.Application;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.example.model.Actor;

import lombok.Data;

@Data
public class ActorDTO implements Serializable{
	
	private static final long serialVersionUID = 17L;
	
	private static final Logger myLog = LoggerFactory.getLogger(Application.class);
	
	private Long id;
	private String dni;
	private String name;
	private String surname;
	private int age;
	private String city;
	private String email;
	
	//Ací hem de posar un JsonManageReference
	@JsonManagedReference
	@JsonIgnoreProperties("theActors")
	private GenreDTO theGenre;
	
	public static ActorDTO convertToDTO(Actor actor, GenreDTO genreDTO) {
		
		ActorDTO actorDTO = new ActorDTO();
		actorDTO.setId(actor.getId());
		actorDTO.setDni(actor.getDni());
		actorDTO.setName(actor.getName());
		actorDTO.setSurname(actor.getSurname());
		actorDTO.setAge(actor.getAge());
		actorDTO.setCity(actor.getCity());
		actorDTO.setEmail(actor.getEmail());
		actorDTO.setTheGenre(genreDTO);
		
		return actorDTO;
	}

}
