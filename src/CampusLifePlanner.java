import java.util.ArrayList;

public class CampusLifePlanner {
    public static void main(String[] args) {

        Course oop = new Course("OOP", "Dr Lee", 6);
        Course discreteMath = new Course("Discrete Math", "Mr. Nurbol", 8);
        Course english = new Course("English", "Ms. Diana", 3);

        ArrayList<PlanItem> items = new ArrayList<>();

        items.add(new AssignmentTask("Lab 5", english, 1, 4));
        items.add(new AssignmentTask("Assignment 3", discreteMath, 4, 2));
        items.add(new AssignmentTask("CourseWork", oop, 2, 3));
        items.add(new ExamPreparation("Midterm", oop, 3, 3));
        items.add(new ClubEvent("Cyber security", "Hackers", 2, 5));

        System.out.println("Plan items: ");

        for (PlanItem item : items) {
            item.display();
            System.out.println("Urgency: " + item.isUrgent()) ;
        }

        items.get(0).markCompleted();

        int leftHours = 0;

        for (PlanItem item : items) {
            if (item.isCompleted()) {
                leftHours += item.getEstimatedHours();
            }
        }
        System.out.println("Total left hours: " + leftHours);
    }
}
