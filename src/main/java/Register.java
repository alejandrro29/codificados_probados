

import com.mycompany.codificados_aprobados.Login;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Register extends HttpServlet {


    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet Register</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet Register at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

   
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

   
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        String url = "jdbc:mysql://localhost:3306/codificados_probados";
        String username = "root";
        String passworddb = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Login.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        try {
            Connection conn = DriverManager.getConnection(url, username, passworddb);
            Statement stmt = conn.createStatement();

            int rowsInserted = stmt.executeUpdate("INSERT INTO usuarios (correo,clave) VALUES  ('"+email+"','"+password+"')");

            if (rowsInserted > 0) {
                response.setContentType("text/html;charset=UTF-8");
                try (PrintWriter out = response.getWriter()) {
                    out.println("<html><body>");
                    out.println("<h2>Bienvenido, " + email + "</h2>");
                    out.println("<p>Tu contraseña es: " + password + "</p>");
                    out.println("</html></body>");

                }
            } else {
                response.sendRedirect("index.html");
            }

        } catch (SQLException ex) {
            response.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = response.getWriter()) {
                out.println("<html><body>");
                out.println("<h2>Error</h2>");
                out.println("<p>En base de datos</p>");
                out.println(ex.getSQLState());
                out.println(ex.getMessage());
                out.println("</html></body>");
            }
        }
    }
    
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
