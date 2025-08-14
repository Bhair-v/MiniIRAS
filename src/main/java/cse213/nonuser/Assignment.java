package cse213.nonuser;


import java.io.Serializable;
import java.time.LocalDate;

public class Assignment extends IRASDocument implements Serializable {
    private LocalDate dueDate;

    public Assignment(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public Assignment(int creatorId, LocalDate dateOfCreation, String content, LocalDate dueDate) {
        super(creatorId, dateOfCreation, content);
        this.dueDate = dueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    @Override
    public String toString() {
        return "Assignment{" +
                "dueDate=" + dueDate +
                ", creatorId=" + creatorId +
                ", dateOfCreation=" + dateOfCreation +
                ", content='" + content + '\'' +
                '}';
    }
}
