package attendance;

import java.time.LocalTime;

public enum AttendanceStatus {
    ATTENDANCE("출석", 0),
    LATE("지각", 5),
    ABSENCE("결석", 30),
    ;
    private final String label;
    private final long limitMinute;

    AttendanceStatus(String label, int limitMinute) {
        this.label = label;
        this.limitMinute = limitMinute;
    }

    public static AttendanceStatus of(StandardTime standard, LocalTime localTime) {
        if (standard == null) {
            return null;
        }
        LocalTime standardTime = standard.getLimit();
        AttendanceStatus standardStatus = ATTENDANCE;

        for (AttendanceStatus status : AttendanceStatus.values()) {
            LocalTime statusLimitTime = standardTime.plusMinutes(status.limitMinute);

            if (localTime.isAfter(statusLimitTime)){
                standardStatus = status;
            }
        }
        return standardStatus;
    }

    public String getLabel() {
        return label;
    }

    public long getLimitMinute() {
        return limitMinute;
    }
}
