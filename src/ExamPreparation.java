public class ExamPreparation extends PlanItem {
    private Course course;

    public ExamPreparation(String title, Course course, int daysUntilDue, int estimatedHours) {
        super(title, daysUntilDue, estimatedHours);
        this.course = course;
    }

    @Override
    public void display() {
        System.out.println("Exam Preparation: " + title + "\n" + "Course: " + course + "\n" + "Days left: " + daysUntilDue + "\n" + "Hours: " + estimatedHours + "\n" + "Completed: " + completed);
    }
}
