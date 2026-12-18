package com.example.cvgenerator;

import com.itextpdf.io.font.constants.StandardFonts;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Text;

import java.io.IOException;

public class CVGenerator {

    public static void main(String[] args) {
        String dest = args.length > 0 ? args[0] : "CV_Output.pdf";

        try {
            new CVGenerator().createPdf(dest);
            System.out.println("CV başarıyla oluşturuldu: " + dest);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void createPdf(String dest) throws IOException {
        PdfWriter writer = new PdfWriter(dest);
        PdfDocument pdf = new PdfDocument(writer);
        Document document = new Document(pdf, PageSize.A4);

        document.setMargins(30, 40, 30, 40);

        PdfFont bold = PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD);
        PdfFont regular = PdfFontFactory.createFont(StandardFonts.HELVETICA);

        // Kurgusal örnek: gerçek kişisel veriler kaynak koduna eklenmemelidir.
        Paragraph title = new Paragraph("Sample CV")
                .setFont(bold)
                .setFontSize(22)
                .setMarginBottom(5);
        document.add(title);

        // İsteğe bağlı fotoğraf: yerel yol ortam değişkeninden okunur.
        String photoPath = System.getenv("CV_PHOTO_PATH");
        if (photoPath != null && !photoPath.trim().isEmpty()) {
            try {
                Image img = new Image(ImageDataFactory.create(photoPath));
                img.setFixedPosition(450, 720);
                img.scaleToFit(90, 90);
                document.add(img);
            } catch (Exception e) {
                System.out.println("Optional profile photo could not be loaded.");
            }
        }

        addSectionTitle(document, "Personal Data", bold);
        addPersonalDataRow(document, "Name", "Sample Candidate", bold, regular);
        addPersonalDataRow(document, "Birthday", "Not provided", bold, regular);
        addPersonalDataRow(document, "Address", "Not provided", bold, regular);
        addPersonalDataRow(document, "Phone", "Not provided", bold, regular);
        addPersonalDataRow(document, "Email", "candidate@example.invalid", bold, regular);

        document.add(new Paragraph().setMarginBottom(3));

        addSectionTitle(document, "Career (Sample)", bold);
        addCareerEntry(document, "2024 - Present", "Example Organization", "Software Developer",
                "Demonstration entry: development, testing, and documentation.", bold, regular);
        addCareerEntry(document, "2023 - 2024", "Example Studio", "Project Intern",
                "Demonstration entry: basic application maintenance.", bold, regular);
        addCareerEntry(document, "2022 - 2023", "Example Team", "Project Contributor",
                "Demonstration entry: version control and teamwork.", bold, regular);

        document.add(new Paragraph().setMarginBottom(3));

        addSectionTitle(document, "Education (Sample)", bold);
        addEducationEntry(document, "2021 - 2025", "Example University", "Software Engineering",
                "Illustrative degree information.", bold, regular);
        addEducationEntry(document, "2017 - 2021", "Example School", "Secondary Education",
                "Illustrative education information.", bold, regular);

        document.add(new Paragraph().setMarginBottom(3));

        addSectionTitle(document, "Skills and Interests (Sample)", bold);
        addSkillRow(document, "Languages", "Example: English, Turkish", bold, regular);
        addSkillRow(document, "Technical", "Example: Java, Git, SQL", bold, regular);
        addSkillRow(document, "Interests", "Example: software development and learning", bold, regular);

        document.close();
    }

    private void addSectionTitle(Document document, String title, PdfFont font) {
        Paragraph section = new Paragraph(title)
                .setFont(font)
                .setFontSize(11)
                .setMarginTop(2)
                .setMarginBottom(4);
        document.add(section);
    }

    private void addPersonalDataRow(Document document, String label, String value, PdfFont boldFont, PdfFont regularFont) {
        Paragraph p = new Paragraph()
                .setMarginBottom(2)
                .setFixedLeading(10);

        Text labelText = new Text(label + "\t\t\t")
                .setFont(regularFont)
                .setFontSize(9);

        Text valueText = new Text(value)
                .setFont(regularFont)
                .setFontSize(9);

        p.add(labelText).add(valueText);
        document.add(p);
    }

    private void addCareerEntry(Document document, String dates, String company, String position,
                                String details, PdfFont boldFont, PdfFont regularFont) {
        Paragraph datesPara = new Paragraph(dates)
                .setFont(regularFont)
                .setFontSize(9)
                .setMarginBottom(0.5f);
        document.add(datesPara);

        Paragraph companyPara = new Paragraph(company)
                .setFont(boldFont)
                .setFontSize(9)
                .setMarginBottom(0.5f);
        document.add(companyPara);

        Paragraph positionPara = new Paragraph(position)
                .setFont(regularFont)
                .setFontSize(9)
                .setMarginBottom(0.5f);
        document.add(positionPara);

        Paragraph detailsPara = new Paragraph(details)
                .setFont(regularFont)
                .setFontSize(8)
                .setFontColor(ColorConstants.DARK_GRAY)
                .setMarginBottom(4);
        document.add(detailsPara);
    }

    private void addEducationEntry(Document document, String dates, String institution, String degree,
                                   String details, PdfFont boldFont, PdfFont regularFont) {
        Paragraph datesPara = new Paragraph(dates)
                .setFont(regularFont)
                .setFontSize(9)
                .setMarginBottom(0.5f);
        document.add(datesPara);

        Paragraph institutionPara = new Paragraph(institution)
                .setFont(boldFont)
                .setFontSize(9)
                .setMarginBottom(0.5f);
        document.add(institutionPara);

        Paragraph degreePara = new Paragraph(degree)
                .setFont(regularFont)
                .setFontSize(9)
                .setMarginBottom(0.5f);
        document.add(degreePara);

        Paragraph detailsPara = new Paragraph(details)
                .setFont(regularFont)
                .setFontSize(8)
                .setFontColor(ColorConstants.DARK_GRAY)
                .setMarginBottom(4);
        document.add(detailsPara);
    }

    private void addSkillRow(Document document, String label, String value, PdfFont boldFont, PdfFont regularFont) {
        Paragraph p = new Paragraph()
                .setMarginBottom(3)
                .setFixedLeading(10);

        Text labelText = new Text(label + "\t\t\t")
                .setFont(regularFont)
                .setFontSize(9);

        Text valueText = new Text(value)
                .setFont(regularFont)
                .setFontSize(9);

        p.add(labelText).add(valueText);
        document.add(p);
    }
}
