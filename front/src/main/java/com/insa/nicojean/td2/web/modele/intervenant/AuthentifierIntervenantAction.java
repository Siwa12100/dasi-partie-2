package com.insa.nicojean.td2.web.modele.intervenant;

import com.insa.nicojean.td2.web.modele.Action;
import instructif.metier.modele.Intervenant;
import instructif.metier.service.ServiceIntervenant;
import jakarta.servlet.http.HttpServletRequest;

public class AuthentifierIntervenantAction extends Action {

    @Override
    public void execute(HttpServletRequest request) {
        String mail = request.getParameter("mail");
        String mdp = request.getParameter("mdp");
        ServiceIntervenant service = new ServiceIntervenant();
        Intervenant intervenant = service.authentifierIntervenant(mail, mdp);
        boolean succes = intervenant != null;
        request.setAttribute("succes", succes);
        if (succes) {
            request.setAttribute("intervenantId", intervenant.getId());
        } else {
            request.setAttribute("codeRetour", 401);
        }
    }
}
