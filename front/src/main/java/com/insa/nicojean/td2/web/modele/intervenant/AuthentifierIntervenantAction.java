package com.insa.nicojean.td2.web.modele.intervenant;

import com.insa.nicojean.td2.web.modele.Action;
import instructif.metier.modele.Intervenant;
import instructif.metier.service.ServiceIntervenant;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.servlet.http.HttpServletRequest;

public class AuthentifierIntervenantAction extends Action {

    @Override
    public void execute(HttpServletRequest request) {
        try {
            String mail = request.getParameter("mail");
            String mdp = request.getParameter("mdp");

            if (mail == null || mdp == null) {
                JsonObject body = Json.createReader(request.getInputStream()).readObject();
                if (mail == null) {
                    mail = body.getString("mail", null);
                }
                if (mdp == null) {
                    mdp = body.getString("mdp", body.getString("motDePasse", null));
                }
            }

            ServiceIntervenant service = new ServiceIntervenant();
            Intervenant intervenant = service.authentifierIntervenant(mail, mdp);
            boolean succes = intervenant != null;
            request.setAttribute("succes", succes);
            if (succes) {
                request.setAttribute("intervenantId", intervenant.getId());
                request.setAttribute("prenom", intervenant.getPrenom());
            } else {
                request.setAttribute("codeRetour", 401);
                request.setAttribute("message", "Identifiants invalides");
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("succes", false);
            request.setAttribute("codeRetour", 500);
            request.setAttribute("message", "Erreur lors de l'authentification");
        }
    }
}
