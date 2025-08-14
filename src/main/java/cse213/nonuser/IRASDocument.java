package cse213.nonuser;

import java.io.Serializable;
import java.time.LocalDate;

public class IRASDocument implements Serializable {
    protected int creatorId;
    protected LocalDate dateOfCreation;
    protected String content;

    public IRASDocument() {
    }

    public IRASDocument(int creatorId, LocalDate dateOfCreation, String content) {
        this.creatorId = creatorId;
        this.dateOfCreation = dateOfCreation;
        this.content = content;
    }

    public int getCreatorId() {
        return creatorId;
    }

    public void setCreatorId(int creatorId) {
        this.creatorId = creatorId;
    }

    public LocalDate getDateOfCreation() {
        return dateOfCreation;
    }

    public void setDateOfCreation(LocalDate dateOfCreation) {
        this.dateOfCreation = dateOfCreation;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return "IRASDocument{" +
                "creatorId=" + creatorId +
                ", dateOfCreation=" + dateOfCreation +
                ", content='" + content + '\'' +
                '}';
    }
}
