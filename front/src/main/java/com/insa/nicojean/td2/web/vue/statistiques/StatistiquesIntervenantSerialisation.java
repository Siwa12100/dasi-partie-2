package com.insa.nicojean.td2.web.vue.statistiques;

import com.insa.nicojean.td2.web.vue.Serialisation;
import instructif.metier.modele.College;
import instructif.metier.modele.StatistiquesIntervenant;
import jakarta.json.Json;
import jakarta.json.JsonArrayBuilder;
import jakarta.json.JsonObjectBuilder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class StatistiquesIntervenantSerialisation extends Serialisation {

    @Override
    public void appliquer(HttpServletRequest request, HttpServletResponse response) throws IOException {
        StatistiquesIntervenant stats = (StatistiquesIntervenant) request.getAttribute("stats");
        response.setContentType("application/json");

      JsonArrayBuilder jsonColleges = Json.createArrayBuilder();

        List<College> colleges = stats.getColleges();
      for (College college : colleges) {
        jsonColleges.add(Json.createObjectBuilder()
            .add("id", college.getId())
            .add("nom", college.getNom())
            .add("adresse", college.getAdresse())
            .add("academie", college.getAcademie())
            .add("latitude", college.getLatitude())
            .add("longitude", college.getLongitude()));
        }

      JsonObjectBuilder json = Json.createObjectBuilder()
          .add("entretiensNb", stats.getEntretiensNb())
          .add("moyenneDuree", stats.getMoyenneDuree())
          .add("colleges", jsonColleges);

      try (PrintWriter out = response.getWriter()) {
        out.print(json.build().toString());
        out.close();
      }
    }
}
