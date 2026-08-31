package hexlet.code;

import static org.junit.jupiter.api.Assertions.assertEquals;

import hexlet.code.formatters.JsonFormatter;
import java.util.List;
import org.junit.jupiter.api.Test;

class JsonFormatterTest {

  @Test
  void testFormat() {
    List<DiffNode> diff =
        List.of(
            new DiffNode("added", DiffNode.Status.ADDED, null, "value"),
            new DiffNode("removed", DiffNode.Status.REMOVED, 42, null),
            new DiffNode("changed", DiffNode.Status.CHANGED, false, true),
            new DiffNode("unchanged", DiffNode.Status.UNCHANGED, "same", "same"));

    String result = JsonFormatter.format(diff);

    assertEquals(
        "["
            + "{\"key\":\"added\",\"status\":\"ADDED\",\"oldValue\":null,\"newValue\":\"value\"},"
            + "{\"key\":\"removed\",\"status\":\"REMOVED\",\"oldValue\":42,\"newValue\":null},"
            + "{\"key\":\"changed\",\"status\":\"CHANGED\",\"oldValue\":false,\"newValue\":true},"
            + "{\"key\":\"unchanged\",\"status\":\"UNCHANGED\",\"oldValue\":\"same\",\"newValue\":\"same\"}"
            + "]",
        result);
  }
}
