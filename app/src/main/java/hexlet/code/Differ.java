package hexlet.code;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

public class Differ {

  public static String generate(String filePath1, String filePath2) throws Exception {
    return generate(filePath1, filePath2, "stylish");
  }

  public static String generate(String filePath1, String filePath2, String format)
      throws Exception {

    String content1 = Files.readString(Path.of(filePath1));
    String content2 = Files.readString(Path.of(filePath2));

    String format1 = getFormat(filePath1);
    String format2 = getFormat(filePath2);

    Map<String, Object> data1 = Parser.parse(content1, format1);
    Map<String, Object> data2 = Parser.parse(content2, format2);

    List<DiffNode> diff = buildDiff(data1, data2);

    return Formatter.format(diff, format);
  }

  private static String getFormat(String filePath) {
    if (filePath.endsWith(".yml") || filePath.endsWith(".yaml")) {
      return "yaml";
    }

    return "json";
  }

  private static List<DiffNode> buildDiff(Map<String, Object> data1, Map<String, Object> data2) {
    Set<String> keys = new TreeSet<>();

    keys.addAll(data1.keySet());
    keys.addAll(data2.keySet());

    List<DiffNode> diff = new ArrayList<>();

    for (String key : keys) {
      boolean existsInFirst = data1.containsKey(key);
      boolean existsInSecond = data2.containsKey(key);

      if (!existsInFirst) {
        diff.add(new DiffNode(key, DiffNode.Status.ADDED, null, data2.get(key)));
      } else if (!existsInSecond) {
        diff.add(new DiffNode(key, DiffNode.Status.REMOVED, data1.get(key), null));
      } else if (Objects.equals(data1.get(key), data2.get(key))) {
        diff.add(new DiffNode(key, DiffNode.Status.UNCHANGED, data1.get(key), data2.get(key)));
      } else {
        diff.add(new DiffNode(key, DiffNode.Status.CHANGED, data1.get(key), data2.get(key)));
      }
    }

    return diff;
  }
}
