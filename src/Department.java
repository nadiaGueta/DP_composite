import java.util.ArrayList;
import java.util.List;

public class Department implements Component {
    private final String name;
    private  List<Component> children = new ArrayList<>();

    public Department(String name) {
        this.name = name;
    }

    public void addComponent(Component c) {
        children.add(c);
    }

    public void remove(Component c) {
        children.remove(c);
    }

    @Override
    public void printDetails(String indent) {
        System.out.println(indent + "# Department: " + name);
        for (Component c : children) {
            c.printDetails(indent + "  ");
        }
    }
}
