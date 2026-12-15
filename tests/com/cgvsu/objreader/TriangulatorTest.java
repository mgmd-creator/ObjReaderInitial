package com.cgvsu.objreader;

import com.cgvsu.math.Vector3f;
import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;
import com.cgvsu.modifications.Triangulator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class TriangulatorTest {

    @Test
    public void testTriangulator(){
        Model m = new Model();
        m.vertices.addAll(List.of(new Vector3f(0, 0, 0),
                new Vector3f(0, 1, 0),
                new Vector3f(0, 1, 0),
                new Vector3f(1, 1, 0),
                new Vector3f(1, 0, 0)));
        Polygon p = new Polygon();
        p.getVertexIndices().addAll(List.of(0, 1, 2, 3));
        m.polygons.add(p);

        Model r = Triangulator.triangulate(m);
        Assertions.assertEquals(2, r.polygons.size());
    }

    @Test
    public void testTriangulatorVertices(){
        Model m = new Model();
        m.vertices.addAll(List.of(new Vector3f(0, 0, 0),
                new Vector3f(0, 1, 0),
                new Vector3f(0, 1, 0),
                new Vector3f(1, 1, 0),
                new Vector3f(1, 0, 0)));
        Polygon p = new Polygon();
        p.getVertexIndices().addAll(List.of(0, 1, 2, 3));
        m.polygons.add(p);

        Model r = Triangulator.triangulate(m);
        Assertions.assertEquals(5, r.vertices.size());
    }

}