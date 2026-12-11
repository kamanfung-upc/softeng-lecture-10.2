import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DocumentExportTest {
    private static final String SAMPLE_HTML = "<h1>Design Patterns</h1>\n"
            + "<p>Design patterns provide reusable solutions.</p>\n"
            + "<h2>Available patterns</h2>\n"
            + "<ul>\n"
            + "  <li>Observer</li>\n"
            + "  <li>Visitor</li>\n"
            + "  <li>Strategy</li>\n"
            + "</ul>\n"
            + "<img src=\"diagram.png\" alt=\"Class diagram\">";

    private static final String SAMPLE_MARKDOWN = "# Design Patterns\n"
            + "\n"
            + "Design patterns provide reusable solutions.\n"
            + "\n"
            + "## Available patterns\n"
            + "\n"
            + "- Observer\n"
            + "- Visitor\n"
            + "- Strategy\n"
            + "\n"
            + "![Class diagram](diagram.png)";

    private final HtmlExporter html = new HtmlExporter();
    private final MarkdownExporter markdown = new MarkdownExporter();

    private static Document documentWith(DocumentElement... elements) {
        Document document = new Document();
        for (DocumentElement element : elements) {
            document.add(element);
        }
        return document;
    }

    private static Document sampleDocument() {
        return documentWith(
                new Heading("Design Patterns", 1),
                new Paragraph("Design patterns provide reusable solutions."),
                new Heading("Available patterns", 2),
                new BulletList(List.of("Observer", "Visitor", "Strategy")),
                new Image("diagram.png", "Class diagram")
            );
    }

    @Test
    void headingLevel1ToHtml() {
        assertEquals("<h1>Title</h1>", html.export(documentWith(new Heading("Title", 1))));
    }

    @Test
    void headingLevel1ToMarkdown() {
        assertEquals("# Title", markdown.export(documentWith(new Heading("Title", 1))));
    }

    @Test
    void headingLevel6ToHtml() {
        assertEquals("<h6>Title</h6>", html.export(documentWith(new Heading("Title", 6))));
    }

    @Test
    void headingLevel6ToMarkdown() {
        assertEquals("###### Title", markdown.export(documentWith(new Heading("Title", 6))));
    }

    @Test
    void paragraphToHtml() {
        assertEquals("<p>Some text.</p>", html.export(documentWith(new Paragraph("Some text."))));
    }

    @Test
    void paragraphToMarkdown() {
        assertEquals("Some text.", markdown.export(documentWith(new Paragraph("Some text."))));
    }

    @Test
    void imageToHtml() {
        assertEquals("<img src=\"photo.jpg\" alt=\"A photo\">",
                html.export(documentWith(new Image("photo.jpg", "A photo"))));
    }

    @Test
    void imageToMarkdown() {
        assertEquals("![A photo](photo.jpg)",
                markdown.export(documentWith(new Image("photo.jpg", "A photo"))));
    }

    @Test
    void bulletListToHtml() {
        assertEquals("<ul>\n  <li>One</li>\n  <li>Two</li>\n</ul>",
                html.export(documentWith(new BulletList(List.of("One", "Two")))));
    }

    @Test
    void bulletListToMarkdown() {
        assertEquals("- One\n- Two",
                markdown.export(documentWith(new BulletList(List.of("One", "Two")))));
    }

    @Test
    void emptyBulletListToHtml() {
        assertEquals("<ul>\n</ul>", html.export(documentWith(new BulletList(List.of()))));
    }

    @Test
    void emptyBulletListToMarkdown() {
        assertEquals("", markdown.export(documentWith(new BulletList(List.of()))));
    }

    @Test
    void emptyBulletListIsOmittedBetweenMarkdownBlocks() {
        Document document = documentWith(
                new Paragraph("Before"), new BulletList(List.of()), new Paragraph("After"));
        assertEquals("Before\n\nAfter", markdown.export(document));
    }

    @Test
    void completeDocumentToHtml() {
        assertEquals(SAMPLE_HTML, html.export(sampleDocument()));
    }

    @Test
    void completeDocumentToMarkdown() {
        assertEquals(SAMPLE_MARKDOWN, markdown.export(sampleDocument()));
    }

    @Test
    void emptyDocumentToHtml() {
        assertEquals("", html.export(new Document()));
    }

    @Test
    void emptyDocumentToMarkdown() {
        assertEquals("", markdown.export(new Document()));
    }

    @Test
    void repeatedHtmlExportsAreIdentical() {
        Document document = sampleDocument();
        String first = html.export(document);
        String second = html.export(document);
        
        assertEquals(SAMPLE_HTML, first);
        assertEquals(first, second);
    }

    @Test
    void repeatedMarkdownExportsAreIdentical() {
        Document document = sampleDocument();
        String first = markdown.export(document);
        String second = markdown.export(document);
        
        assertEquals(SAMPLE_MARKDOWN, first);
        assertEquals(first, second);
    }

    @Test
    void htmlExporterIsReusedForAnotherDocument() {
        assertEquals(SAMPLE_HTML, html.export(sampleDocument()));
        assertEquals("<p>Other</p>", html.export(documentWith(new Paragraph("Other"))));
    }

    @Test
    void markdownExporterIsReusedForAnotherDocument() {
        assertEquals(SAMPLE_MARKDOWN, markdown.export(sampleDocument()));
        assertEquals("Other", markdown.export(documentWith(new Paragraph("Other"))));
    }

    @Test
    void exportsDoNotChangeTheDocument() {
        Document document = sampleDocument();
        
        assertEquals(SAMPLE_HTML, html.export(document));
        assertEquals(SAMPLE_MARKDOWN, markdown.export(document));
        assertEquals(SAMPLE_HTML, html.export(document));
    }
}
