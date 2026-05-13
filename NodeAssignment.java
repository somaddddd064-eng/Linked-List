public class NodeAssignment {
    StudentAssignment data;
    NodeAssignment next;

    public NodeAssignment(StudentAssignment data) {
        this.data = data;
        this.next = null;
    }
}