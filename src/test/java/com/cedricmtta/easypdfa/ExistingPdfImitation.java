package com.cedricmtta.easypdfa;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.junit.jupiter.api.Test;

import java.io.IOException;

public class ExistingPdfImitation {

    public class PdfUtil {

        public static void drawText(
                PDPageContentStream c,
                String text,
                float x,
                float y,
                PDFont font,
                float size) throws IOException {

            c.beginText();
            c.setFont(font, size);
            c.newLineAtOffset(x, y);
            c.showText(text);
            c.endText();
        }

        public static void drawCenteredText(
                PDPageContentStream c,
                String text,
                float centerX,
                float y,
                PDFont font,
                float size) throws IOException {

            float textWidth = font.getStringWidth(text) / 1000 * size;
            drawText(c, text, centerX - textWidth / 2, y, font, size);
        }
    }


    @Test
    void playground() {
        try (PDDocument doc = new PDDocument()) {

            PDPage page = new PDPage();
            doc.addPage(page);
            PDType1Font helveticaFont = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
            PDType1Font helveticaBoldFont = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);

            try (PDPageContentStream c = new PDPageContentStream(doc, page)) {

                float pageWidth = page.getMediaBox().getWidth();

                // Top right block
                PdfUtil.drawText(c, "Registre de Commerce et des Sociétés", 50, 800, helveticaFont, 10);
                PdfUtil.drawText(c, "Numéro RCS : C24", 50, 785, helveticaFont, 10);
                PdfUtil.drawText(c, "Référence de dépôt : L260009789", 50, 770, helveticaFont, 10);
                PdfUtil.drawText(c, "Déposé le 09/01/2026", 50, 755, helveticaFont, 10);

                // Header centered
                PdfUtil.drawCenteredText(
                        c,
                        "LUXEMBOURG BUSINESS REGISTERS",
                        pageWidth / 2,
                        720,
                        helveticaBoldFont,
                        12
                );

                PdfUtil.drawCenteredText(
                        c,
                        "Groupement d'intérêt économique",
                        pageWidth / 2,
                        705,
                        helveticaFont,
                        11
                );

                PdfUtil.drawCenteredText(
                        c,
                        "31, Avenue de la Gare, L - 1611 Luxembourg",
                        pageWidth / 2,
                        690,
                        helveticaFont,
                        10
                );

                // Form title
                PdfUtil.drawCenteredText(
                        c,
                        "C24",
                        pageWidth / 2,
                        660,
                        helveticaBoldFont,
                        14
                );

                PdfUtil.drawCenteredText(
                        c,
                        "Formulaire de réquisition",
                        pageWidth / 2,
                        640,
                        helveticaBoldFont,
                        12
                );

                PdfUtil.drawCenteredText(
                        c,
                        "Modification relative au contrat de groupement",
                        pageWidth / 2,
                        620,
                        helveticaFont,
                        11
                );

                // Section title
                PdfUtil.drawText(
                        c,
                        "Données relatives à l'établissement principal",
                        50,
                        580,
                        helveticaBoldFont,
                        11
                );

                // Exercice social
                PdfUtil.drawText(c, "Exercice social", 50, 540, helveticaBoldFont, 11);

                PdfUtil.drawText(c, "Premier exercice ou exercice raccourci", 50, 515, helveticaFont, 10);
                PdfUtil.drawText(c, "Du 21/12/2000", 300, 515, helveticaFont, 10);
                PdfUtil.drawText(c, "Au 31/12/2001", 420, 515, helveticaFont, 10);

                PdfUtil.drawText(c, "Exercice social", 50, 485, helveticaFont, 10);
                PdfUtil.drawText(c, "Du 01/01", 300, 485, helveticaFont, 10);
                PdfUtil.drawText(c, "Au 31/12", 420, 485, helveticaFont, 10);

                // Footer
                PdfUtil.drawCenteredText(
                        c,
                        "Page 1 / 1",
                        pageWidth / 2,
                        40,
                        helveticaFont,
                        9
                );
            }

            doc.save("C24_recreated.pdf");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
