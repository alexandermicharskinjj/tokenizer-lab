package impl;

import java.util.List;

public record TokenizerContract(String name, String description, List<String> tokens, String decoded) {}
