package com.insa.nicojean.td2.web.vue.intervenant;

import com.insa.nicojean.td2.web.vue.Serialisation;
import instructif.metier.modele.Intervenant;
import jakarta.json.Json;
import jakarta.json.JsonObjectBuilder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class IntervenantSerialisation extends Serialisation {

    @Override
    public void appliquer(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Intervenant intervenant = (Intervenant) request.getAttribute("intervenant");
        response.setContentType("application/json");
        JsonObjectBuilder json = Json.createObjectBuilder();
        if (intervenant != null) {
            json.add("id", intervenant.getId())
                    .add("nom", intervenant.getNom())
                    .add("prenom", intervenant.getPrenom())
                    .add("mail", intervenant.getMail())
                    .add("telephone", intervenant.getTelephone())
                    .add("niveauMin", intervenant.getNiveauMin().toString())
                    .add("niveauMax", intervenant.getNiveauMax().toString());
        } else {
            json.addNull("intervenant");
        }

        try (PrintWriter out = response.getWriter()) {
            out.print(json.build().toString());
            out.close();
        }
    }
}
