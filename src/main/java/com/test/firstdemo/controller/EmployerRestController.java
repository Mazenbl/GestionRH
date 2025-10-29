package com.test.firstdemo.controller;

import com.test.firstdemo.dtos.CreateEmployeRequest;
import com.test.firstdemo.dtos.UpdateEmployeRequest;
import com.test.firstdemo.dtos.EmployerResponse;
import com.test.firstdemo.service.IEmployerService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.test.firstdemo.service.PdfExportService;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/employer")
@CrossOrigin(origins = "http://localhost:4200", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})


public class EmployerRestController {

    private final IEmployerService employerService;
    private final PdfExportService pdfExportService;

    public EmployerRestController(IEmployerService employerService,PdfExportService pdfExportService) {
        this.employerService = employerService;
        this.pdfExportService = pdfExportService;
    }

    @PostMapping
    public ResponseEntity<EmployerResponse> create(@Valid @RequestBody CreateEmployeRequest request) {
        EmployerResponse response = employerService.create(request);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployerResponse> update(@PathVariable Long id, @RequestBody UpdateEmployeRequest request) {
        EmployerResponse response = employerService.update(id, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployerResponse> getById(@PathVariable Long id) {
        EmployerResponse response = employerService.getById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<EmployerResponse>> getAll() {
        List<EmployerResponse> employes = employerService.getAll();
        return ResponseEntity.ok(employes);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        employerService.delete(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/export/pdf")
    public void exportToPdf(HttpServletResponse response) throws IOException {
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=employes.pdf");

        pdfExportService.exportAllEmployesToPdf(response.getOutputStream());
    }
    @GetMapping("/{id}/fiche-pdf")
    public void exportFicheEmploye(@PathVariable Long id, HttpServletResponse response) throws Exception {
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=fiche_employe_" + id + ".pdf");
        pdfExportService.exportFicheEmployeToPdf(id, response.getOutputStream());
    }
    @GetMapping("/{id}/sivp")
    public ResponseEntity<byte[]> downloadSivpContract(@PathVariable Long id) throws IOException, InterruptedException {
        byte[] pdfBytes = employerService.generateSivpContract(id);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "sivp_contract_" + id + ".pdf");
        return ResponseEntity.ok()
                .headers(headers)
                .body(pdfBytes);
    }

}
