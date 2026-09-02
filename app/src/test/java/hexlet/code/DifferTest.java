package hexlet.code;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class DifferTest {

  @Test
  void testChangedValue() throws Exception {
    String result =
        Differ.generate("src/test/resources/file1.json", "src/test/resources/file2.json");

    assertTrue(result.contains("- timeout: 50"));
    assertTrue(result.contains("+ timeout: 20"));
  }

  @Test
  void testKeyInOnlyFile1() throws Exception {
    String result =
        Differ.generate("src/test/resources/file1.json", "src/test/resources/file2.json");

    assertTrue(result.contains("- proxy: 123.234.53.22"));
  }

  @Test
  void testKeyInOnlyFile2() throws Exception {
    String result =
        Differ.generate("src/test/resources/file1.json", "src/test/resources/file2.json");

    assertTrue(result.contains("+ verbose: true"));
  }

  @Test
  void testSameValue() throws Exception {
    String result =
        Differ.generate("src/test/resources/file1.json", "src/test/resources/file2.json");

    assertTrue(result.contains("host: hexlet.io"));
  }

  @Test
  void testKeysSorted() throws Exception {
    String result =
        Differ.generate("src/test/resources/file1.json", "src/test/resources/file2.json");

    assertTrue(result.indexOf("follow") < result.indexOf("host"));
    assertTrue(result.indexOf("host") < result.indexOf("proxy"));
    assertTrue(result.indexOf("proxy") < result.indexOf("timeout"));
    assertTrue(result.indexOf("timeout") < result.indexOf("verbose"));
  }

  @Test
  void testYamlFiles() throws Exception {
    String result = Differ.generate("src/test/resources/file1.yml", "src/test/resources/file2.yml");

    assertTrue(result.contains("- follow: false"));
    assertTrue(result.contains("  host: hexlet.io"));
    assertTrue(result.contains("- proxy: 123.234.53.22"));
    assertTrue(result.contains("- timeout: 50"));
    assertTrue(result.contains("+ timeout: 20"));
    assertTrue(result.contains("+ verbose: true"));
  }

  @Test
  void testFormatSelection() throws Exception {
    String result =
        Differ.generate("src/test/resources/file1.json", "src/test/resources/file2.json", "plain");

    assertTrue(result.contains("Property 'timeout' was updated. From 50 to 20"));
    assertTrue(result.contains("Property 'proxy' was removed"));
    assertTrue(result.contains("Property 'verbose' was added with value: true"));
  }

  @Test
  void testNestedValues() throws Exception {
    String result =
        Differ.generate("src/test/resources/nested1.json", "src/test/resources/nested2.json");

    String expected =
        """
        {
            chars1: [a, b, c]
          - checked: false
          + checked: true
          - id: 45
          + id: null
            numbers1: [1, 2, 3, 4]
        }""";

    assertEquals(expected, result);
  }
}
