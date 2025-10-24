package com.smartlogi.controller;

import com.smartlogi.entity.Livreur;
import com.smartlogi.exception.ResourceNotFoundException;
import com.smartlogi.service.LivreurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/livreurs")
public class LivreurRestController {


    private LivreurService livreurService ;

    public void setLivreurService(LivreurService livreurService) {
        this.livreurService = livreurService;
    }

    @GetMapping({"", "/"})
    public ResponseEntity<List<Livreur>> getAllLivreurs() {
        List<Livreur> list =  livreurService.getAllLivreurs();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Livreur> getLivreurById(@PathVariable("id") String id) {

        try {
            Livreur livreur = livreurService.getLivreurById(id);
            return ResponseEntity.ok(livreur);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }

    }

    @PostMapping({"", "/"})
    public ResponseEntity<Livreur> createLivreur(@RequestBody Livreur livreur){

        try {
            Livreur created = livreurService.createLivreur(livreur);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }

    }

    @PutMapping("/{id}")
    public ResponseEntity<Livreur> updateLivreur(@PathVariable("id") String id ,@RequestBody Livreur livreur ){
        try {
            Livreur updated = livreurService.updateLivreur(id,livreur);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLivreur(@PathVariable("id") String id){

        try {
            livreurService.deleteLivreur(id);
            return ResponseEntity.noContent().build();
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


}

