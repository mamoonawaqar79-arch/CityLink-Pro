
package CityLikPro;

public class HashTable {

    private class Node {

        Location data;
        Node next;

        Node(Location data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node[] table;
    private int size;
    private int collisions;

    public HashTable(int capacity) {

        table = new Node[capacity];
        size = 0;
        collisions = 0;
    }

    // Custom Hash Function
    private int hashFunction(String name) {

        int hash = 0;

        for (int i = 0; i < name.length(); i++) {
            hash = (hash * 31 + name.charAt(i))
                    % table.length;
        }

        return hash;
    }

    // Insert Location
    public void insert(Location location) {

        int index = hashFunction(location.name);

        if (table[index] != null) {
            collisions++;
        }

        Node newNode = new Node(location);

        newNode.next = table[index];
        table[index] = newNode;

        size++;
    }

    // Search Location
    public Location search(String name) {

        int index = hashFunction(name);

        Node current = table[index];

        while (current != null) {

            if (current.data.name.equalsIgnoreCase(name)) {
                return current.data;
            }

            current = current.next;
        }

        return null;
    }

    // Delete Location
    public boolean delete(String name) {

        int index = hashFunction(name);

        Node current = table[index];
        Node previous = null;

        while (current != null) {

            if (current.data.name.equalsIgnoreCase(name)) {

                if (previous == null) {
                    table[index] = current.next;
                } else {
                    previous.next = current.next;
                }

                size--;
                return true;
            }

            previous = current;
            current = current.next;
        }

        return false;
    }

    // Display Hash Table
    public void display() {

        System.out.println("\n--- LOCATION DIRECTORY ---");

        for (int i = 0; i < table.length; i++) {

            System.out.print("Bucket " + i + ": ");

            Node current = table[i];

            while (current != null) {

                System.out.print(current.data.name + " -> ");
                current = current.next;
            }

            System.out.println("NULL");
        }

        System.out.println("Total Locations: " + size);
        System.out.println("Collisions: " + collisions);

        double loadFactor = (double) size / table.length;

        System.out.println("Load Factor: " + loadFactor);
    }
}
