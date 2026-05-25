package com.example.model;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

import lombok.Data;
import lombok.ToString;

@Data
@Entity
@Table(name="movies")
public class Movies {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private String title;
	
	private String director;
	
	private int duration_min;
	
	private int num_viewers;
	
	@ToString.Exclude
	@ManyToMany(mappedBy="theMovies", cascade = CascadeType.PERSIST,
			fetch = FetchType.LAZY)
	private List<Actor> theActors = new ArrayList<>();

}
