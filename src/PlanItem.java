class PlanItem {
    protected String title;
    protected int daysUntilDue;
    protected int estimatedHours;
    protected boolean completed;

    PlanItem(String title, int daysUntilDue, int estimatedHours) {
        this.title = title;
        this.daysUntilDue = daysUntilDue;
        this.estimatedHours = estimatedHours;
        this.completed = false;
    }

    public String getTitle() {
        return title;
    }

    public int getDaysUntilDue() {
        return daysUntilDue;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    public String isUrgent() {
        if (daysUntilDue <= 1 && !completed) {
            return "Very urgent";
        } else if (daysUntilDue <= 3 ) {
            return "Urgent";
        } else {
            return "Urgent";
        }
    }

    public void display() {
        System.out.println("Item: " + title + "\n" + "Days left: " + daysUntilDue + "\n" + "Hours: " + estimatedHours + "\n" + "Completed: " + completed);
    }
}
