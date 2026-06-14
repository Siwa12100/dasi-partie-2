package com.insa.nicojean.td2.web.vue.matiere;

import com.insa.nicojean.td2.web.vue.Serialisation;
import instructif.metier.modele.Theme;
import jakarta.json.Json;
import jakarta.json.JsonArrayBuilder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class ListeThemesSerialisation extends Serialisation {

    @Override
    public void appliquer(HttpServletRequest request, HttpServletResponse response) throws IOException {
        List<Theme> themes = (List<Theme>) request.getAttribute("themes");
        response.setContentType("application/json");
        JsonArrayBuilder liste = Json.createArrayBuilder();
        for (Theme theme : themes) {
            liste.add(Json.createObjectBuilder()
                    .add("id", theme.getId())
                    .add("nom", theme.getNom())
                    .add("matiere", Json.createObjectBuilder()
                            .add("id", theme.getMatiere().getId())
                            .add("nom", theme.getMatiere().getNom())));
        }
        try (PrintWriter out = response.getWriter()) {
            out.print(liste.build().toString());
            out.close();
        }
    }
}
