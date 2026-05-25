package com.example.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;

import com.example.Application;
import com.example.dto.GenreDTO;
import com.example.dto.ActorDTO;
import com.example.service.ActorService;

@RestController
public class ActorController {

	private static final Logger myLog = LoggerFactory.getLogger(Application.class);

	@Autowired
	private HttpServletRequest context;

	@Autowired
	private ActorService actorService;

	// For example: http://localhost:8090/?name=sofia
	@GetMapping("/")
	public String greetme(@RequestParam String name) {
		return "Hello " + name + " from Spring !!!";
	}
	
	@GetMapping("/actors")
	public List<ActorDTO> listActors() {
		myLog.info(context.getMethod() + " from " + context.getRemoteHost());
		List<ActorDTO> theActors = actorService.listAllActors();
		return theActors;
	}
	
	@GetMapping("/actor/city/{city}")
	public ResponseEntity<List<ActorDTO>> getActorsLoc(@PathVariable String city){
		myLog.info(context.getMethod() + " from " + context.getRemoteHost());
		List<ActorDTO> theActors = actorService.getActorsLoc(city);
		if (theActors == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}else {
			return new ResponseEntity<>(theActors, HttpStatus.OK);
		}
	}
	
	@GetMapping("/actor/less/{age}")
	public ResponseEntity<List<ActorDTO>> getActorsAge(@PathVariable int age){
		myLog.info(context.getMethod() + " from " + context.getRemoteHost());
		List<ActorDTO> theActors = actorService.getActorsAge(age);
		if (theActors == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}else {
			return new ResponseEntity<>(theActors, HttpStatus.OK);
		}
	}
	
	//http://localhost:8090/genre/actor?idActor=2
	@GetMapping("/genre/actor")
	public ResponseEntity<Object> getGenreActor(@RequestParam Long idActor){
		myLog.info(context.getMethod() + " from " + context.getRemoteHost());
		GenreDTO genreDTO = actorService.getGenreActor(idActor);
		if (genreDTO == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}else {
			return new ResponseEntity<>(genreDTO, HttpStatus.OK);
		}
	}
	
	// When exception happens this methods give response.
		// We pass the class of the exception to capture to @ExceptionHandler
		@ExceptionHandler({ MethodArgumentTypeMismatchException.class, MissingServletRequestParameterException.class })
		public ResponseEntity<String> handleError(MethodArgumentTypeMismatchException e) {
			myLog.warn("Method Argument Type Mismatch", e);
			String message = String.format("Method Argument Type Mismatch: %s", e.getName());
			return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
		}

		// What if we get an error that the previous handler can't capture???:
		public ResponseEntity<Map<String, Object>> handleNotFoundError(NoHandlerFoundException ex) {
			Map<String, Object> response = new HashMap<>();
			response.put("error", "404 Not Found");
			response.put("message", "The solicited resource doesn't exists");
			response.put("path", ex.getRequestURL());
			return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
		}
}
