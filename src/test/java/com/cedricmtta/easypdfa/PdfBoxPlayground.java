package com.cedricmtta.easypdfa;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.junit.jupiter.api.Test;

import java.io.IOException;

public class PdfBoxPlayground {

    @Test
    void playground() {
        try (PDDocument doc = new PDDocument()) {
            PDPage page = new PDPage();
            doc.addPage(page);

            try (PDPageContentStream content = new PDPageContentStream(doc, page)) {
                content.beginText();
                content.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), 12);
                content.setLeading(30);
                content.newLineAtOffset(50, 750);
                content.showText("Hello PDFBox 3.x");
                content.endText();
            }

            doc.save("hello4.pdf");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
