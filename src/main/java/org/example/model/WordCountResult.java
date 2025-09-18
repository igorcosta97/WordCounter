package org.example.model;

import java.util.Map;

public class WordCountResult {
    private int phraseCount;
    private Map<String, Integer> wordCounts;

    public int getPhraseCount() {
        return phraseCount;
    }

    public void setPhraseCount(int phraseCount) {
        this.phraseCount = phraseCount;
    }

    public Map<String, Integer> getWordCounts() {
        return wordCounts;
    }

    public void setWordCounts(Map<String, Integer> wordCounts) {
        this.wordCounts = wordCounts;
    }
}
