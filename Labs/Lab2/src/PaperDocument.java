import java.util.ArrayList;
import java.util.List;


public class PaperDocument extends DocumentPrototype {
    private String paperFormat;
    private String paperType;
    private List<String> pages;

    public PaperDocument(String title, String author, String registrationNumber,
                         String paperFormat, String paperType) {
        super(title, author, registrationNumber);
        this.paperFormat = requireText(paperFormat, "Формат бумаги");
        this.paperType = requireText(paperType, "Тип бумаги");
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
        pages.add(requireText(pageContent, "Содержимое страницы"));
    }

    public void replacePage(int pageNumber, String newContent) {
        checkPageNumber(pageNumber);
        pages.set(pageNumber - 1, requireText(newContent, "Содержимое страницы"));
    }

    public void removePage(int pageNumber) {
        checkPageNumber(pageNumber);
        pages.remove(pageNumber - 1);
    }

    public void printDocument() {
        printBasicInfo();
        System.out.println("Формат бумаги: " + paperFormat);
        System.out.println("Тип бумаги: " + paperType);
        System.out.println("Количество страниц: " + pages.size());

        for (int i = 0; i < pages.size(); i++) {
            System.out.println("Страница " + (i + 1) + ": " + pages.get(i));
        }
    }

    private void checkPageNumber(int pageNumber) {
        if (pageNumber < 1 || pageNumber > pages.size()) {
            throw new IndexOutOfBoundsException("Нет страницы с номером " + pageNumber);
        }
    }


    public String getPaperFormat() {
        return paperFormat;
    }

    public String getPaperType() {
        return paperType;
    }

    public List<String> getPages() {
        return new ArrayList<>(pages);
    }

    public int getPageCount() {
        return pages.size();
    }

    public void setPaperFormat(String paperFormat) {
        this.paperFormat = requireText(paperFormat, "Формат бумаги");
    }

    public void setPaperType(String paperType) {
        this.paperType = requireText(paperType, "Тип бумаги");
    }

    public void setPages(List<String> pages) {
        if (pages == null) {
            throw new IllegalArgumentException("Список страниц не может быть null");
        }

        List<String> newPages = new ArrayList<>();
        for (String page : pages) {
            newPages.add(requireText(page, "Содержимое страницы"));
        }
        this.pages = newPages;
    }
}