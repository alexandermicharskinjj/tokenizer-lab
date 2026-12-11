package impl;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class WordLevel extends TokenizerStrategy {
  private static final Pattern PATTERN = Pattern.compile("\\w+|[^\\w\\s]+");

  private Map<String, Integer> vocabulary = Map.of();

  public WordLevel() {
    super("WordLevel", "One token per frequent word or punctuation run. Anything else is known.");
  }

  static TokenizerContract execute(String corpus, String text) {
    return new WordLevel().executeStrategy(corpus, text);
  }

  @Override
  public void train(String corpus, int vocabSize) {
    vocabulary = split(corpus).stream()
        .collect(Collectors.toMap(word -> word, word -> 1, Integer::sum))
        .entrySet().stream()
        .sorted(Map.Entry.<String, Integer>comparingByValue(Comparator.reverseOrder())
            .thenComparing(Map.Entry.comparingByKey()))
        .limit(Math.max(vocabSize, 0))
        .collect(Collectors.toMap(
            Map.Entry::getKey, Map.Entry::getValue, (a, b) -> a, LinkedHashMap::new));
  }

  @Override
  protected List<String> split(String text) {
    return PATTERN.matcher(text).results().map(MatchResult::group).toList();
  }

  @Override
  protected boolean knows(String token) {
    return vocabulary.containsKey(token);
  }

  @Override
  protected int idOf(String token) {
    return vocabulary.getOrDefault(token, vocabulary.getOrDefault(TokenizerConstants.UNK, -1));
  }
}
