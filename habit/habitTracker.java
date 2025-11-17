package habit;

public class habitTracker {

    private boolean isComplete;
    private String name;

    public habitTracker(boolean isComplete, String name) {
        this.isComplete = isComplete;
        this.name = name;
    }

    public boolean getValue() {
        return isComplete;
    }

    public String getName() {
        return name;
    }

    public void completed() {
        isComplete = true;
    }
}
