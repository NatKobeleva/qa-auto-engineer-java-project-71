package hexlet.code;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import java.util.Map;

public class Parser {

  public static Map<String, Object> parse(String content, String format) throws Exception {
    ObjectMapper mapper = getMapper(format);

    return mapper.readValue(content, Map.class);
  }

  private static ObjectMapper getMapper(String format) {
    if (format.equals("yaml")) {
      return new ObjectMapper(new YAMLFactory());
    }

    return new ObjectMapper();
  }
}
