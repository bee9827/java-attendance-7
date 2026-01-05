package attendance;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;

public enum StandardTime {
    THIRTEEN(LocalTime.of(13, 0), List.of(DayOfWeek.MONDAY)),
    TEN(LocalTime.of(10, 0), List.of(
            DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY, DayOfWeek.THURSDAY, DayOfWeek.FRIDAY
    )),
    ;
    private static final StandardTime[] values = StandardTime.values();
    private final LocalTime limit;
    private final List<DayOfWeek> dayOfWeek;

    StandardTime(LocalTime limit, List<DayOfWeek> dayOfWeek) {
        this.limit = limit;
        this.dayOfWeek = dayOfWeek;
    }

    public static StandardTime from(DayOfWeek dayOfWeek) {
        for (StandardTime value : values) {
            if (value.dayOfWeek.contains(dayOfWeek)) {
                return value;
            }
        }
        return null;
    }

    public LocalTime getLimit() {
        return limit;
    }
}
