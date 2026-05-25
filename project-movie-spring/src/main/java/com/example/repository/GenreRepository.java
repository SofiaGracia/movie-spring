package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.model.Genre;

@Repository
@Transactional
public interface GenreRepository extends JpaRepository<Genre, Long>{

}
