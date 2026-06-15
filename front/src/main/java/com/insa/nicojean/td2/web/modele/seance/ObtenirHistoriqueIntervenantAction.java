package com.insa.nicojean.td2.web.modele.seance;

import com.insa.nicojean.td2.web.controleur.ActionServlet;
import com.insa.nicojean.td2.web.modele.Action;
import instructif.metier.modele.Intervenant;
import instructif.metier.modele.SeanceSoutien;
import instructif.metier.service.ServiceIntervenant;
import instructif.metier.service.ServiceSeanceSoutien;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

public class ObtenirHistoriqueIntervenantAction extends Action {

    @Override
    public void execute(HttpServletRequest request) {
        try {
            Long idIntervenant = (Long) request.getAttribute(ActionServlet.REQUEST_INTERVENANT_ID);
            Intervenant intervenant = new ServiceIntervenant().recupererIntervenant(idIntervenant);
            List<SeanceSoutien> seances = new ServiceSeanceSoutien().obtenirHistoriqueIntervenant(intervenant);
            request.setAttribute("seances", seances);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("seances", null);
            request.setAttribute("codeRetour", 500);
            request.setAttribute("message", "Erreur lors de la récupération de l'historique");
        }
    }
}
