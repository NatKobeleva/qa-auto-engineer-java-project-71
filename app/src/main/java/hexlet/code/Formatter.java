package hexlet.code;

import hexlet.code.formatters.PlainFormatter;
import hexlet.code.formatters.StylishFormatter;
import java.util.List;

public class Formatter {

  public static String format(List<DiffNode> diff, String format) {
    return switch (format) {
      case "plain" -> PlainFormatter.format(diff);
      case "stylish" -> StylishFormatter.format(diff);
      default -> throw new IllegalArgumentException("Unknown format: " + format);
    };
  }
}
