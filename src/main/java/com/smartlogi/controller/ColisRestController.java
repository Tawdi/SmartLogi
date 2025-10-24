package com.smartlogi.controller;

import com.smartlogi.entity.Colis;
import com.smartlogi.entity.Livreur;
import com.smartlogi.exception.ResourceNotFoundException;
import com.smartlogi.service.ColisService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/colis")
public class ColisRestController {

    ColisService colisService;

    public void setColisService(ColisService colisService) {
        this.colisService = colisService;
    }


    @GetMapping({"", "/"})
    public ResponseEntity<List<Colis>> getAllColis(){
        List<Colis> list = colisService.getAllColis();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Colis> getColisByid(@PathVariable("id") String id){
        try {
            Colis colis = colisService.getColisById(id);
            return ResponseEntity.ok(colis);
        }catch (ResourceNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @PostMapping({"", "/"})
    public ResponseEntity<Colis> createColis(@RequestBody Colis colis){

        try {
            Colis created = colisService.createColis(colis);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }

    }

    @PutMapping("/{id}")
    public ResponseEntity<Colis> updateColis(@PathVariable("id") String id ,@RequestBody Colis colis ){
        try {
            Colis updated = colisService.updateColis(id,colis);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Colis> updateColisStatus(@PathVariable("id") String id ,@RequestBody Colis.Statut status ){
        try {
            Colis updated = colisService.updateColisStatus(id,status);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteColis(@PathVariable("id") String id){

        try {
            colisService.deleteColis(id);
            return ResponseEntity.noContent().build();
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


}
