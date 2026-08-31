package hexlet.code.formatters;

import static org.junit.jupiter.api.Assertions.assertEquals;

import hexlet.code.DiffNode;
import java.util.List;
import org.junit.jupiter.api.Test;

class StylishFormatterTest {

  @Test
  void testUnchanged() {
    DiffNode node = new DiffNode("host", DiffNode.Status.UNCHANGED, "hexlet.io", "hexlet.io");

    String result = StylishFormatter.format(List.of(node));

    String expected =
        """
            {
                host: hexlet.io
            }""";

    assertEquals(expected, result);
  }

  @Test
  void testRemoved() {
    DiffNode node = new DiffNode("proxy", DiffNode.Status.REMOVED, "123.234.53.22", null);

    String result = StylishFormatter.format(List.of(node));

    String expected =
        """
            {
              - proxy: 123.234.53.22
            }""";

    assertEquals(expected, result);
  }

  @Test
  void testAdded() {
    DiffNode node = new DiffNode("verbose", DiffNode.Status.ADDED, null, true);

    String result = StylishFormatter.format(List.of(node));

    String expected =
        """
            {
              + verbose: true
            }""";

    assertEquals(expected, result);
  }

  @Test
  void testChanged() {
    DiffNode node = new DiffNode("timeout", DiffNode.Status.CHANGED, 50, 20);

    String result = StylishFormatter.format(List.of(node));

    String expected =
        """
            {
              - timeout: 50
              + timeout: 20
            }""";

    assertEquals(expected, result);
  }

  @Test
  void testSeveralNodes() {
    List<DiffNode> diff =
        List.of(
            new DiffNode("host", DiffNode.Status.UNCHANGED, "hexlet.io", "hexlet.io"),
            new DiffNode("proxy", DiffNode.Status.REMOVED, "123.234.53.22", null),
            new DiffNode("timeout", DiffNode.Status.CHANGED, 50, 20),
            new DiffNode("verbose", DiffNode.Status.ADDED, null, true));

    String result = StylishFormatter.format(diff);

    String expected =
        """
        {
            host: hexlet.io
          - proxy: 123.234.53.22
          - timeout: 50
          + timeout: 20
          + verbose: true
        }""";

    assertEquals(expected, result);
  }
}
