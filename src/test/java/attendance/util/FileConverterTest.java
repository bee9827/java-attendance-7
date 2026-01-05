package attendance.util;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class FileConverterTest {

    @Test
    void createAttendance() {
        assertThat(FileConverter.createAttendance(List.of("쿠키", "2024-12-13 10:08")));
    }
}
