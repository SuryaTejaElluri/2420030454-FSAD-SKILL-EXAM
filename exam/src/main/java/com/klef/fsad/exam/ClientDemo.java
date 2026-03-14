package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class ClientDemo implements CommandLineRunner
{

    @Autowired
    private MovieRepository repo;

    @Override
    public void run(String... args) throws Exception
    {
        Movie m = new Movie(1,"Avatar",new Date(),"Released");

        repo.save(m);

        System.out.println("Movie Inserted");

        repo.updateMovie("Avatar 2","Updated",1);

        System.out.println("Movie Updated");
    }
}