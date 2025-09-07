package structural.adapter.documentrenderer.withoutPattern;

interface DocumentRenderer {
    void render();
}

class WordDocumentRenderer {
    public void displayContent() {
        System.out.println("Rendering Word Document.");
    }
}

class PdfDocumentRenderer {
    public void showPdfContent() {
        System.out.println("Rendering PDF Document.");
    }
}


public class DocumentRendererClient {
    public static void main(String[] args) {
        WordDocumentRenderer wordRenderer = new WordDocumentRenderer();
        PdfDocumentRenderer pdfRenderer = new PdfDocumentRenderer();


        // Directly using the specific renderers
        wordRenderer.displayContent();
        pdfRenderer.showPdfContent();
    }
}
