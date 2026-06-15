package com.insa.nicojean.td2.web.vue.seance;

import com.insa.nicojean.td2.web.vue.Serialisation;
import instructif.metier.modele.SeanceSoutien;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonObjectBuilder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.format.DateTimeFormatter;

public class SeanceSerialisation extends Serialisation {

    @Override
    public void appliquer(HttpServletRequest request, HttpServletResponse response) throws IOException {
        SeanceSoutien s = (SeanceSoutien) request.getAttribute("seance");
        boolean allowNull = false;
        try {
            allowNull = (boolean) request.getAttribute("allowNull");
        } catch (Exception e) {}
        
        response.setContentType("application/json");
        if (s == null && allowNull == false) {
            Integer code = (Integer) request.getAttribute("codeRetour");
            response.setStatus(code != null ? code : HttpServletResponse.SC_BAD_REQUEST);
            String message = (String) request.getAttribute("message");
            try (PrintWriter out = response.getWriter()) {
                var b = Json.createObjectBuilder().add("succes", false);
                if (message != null) b.add("message", message);
                out.print(b.build().toString());
            }
            return;
        }
        try (PrintWriter out = response.getWriter()) {
            out.print(serialiserSeance(s));
        }
    }

    public static String serialiserSeance(SeanceSoutien s) {
        if (s == null) return "null";
      return serialiserSeanceJson(s).toString();
    }

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public static JsonObject serialiserSeanceJson(SeanceSoutien s) {
      JsonObjectBuilder jsonSeance = Json.createObjectBuilder()
          .add("id", s.getId())
          .add("dateHeure", s.getDateHeure() != null ? s.getDateHeure().format(DATE_FORMAT) : "")
          .add("statut", s.getStatut().toString())
          .add("messageDemande", String.valueOf(s.getMessageDemande()));

      if (s.getLienVisio() != null) {
        jsonSeance.add("lienVisio", s.getLienVisio());
        } else {
        jsonSeance.addNull("lienVisio");
        }

      if (s.getDuree() != null) {
        jsonSeance.add("duree", s.getDuree());
      } else {
        jsonSeance.addNull("duree");
      }

      if (s.getCompteRendu() != null) {
        jsonSeance.add("compteRendu", s.getCompteRendu());
      } else {
        jsonSeance.addNull("compteRendu");
      }

      jsonSeance.add("eleve", Json.createObjectBuilder()
          .add("id", s.getEleve().getId())
          .add("nom", s.getEleve().getNom())
          .add("prenom", s.getEleve().getPrenom())
          .add("classe", s.getEleve().getClasse().getValeur())
          .add("mail", s.getEleve().getMail()));

      jsonSeance.add("theme", Json.createObjectBuilder()
          .add("id", s.getTheme().getId())
          .add("nom", s.getTheme().getNom())
          .add("matiere", Json.createObjectBuilder()
              .add("id", s.getTheme().getMatiere().getId())
              .add("nom", s.getTheme().getMatiere().getNom())));

      if (s.getIntervenant() != null) {
        jsonSeance.add("intervenant", Json.createObjectBuilder()
            .add("id", s.getIntervenant().getId())
            .add("nom", s.getIntervenant().getNom())
            .add("prenom", s.getIntervenant().getPrenom())
            .add("mail", s.getIntervenant().getMail()));
      } else {
        jsonSeance.addNull("intervenant");
      }

      return jsonSeance.build();
    }
}
