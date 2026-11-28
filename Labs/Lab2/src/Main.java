
public class Main {
    private DocumentRegistry registry;
    private PaperDocument originalDocument;
    private PaperDocument copiedDocument;

    public Main() {
        registry = new DocumentRegistry("Paper document registry");

        originalDocument = new PaperDocument(
                "Employment contract",
                "Ivanov I.I.",
                "TD-2026-001",
                "A4",
                "Office paper"
        );
        originalDocument.addPage("1. The employer hires the employee.");
        originalDocument.addPage("2. The employee agrees to perform their duties.");

        copiedDocument = null;
    }

    
    public void registerOriginalDocument() {
        registry.registerPrototype("employment-contract", originalDocument);
    }

    
    public void createAndModifyCopy() {
        copiedDocument = registry.createCopy("employment-contract");

        copiedDocument.renameDocument("Supplementary agreement to the contract");
        copiedDocument.changeRegistrationNumber("ADD-2026-001");
        copiedDocument.setPaperFormat("A5");
        copiedDocument.replacePage(1, "1. The employment contract terms have been amended.");
        copiedDocument.addPage("3. The supplementary agreement is part of the contract.");
    }

    
    public void printResults() {
        System.out.println("========== ORIGINAL DOCUMENT ==========");
        originalDocument.printDocument();

        System.out.println();
        System.out.println("========== DOCUMENT COPY ==========");
        copiedDocument.printDocument();

        System.out.println();
        System.out.println("Are these the same object: "
                + (originalDocument == copiedDocument));
        System.out.println("Copies created: " + registry.getCreatedCopies());

        System.out.println();
        registry.printRegistry();
    }

    
    public void runDemo() {
        registerOriginalDocument();
        createAndModifyCopy();
        printResults();
    }

    

    
    public DocumentRegistry getRegistry() {
        return registry;
    }

    
    public void setRegistry(DocumentRegistry registry) {
        if (registry == null) {
            throw new IllegalArgumentException("Registry cannot be null");
        }
        this.registry = registry;
    }

    
    public PaperDocument getOriginalDocument() {
        return originalDocument;
    }

    
    public void setOriginalDocument(PaperDocument originalDocument) {
        if (originalDocument == null) {
            throw new IllegalArgumentException("Original document cannot be null");
        }
        this.originalDocument = originalDocument;
    }

    
    public PaperDocument getCopiedDocument() {
        return copiedDocument;
    }

    
    public void setCopiedDocument(PaperDocument copiedDocument) {
        this.copiedDocument = copiedDocument;
    }

    public static void main(String[] args) {
        Main application = new Main();
        application.runDemo();
    }
}