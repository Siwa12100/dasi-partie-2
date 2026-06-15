package com.insa.nicojean.td2.web.modele.seance;

import com.insa.nicojean.td2.web.modele.Action;
import instructif.metier.service.ServiceSeanceSoutien;
import jakarta.servlet.http.HttpServletRequest;

public class SoumettrebilanAction extends Action {

    @Override
    public void execute(HttpServletRequest request) {
        try {
            Long id = Long.parseLong(request.getParameter("id"));
            String compteRendu = request.getParameter("compteRendu");
            boolean succes = new ServiceSeanceSoutien().soumettreBilan(id, compteRendu);
            request.setAttribute("succes", succes);
            if (!succes) request.setAttribute("message", "Impossible de soumettre le bilan");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("succes", false);
            request.setAttribute("codeRetour", 500);
            request.setAttribute("message", "Erreur serveur");
        }
    }
}
