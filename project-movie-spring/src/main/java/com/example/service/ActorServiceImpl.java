package com.example.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.dto.GenreDTO;
import com.example.dto.ActorDTO;
import com.example.Application;
import com.example.model.Genre;
import com.example.model.Actor;
import com.example.repository.ActorRepository;

@Service
public class ActorServiceImpl implements ActorService{
	
	private static final Logger myLog = LoggerFactory.getLogger(Application.class);

	@Autowired
	private ActorRepository actorsRepository;
	
	@Override
	public List<ActorDTO> listAllActors() {
		List<Actor> actors = actorsRepository.findAll();
		List<ActorDTO> actorsDTO = new ArrayList<ActorDTO>();
		for (int i = 0; i < actors.size(); ++i) {
			Genre genre = actors.get(i).getTheGenre();
			GenreDTO genreDTO = GenreDTO.convertToDTO(genre);
			actorsDTO.add(ActorDTO.convertToDTO(actors.get(i),genreDTO));
		}
		return actorsDTO;
	}

	@Override
	public List<ActorDTO> getActorsAge(int age) {
		List<Actor> actors = actorsRepository.getActorAge(age);
		List<ActorDTO> actorsDTO = new ArrayList<ActorDTO>();
		for (int i = 0; i < actors.size(); ++i) {
			Genre genre = actors.get(i).getTheGenre();
			GenreDTO genreDTO = GenreDTO.convertToDTO(genre);
			actorsDTO.add(ActorDTO.convertToDTO(actors.get(i),genreDTO));
		}
		return actorsDTO;
	}

	@Override
	public List<ActorDTO> getActorsLoc(String locActor) {
		List<Actor> actors = actorsRepository.getActorsLoc(locActor);
		List<ActorDTO> actorsDTO = new ArrayList<ActorDTO>();
		for (int i = 0; i < actors.size(); ++i) {
			Genre genre = actors.get(i).getTheGenre();
			GenreDTO genreDTO = GenreDTO.convertToDTO(genre);
			actorsDTO.add(ActorDTO.convertToDTO(actors.get(i),genreDTO));
		}
		return actorsDTO;
	}

	@Override
	public GenreDTO getGenreActor(Long id) {
		// First we look for the actor
		Optional<Actor> actorOPT = actorsRepository.findById(id);
		if(actorOPT.isPresent()) {
			Actor actor = actorOPT.get();
			
			Genre genre = actor.getTheGenre();
			GenreDTO genreDTO = GenreDTO.convertToDTO(genre);
			
			return genreDTO;
		}
		return null;
	}

}
