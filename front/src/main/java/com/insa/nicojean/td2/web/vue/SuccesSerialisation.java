package com.insa.nicojean.td2.web.vue;

import jakarta.json.Json;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class SuccesSerialisation extends Serialisation {
    @Override
    public void appliquer(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("application/json;charset=UTF-8");
        Object succesAttr = request.getAttribute("succes");
        boolean succes = succesAttr instanceof Boolean && (Boolean) succesAttr;
        if (!succes) {
            Integer code = (Integer) request.getAttribute("codeRetour");
            response.setStatus(code != null ? code : HttpServletResponse.SC_BAD_REQUEST);
        }
        try (PrintWriter out = response.getWriter()) {
            var builder = Json.createObjectBuilder().add("succes", succes);
            String message = (String) request.getAttribute("message");
            if (message != null) builder.add("message", message);
            out.print(builder.build().toString());
        }
    }
}
