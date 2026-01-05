package attendance.util;

import java.util.Arrays;
import java.util.List;

public class Parser {
    public static List<String> parse(String target, String delimiter) {
        return Arrays.stream(target.split(delimiter))
                .toList();
    }
}
