//public class Task4 {
//    public static void main (String[] args) {
//        Course oop = new Course("OOP", "Dr Lee", 6);
//        Course english = new Course("English", "Ms. Diana", 3);
//        Course discreteMath = new Course("Discrete Math", "Mr. Nurbol", 8);
//
//        AssignmentTask task1 = new AssignmentTask("Project", oop, 3, 1);
//        AssignmentTask task2 = new AssignmentTask("Lab 5", english, 1, 4);
//        AssignmentTask task3 = new AssignmentTask("Assignment 3", discreteMath, 4, 2);
//        AssignmentTask task4 = new AssignmentTask("CourseWork", oop, 2, 3);
//
//        StudySession session1 = new StudySession(oop, 120);
//        StudySession session2 = new StudySession(discreteMath, 90);
//        StudySession session3 = new StudySession(english, 60);
//
//        System.out.println(oop);
//        System.out.println(discreteMath);
//        System.out.println(english);
//
//        System.out.println(task1);
//        System.out.println(task2);
//        System.out.println(task3);
//        System.out.println(task4);
//
//
//        System.out.println(session1);
//        System.out.println(session2);
//        System.out.println(session3);
//
//        task1.markCompleted();
//
//        System.out.println("Assignments:");
//
//        AssignmentTask[] tasks = {task1, task2, task3, task4};
//
//        int totalRemaining = 0;
//
//        for (AssignmentTask task : tasks) {
//
//            if (task.isUrgent()) {
//                System.out.println("Urgent: " + task);
//            } else {
//                System.out.println(task);
//            }
//
//            if (!task.isCompleted()) {
//                totalRemaining += task.getEstimatedHours();
//            }
//        }
//        System.out.println("Total remaining hours: " + totalRemaining);
//
//        double oopHours = 0;
//        double englishHours = 0;
//        double discreteMathHours = 0;
//
//        StudySession[] sessions = {session1, session2, session3};
//        for (StudySession session : sessions) {
//            if (session.getCourse().getName().equals("OOP")) {
//                oopHours += session.hours();
//            }
//            if (session.getCourse().getName().equals("English")) {
//                englishHours += session.hours();
//            }
//            if (session.getCourse().getName().equals("Discrete Math")) {
//                discreteMathHours += session.hours();
//            }
//        }
//        System.out.println("OOP total study hours: " + oopHours);
//        System.out.println("English total study hours: " + englishHours);
//        System.out.println("Discrete Math total study hours: " + discreteMathHours);
//    }
//}
