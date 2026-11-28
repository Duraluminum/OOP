import java.time.LocalDate;


public abstract class DocumentPrototype {
    private String title;
    private String author;
    private String registrationNumber;
    private LocalDate creationDate;

    
    protected DocumentPrototype(String title, String author, String registrationNumber) {
        this.title = requireText(title, "Title");
        this.author = requireText(author, "Author");
        this.registrationNumber = requireText(registrationNumber, "Registration number");
        this.creationDate = LocalDate.now();
    }

    
    protected DocumentPrototype(DocumentPrototype source) {
        if (source == null) {
            throw new IllegalArgumentException("Copy source cannot be null");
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
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Registration number: " + registrationNumber);
        System.out.println("Creation date: " + creationDate);
    }

    

    
    public String getTitle() {
        return title;
    }

    
    public void setTitle(String title) {
        this.title = requireText(title, "Title");
    }

    
    public String getAuthor() {
        return author;
    }

    
    public void setAuthor(String author) {
        this.author = requireText(author, "Author");
    }

    
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = requireText(registrationNumber, "Registration number");
    }

    
    public LocalDate getCreationDate() {
        return creationDate;
    }

    
    public void setCreationDate(LocalDate creationDate) {
        if (creationDate == null) {
            throw new IllegalArgumentException("Creation date cannot be null");
        }
        this.creationDate = creationDate;
    }

    
    protected static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " must not be empty");
        }
        return value.trim();
    }
}