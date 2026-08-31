package hexlet.code.formatters;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import hexlet.code.DiffNode;
import java.util.List;

public class JsonFormatter {

  public static String format(List<DiffNode> diff) {
    ObjectMapper mapper = new ObjectMapper();

    try {
      return mapper.writeValueAsString(diff);
    } catch (JsonProcessingException e) {
      throw new IllegalStateException("Failed to format diff as JSON", e);
    }
  }
}
