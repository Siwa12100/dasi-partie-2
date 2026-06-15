package com.insa.nicojean.td2.web.modele.seance;

import com.insa.nicojean.td2.web.controleur.ActionServlet;
import com.insa.nicojean.td2.web.modele.Action;
import instructif.metier.modele.Eleve;
import instructif.metier.modele.SeanceSoutien;
import instructif.metier.service.ServiceEleve;
import instructif.metier.service.ServiceSeanceSoutien;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

public class ObtenirHistoriqueEleveAction extends Action {

    @Override
    public void execute(HttpServletRequest request) {
        try {
            Long idEleve = (Long) request.getAttribute(ActionServlet.REQUEST_ELEVE_ID);
            Eleve eleve = new ServiceEleve().recupererEleve(idEleve);
            List<SeanceSoutien> historique = new ServiceSeanceSoutien().obtenirHistoriqueEleve(eleve);
            request.setAttribute("seances", historique);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("seances", null);
            request.setAttribute("codeRetour", 500);
            request.setAttribute("message", "Erreur lors de la récupération de l'historique");
        }
    }
}
