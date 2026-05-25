package com.example.repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.model.Actor;

@Repository
@Transactional
public interface ActorRepository extends JpaRepository<Actor, Long> {
	
	@Query("select a from Actor a where a.age < :ageActor")
	public List<Actor> getActorAge(@Param("ageActor") int ageActor);
	
	@Query("select a from Actor a where a.city = :cityActor")
	public List<Actor> getActorsLoc(@Param("cityActor") String cityActor);

}
