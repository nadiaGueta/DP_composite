import java.util.ArrayList;
import java.util.List;

public class Team implements Component{
    private  String name ;
    private  List<Component> members = new ArrayList<>();

public Team(String name ){
    this.name = name ;

}

    @Override
    public void printDetails(String indent) {
        System.out.println(indent + "+ Team: " + name);
        for (Component c : members) {
            c.printDetails(indent + "  ");
        }
    }

    public void  addComponent(Component c){

       members.add(c); ;
    }
}
