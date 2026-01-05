package attendance;

import java.time.LocalDate;
import java.time.LocalTime;

public class Attendance {
    private final String nickName;
    private LocalDate localDate;
    private LocalTime localTime;

    public Attendance(String nickName, LocalDate localDate, LocalTime localTime) {
        this.nickName = nickName;
        this.localDate = localDate;
        this.localTime = localTime;
    }

    public void update(LocalTime localTime) {
        this.localTime = localTime;
    }

    public boolean isSameName(String nickName) {
        return this.nickName.equals(nickName);
    }

    public boolean equals(String nickName, LocalDate date) {
        return this.nickName.equals(nickName) && this.localDate.isEqual(date);
    }

    public String getNickName() {
        return nickName;
    }
}
