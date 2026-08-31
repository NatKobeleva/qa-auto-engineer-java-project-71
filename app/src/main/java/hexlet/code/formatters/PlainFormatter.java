package hexlet.code.formatters;

import hexlet.code.DiffNode;
import java.util.List;

public class PlainFormatter {

  public static String format(List<DiffNode> diff) {
    StringBuilder result = new StringBuilder();

    for (DiffNode node : diff) {
      String key = node.getKey();

      switch (node.getStatus()) {
        case ADDED:
          result
              .append("Property '")
              .append(key)
              .append("' was added with value: ")
              .append(formatValue(node.getNewValue()))
              .append("\n");
          break;

        case REMOVED:
          result.append("Property '").append(key).append("' was removed").append("\n");
          break;

        case CHANGED:
          result
              .append("Property '")
              .append(key)
              .append("' was updated. From ")
              .append(formatValue(node.getOldValue()))
              .append(" to ")
              .append(formatValue(node.getNewValue()))
              .append("\n");
          break;

        case UNCHANGED:
          break;

        default:
          throw new IllegalStateException("Unknown status: " + node.getStatus());
      }
    }

    return result.toString().trim();
  }

  private static String formatValue(Object value) {
    if (value == null) {
      return "null";
    }

    if (value instanceof String) {
      return "'" + value + "'";
    }

    if (value instanceof List || value instanceof java.util.Map) {
      return "[complex value]";
    }

    return value.toString();
  }
}
