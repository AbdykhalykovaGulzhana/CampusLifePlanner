public class ClubEvent extends PlanItem {
    public String clubName;

    public ClubEvent(String title, String clubName, int estimatedHours, int daysUntilDue) {
        super(title, estimatedHours, daysUntilDue);
        this.clubName = clubName;
    }

    public void display() {
        System.out.println("Club Event: " + title + "\n" + "Club: " + clubName + "\n" + "Days left: " + daysUntilDue + "\n" + "Completed: " + completed);
    }
}
