public class AssignmentTask extends PlanItem{
    private Course course;

    public AssignmentTask (String title, Course course, int estimatedHours, int daysUntilDue) {
        super(title, daysUntilDue, estimatedHours);
        this.course = course;
    }

    @Override
    public void display() {
        System.out.println("Item: " + title + "\n" + "Course: " + course + "\n" + "Days left: " + daysUntilDue + "\n" + "Hours: " + estimatedHours + "\n" + "Completed: " + completed);
    }
}
