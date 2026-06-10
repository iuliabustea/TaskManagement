package DataModel;


public sealed abstract class Task  permits SimpleTask, ComplexTask {
    private int idTask;
    private String name;
    private String status;

    public Task(int idTask, String name, String status) {
        this.idTask = idTask;
        this.name = name;
        this.status = status;
    }

    public abstract int estimateDuration();

    public int getIdTask() {
        return idTask;
    }

    public void setIdTask(int idTask) {
        this.idTask = idTask;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "[idTask=" + idTask + ", name=" + name + ", status=" + status;
    }

    public abstract int getSubTaskCount();
    public abstract String getSubTaskType(int index);
    public abstract String getSubTaskName(int index);
    public abstract String getSubTaskStatus(int index);
    public abstract int getSubTaskStartHour(int index);
    public abstract int getSubTaskEndHour(int index);

    public abstract int getStartHour();
    public abstract int getEndHour();
    public abstract void setStartHour(int starthour);
    public abstract void setEndHour(int endhour);
}
