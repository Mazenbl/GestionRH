package com.test.firstdemo.service;

import com.itextpdf.io.font.PdfEncodings;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.test.firstdemo.dtos.VirementResponse;
import com.test.firstdemo.entity.Employer;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.format.DateTimeFormatter;
import java.util.List;
import static org.hibernate.sql.results.LoadingLogger.LOGGER;

@Service
public class PdfService {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final String DESKTOP_PATH = "C:\\Users\\mouaf\\OneDrive\\Bureau\\badge";



    public byte[] generateEmployeeProfile(Employer employer) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(baos);
        PdfDocument pdf = new PdfDocument(writer);
        Document document = new Document(pdf);

        PdfFont font = PdfFontFactory.createFont("src/main/resources/fonts/Amiri-Regular.ttf", PdfEncodings.IDENTITY_H, PdfFontFactory.EmbeddingStrategy.PREFER_EMBEDDED);

        document.add(new Paragraph("فيشة الموظف / Fiche de Personnel")
                .setFont(font)
                .setFontSize(16)
                .setBold());
        document.add(new Paragraph("رقم التسجيل / Matricule: " + employer.getMatricule()).setFont(font));
        document.add(new Paragraph("الاسم / Nom: " + employer.getNom()).setFont(font));
        document.add(new Paragraph("الاسم بالعربية / Nom Arabe: " + (employer.getNomAr() != null ? employer.getNomAr() : "N/A")).setFont(font));
        document.add(new Paragraph("اللقب / Prénom: " + employer.getPrenom()).setFont(font));
        document.add(new Paragraph("اللقب بالعربية / Prénom Arabe: " + (employer.getPrenomAr() != null ? employer.getPrenomAr() : "N/A")).setFont(font));
        document.add(new Paragraph("المنصب / Poste: " + employer.getPoste()).setFont(font));
        document.add(new Paragraph("المنصب بالعربية / Poste Arabe: " + (employer.getPosteAr() != null ? employer.getPosteAr() : "N/A")).setFont(font));
        document.add(new Paragraph("تاريخ الميلاد / Date de Naissance: " + employer.getDateNaissance()).setFont(font));
        document.add(new Paragraph("مكان الميلاد / Lieu de Naissance: " + employer.getLieuNaissance()).setFont(font));
        document.add(new Paragraph("رقم بطاقة التعريف / Numéro CIN: " + employer.getNumeroCin()).setFont(font));
        document.add(new Paragraph("تاريخ التوظيف / Date d'Embauche: " + employer.getDateEmbauche()).setFont(font));
        document.add(new Paragraph("تاريخ الانتهاء / Date de Fin: " + (employer.getDateFin() != null ? employer.getDateFin() : "N/A")).setFont(font));

        document.close();
        return baos.toByteArray();
    }

    public byte[] generateSivpContract(Employer employer) throws IOException, InterruptedException {
        String companyName = "Your Company Name";
        String companyAddress = "Your Company Address";
        String contractDuration = "سنة واحدة / One year";


        String latexContent = """
                \\documentclass[a4paper,12pt]{article}
                \\usepackage{geometry}
                \\geometry{a4paper, margin=1in}
                \\usepackage{fontspec}
                \\usepackage{polyglossia}
                \\usepackage{setspace}
                \\usepackage{bidi}
                \\setmainlanguage{arabic}
                \\setotherlanguage{french}
                \\setmainfont{Amiri}[Script=Arabic,RawFeature={+rlig,+calt}]
                \\newfontfamily\\arabicfont{Amiri}[Script=Arabic,RawFeature={+rlig,+calt}]
                \\newfontfamily\\frenchfont{DejaVu Sans}
                \\onehalfspacing
                \\setdefaultlanguage{arabic}
                \\begin{document}
                \\setRTL
                \\begin{center}
                    {\\LARGE \\textbf{\\textarabic{عقد التدريب المهني} / \\textfrench{Contrat CIVP}}}
                \\end{center}
                \\vspace{1cm}
                
                \\section*{\\textarabic{بين الموقّعين أسفله} / \\textfrench{Entre les soussignés}}
                \\begin{Arabic}
                    \\textarabic{الشركة}: %s \\\\
                    \\textarabic{العنوان}: %s \\\\
                \\end{Arabic}
                \\begin{french}
                    \\textfrench{Entreprise}: %s \\\\
                    \\textfrench{Adresse}: %s \\\\
                \\end{french}
                \\vspace{0.5cm}
                
                \\begin{Arabic}
                    \\textarabic{والموظف}: \\\\
                    \\textarabic{رقم التسجيل}: %s \\\\
                    \\textarabic{الاسم الكامل}: %s \\\\
                    \\textarabic{رقم بطاقة التعريف}: %s \\\\
                    \\textarabic{تاريخ الميلاد}: %s \\\\
                    \\textarabic{المنصب}: %s \\\\
                    \\textarabic{تاريخ التوظيف}: %s \\\\
                \\end{Arabic}
                \\begin{french}
                    \\textfrench{Et l'employé}: \\\\
                    \\textfrench{Matricule}: %s \\\\
                    \\textfrench{Nom complet}: %s \\\\
                    \\textfrench{Numéro CIN}: %s \\\\
                    \\textfrench{Date de naissance}: %s \\\\
                    \\textfrench{Poste}: %s \\\\
                    \\textfrench{Date d'embauche}: %s \\\\
                \\end{french}
                \\vspace{1cm}
                
                \\section*{\\textarabic{الفصل الأول: موضوع العقد} / \\textfrench{Article 1: Objet du contrat}}
                \\begin{Arabic}
                    \\textarabic{يهدف هذا العقد إلى تنظيم التدريب المهني للموظف في إطار برنامج التدريب المهني (CIVP) وفقًا للتشريعات التونسية.}
                \\end{Arabic}
                \\begin{french}
                    \\textfrench{Ce contrat vise à organiser la formation professionnelle de l'employé dans le cadre du programme CIVP conformément à la législation tunisienne.}
                \\end{french}
                
                \\section*{\\textarabic{الفصل الثاني: مدة العقد} / \\textfrench{Article 2: Durée du contrat}}
                \\begin{Arabic}
                    \\textarabic{مدة العقد}: %s \\textarabic{من تاريخ التوظيف.}
                \\end{Arabic}
                \\begin{french}
                    \\textfrench{Durée du contrat}: %s \\textfrench{à partir de la date d'embauche.}
                \\end{french}
                
                \\section*{\\textarabic{الفصل الثالث: التزامات الأطراف} / \\textfrench{Article 3: Obligations des parties}}
                \\begin{Arabic}
                    \\textarabic{يلتزم الطرف الأول (الشركة) بتوفير التدريب المناسب والموارد اللازمة لتطوير مهارات الموظف.} \\\\
                    \\textarabic{يلتزم الطرف الثاني (الموظف) بالامتثال لتعليمات الشركة وإتمام التدريب بجدية.}
                \\end{Arabic}
                \\begin{french}
                    \\setlength{\\parindent}{0pt}
                    \\parbox{0.9\\textwidth}{
                        \\textfrench{La première partie (l'entreprise) s'engage à fournir une formation adéquate et les ressources nécessaires au développement des compétences de l'employé.} \\\\
                        \\textfrench{La seconde partie (l'employé) s'engage à respecter les instructions de l'entreprise et à suivre la formation avec sérieux.}
                    }
                \\end{french}
                
                \\section*{\\textarabic{الفصل الرابع: القوانين المعمول بها} / \\textfrench{Article 4: Lois applicables}}
                \\begin{Arabic}
                    \\textarabic{يخضع هذا العقد للقوانين التونسية المتعلقة بعقود التدريب المهني (CIVP).}
                \\end{Arabic}
                \\begin{french}
                    \\textfrench{Ce contrat est soumis aux lois tunisiennes relatives aux contrats CIVP.}
                \\end{french}
                
                \\vspace{1cm}
                \\begin{center}
                    \\textbf{\\textarabic{التوقيعات} / \\textfrench{Signatures}} \\\\
                    \\textarabic{الشركة} / \\textfrench{Entreprise}: \\underline{\\hspace{3cm}} \\\\
                    \\textarabic{الموظف} / \\textfrench{Employé}: \\underline{\\hspace{3cm}}
                \\end{center}
                \\end{document}
                """;


        // Log input data for debugging
        String fullNameAr = (employer.getNomAr() != null && employer.getPrenomAr() != null)
                ? employer.getNomAr() + " " + employer.getPrenomAr()
                : employer.getNom() + " " + employer.getPrenom();
        String fullNameFr = employer.getNom() + " " + employer.getPrenom();
        String poste = employer.getPosteAr() != null ? employer.getPosteAr() : employer.getPoste();
        String dateNaissance = employer.getDateNaissance() != null ? employer.getDateNaissance().format(DATE_FORMATTER) : "N/A";
        String dateEmbauche = employer.getDateEmbauche() != null ? employer.getDateEmbauche().format(DATE_FORMATTER) : "N/A";

        LOGGER.info("Input data for LaTeX formatting - ID: {}, CompanyName: {}, CompanyAddress: {}, Matricule: {}, FullNameAr: {}, FullNameFr: {}, NumeroCin: {}, DateNaissance: {}, Poste: {}, DateEmbauche: {}, ContractDuration: {}"
        );

        LOGGER.info("Formatting LaTeX content for ID: " + employer.getId());
        latexContent = String.format(latexContent,
                companyName, // 1: الشركة
                companyAddress, // 2: العنوان
                companyName, // 3: Entreprise
                companyAddress, // 4: Adresse
                employer.getMatricule(), // 5: رقم التسجيل
                fullNameAr, // 6: الاسم الكامل
                employer.getNumeroCin(), // 7: رقم بطاقة التعريف
                dateNaissance, // 8: تاريخ الميلاد
                poste, // 9: المنصب
                dateEmbauche, // 10: تاريخ التوظيف
                employer.getMatricule(), // 11: Matricule
                fullNameFr, // 12: Nom complet
                employer.getNumeroCin(), // 13: Numéro CIN
                dateNaissance, // 14: Date de naissance
                poste, // 15: Poste
                dateEmbauche, // 16: Date d'embauche
                contractDuration, // 17: مدة العقد (Arabic)
                contractDuration // 18: Durée du contrat (French)
        );
        LOGGER.info("LaTeX content formatted successfully");


        // Compile LaTeX to PDF using xelatexfon
        File desktopDir = new File(DESKTOP_PATH);
        if (!desktopDir.exists() || !desktopDir.isDirectory()) {
            LOGGER.warn("Desktop directory does not exist: " + DESKTOP_PATH);
            throw new IOException("Desktop directory does not exist: " + DESKTOP_PATH);
        }
        File texFile = new File(desktopDir, "sivp_contract_" + employer.getId() + ".tex");
        File pdfFile = new File(desktopDir, "sivp_contract_" + employer.getId() + ".pdf");

        try {
            LOGGER.info("Writing LaTeX file: " + texFile.getAbsolutePath());
            Files.writeString(texFile.toPath(), latexContent, StandardCharsets.UTF_8);

            LOGGER.info("Starting XeLaTeX compilation");
            ProcessBuilder pb = new ProcessBuilder("latexmk", "-xelatex", "-quiet", texFile.getName());
            pb.directory(desktopDir);
            Process process = pb.start();
            int exitCode = process.waitFor();
            LOGGER.info("XeLaTeX compilation finished with exit code: " + exitCode);

            if (exitCode != 0) {
                throw new IOException("XeLaTeX compilation failed with exit code: " + exitCode);
            }

            if (!pdfFile.exists()) {
                throw new IOException("PDF file not generated: " + pdfFile.getAbsolutePath());
            }

            LOGGER.info("Reading PDF file: " + pdfFile.getAbsolutePath());
            byte[] pdfBytes = Files.readAllBytes(pdfFile.toPath());
            LOGGER.info("PDF generated, size: " + pdfBytes.length + " bytes");
            return pdfBytes;
        } catch (Exception e) {
            LOGGER.warn("Error generating SIVP contract: " + e.getMessage());
            throw e;
        } finally {
            // Clean up temporary files
            for (String ext : new String[]{".tex", ".pdf", ".aux",".log", ".out", ".fls", ".fdb_latexmk", ".xdv"}) {
                File file = new File(desktopDir, "sivp_contract_" + employer.getId() + ext);
                if (file.exists()) {
                    file.delete();
                    LOGGER.info("Deleted temp file: " + file.getAbsolutePath());
                }
            }
        }
    }
//////////////Virement Ordre////////////////////
    public byte[] generateVirementOrder(List<VirementResponse> virements) throws Exception {
        if (virements == null || virements.isEmpty()) {
            LOGGER.warn("No virement data provided for Ordre de Virement");
            throw new IllegalArgumentException("Virement list cannot be null or empty");
        }

        // Validate DTOs
        for (VirementResponse v : virements) {
            if (v.date() == null || v.beneficaire() == null || v.rib() == null || v.montant() <= 0) {
                LOGGER.warn("Invalid virement data: id={}, date={}, beneficaire={}, rib={}, montant={}"
                );
                throw new IllegalArgumentException("Virement data is invalid: ID=" + v.id());
            }

            // Vérifier que le RIB commence par "TN" et est suivi de 22 chiffres
            if (!v.rib().matches("^TN\\d{22}$")) {
                LOGGER.warn("Invali d RIB format for virement ID={}: rib={}");
                throw new IllegalArgumentException("Compte (RIB) must start with 'TN' and be followed by 22 digits (total 24 chars)");
            }
        }

        // Hardcoded client details (replace with database query if needed)
        String clientNomPrenom = "Mazen Client";
        String clientAdresse = "123 Rue Example, Tunis";
        String clientRib = "12345678901234567890";

        String latexContent = """
                \\documentclass[a4paper,12pt]{article}
                \\usepackage{geometry}
                \\geometry{a4paper, margin=1in}
                \\usepackage{fontspec}
                \\usepackage{polyglossia}
                \\usepackage{setspace}
                \\usepackage{longtable}
                \\usepackage{array}
                \\setmainlanguage{french}
                \\setmainfont{DejaVu Sans}
                \\onehalfspacing
                \\begin{document}
                \\begin{center}
                    {\\LARGE \\textbf{ORDRE DE VIREMENT SIMPLE ET MULTIPLE}}
                \\end{center}
                \\vspace{1cm}
                
                \\section*{CLIENT DONNEUR D'ORDRE}
                \\begin{flushleft}
                    \\textbf{Nom et Prénom}: %s \\\\
                    \\textbf{Adresse}: %s \\\\
                    \\textbf{Numéro de compte (RIB)}: %s
                \\end{flushleft}
                \\vspace{1cm}
                
                \\section*{DÉTAILS DU VIREMENT}
                \\begin{longtable}{|p{4cm}|p{7cm}|p{3cm}|}
                    \\hline
                    \\textbf{Bénéficiaire} & \\textbf{Compte} & \\textbf{Montant (TND)} \\\\
                    \\hline
                    %s
                    \\hline
                \\end{longtable}
                \\vspace{1cm}
                
                \\begin{flushleft}
                    \\textbf{Date}: %s
                \\end{flushleft}
                
                \\vspace{1cm}
                \\begin{center}
                    \\textbf{Signature} \\\\
                    \\underline{\\hspace{5cm}}
                \\end{center}
                \\end{document}
                """;

        // Format table rows
        StringBuilder tableRows = new StringBuilder();
        String date = "N/A";
        for (VirementResponse v : virements) {
            String beneficaire = v.beneficaire() != null ? v.beneficaire() : "N/A";
            String rib = v.rib() != null ? formatRib(v.rib()) : "N/A";
            double montant = v.montant();
            tableRows.append(String.format("%s & %s & %,.3f \\\\\n",
                    escapeLatex(beneficaire), escapeLatex(rib), montant));
            if (v.date() != null) {
                date = v.date().format(DATE_FORMATTER);
            }
        }

        LOGGER.info("Input data for LaTeX formatting - ClientNomPrenom: {}, ClientAdresse: {}, ClientRib: {}, Virements: {}, Date: {}"
        );

        LOGGER.info("Formatting LaTeX content for Virement ID: {}"+ virements.get(0).id());
        latexContent = String.format(latexContent,
                escapeLatex(clientNomPrenom),
                escapeLatex(clientAdresse),
                formatRib(clientRib),
                tableRows.toString(),
                date);
        LOGGER.info("LaTeX content formatted successfully");

        // Compile LaTeX to PDF
        File desktopDir = new File(DESKTOP_PATH);
        if (!desktopDir.exists() || !desktopDir.isDirectory()) {
            LOGGER.warn("Desktop directory does not exist: {}"+ DESKTOP_PATH);
            throw new IOException("Desktop directory does not exist: " + DESKTOP_PATH);
        }
        String fileId = virements.size() == 1 ? String.valueOf(virements.get(0).id()) : "multiple";
        File texFile = new File(desktopDir, "virement_order_" + fileId + ".tex");
        File pdfFile = new File(desktopDir, "virement_order_" + fileId + ".pdf");

        try {
            LOGGER.info("Writing LaTeX file: {}"+ texFile.getAbsolutePath());
            Files.writeString(texFile.toPath(), latexContent, StandardCharsets.UTF_8);

            LOGGER.info("Starting XeLaTeX compilation");
            ProcessBuilder pb = new ProcessBuilder("latexmk", "-xelatex", "-quiet", texFile.getName());
            pb.directory(desktopDir);
            pb.redirectErrorStream(true);
            Process process = pb.start();
            String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
            int exitCode = process.waitFor();
            LOGGER.info("XeLaTeX compilation finished with exit code: {}"+exitCode);
            if (!output.isEmpty()) {
                LOGGER.info("XeLaTeX output: {}"+ output);
            }

            if (exitCode != 0) {
                throw new IOException("XeLaTeX compilation failed with exit code: " + exitCode + "\nOutput: " + output);
            }

            if (!pdfFile.exists()) {
                throw new IOException("PDF file not generated: " + pdfFile.getAbsolutePath());
            }

            LOGGER.info("Reading PDF file: {}"+ pdfFile.getAbsolutePath());
            byte[] pdfBytes = Files.readAllBytes(pdfFile.toPath());
            LOGGER.info("PDF generated, size: {} bytes"+ pdfBytes.length);
            return pdfBytes;
        } catch (Exception e) {
            LOGGER.error("Error generating Ordre de Virement: {}", e.getMessage(), e);
            throw e;
        } finally {
            // Comment out for debugging to keep .tex files
            for (String ext : new String[]{".tex", ".pdf", ".aux", ".log", ".out", ".fls", ".fdb_latexmk", ".xdv"}) {
                File file = new File(desktopDir, "virement_order_" + fileId + ext);
                if (file.exists()) {
                    file.delete();
                    LOGGER.info("Deleted temp file: {}"+ file.getAbsolutePath());
                }
            }
        }
    }

    private String formatRib(String rib) {
        if (rib == null || !rib.matches("\\d{20}")) return rib != null ? rib : "N/A";
        return rib.replaceAll("(\\d{5})(\\d{5})(\\d{5})(\\d{5})", "$1 $2 $3 $4");
    }

    private String escapeLatex(String text) {
        if (text == null) return "N/A";
        return text.replace("&", "\\&")
                .replace("%", "\\%")
                .replace("$", "\\$")
                .replace("#", "\\#")
                .replace("_", "\\_")
                .replace("{", "\\{")
                .replace("}", "\\}")
                .replace("~", "\\textasciitilde")
                .replace("^", "\\textasciicircum")
                .replace("\\", "\\textbackslash");
    }
}
