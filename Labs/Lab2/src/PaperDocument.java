import java.util.ArrayList;
import java.util.List;


public class PaperDocument extends DocumentPrototype {
    private String paperFormat;
    private String paperType;
    private List<String> pages;

    public PaperDocument(String title, String author, String registrationNumber,
                         String paperFormat, String paperType) {
        super(title, author, registrationNumber);
        this.paperFormat = requireText(paperFormat, "Paper format");
        this.paperType = requireText(paperType, "Paper type");
        this.pages = new ArrayList<>();
    }

    
    private PaperDocument(PaperDocument source) {
        super(source);
        this.paperFormat = source.paperFormat;
        this.paperType = source.paperType;
        this.pages = new ArrayList<>(source.pages);
    }

    
    @Override
    public PaperDocument cloneDocument() {
        return new PaperDocument(this);
    }

    
    public void addPage(String pageContent) {
        pages.add(requireText(pageContent, "Page content"));
    }

    
    public void replacePage(int pageNumber, String newContent) {
        checkPageNumber(pageNumber);
        pages.set(pageNumber - 1, requireText(newContent, "Page content"));
    }

    
    public void removePage(int pageNumber) {
        checkPageNumber(pageNumber);
        pages.remove(pageNumber - 1);
    }

    
    public void printDocument() {
        printBasicInfo();
        System.out.println("Paper format: " + paperFormat);
        System.out.println("Paper type: " + paperType);
        System.out.println("Page count: " + pages.size());

        for (int i = 0; i < pages.size(); i++) {
            System.out.println("Page " + (i + 1) + ": " + pages.get(i));
        }
    }

    
    private void checkPageNumber(int pageNumber) {
        if (pageNumber < 1 || pageNumber > pages.size()) {
            throw new IndexOutOfBoundsException("No page with number " + pageNumber);
        }
    }

    

    
    public String getPaperFormat() {
        return paperFormat;
    }

    
    public void setPaperFormat(String paperFormat) {
        this.paperFormat = requireText(paperFormat, "Paper format");
    }

    
    public String getPaperType() {
        return paperType;
    }

    
    public void setPaperType(String paperType) {
        this.paperType = requireText(paperType, "Paper type");
    }

    
    public List<String> getPages() {
        return new ArrayList<>(pages);
    }

    
    public void setPages(List<String> pages) {
        if (pages == null) {
            throw new IllegalArgumentException("Page list cannot be null");
        }

        List<String> newPages = new ArrayList<>();
        for (String page : pages) {
            newPages.add(requireText(page, "Page content"));
        }
        this.pages = newPages;
    }

    
    public int getPageCount() {
        return pages.size();
    }
}