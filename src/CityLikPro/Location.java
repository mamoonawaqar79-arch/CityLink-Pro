
package CityLikPro;

public class Location {

    String name;
    char type;
    int index;

    public Location(String name, char type, int index) {

        this.name = name;
        this.type = type;
        this.index = index;
    }

    public boolean isHospital() {
        return type == 'H';
    }

    public void display() {

        System.out.println("Location Name: " + name);

        if (type == 'H') {
            System.out.println("Type: Hospital");
        } else {
            System.out.println("Type: Normal");
        }

        System.out.println("Graph Index: " + index);
    }
}
