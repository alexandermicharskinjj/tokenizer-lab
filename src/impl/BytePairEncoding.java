package impl;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class BytePairEncoding extends TokenizerStrategy {
  private static record Pair<K, V>(K first, V second) {}

  BytePairEncoding() {
    super("Byte Pair Encoding (BPE)", "Starts from characters and repeatedly merges the most frequent adjacent pair.");
  }

  private List<String> symbols(String chunk) {
    return chunk.codePoints()
      .mapToObj(cp -> new String(Character.toChars(cp)))
      .toList();
  }

  private Set<String> alphabet(List<String> words) {
    Set<String> returnVal = new TreeSet<>();

    for (String symbols : words) {
      returnVal.addAll(symbols.codePoints()
        .mapToObj(cp -> new String(Character.toChars(cp)))
        .toList());
    }

    return returnVal;
  }

  @Override
  public void train(String corpus, int vocabSize) {
    List<String> words = 
      chunks(corpus).stream()
        .collect(java.util.stream.Collectors.groupingBy(java.util.function.Function.identity(), java.util.stream.Collectors.counting()))
        .entrySet().stream()
        .map(e -> new java.util.AbstractMap.SimpleEntry<>(symbols(e.getKey()), e.getValue().intValue()))
        .toList();
  }

  @Override
  protected List<String> split(String text) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'split'");
  }

  @Override
  protected boolean knows(String token) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'knows'");
  }

  @Override
  protected int idOf(String token) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'idOf'");
  }
  
}
