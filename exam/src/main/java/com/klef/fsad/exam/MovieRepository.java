package com.klef.fsad.exam;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import org.springframework.transaction.annotation.Transactional;

public interface MovieRepository extends JpaRepository<Movie,Integer>
{

    @Transactional
    @Modifying
    @Query("update Movie m set m.name=?1 , m.status=?2 where m.id=?3")
    int updateMovie(String name,String status,int id);

}