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
            request.setAttribute("succes", intervenant != null);
            if (intervenant != null) {
                request.setAttribute("intervenantId", intervenant.getId());
            }
        } catch (Exception e) {
            request.setAttribute("succes", false);
        }
    }
}
