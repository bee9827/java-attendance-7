package attendance;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.DayOfWeek;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class StandardTimeTest {

    public static Stream<Arguments> from() {
        return Stream.of(
                Arguments.of(DayOfWeek.MONDAY,StandardTime.THIRTEEN),
                Arguments.of(DayOfWeek.TUESDAY,StandardTime.TEN),
                Arguments.of(DayOfWeek.WEDNESDAY,StandardTime.TEN),
                Arguments.of(DayOfWeek.THURSDAY,StandardTime.TEN),
                Arguments.of(DayOfWeek.FRIDAY,StandardTime.TEN),
                Arguments.of(DayOfWeek.SATURDAY,null),
                Arguments.of(DayOfWeek.SUNDAY,null)
        );
    }

    @ParameterizedTest
    @DisplayName("요일별 출석 기준 시간을 리턴한다")
    @MethodSource
    void from(DayOfWeek dayOfWeek, StandardTime expected) {
        assertThat(StandardTime.from(dayOfWeek)).isEqualTo(expected);
    }
}
