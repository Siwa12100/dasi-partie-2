package com.insa.nicojean.td2.web.modele.eleve;

import instructif.metier.modele.Eleve;
import instructif.metier.modele.Niveau;
import instructif.metier.service.ServiceEleve;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

import com.insa.nicojean.td2.web.modele.Action;

public class InscrireEleveAction extends Action {

    private Niveau parseNiveau(String classe) {
        if (classe == null) {
            throw new IllegalArgumentException("classe manquante");
        }
        switch (classe) {
            case "6":
            case "SIXIEME":
                return Niveau.SIXIEME;
            case "5":
            case "CINQUIEME":
                return Niveau.CINQUIEME;
            case "4":
            case "QUATRIEME":
                return Niveau.QUATRIEME;
            case "3":
            case "TROISIEME":
                return Niveau.TROISIEME;
            default:
                throw new IllegalArgumentException("classe invalide: " + classe);
        }
    }

    @Override
    public void execute(HttpServletRequest request) {
        try {
            JsonObject body = Json.createReader(request.getInputStream()).readObject();
            String dateNaissanceStr = body.getString("dateNaissance", null);
            Date dateNaissance = null;
            if (dateNaissanceStr != null && !dateNaissanceStr.isBlank()) {
                LocalDate localDate = LocalDate.parse(dateNaissanceStr);
                dateNaissance = Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
            }
            
            Eleve eleve = new Eleve(
                body.getString("nom"),
                body.getString("prenom"),
                dateNaissance,
                body.getString("mail"),
                body.getString("motDePasse"),
                null, // college set par le service
                parseNiveau(body.getString("classe"))
            );
            String codeEtablissement = body.getString("codeEtablissement");

            boolean ok = new ServiceEleve().inscrireEleve(eleve, codeEtablissement);
            request.setAttribute("succes", ok);
            if (!ok) {
                request.setAttribute("codeRetour", 400);
                request.setAttribute("message", "Inscription impossible (email ou établissement invalide)");
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("succes", false);
            request.setAttribute("codeRetour", 500);
            request.setAttribute("message", "Erreur lors de l'inscription");
        }
    }
}
