package com.tutoria.T02.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.tutoria.T02.models.Estudiantemodel;


@Repository
public interface Estudianterepository extends CrudRepository<Estudiantemodel,Long>{
    
}
