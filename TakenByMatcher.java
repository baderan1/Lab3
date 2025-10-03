public class TakenByMatcher implements ITaskMatcher {

    private String takenBy;

    public void TakenByMatcher(String takenBy) {
        this.takenBy = takenBy;
    }


    @Override
    public boolean match(Task task) {
        return takenBy.equals(task.Takenby)
    }
}
