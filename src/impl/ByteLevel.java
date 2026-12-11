package impl;

import java.util.List;
import java.util.TreeSet;

public class ByteLevel extends TokenizerStrategy {
  private TreeSet<String> vocabulary = new TreeSet<>();

  public ByteLevel() {
    super("ByteLevel", "One token per byte. Fixed 256-entry vocabulary, never unknown.");
  }

  static TokenizerContract execute(String corpus, String text) {
    return new ByteLevel().executeStrategy(corpus, text);
  }

  @Override
  public void train(String corpus, int vocabSize) {
    vocabulary.clear();
    for (int i = 0; i < 256; i++) {
      String token = new String(new byte[] { (byte) i }, java.nio.charset.StandardCharsets.UTF_8);
      vocabulary.add(token);
    }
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
