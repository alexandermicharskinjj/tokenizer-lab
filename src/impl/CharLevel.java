package impl;

import java.util.List;
import java.util.TreeSet;

public class CharLevel extends TokenizerStrategy {
  private TreeSet<String> vocabulary = new TreeSet<>();

  public CharLevel() {
    super("CharLevel", "One token per character seen in training.");
  }

  static TokenizerContract execute(String corpus, String text) {
    return new CharLevel().executeStrategy(corpus, text);
  }

  @Override
  public void train(String corpus, int vocabSize) {
    vocabulary = new TreeSet<>(split(corpus));
    vocabulary.add(TokenizerConstants.UNK);
  }

  @Override
  protected List<String> split(String text) {
    return text.codePoints().mapToObj(Character::toString).toList();
  }

  @Override
  protected boolean knows(String token) {
    return vocabulary.contains(token);
  }

  @Override
  protected int idOf(String token) {
    return vocabulary.headSet(token).size();
  }
}
