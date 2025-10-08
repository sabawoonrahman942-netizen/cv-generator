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
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;

import java.io.FileNotFoundException;
import java.io.IOException;

public class CVGenerator {

    public static void main(String[] args) {
        String dest = "CV_Output.pdf";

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

        document.setMargins(40, 50, 40, 50);

        PdfFont bold = PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD);
        PdfFont regular = PdfFontFactory.createFont(StandardFonts.HELVETICA);

        // CV Başlığı
        Paragraph title = new Paragraph("CV")
                .setFont(bold)
                .setFontSize(28)
                .setMarginBottom(10);
        document.add(title);

        // Profil Fotoğrafı (Sağ üst köşe için)
        // NOT: Kendi fotoğraf yolunuzu buraya ekleyin
        try {
            Image img = new Image(ImageDataFactory.create("path/to/your/photo.jpg"));
            img.setFixedPosition(420, 650);
            img.scaleToFit(120, 120);
            document.add(img);
        } catch (Exception e) {
            System.out.println("Fotoğraf eklenemedi. Lütfen 'path/to/your/photo.jpg' yolunu güncelleyin.");
        }

        // Personal Data Bölümü
        addSectionTitle(document, "Personal data", bold);

        addPersonalDataRow(document, "Name", "Firstname Lastname", bold, regular);
        addPersonalDataRow(document, "Birthday", "5th January 1982 in London", bold, regular);
        addPersonalDataRow(document, "Address", "1 Kennington Rd\nLondon, SE11 6HR", bold, regular);
        addPersonalDataRow(document, "Phone", "+44 20 1111 1111", bold, regular);
        addPersonalDataRow(document, "Email", "firstname@lastname.co.uk", bold, regular);

        document.add(new Paragraph("\n"));

        // Career Bölümü
        addSectionTitle(document, "Career", bold);

        addCareerEntry(document, "seit 11/2016", "Another Challenge Ltd.", "Team assistant",
                "• Overview of key responsibilities\n• Skills, experience and achievements", bold, regular);

        addCareerEntry(document, "05/2014 - 10/2016", "Second Step PLC", "Personal assistant",
                "• Overview of key responsibilities", bold, regular);

        addCareerEntry(document, "01/2012 - 02/2014", "First and One Ltd.", "Intern in marketing",
                "• Overview of key responsibilities", bold, regular);

        document.add(new Paragraph("\n"));

        // Education Bölümü
        addSectionTitle(document, "Education", bold);

        addEducationEntry(document, "10/2007 - 10/2011", "London School of Economics", "BSc Management",
                "• Emphasis in Marketing and Management", bold, regular);

        addEducationEntry(document, "09/2004 - 07/2007", "Example Company Limited", "Apprenticeship as office clerk",
                "• Scope of training, experience and achievements", bold, regular);

        document.add(new Paragraph("\n"));

        // Skills and Interests Bölümü
        addSectionTitle(document, "Skills and Interests", bold);

        addSkillRow(document, "Language skills", "English: native speaker\nSpanish: fluent", bold, regular);
        addSkillRow(document, "Computer skills", "Working knowledge: MS Office\nBasic knowledge: Adobe Photoshop", bold, regular);
        addSkillRow(document, "Interests", "Reading, Sports (Football) and Running), Travelling", bold, regular);

        document.close();
    }

    private void addSectionTitle(Document document, String title, PdfFont font) {
        Paragraph section = new Paragraph(title)
                .setFont(font)
                .setFontSize(16)
                .setMarginTop(5)
                .setMarginBottom(10);
        document.add(section);
    }

    private void addPersonalDataRow(Document document, String label, String value, PdfFont boldFont, PdfFont regularFont) {
        Paragraph p = new Paragraph()
                .setMarginBottom(5)
                .setFixedLeading(14);

        Text labelText = new Text(label + "\t\t\t")
                .setFont(regularFont)
                .setFontSize(11);

        Text valueText = new Text(value)
                .setFont(regularFont)
                .setFontSize(11);

        p.add(labelText).add(valueText);
        document.add(p);
    }

    private void addCareerEntry(Document document, String dates, String company, String position,
                                String details, PdfFont boldFont, PdfFont regularFont) {
        Paragraph datesPara = new Paragraph(dates)
                .setFont(regularFont)
                .setFontSize(11)
                .setMarginBottom(2);
        document.add(datesPara);

        Paragraph companyPara = new Paragraph(company)
                .setFont(boldFont)
                .setFontSize(11)
                .setMarginBottom(2);
        document.add(companyPara);

        Paragraph positionPara = new Paragraph(position)
                .setFont(regularFont)
                .setFontSize(11)
                .setMarginBottom(2);
        document.add(positionPara);

        Paragraph detailsPara = new Paragraph(details)
                .setFont(regularFont)
                .setFontSize(10)
                .setFontColor(ColorConstants.DARK_GRAY)
                .setMarginBottom(10);
        document.add(detailsPara);
    }

    private void addEducationEntry(Document document, String dates, String institution, String degree,
                                   String details, PdfFont boldFont, PdfFont regularFont) {
        Paragraph datesPara = new Paragraph(dates)
                .setFont(regularFont)
                .setFontSize(11)
                .setMarginBottom(2);
        document.add(datesPara);

        Paragraph institutionPara = new Paragraph(institution)
                .setFont(boldFont)
                .setFontSize(11)
                .setMarginBottom(2);
        document.add(institutionPara);

        Paragraph degreePara = new Paragraph(degree)
                .setFont(regularFont)
                .setFontSize(11)
                .setMarginBottom(2);
        document.add(degreePara);

        Paragraph detailsPara = new Paragraph(details)
                .setFont(regularFont)
                .setFontSize(10)
                .setFontColor(ColorConstants.DARK_GRAY)
                .setMarginBottom(10);
        document.add(detailsPara);
    }

    private void addSkillRow(Document document, String label, String value, PdfFont boldFont, PdfFont regularFont) {
        Paragraph p = new Paragraph()
                .setMarginBottom(8)
                .setFixedLeading(14);

        Text labelText = new Text(label + "\t\t\t")
                .setFont(regularFont)
                .setFontSize(11);

        Text valueText = new Text(value)
                .setFont(regularFont)
                .setFontSize(11);

        p.add(labelText).add(valueText);
        document.add(p);
    }
}