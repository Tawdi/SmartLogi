package com.smartlogi.controller;

import com.smartlogi.dto.ApiResponse;
import com.smartlogi.entity.Colis;
import com.smartlogi.service.ColisService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/colis")
public class ColisRestController {

    private ColisService colisService;

    public void setColisService(ColisService colisService) {
        this.colisService = colisService;
    }

    @GetMapping({"", "/"})
    public ResponseEntity<ApiResponse<List<Colis>>> getAllColis() {
        List<Colis> colisList = colisService.getAllColis();
        return ResponseEntity.ok(ApiResponse.success(colisList));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Colis>> getColisById(@PathVariable("id") String id) {
        Colis colis = colisService.getColisById(id);
        return ResponseEntity.ok(ApiResponse.success(colis));
    }

    @GetMapping("/livreur/{livreurId}")
    public ResponseEntity<ApiResponse<List<Colis>>> getColisByLivreurId(@PathVariable("livreurId") String livreurId) {
        List<Colis> colisList = colisService.getColisByLivreurId(livreurId);
        return ResponseEntity.ok(ApiResponse.success(colisList));
    }

    @PostMapping({"", "/"})
    public ResponseEntity<ApiResponse<Colis>> createColis(@RequestBody Colis colis) {
        Colis created = colisService.createColis(colis);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Colis>> updateColis(
            @PathVariable("id") String id,
            @RequestBody Colis colis) {
        Colis updated = colisService.updateColis(id, colis);
        return ResponseEntity.ok(ApiResponse.success("Colis updated successfully", updated));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<ApiResponse<Colis>> updateColisStatus(
            @PathVariable("id") String id,
            @RequestBody Colis.Statut status) {
        Colis updated = colisService.updateColisStatus(id, status);
        return ResponseEntity.ok(ApiResponse.success("Status updated successfully", updated));
    }

    @PutMapping("/{colisId}/assign/{livreurId}")
    public ResponseEntity<ApiResponse<Colis>> assignColisToLivreur(
            @PathVariable("colisId") String colisId,
            @PathVariable("livreurId") String livreurId) {
        Colis assignedColis = colisService.assignColisToLivreur(colisId, livreurId);
        return ResponseEntity.ok(ApiResponse.success("Colis assigned successfully", assignedColis));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteColis(@PathVariable("id") String id) {
        colisService.deleteColis(id);
        return ResponseEntity.noContent().build();
    }
}