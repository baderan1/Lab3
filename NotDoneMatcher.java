public class NotDoneMatcher implements ITaskMatcher {


    public boolean match(Task task) {

        return task.getstate != Taskstate.DONE;


    }


}
