package com.example.service;

import java.util.List;

import com.example.dto.GenreDTO;
import com.example.dto.ActorDTO;

public interface ActorService {
	
	List<ActorDTO> listAllActors();
	List<ActorDTO> getActorsAge(int edat);
	List<ActorDTO> getActorsLoc(String locActor);
	GenreDTO getGenreActor(Long id);

}
