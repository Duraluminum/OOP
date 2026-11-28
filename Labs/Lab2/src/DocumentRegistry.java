import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;


public class DocumentRegistry {
    private String registryName;
    private Map<String, PaperDocument> prototypes;
    private int createdCopies;

    public DocumentRegistry(String registryName) {
        this.registryName = DocumentPrototype.requireText(registryName, "Название хранилища");
        this.prototypes = new LinkedHashMap<>();
        this.createdCopies = 0;
    }

    public void registerPrototype(String key, PaperDocument prototype) {
        String checkedKey = DocumentPrototype.requireText(key, "Ключ образца");
        if (prototype == null) {
            throw new IllegalArgumentException("Образец документа не может быть null");
        }
        prototypes.put(checkedKey, prototype.cloneDocument());
    }

    public PaperDocument createCopy(String key) {
        String checkedKey = DocumentPrototype.requireText(key, "Ключ образца");
        PaperDocument prototype = prototypes.get(checkedKey);

        if (prototype == null) {
            throw new IllegalArgumentException("Образец с ключом '" + checkedKey + "' не найден");
        }

        createdCopies++;
        return prototype.cloneDocument();
    }

    public boolean removePrototype(String key) {
        String checkedKey = DocumentPrototype.requireText(key, "Ключ образца");
        return prototypes.remove(checkedKey) != null;
    }

    public void printRegistry() {
        System.out.println("Хранилище: " + registryName);
        System.out.println("Зарегистрированные образцы:");

        if (prototypes.isEmpty()) {
            System.out.println("  Образцов пока нет");
        } else {
            for (Map.Entry<String, PaperDocument> entry : prototypes.entrySet()) {
                System.out.println("  " + entry.getKey() + " — "
                        + entry.getValue().getTitle());
            }
        }

        System.out.println("Создано копий: " + createdCopies);
    }


    public String getRegistryName() {
        return registryName;
    }

    public Map<String, PaperDocument> getPrototypes() {
        Map<String, PaperDocument> copies = new LinkedHashMap<>();
        for (Map.Entry<String, PaperDocument> entry : prototypes.entrySet()) {
            copies.put(entry.getKey(), entry.getValue().cloneDocument());
        }
        return Collections.unmodifiableMap(copies);
    }

    public int getCreatedCopies() {
        return createdCopies;
    }

    public void setRegistryName(String registryName) {
        this.registryName = DocumentPrototype.requireText(registryName, "Название хранилища");
    }

    public void setPrototypes(Map<String, PaperDocument> prototypes) {
        if (prototypes == null) {
            throw new IllegalArgumentException("Карта образцов не может быть null");
        }

        Map<String, PaperDocument> newPrototypes = new LinkedHashMap<>();
        for (Map.Entry<String, PaperDocument> entry : prototypes.entrySet()) {
            String key = DocumentPrototype.requireText(entry.getKey(), "Ключ образца");
            if (entry.getValue() == null) {
                throw new IllegalArgumentException("Образец документа не может быть null");
            }
            newPrototypes.put(key, entry.getValue().cloneDocument());
        }
        this.prototypes = newPrototypes;
    }

    public void setCreatedCopies(int createdCopies) {
        if (createdCopies < 0) {
            throw new IllegalArgumentException("Количество копий не может быть отрицательным");
        }
        this.createdCopies = createdCopies;
    }
}