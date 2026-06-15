package com.insa.nicojean.td2.web.modele.seance;

import com.insa.nicojean.td2.web.modele.Action;
import instructif.metier.service.ServiceSeanceSoutien;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.servlet.http.HttpServletRequest;

public class AccepterSoutienAction extends Action {

    @Override
    public void execute(HttpServletRequest request) {
        try {
            JsonObject body = Json.createReader(request.getInputStream()).readObject();
            
            Long id = Long.valueOf(body.getInt("id"));
            ServiceSeanceSoutien service = new ServiceSeanceSoutien();
            boolean succes = service.accepterSoutien(id);
            request.setAttribute("succes", succes);
            if (!succes) {
                request.setAttribute("codeRetour", 400);
                request.setAttribute("message", "Impossible d'accepter cette séance");
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("succes", false);
            request.setAttribute("codeRetour", 500);
            request.setAttribute("message", "Erreur serveur");
        }
    }
}
