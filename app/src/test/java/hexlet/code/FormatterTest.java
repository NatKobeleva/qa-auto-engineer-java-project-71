package hexlet.code;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class FormatterTest {

  @Test
  void testPlainFormat() {
    List<DiffNode> diff = List.of(new DiffNode("key", DiffNode.Status.ADDED, null, "value"));

    String result = Formatter.format(diff, "plain");

    assertEquals("Property 'key' was added with value: 'value'", result);
  }

  @Test
  void testStylishFormat() {
    List<DiffNode> diff = List.of(new DiffNode("key", DiffNode.Status.ADDED, null, "value"));

    String result = Formatter.format(diff, "stylish");

    assertEquals(
        """
                {
                  + key: value
                }""",
        result);
  }

  @Test
  void testJsonFormat() {
    List<DiffNode> diff = List.of(new DiffNode("key", DiffNode.Status.ADDED, null, "value"));

    String result = Formatter.format(diff, "json");

    assertEquals(
        "[{\"key\":\"key\",\"status\":\"ADDED\",\"oldValue\":null,\"newValue\":\"value\"}]",
        result);
  }

  @Test
  void testUnknownFormat() {
    List<DiffNode> diff = List.of(new DiffNode("key", DiffNode.Status.ADDED, null, "value"));

    assertThrows(IllegalArgumentException.class, () -> Formatter.format(diff, "unknown"));
  }
}
