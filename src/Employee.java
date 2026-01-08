public class Employee implements Component {
    private  String name;
    private  String position;

    public Employee(String name, String position) {
        this.name = name;
        this.position = position;
    }

    @Override
    public void printDetails(String indent) {
        System.out.println(indent + "- Employee: " + name + " (" + position + ")");
    }
}
