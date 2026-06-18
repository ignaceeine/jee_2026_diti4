package sn.diti4_2026_jee;

import java.io.*;
import java.util.List;

import jakarta.inject.Inject;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import sn.diti4_2026_jee.dto.PersonneDTO;
import sn.diti4_2026_jee.service.IPersonne;
import sn.diti4_2026_jee.service.PersonneService;

@WebServlet(name = "helloServlet", value = "/personne")
public class HelloServlet extends HttpServlet {
    @Inject
    private IPersonne personneService;
    //private static final IPersonne personneService = new PersonneService();

    public void init() {

    }



    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        String action = request.getParameter("action") != null ? request.getParameter("action") : "" ;
        RequestDispatcher  dispatcher;
        int id;

        switch (action) {
            case "addPersonne":
                dispatcher =  request.getRequestDispatcher("personne/add.jsp");
                dispatcher.forward(request,response);
                break;
            case "deletePersonne":
                personneService.delete(Integer.parseInt(request.getParameter("id")));
                response.sendRedirect("?action=");
                break;
            case "updatePersonne":
                id = Integer.parseInt(request.getParameter("id"));
                PersonneDTO personne = personneService.findById(id);
                request.setAttribute("personne", personne);
                dispatcher =  request.getRequestDispatcher("personne/edit.jsp");
                dispatcher.forward(request,response);

            default:
                List<PersonneDTO> personnes = personneService.findAll();
                request.setAttribute("personnes", personnes);
                dispatcher =  request.getRequestDispatcher("personne/personne.jsp");
                dispatcher.forward(request,response);
        }

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String action = req.getParameter("action") != null ? req.getParameter("action") : "" ;
        RequestDispatcher  dispatcher;

           switch (action) {
               case "savePersonne":
                   personneService.save(req);
                   resp.sendRedirect("?action=");
                   break;
               case "editPersonne":
                   personneService.update(req);
                   resp.sendRedirect("?action=");
                   break;
           }

    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.doPut(req, resp);
    }

    public void destroy() {
    }
}