package com.cgvsu.modifications;

import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;

import java.util.ArrayList;
import java.util.List;

public class Triangulator {
    public static Model triangulate(Model m) {
        Model result = new Model();
        for (Polygon p : m.polygons) {
            result.polygons.addAll(triangulatePolygon(p));
        }
        result.vertices.addAll(m.vertices);
        return result;
    }

    private static List<Polygon> triangulatePolygon(Polygon p) {
        List<Polygon> answer = new ArrayList<>();
        for (int i = 1; i < p.getVertexIndices().size() - 1; i++) {
            Polygon x = new Polygon();
            x.getVertexIndices().addAll(List.of(p.getVertexIndices().get(0), p.getVertexIndices().get(i), p.getVertexIndices().get(i + 1)));
            answer.add(x);
        }
        return answer;
    }
}
