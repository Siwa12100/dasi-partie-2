package com.insa.nicojean.td2.web.modele.seance;

import com.insa.nicojean.td2.web.controleur.ActionServlet;
import com.insa.nicojean.td2.web.modele.Action;
import instructif.metier.modele.SeanceSoutien;
import instructif.metier.service.ServiceSeanceSoutien;
import jakarta.servlet.http.HttpServletRequest;

public class RecupererSoutienAttribueAction extends Action {

    @Override
    public void execute(HttpServletRequest request) {
        try {
            Long idIntervenant = (Long) request.getAttribute(ActionServlet.REQUEST_INTERVENANT_ID);
            ServiceSeanceSoutien service = new ServiceSeanceSoutien();
            SeanceSoutien seance = service.recupererSoutienAttribue(idIntervenant);
            request.setAttribute("seance", seance);
            request.setAttribute("allowNull", true);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("seance", null);
            request.setAttribute("codeRetour", 500);
            request.setAttribute("message", "Erreur lors de la récupération de la séance attribuée");
        }
    }
}
