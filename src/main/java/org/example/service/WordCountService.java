package org.example.service;

import org.example.util.HttpUtil;
import org.example.model.WordCountResult;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WordCountService {

    public void process(String url, String phrase) {
        String content = HttpUtil.getContentFromUrl(url);
        WordCountResult result = countContent(content, phrase);

        System.out.println("\"" + phrase + "\" ⇒ repete " + result.getPhraseCount() + " vezes");
        result.getWordCounts().forEach((word, count) ->
                System.out.println("\"" + word + "\" ⇒ repete " + count + " vezes")
        );
    }

    public WordCountResult countContent(String content, String phrase) {
        WordCountResult result = new WordCountResult();
        result.setPhraseCount(countPhrase(content, phrase));
        result.setWordCounts(countWords(content, phrase));
        return result;
    }

    private int countPhrase(String content, String phrase) {
        if (phrase == null || phrase.isEmpty() || content == null || content.isEmpty()) {
            return 0;
        }
        String sanitizedContent = sanitizeContent(content);
        Pattern pattern = Pattern.compile("\\b" + Pattern.quote(phrase) + "\\b", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(sanitizedContent);
        int count = 0;
        while (matcher.find()) {
            count++;
        }
        return count;
    }

    private Map<String, Integer> countWords(String content, String phrase) {
        Map<String, Integer> wordCounts = new LinkedHashMap<>();
        if (phrase == null || phrase.isEmpty() || content == null || content.isEmpty()) {
            return wordCounts;
        }

        String sanitizedContent = sanitizeContent(content);
        String[] words = phrase.split("\\s+");
        for (String word : words) {
            Pattern pattern = Pattern.compile("\\b" + Pattern.quote(word) + "\\b", Pattern.CASE_INSENSITIVE);
            Matcher matcher = pattern.matcher(sanitizedContent);
            int count = 0;
            while (matcher.find()) {
                count++;
            }
            wordCounts.put(word, count);
        }
        return wordCounts;
    }

    private String sanitizeContent(String content) {
        return content.replaceAll("[.,;:!?]", " ");
    }
}
