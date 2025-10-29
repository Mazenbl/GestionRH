package com.test.firstdemo.controller;

import com.test.firstdemo.dtos.CreateVirementRequest;
import com.test.firstdemo.dtos.UpdateVirementRequest;
import com.test.firstdemo.dtos.VirementResponse;
import com.test.firstdemo.service.IVersementService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/virement")
@CrossOrigin(origins = "http://localhost:4200", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})


public class VirementRestController {

    private final IVersementService virementService;

    public VirementRestController(IVersementService virementService) {
        this.virementService = virementService;
    }
    @PostMapping
    public ResponseEntity<VirementResponse> create(@RequestBody CreateVirementRequest request) {
        VirementResponse response = virementService.create(request);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<VirementResponse> update(@PathVariable Long id,@RequestBody UpdateVirementRequest request) {
        VirementResponse response = virementService.update(id, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VirementResponse> getById(@PathVariable Long id) {
        VirementResponse response = virementService.getById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<VirementResponse>> getAll() {
        List<VirementResponse> virements = virementService.getAll();
        return ResponseEntity.ok(virements);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        virementService.delete(id);
        return ResponseEntity.noContent().build();
    }
    @PostMapping("/generate-pdf")
    public ResponseEntity<byte[]> generateVirementOrder(@RequestBody List<Long> ids) throws Exception {
        byte[] pdfBytes = virementService.generateVirementOrder(ids);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        String filename = ids.size() == 1 ? "virement_order_" + ids.get(0) + ".pdf" : "virement_order_multiple.pdf";
        headers.setContentDispositionFormData("attachment", filename);
        return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
    }
}
