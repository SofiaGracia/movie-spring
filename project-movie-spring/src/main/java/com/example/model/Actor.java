package com.example.model;



import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.ForeignKey;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import lombok.Data;
import lombok.ToString;

@Data
@Entity
@Table(name="actor")
public class Actor {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private String dni;
	
	private String name;
	
	private String surname;
	
	private int age;
	
	private String city;
	
	private String email;
	
	@ToString.Exclude
	@ManyToOne(cascade=CascadeType.PERSIST)
	@JoinColumn(name="genre", foreignKey = @ForeignKey(name="FK_GENRE"))
	private Genre theGenre;
	
	
	@ToString.Exclude
	@ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinTable(name="mymovies",
		joinColumns = {
				@JoinColumn(name="actor", foreignKey = @ForeignKey(name="id_actor"))},
		inverseJoinColumns = {
				@JoinColumn(name="movie", foreignKey = @ForeignKey(name="id_movie"))
		})
	private List<Movies> theMovies = new ArrayList<>();
}
