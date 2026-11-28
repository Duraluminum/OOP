import java.time.LocalDate;


public abstract class DocumentPrototype {
    private String title;
    private String author;
    private String registrationNumber;
    private LocalDate creationDate;

    protected DocumentPrototype(String title, String author, String registrationNumber) {
        this.title = requireText(title, "Название");
        this.author = requireText(author, "Автор");
        this.registrationNumber = requireText(registrationNumber, "Регистрационный номер");
        this.creationDate = LocalDate.now();
    }

    protected DocumentPrototype(DocumentPrototype source) {
        if (source == null) {
            throw new IllegalArgumentException("Источник копирования не может быть null");
        }

        this.title = source.title;
        this.author = source.author;
        this.registrationNumber = source.registrationNumber;
        this.creationDate = source.creationDate;
    }

    public abstract DocumentPrototype cloneDocument();

    public void renameDocument(String newTitle) {
        setTitle(newTitle);
    }

    public void changeAuthor(String newAuthor) {
        setAuthor(newAuthor);
    }

    public void changeRegistrationNumber(String newNumber) {
        setRegistrationNumber(newNumber);
    }

    public void printBasicInfo() {
        System.out.println("Название: " + title);
        System.out.println("Автор: " + author);
        System.out.println("Регистрационный номер: " + registrationNumber);
        System.out.println("Дата создания: " + creationDate);
    }


    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public void setTitle(String title) {
        this.title = requireText(title, "Название");
    }

    public void setAuthor(String author) {
        this.author = requireText(author, "Автор");
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = requireText(registrationNumber, "Регистрационный номер");
    }

    public void setCreationDate(LocalDate creationDate) {
        if (creationDate == null) {
            throw new IllegalArgumentException("Дата создания не может быть null");
        }
        this.creationDate = creationDate;
    }


    protected static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " не должно быть пустым");
        }
        return value.trim();
    }
}