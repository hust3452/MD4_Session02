package com.ra.demo.repository;

import com.ra.demo.model.entity.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    @Query("SELECT count(m) FROM Movie m WHERE m.title = :title")
    long countByTitle(@Param("title") String title);
}
