package hexlet.code;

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
}
