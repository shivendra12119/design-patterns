package structural.adapter.documentrenderer.withPattern;

import java.util.List;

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

class WordDocumentAdapter implements DocumentRenderer {
    private WordDocumentRenderer wordRenderer;

    public WordDocumentAdapter(WordDocumentRenderer wordRenderer) {
        this.wordRenderer = wordRenderer;
    }

    @Override
    public void render() {
        wordRenderer.displayContent();
    }
}

class PdfDocumentAdapter implements DocumentRenderer {
    private PdfDocumentRenderer pdfRenderer;

    public PdfDocumentAdapter(PdfDocumentRenderer pdfRenderer) {
        this.pdfRenderer = pdfRenderer;
    }

    @Override
    public void render() {
        pdfRenderer.showPdfContent();
    }
}


public class DocumentRendererClient {
    public static void main(String[] args) {
        DocumentRenderer wordAdapter = new WordDocumentAdapter(new WordDocumentRenderer());
        DocumentRenderer pdfAdapter = new PdfDocumentAdapter(new PdfDocumentRenderer());
        List<DocumentRenderer> documentRendererList = List.of(wordAdapter, pdfAdapter);

        // Using adapters to render documents
        documentRendererList.forEach(DocumentRenderer::render);
    }
}
