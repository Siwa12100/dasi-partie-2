package com.insa.nicojean.td2.web.vue.matiere;

import com.insa.nicojean.td2.web.vue.Serialisation;
import instructif.metier.modele.Matiere;
import jakarta.json.Json;
import jakarta.json.JsonArrayBuilder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class ListeMatieresSerialisation extends Serialisation {

    @Override
    public void appliquer(HttpServletRequest request, HttpServletResponse response) throws IOException {
        List<Matiere> matieres = (List<Matiere>) request.getAttribute("matieres");
        response.setContentType("application/json");
        JsonArrayBuilder liste = Json.createArrayBuilder();
        for (Matiere matiere : matieres) {
            liste.add(Json.createObjectBuilder()
                    .add("id", matiere.getId())
                    .add("nom", matiere.getNom()));
        }
        try (PrintWriter out = response.getWriter()) {
            out.print(liste.build().toString());
            out.close();
        }
    }
}
