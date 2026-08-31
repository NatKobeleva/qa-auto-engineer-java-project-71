package hexlet.code.formatters;

import hexlet.code.DiffNode;
import java.util.List;

public class StylishFormatter {

  public static String format(List<DiffNode> diff) {
    StringBuilder result = new StringBuilder();

    result.append("{\n");

    for (DiffNode node : diff) {
      switch (node.getStatus()) {
        case UNCHANGED -> result.append("    " + node.getKey() + ": " + node.getOldValue() + "\n");

        case REMOVED -> result.append("  - " + node.getKey() + ": " + node.getOldValue() + "\n");

        case ADDED -> result.append("  + " + node.getKey() + ": " + node.getNewValue() + "\n");

        case CHANGED -> {
          result.append("  - " + node.getKey() + ": " + node.getOldValue() + "\n");

          result.append("  + " + node.getKey() + ": " + node.getNewValue() + "\n");
        }
      }
    }

    result.append("}");

    return result.toString();
  }
}
