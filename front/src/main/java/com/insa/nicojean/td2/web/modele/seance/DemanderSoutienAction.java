package com.insa.nicojean.td2.web.modele.seance;

import com.insa.nicojean.td2.web.controleur.ActionServlet;
import com.insa.nicojean.td2.web.modele.Action;
import instructif.metier.modele.Eleve;
import instructif.metier.modele.SeanceSoutien;
import instructif.metier.modele.Theme;
import instructif.metier.service.ServiceEleve;
import instructif.metier.service.ServiceMatiere;
import instructif.metier.service.ServiceSeanceSoutien;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.servlet.http.HttpServletRequest;

public class DemanderSoutienAction extends Action {

    @Override
    public void execute(HttpServletRequest request) {
        try {
            JsonObject body = Json.createReader(request.getInputStream()).readObject();
        
            Long idEleve = (Long) request.getAttribute(ActionServlet.REQUEST_ELEVE_ID);
            Long idTheme = Long.valueOf(body.getString("idTheme"));
            String description = body.getString("description");

            Eleve eleve = new ServiceEleve().recupererEleve(idEleve);
            Theme theme = new ServiceMatiere().recupererTheme(idTheme);

            ServiceSeanceSoutien service = new ServiceSeanceSoutien();
            SeanceSoutien seance = service.demanderSoutien(eleve, theme, description);
            request.setAttribute("succes", seance != null);
            request.setAttribute("seance", seance);
        } catch (Exception e) {
            e.printStackTrace();
            // Définir message erreur de la réponse http
            request.setAttribute("erreur", "Erreur lors de l'authentification de l'élève");
            // Modifier code retour http
            request.setAttribute("codeRetour", 500);
            request.setAttribute("seance", null);
        }
    }
}
