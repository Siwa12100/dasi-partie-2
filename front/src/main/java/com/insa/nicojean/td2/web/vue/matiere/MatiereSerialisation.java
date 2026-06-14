package com.insa.nicojean.td2.web.vue.matiere;

import com.insa.nicojean.td2.web.vue.Serialisation;
import instructif.metier.modele.Matiere;
import jakarta.json.Json;
import jakarta.json.JsonObjectBuilder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class MatiereSerialisation extends Serialisation {

    @Override
    public void appliquer(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Matiere matiere = (Matiere) request.getAttribute("matiere");
        response.setContentType("application/json");
        JsonObjectBuilder json = Json.createObjectBuilder()
                .add("id", matiere.getId())
                .add("nom", matiere.getNom());

        try (PrintWriter out = response.getWriter()) {
            out.print(json.build().toString());
            out.close();
        }
    }
}
