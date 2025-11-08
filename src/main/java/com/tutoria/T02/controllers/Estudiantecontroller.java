package com.tutoria.T02.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.tutoria.T02.models.Estudiantemodel;
import com.tutoria.T02.models.Response.ResponseModel;
import com.tutoria.T02.services.Estudianteservice;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/estudiante")
public class Estudiantecontroller {

    @Autowired
    private Estudianteservice estudianteservice;

    @GetMapping
    public ResponseEntity<List<Estudiantemodel>> getAll(){
        return ResponseEntity.ok(estudianteservice.getall());
    }

    @PostMapping
    public ResponseEntity<Estudiantemodel> 
        save(@RequestBody Estudiantemodel estudianteModel){
        return ResponseEntity.ok(estudianteservice.save(estudianteModel));
    }

    @PutMapping
    public ResponseEntity<Estudiantemodel> 
        update(@RequestBody Estudiantemodel estudianteModel){
        return ResponseEntity.ok(estudianteservice.update(estudianteModel));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id){
    var respuesta = estudianteservice.delete(id);
    return ResponseEntity.ok(new ResponseModel(respuesta, ""));
    }

}
