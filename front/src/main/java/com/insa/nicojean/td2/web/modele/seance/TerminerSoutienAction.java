package com.insa.nicojean.td2.web.modele.seance;

import com.insa.nicojean.td2.web.modele.Action;
import instructif.metier.service.ServiceSeanceSoutien;
import jakarta.servlet.http.HttpServletRequest;

public class TerminerSoutienAction extends Action {

    @Override
    public void execute(HttpServletRequest request) {
        try {
            Long id = Long.parseLong(request.getParameter("id"));
            ServiceSeanceSoutien service = new ServiceSeanceSoutien();
            boolean succes = service.terminerSoutien(id);
            request.setAttribute("succes", succes);
            if (!succes) {
                request.setAttribute("codeRetour", 400);
                request.setAttribute("message", "Impossible de terminer cette séance");
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("succes", false);
            request.setAttribute("codeRetour", 500);
            request.setAttribute("message", "Erreur serveur");
        }
    }
}
