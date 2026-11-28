public class Main {
    private DocumentRegistry registry;
    private PaperDocument originalDocument;
    private PaperDocument copiedDocument;

    public Main() {
        registry = new DocumentRegistry("Хранилище бумажных документов");

        originalDocument = new PaperDocument(
                "Трудовой договор",
                "Иванов И.И.",
                "TD-2026-001",
                "A4",
                "Офисная бумага"
        );
        originalDocument.addPage("1. Работодатель принимает сотрудника на работу.");
        originalDocument.addPage("2. Сотрудник обязуется выполнять свои обязанности.");

        copiedDocument = null;
    }

    public void registerOriginalDocument() {
        registry.registerPrototype("employment-contract", originalDocument);
    }

    public void createAndModifyCopy() {
        copiedDocument = registry.createCopy("employment-contract");

        copiedDocument.renameDocument("Дополнительное соглашение к договору");
        copiedDocument.changeRegistrationNumber("ADD-2026-001");
        copiedDocument.setPaperFormat("A5");
        copiedDocument.replacePage(1, "1. Условия трудового договора дополнены.");
        copiedDocument.addPage("3. Дополнительное соглашение является частью договора.");
    }

    public void printResults() {
        System.out.println("========== ИСХОДНЫЙ ДОКУМЕНТ ==========");
        originalDocument.printDocument();

        System.out.println();
        System.out.println("========== КОПИЯ ДОКУМЕНТА ==========");
        copiedDocument.printDocument();

        System.out.println();
        System.out.println("Это один и тот же объект: "
                + (originalDocument == copiedDocument));
        System.out.println("Количество созданных копий: " + registry.getCreatedCopies());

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

    public PaperDocument getOriginalDocument() {
        return originalDocument;
    }

    public PaperDocument getCopiedDocument() {
        return copiedDocument;
    }

    public void setRegistry(DocumentRegistry registry) {
        if (registry == null) {
            throw new IllegalArgumentException("Хранилище не может быть null");
        }
        this.registry = registry;
    }

    public void setOriginalDocument(PaperDocument originalDocument) {
        if (originalDocument == null) {
            throw new IllegalArgumentException("Исходный документ не может быть null");
        }
        this.originalDocument = originalDocument;
    }

    public void setCopiedDocument(PaperDocument copiedDocument) {
        this.copiedDocument = copiedDocument;
    }

    public static void main(String[] args) {
        Main application = new Main();
        application.runDemo();
    }
}