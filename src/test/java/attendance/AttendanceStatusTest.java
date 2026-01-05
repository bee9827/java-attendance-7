package attendance;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalTime;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class AttendanceStatusTest {

    public static Stream<Arguments> of() {
        return Stream.of(
                Arguments.of(StandardTime.TEN, LocalTime.of(10, 0), AttendanceStatus.ATTENDANCE),
                Arguments.of(StandardTime.TEN, LocalTime.of(10, 5), AttendanceStatus.ATTENDANCE),
                Arguments.of(StandardTime.TEN, LocalTime.of(10, 6), AttendanceStatus.LATE),
                Arguments.of(StandardTime.TEN, LocalTime.of(10, 31), AttendanceStatus.ABSENCE),
                Arguments.of(StandardTime.THIRTEEN, LocalTime.of(13, 0), AttendanceStatus.ATTENDANCE),
                Arguments.of(StandardTime.THIRTEEN, LocalTime.of(13, 6), AttendanceStatus.LATE),
                Arguments.of(StandardTime.THIRTEEN, LocalTime.of(13, 31), AttendanceStatus.ABSENCE)

        );
    }

    @ParameterizedTest
    @DisplayName("지각 기준시간과 사용자의 시간을 입력받아 상태를 반환한다")
    @MethodSource
    void of(StandardTime standardTime, LocalTime time, AttendanceStatus attendanceStatus) {
        assertThat(AttendanceStatus.of(standardTime, time)).isEqualTo(attendanceStatus);
    }
}
