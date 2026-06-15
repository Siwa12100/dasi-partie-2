package com.insa.nicojean.td2.web.modele.seance;

import com.insa.nicojean.td2.web.modele.Action;
import instructif.metier.service.ServiceSeanceSoutien;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.servlet.http.HttpServletRequest;

public class SoumettrebilanAction extends Action {

    @Override
    public void execute(HttpServletRequest request) {
        try {
            JsonObject body = Json.createReader(request.getInputStream()).readObject();
            
            Long id = Long.valueOf(body.getInt("id"));
            String compteRendu = body.getString("compteRendu");
            ServiceSeanceSoutien service = new ServiceSeanceSoutien();
            boolean succes = service.soumettreBilan(id, compteRendu);
            request.setAttribute("succes", succes);
            if (!succes) {
                request.setAttribute("codeRetour", 400);
                request.setAttribute("message", "Impossible de soumettre le bilan");
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("succes", false);
            request.setAttribute("codeRetour", 500);
            request.setAttribute("message", "Erreur serveur");
        }
    }
}
