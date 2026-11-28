import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;


public class DocumentRegistry {
    private String registryName;
    private Map<String, PaperDocument> prototypes;
    private int createdCopies;

    public DocumentRegistry(String registryName) {
        this.registryName = DocumentPrototype.requireText(registryName, "Title registry");
        this.prototypes = new LinkedHashMap<>();
        this.createdCopies = 0;
    }

    
    public void registerPrototype(String key, PaperDocument prototype) {
        String checkedKey = DocumentPrototype.requireText(key, "Prototype key");
        if (prototype == null) {
            throw new IllegalArgumentException("Document prototype cannot be null");
        }
        prototypes.put(checkedKey, prototype.cloneDocument());
    }

    
    public PaperDocument createCopy(String key) {
        String checkedKey = DocumentPrototype.requireText(key, "Prototype key");
        PaperDocument prototype = prototypes.get(checkedKey);

        if (prototype == null) {
            throw new IllegalArgumentException("Prototype with key '" + checkedKey + "' was not found");
        }

        createdCopies++;
        return prototype.cloneDocument();
    }

    
    public boolean removePrototype(String key) {
        String checkedKey = DocumentPrototype.requireText(key, "Prototype key");
        return prototypes.remove(checkedKey) != null;
    }

    
    public void printRegistry() {
        System.out.println("Registry: " + registryName);
        System.out.println("Registered prototypes:");

        if (prototypes.isEmpty()) {
            System.out.println("  No prototypes yet");
        } else {
            for (Map.Entry<String, PaperDocument> entry : prototypes.entrySet()) {
                System.out.println("  " + entry.getKey() + " — "
                        + entry.getValue().getTitle());
            }
        }

        System.out.println("Copies created: " + createdCopies);
    }

    

    
    public String getRegistryName() {
        return registryName;
    }

    
    public void setRegistryName(String registryName) {
        this.registryName = DocumentPrototype.requireText(registryName, "Title registry");
    }

    
    public Map<String, PaperDocument> getPrototypes() {
        Map<String, PaperDocument> copies = new LinkedHashMap<>();
        for (Map.Entry<String, PaperDocument> entry : prototypes.entrySet()) {
            copies.put(entry.getKey(), entry.getValue().cloneDocument());
        }
        return Collections.unmodifiableMap(copies);
    }

    
    public void setPrototypes(Map<String, PaperDocument> prototypes) {
        if (prototypes == null) {
            throw new IllegalArgumentException("Prototype map cannot be null");
        }

        Map<String, PaperDocument> newPrototypes = new LinkedHashMap<>();
        for (Map.Entry<String, PaperDocument> entry : prototypes.entrySet()) {
            String key = DocumentPrototype.requireText(entry.getKey(), "Prototype key");
            if (entry.getValue() == null) {
                throw new IllegalArgumentException("Document prototype cannot be null");
            }
            newPrototypes.put(key, entry.getValue().cloneDocument());
        }
        this.prototypes = newPrototypes;
    }

    
    public int getCreatedCopies() {
        return createdCopies;
    }

    
    public void setCreatedCopies(int createdCopies) {
        if (createdCopies < 0) {
            throw new IllegalArgumentException("Copy count cannot be negative");
        }
        this.createdCopies = createdCopies;
    }
}