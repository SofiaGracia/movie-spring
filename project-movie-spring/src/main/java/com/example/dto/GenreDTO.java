package com.example.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.example.Application;
import com.example.model.Genre;
import com.example.model.Actor;
import com.fasterxml.jackson.annotation.JsonBackReference;

import lombok.Data;
import lombok.ToString;

@Data
public class GenreDTO implements Serializable{
	
	private static final long serialVersionUID = 17L;
	
	private static final Logger myLog = LoggerFactory.getLogger(Application.class);
	
	private Long id;
	private String name;
	private String description;
	
	//@ToString.Exclude
	@JsonBackReference
	private List<ActorDTO> theActors = new ArrayList<>();
	
	public static GenreDTO convertToDTO(Genre genre) {
		GenreDTO genreDTO = new GenreDTO();
		genreDTO.setId(genre.getId());
		genreDTO.setName(genre.getName());
		genreDTO.setDescription(genre.getDescription());
		
		List<Actor> theActors = genre.getTheActors();
		List<ActorDTO> theActorsDTO = new ArrayList<>();
		for (int i = 0; i < theActors.size(); ++i) {
			Actor actor = theActors.get(i);
			theActorsDTO.add(ActorDTO.convertToDTO(actor, genreDTO));
		}
		
		return genreDTO;
	}

}
