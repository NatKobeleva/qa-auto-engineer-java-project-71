package hexlet.code;

import static org.junit.jupiter.api.Assertions.assertEquals;

import hexlet.code.formatters.PlainFormatter;
import java.util.List;
import org.junit.jupiter.api.Test;

public class PlainFormatterTest {

  @Test
  void testAdded() {
    DiffNode node = new DiffNode("verbose", DiffNode.Status.ADDED, null, true);

    String result = PlainFormatter.format(List.of(node));

    assertEquals("Property 'verbose' was added with value: true", result);
  }

  @Test
  void testRemoved() {
    DiffNode node = new DiffNode("proxy", DiffNode.Status.REMOVED, "123.234.53.22", null);

    String result = PlainFormatter.format(List.of(node));

    assertEquals("Property 'proxy' was removed", result);
  }

  @Test
  void testChangedString() {
    DiffNode node = new DiffNode("host", DiffNode.Status.CHANGED, "old value", "new value");

    String result = PlainFormatter.format(List.of(node));

    assertEquals("Property 'host' was updated. From 'old value' to 'new value'", result);
  }

  @Test
  void testChangedNumber() {
    DiffNode node = new DiffNode("timeout", DiffNode.Status.CHANGED, 50, 20);

    String result = PlainFormatter.format(List.of(node));

    assertEquals("Property 'timeout' was updated. From 50 to 20", result);
  }

  @Test
  void testComplexValue() {
    DiffNode node = new DiffNode("numbers", DiffNode.Status.CHANGED, List.of(1, 2, 3), false);

    String result = PlainFormatter.format(List.of(node));

    assertEquals("Property 'numbers' was updated. From [complex value] to false", result);
  }
}
