/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlets;

import dominio.Pokemon;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author juanpheras
 */
@WebServlet(name = "Pokedex", urlPatterns = {"/pokedex"})
public class Pokedex extends HttpServlet {

    private final List<Pokemon> pokemones = new ArrayList<>();

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet Pokedex</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet Pokedex at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (request.getParameter("nombre") == null || request.getParameter("tipo") == null || request.getParameter("nombre").isEmpty() || request.getParameter("tipo").isEmpty() || request.getParameter("numero") == null|| request.getParameter("numero").isEmpty() || request.getParameter("urlImagen") == null || request.getParameter("urlImagen").isBlank()) {
            getServletContext().setAttribute("error", "Por favor llena todos los campos para registrar un pokemon correctamente.");
            response.sendRedirect("index.jsp");
            return;
        }

        if (pokemones.isEmpty()) {
            pokemones.add(new Pokemon(1, "Charmander", "Fuego", "https://img.pokemondb.net/artwork/large/charmander.jpg"));
            pokemones.add(new Pokemon(2, "Bulbasaur", "Agua", "https://www.pokemon.com/static-assets/content-assets/cms2/img/pokedex/full/001.png"));
            pokemones.add(new Pokemon(3, "Pikachu", "Electricidad", "https://i.pinimg.com/736x/bf/95/34/bf953419d76bf747cba69b55e6e03957.jpg"));

        }
        
        pokemones.add(new Pokemon(Integer.parseInt(request.getParameter("numero")), request.getParameter("nombre"), request.getParameter("tipo"), 
                request.getParameter("urlImagen")));
    request.setAttribute(
                "pokemones", pokemones);
        getServletContext()
                .getRequestDispatcher("/pokedex.jsp").forward(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
