package mk.ukim.finki.wp.lab.model.exceptions;

public class GroupFullException extends RuntimeException {
    public GroupFullException(String groupName, int maxMembers) {
        super(String.format("Групата '%s' е полна (максимум %d членови)", groupName, maxMembers));
    }
}
