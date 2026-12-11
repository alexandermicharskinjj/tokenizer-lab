package impl;

import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;

public abstract class TokenizerStrategy {
  private static final Map<String, BiFunction<String, String, TokenizerContract>> REGISTRY = Map.of(
      "WordLevel", WordLevel::execute,
      "CharLevel", CharLevel::execute,
      "ByteLevel", ByteLevel::execute);

  private final String name;
  private final String description;

  TokenizerStrategy(String name, String description) {
    this.name = name;
    this.description = description;
  }

  public static List<String> chunks(String text) {
    Pattern chunkPattern = Pattern.compile(" ?\\w+| ?[^\\w\\s]+|\\s+");

    return chunkPattern.matcher(text)
      .results()
      .map(MatchResult::group)
      .map(c -> c.replace(" ", "_"))
      .toList();
  }

  public static String unmark(String text) {
    return text.replace("_", " ");
  }

  public static TokenizerContract run(String algorithm, String corpus, String text) {
    BiFunction<String, String, TokenizerContract> strategy = REGISTRY.get(algorithm);
    if (strategy == null) {
      throw new UnsupportedOperationException(algorithm + " is not implemented yet");
    }
    return strategy.apply(corpus, text);
  }

  public TokenizerContract executeStrategy(String corpus, String text) {
    train(corpus, TokenizerConstants.VOCAB_SIZE);
    List<String> tokens = tokenize(text);
    return new TokenizerContract(name, description, tokens, decode(tokens));
  }

  public List<String> tokenize(String text) {
    return split(text).stream()
        .map(token -> knows(token) ? token : TokenizerConstants.UNK)
        .toList();
  }

  public List<Map.Entry<String, Integer>> encode(String text) {
    return tokenize(text).stream()
        .map(token -> Map.entry(token, idOf(token)))
        .toList();
  }

  public String decode(List<String> tokens) {
    return String.join(" ", tokens);
  }

  public abstract void train(String corpus, int vocabSize);

  /** Splits raw text into candidate tokens, before unknown ones are replaced with UNK. */
  protected abstract List<String> split(String text);

  protected abstract boolean knows(String token);

  protected abstract int idOf(String token);
}