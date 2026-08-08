package triange.iset.metier;

import java.util.ArrayList;

public class Triangles {
    private ArrayList<Triangle> triangles;

    public Triangles() {
        this.triangles = new ArrayList<>();
    }

    public void add(Triangle triangle) {
        this.triangles.add(triangle);
    }

    public boolean remove(Triangle triangle) {
        return this.triangles.remove(triangle);
    }

    public Triangle findByIndex(int index) {
        if(index>=0 && index<this.triangles.size()) {
            return this.triangles.get(index);
        }
        return null;
    }

    public int size() {
        return this.triangles.size();
    }
}
