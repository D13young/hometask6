package task1;

import java.util.*;
import java.util.stream.Collectors;
import java.util.Comparator;

public class Dictionary {
    private Map<String, Word> words;

    public Dictionary() {
        words = new HashMap<>();
    }

    public void addWord(String english, String... initialTranslations) {
        if (!words.containsKey(english)) {
            Word word = new Word(english);
            for (String trans : initialTranslations) {
                word.addTranslation(trans);
            }
            words.put(english, word);
        }
    }

    public void addTranslation(String english, String translation) {
        Word word = words.get(english);
        if (word != null) {
            word.addTranslation(translation);
        }
    }

    public void removeTranslation(String english, String translation) {
        Word word = words.get(english);
        if (word != null) {
            word.removeTranslation(translation);
        }
    }

    public void replaceTranslation(String english, String oldTrans, String newTrans) {
        Word word = words.get(english);
        if (word != null) {
            word.replaceTranslation(oldTrans, newTrans);
        }
    }

    public void removeWord(String english) {
        words.remove(english);
    }

    public void replaceWord(String oldEnglish, String newEnglish) {
        Word word = words.remove(oldEnglish);
        if (word != null) {
            word = new Word(newEnglish);
            words.put(newEnglish, word);
        }
    }

    public Word getWord(String english) {
        Word word = words.get(english);
        if (word != null) {
            word.incrementAccessCount();
        }
        return word;
    }

    public void showWord(String english) {
        Word word = getWord(english);
        if (word != null) {
            System.out.println(word);
        } else {
            System.out.println("Слово не найдено: " + english);
        }
    }

    public void showAll() {
        if (words.isEmpty()) {
            System.out.println("Словарь пуст");
            return;
        }
        words.values().forEach(System.out::println);
    }

    public List<Word> topPopular(int count) {
        return words.values().stream()
                .sorted((w1, w2) -> Integer.compare(w2.getAccessCount(), w1.getAccessCount()))
                .limit(Math.min(count, words.size()))
                .collect(Collectors.toList());
    }

    public List<Word> topUnpopular(int count) {
        return words.values().stream()
                .filter(w -> w.getAccessCount() > 0)
                .sorted(Comparator.comparingInt(Word::getAccessCount))
                .limit(Math.min(count, words.size()))
                .collect(Collectors.toList());
    }
}

