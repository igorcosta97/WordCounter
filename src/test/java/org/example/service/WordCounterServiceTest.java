package org.example.service;

import org.example.model.WordCountResult;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Map;

class WordCountServiceTest {

    @Test
    void testCountContentWithRealPhrase() {
        WordCountService service = new WordCountService();

        String content = "As pirâmides de Gizé são blocos de pedra enormes. "
                + "Cada bloco de pedra foi cuidadosamente colocado. "
                + "Os blocos de pedra têm tamanhos diferentes, e a pedra é calcária.";

        String phrase = "blocos de pedra";

        WordCountResult result = service.countContent(content, phrase);

        // Testa a contagem da frase completa
        // "blocos de pedra" aparece 2 vezes (não conta "bloco de pedra")
        assertEquals(2, result.getPhraseCount());

        // Testa a contagem de palavras individuais
        Map<String, Integer> wordsCount = result.getWordCounts();
        assertEquals(2, wordsCount.get("blocos")); // "blocos" aparece 2 vezes
        assertEquals(3, wordsCount.get("de"));     // "de" aparece 3 vezes
        assertEquals(3, wordsCount.get("pedra"));  // "pedra" aparece 3 vezes
    }

    @Test
    void testEmptyContentOrPhrase() {
        WordCountService service = new WordCountService();

        // Conteúdo vazio
        WordCountResult result = service.countContent("", "pirâmide");
        assertEquals(0, result.getPhraseCount());
        assertEquals(0, result.getWordCounts().size());

        // Frase vazia
        result = service.countContent("Algum conteúdo real", "");
        assertEquals(0, result.getPhraseCount());
        assertEquals(0, result.getWordCounts().size());
    }

    @Test
    void testCaseInsensitiveCounting() {
        WordCountService service = new WordCountService();

        String content = "Blocos DE pedra Blocos de PEDRA e mais blocos de pedra.";
        String phrase = "blocos de pedra";

        WordCountResult result = service.countContent(content, phrase);

        // Testa a contagem da frase completa (case-insensitive)
        assertEquals(3, result.getPhraseCount());

        // Testa palavras individuais (case-insensitive)
        Map<String, Integer> wordsCount = result.getWordCounts();
        assertEquals(3, wordsCount.get("blocos"));
        assertEquals(3, wordsCount.get("de"));
        assertEquals(3, wordsCount.get("pedra"));
    }
}
