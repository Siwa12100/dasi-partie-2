package com.insa.nicojean.td2.web.vue.matiere;

import com.insa.nicojean.td2.web.vue.Serialisation;
import instructif.metier.modele.Theme;
import jakarta.json.Json;
import jakarta.json.JsonObjectBuilder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class ThemeSerialisation extends Serialisation {

    @Override
    public void appliquer(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Theme theme = (Theme) request.getAttribute("theme");
        response.setContentType("application/json");
        JsonObjectBuilder json = Json.createObjectBuilder()
                .add("id", theme.getId())
                .add("nom", theme.getNom())
                .add("matiere", Json.createObjectBuilder()
                        .add("id", theme.getMatiere().getId())
                        .add("nom", theme.getMatiere().getNom()));

        try (PrintWriter out = response.getWriter()) {
            out.print(json.build().toString());
            out.close();
        }
    }
}
