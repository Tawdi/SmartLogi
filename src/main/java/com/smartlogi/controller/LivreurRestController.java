package com.smartlogi.controller;

import com.smartlogi.dto.ApiResponse;
import com.smartlogi.entity.Livreur;
import com.smartlogi.service.LivreurService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/livreurs")
public class LivreurRestController {

    private LivreurService livreurService;

    public void setLivreurService(LivreurService livreurService) {
        this.livreurService = livreurService;
    }

    @GetMapping({"", "/"})
    public ResponseEntity<ApiResponse<List<Livreur>>> getAllLivreurs() {
        List<Livreur> livreurs = livreurService.getAllLivreurs();
        return ResponseEntity.ok(ApiResponse.success(livreurs));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Livreur>> getLivreurById(@PathVariable("id") String id) {
        Livreur livreur = livreurService.getLivreurById(id);
        return ResponseEntity.ok(ApiResponse.success(livreur));
    }

    @PostMapping({"", "/"})
    public ResponseEntity<ApiResponse<Livreur>> createLivreur(@RequestBody Livreur livreur) {
        Livreur created = livreurService.createLivreur(livreur);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Livreur>> updateLivreur(
            @PathVariable("id") String id,
            @RequestBody Livreur livreur) {
        Livreur updated = livreurService.updateLivreur(id, livreur);
        return ResponseEntity.ok(ApiResponse.success("Livreur updated successfully", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLivreur(@PathVariable("id") String id) {
        livreurService.deleteLivreur(id);
        return ResponseEntity.noContent().build();
    }
}