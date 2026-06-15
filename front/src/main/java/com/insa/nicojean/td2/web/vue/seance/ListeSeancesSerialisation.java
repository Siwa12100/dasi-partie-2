package com.insa.nicojean.td2.web.vue.seance;

import com.insa.nicojean.td2.web.vue.Serialisation;
import instructif.metier.modele.SeanceSoutien;
import jakarta.json.Json;
import jakarta.json.JsonArrayBuilder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class ListeSeancesSerialisation extends Serialisation {

    @SuppressWarnings("unchecked")
    @Override
    public void appliquer(HttpServletRequest request, HttpServletResponse response) throws IOException {
        List<SeanceSoutien> seances = (List<SeanceSoutien>) request.getAttribute("seances");
        response.setContentType("application/json");
        if (seances == null) {
            Integer code = (Integer) request.getAttribute("codeRetour");
            response.setStatus(code != null ? code : HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            String message = (String) request.getAttribute("message");
            try (PrintWriter out = response.getWriter()) {
                var b = Json.createObjectBuilder().add("succes", false);
                if (message != null) b.add("message", message);
                out.print(b.build().toString());
            }
            return;
        }
        JsonArrayBuilder liste = Json.createArrayBuilder();
        for (SeanceSoutien seance : seances) {
            if (seance == null) liste.addNull();
            else liste.add(SeanceSerialisation.serialiserSeanceJson(seance));
        }
        try (PrintWriter out = response.getWriter()) {
            out.print(liste.build().toString());
        }
    }
}
