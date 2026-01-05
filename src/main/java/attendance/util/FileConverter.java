package attendance.util;

import attendance.Attendance;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class FileConverter {
    private static final String FILE_NAME = "attendances.csv";
    private static final String DEFAULT_DELIMITER = ",";
    private static final DateTimeFormatter DEFAULT_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static List<Attendance> convertAttendance(List<List<String>> lines) {
        return lines.stream()
                .map(FileConverter::createAttendance)
                .toList();
    }

    public static Attendance createAttendance(List<String> params) {
        String name = params.get(0);
        LocalDateTime localDateTime = LocalDateTime.parse(params.get(1), DEFAULT_FORMAT);
        return new Attendance(name, localDateTime.toLocalDate(), localDateTime.toLocalTime());
    }

    public static List<List<String>> readLines() {
        try (BufferedReader bf = new BufferedReader(new FileReader(FILE_NAME))) {
            String line = bf.readLine();    //header
            List<List<String>> lines = new ArrayList<>();
            while ((line = bf.readLine()) != null) {
                List<String> params = Parser.parse(line, DEFAULT_DELIMITER);
                lines.add(params);
            }
            return lines;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
