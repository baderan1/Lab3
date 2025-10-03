public class PrioMatcher implements ITaskMatcher {


    private final Prio prio;

    public PrioMatcher(Prio prio) {
        this.prio = prio;
    }

    public boolean match(Task task) {

        return task.getPrio = prio;
    }


}
