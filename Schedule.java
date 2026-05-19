public class Schedule {
    private String subject;
    private String room;
    private String time;
    private String day;

    public Schedule(String subject, String room, String time, String day) {
        this.subject = subject;
        this.room = room;
        this.time = time;
        this.day = day;
    }

    // Getters
    public String getSubject() { return subject; }
    public String getRoom() { return room; }
    public String getTime() { return time; }
    public String getDay() { return day; }
}