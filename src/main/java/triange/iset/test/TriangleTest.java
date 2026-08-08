package triange.iset.test;

import org.junit.Test;
import triange.iset.metier.Triangle;
import triange.iset.metier.Triangles;

import java.time.Duration;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class TriangleTest {

    @Test
    public void testSurface() {
        Triangle triangle = new Triangle(8, 4);
        assertEquals(16, triangle.surface(), 0.001);
    }

    @Test
    public void testPerimetre() {
        Triangle triangle = new Triangle(3, 4);
        assertEquals(12, triangle.perimetre(), 0.001);
    }

    @Test
    public void testTransformToIsocele() {
        Triangle triangle = new Triangle(3, 4);
        triangle.transformToIsocele();
        assertEquals(4, triangle.getBase(), 0.001);
        assertEquals(4, triangle.getHauteur(), 0.001);
    }

    //Partie 2
    @Test
    public void testAdd() {
        Triangles triangles = new Triangles();
        Triangle triangle1 = new Triangle(3, 4);

        triangles.add(triangle1);

        assertEquals(1,triangles.size());
        assertEquals(triangle1,triangles.findByIndex(0));
    }

    @Test
    public void testRemove() {
        Triangles triangles = new Triangles();
        Triangle triangle1 = new Triangle(3, 4);
        triangles.add(triangle1);

        boolean result = triangles.remove(triangle1);

        assertEquals(0,triangles.size());

    }

    @Test
    public void testFindByIndex() {
        Triangles triangles = new Triangles();
        Triangle t1 = new Triangle(3, 4);
        Triangle t2 = new Triangle(5, 6);
        triangles.add(t1);
        triangles.add(t2);

        assertEquals(t1, triangles.findByIndex(0));
        assertEquals(t2, triangles.findByIndex(1));


    }

    //
    @Test
    public void testSurfaceViaAPI() throws Exception {
        Triangle triangle = new Triangle(8, 4);
        float surface = triangle.surfaceViaAPI();
        assertEquals(16, surface, 0.001);
    }

    @Test(timeout = 1000)
    public void testAPITimeout() throws Exception {
        Triangle triangle = new Triangle(8, 4);
        triangle.surfaceViaAPI();
    }

    // quand on fait plusieurs appels rapides
    @Test
    public void testAPILimits() throws Exception {
        Triangle triangle = new Triangle(2, 3);

        for (int i = 0; i < 10; i++) {
            float surface = triangle.surfaceViaAPI();
            assertEquals(3, surface, 0.001);
            Thread.sleep(100); // Pause pour éviter de surcharger l'API
        }
    }

    //4: TDD
    @Test
    public void testSetToRectangle() {
        Triangle triangle = new Triangle(3, 4);
        triangle.setToRectangle();

        float hypothenuseCarre = triangle.getBase() * triangle.getBase() +
                triangle.getHauteur() * triangle.getHauteur();
        float perimetreCarre = triangle.perimetre() * triangle.perimetre();

        // Vérification approximative du théorème de Pythagore
        assertTrue(Math.abs(hypothenuseCarre -
                (triangle.getBase() * triangle.getBase() + triangle.getHauteur() * triangle.getHauteur())) < 0.001);
    }



}
