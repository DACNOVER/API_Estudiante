package com.tutoria.T02.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tutoria.T02.models.Estudiantemodel;
// ...existing imports
import com.tutoria.T02.repositories.Estudianterepository;


@Service
public class Estudianteservice {

    @Autowired
    Estudianterepository estudianterepository;
    

    public List<Estudiantemodel> getall(){
        return (List<Estudiantemodel>) estudianterepository.findAll();
    }

public Estudiantemodel save(Estudiantemodel estudiante){
    return estudianterepository.save(estudiante);
    }

    public Estudiantemodel update(Estudiantemodel estudiante){
            return existeEstudiante(estudiante.getId())
            ? estudianterepository.save(estudiante) : null;
        
    }

    private boolean existeEstudiante(Long id) {

        return estudianterepository.findById(id).isEmpty() ? false : true;
    }

    public boolean delete(Long id) {
        
        try {
        if (existeEstudiante(id)) {
            estudianterepository.deleteById(id);
            return true;
        }else {
        return false;
    }
    } catch (Exception ex) {
        System.out.println(ex.getMessage());
        return false;
    }
    }
}