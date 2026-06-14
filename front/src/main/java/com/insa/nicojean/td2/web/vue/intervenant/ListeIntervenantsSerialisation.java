package com.insa.nicojean.td2.web.vue.intervenant;

import com.insa.nicojean.td2.web.vue.Serialisation;
import instructif.metier.modele.Intervenant;
import jakarta.json.Json;
import jakarta.json.JsonArrayBuilder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class ListeIntervenantsSerialisation extends Serialisation {

    @Override
    public void appliquer(HttpServletRequest request, HttpServletResponse response) throws IOException {
        List<Intervenant> intervenants = (List<Intervenant>) request.getAttribute("intervenants");
        response.setContentType("application/json");
        JsonArrayBuilder liste = Json.createArrayBuilder();
        for (Intervenant intervenant : intervenants) {
            liste.add(Json.createObjectBuilder()
                    .add("id", intervenant.getId())
                    .add("nom", intervenant.getNom())
                    .add("prenom", intervenant.getPrenom())
                    .add("mail", intervenant.getMail())
                    .add("telephone", intervenant.getTelephone())
                    .add("niveauMin", intervenant.getNiveauMin().toString())
                    .add("niveauMax", intervenant.getNiveauMax().toString()));
        }
        try (PrintWriter out = response.getWriter()) {
            out.print(liste.build().toString());
            out.close();
        }
    }
}
