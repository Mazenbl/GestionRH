package com.test.firstdemo.service;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.test.firstdemo.entity.Employer;
import com.test.firstdemo.repository.EmployerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.stream.Stream;


import java.io.OutputStream;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PdfExportService {

    private final EmployerRepository employerRepository;

    public void exportAllEmployesToPdf(OutputStream outputStream) {
        try {
            Document document = new Document(PageSize.A4);
            PdfWriter.getInstance(document, outputStream);
            document.open();

            Font fontTitle = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, BaseColor.BLACK);
            Paragraph title = new Paragraph("Liste du Personnel", fontTitle);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);
            document.add(Chunk.NEWLINE);

            PdfPTable table = new PdfPTable(6); // nombre de colonnes
            table.setWidthPercentage(100);
            table.setWidths(new int[]{2, 3, 3, 3, 3, 3});

            addTableHeader(table);
            addRows(table, employerRepository.findAll());

            document.add(table);
            document.close();
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la génération du PDF", e);
        }
    }

    private void addTableHeader(PdfPTable table) {
        Stream.of("Matricule", "Nom", "Prénom", "Poste", "Date Naissance", "CIN")
                .forEach(columnTitle -> {
                    PdfPCell header = new PdfPCell();
                    header.setPhrase(new Phrase(columnTitle));
                    table.addCell(header);
                });
    }

    private void addRows(PdfPTable table, List<Employer> employes) {
        for (Employer emp : employes) {
            table.addCell(emp.getMatricule());
            table.addCell(emp.getNom());
            table.addCell(emp.getPrenom());
            table.addCell(emp.getPoste());
            table.addCell(emp.getDateNaissance() != null ? emp.getDateNaissance().toString() : "");
            table.addCell(emp.getNumeroCin());
        }
    }
    public void exportFicheEmployeToPdf(Long id, OutputStream outputStream) {
        try {
            Employer emp = employerRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Employé introuvable"));

            Document document = new Document(PageSize.A4);
            PdfWriter.getInstance(document, outputStream);
            document.open();

            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, BaseColor.BLACK);
            Font labelFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.DARK_GRAY);
            Font valueFont = FontFactory.getFont(FontFactory.HELVETICA, 12, BaseColor.BLACK);

            // Titre centré
            Paragraph title = new Paragraph("FICHE DE PERSONNEL", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(20f);
            document.add(title);

            // Ajouter chaque champ individuellement
            document.add(createLine("Nom complet", emp.getNom() + " " + emp.getPrenom(), labelFont, valueFont));
            document.add(createLine("Matricule", emp.getMatricule(), labelFont, valueFont));
            document.add(createLine("Poste", emp.getPoste(), labelFont, valueFont));
            document.add(createLine("Date de naissance", emp.getDateNaissance() != null ? emp.getDateNaissance().toString() : "", labelFont, valueFont));
            document.add(createLine("Lieu de naissance", emp.getLieuNaissance(), labelFont, valueFont));
            document.add(createLine("CIN", emp.getNumeroCin(), labelFont, valueFont));
            document.add(createLine("Date Embauche", emp.getDateEmbauche() != null ? emp.getDateEmbauche().toString() : "", labelFont, valueFont));
            document.add(createLine("Date Fin Contrat", emp.getDateFin() != null ? emp.getDateFin().toString() : "", labelFont, valueFont));

            document.close();
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la génération de la fiche employé", e);
        }
    }

    private Paragraph createLine(String label, String value, Font labelFont, Font valueFont) {
        Chunk labelChunk = new Chunk(label + " : ", labelFont);
        Chunk valueChunk = new Chunk(value != null ? value : "", valueFont);
        Paragraph line = new Paragraph();
        line.add(labelChunk);
        line.add(valueChunk);
        line.setSpacingAfter(8f);
        return line;
    }

}
