package task1;

import java.util.ArrayList;
import java.util.List;

public class Word {
    private String english;
    private List<String> translations;
    private int accessCount;

    public Word(String english) {
        this.english = english;
        this.translations = new ArrayList<>();
        this.accessCount = 0;
    }

    public String getEnglish() {
        return english;
    }

    public List<String> getTranslations() {
        return new ArrayList<>(translations);
    }

    public void addTranslation(String translation) {
        if (!translations.contains(translation)) {
            translations.add(translation);
        }
    }

    public void removeTranslation(String translation) {
        translations.remove(translation);
    }

    public void replaceTranslation(String oldTrans, String newTrans) {
        for (int i = 0; i < translations.size(); i++) {
            if (translations.get(i).equals(oldTrans)) {
                translations.set(i, newTrans);
                return;
            }
        }
    }

    public int getAccessCount() {
        return accessCount;
    }

    public void incrementAccessCount() {
        accessCount++;
    }

    public boolean hasTranslation(String translation) {
        return translations.contains(translation);
    }

    @Override
    public String toString() {
        return english + ": " + translations + " (обращений: " + accessCount + ")";
    }
}

