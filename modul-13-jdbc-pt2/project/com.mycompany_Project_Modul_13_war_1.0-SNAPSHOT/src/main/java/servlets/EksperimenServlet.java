package servlets;

import classes.JDBC;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "EksperimenServlet", urlPatterns = {"/EksperimenServlet"})
public class EksperimenServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        request.setCharacterEncoding("UTF-8");

        String menu = request.getParameter("m");
        String idParam = request.getParameter("id");
        String namaModel = request.getParameter("nama_model");
        String algoritma = request.getParameter("algoritma");
        String akurasiParam = request.getParameter("akurasi");

        String formTujuan = "upd".equals(menu)
                ? "editeksperimen.jsp?id=" + (idParam != null ? idParam : "") + "&error=1"
                : "tambaheksperimen.jsp?error=1";

        if (namaModel == null || namaModel.trim().isEmpty()
                || algoritma == null || algoritma.trim().isEmpty()
                || akurasiParam == null || akurasiParam.trim().isEmpty()) {
            response.sendRedirect(formTujuan);
            return;
        }

        double akurasi;
        try {
            akurasi = Double.parseDouble(akurasiParam.trim().replace(",", "."));
        } catch (NumberFormatException e) {
            response.sendRedirect(formTujuan);
            return;
        }

        if (Double.isNaN(akurasi) || Double.isInfinite(akurasi) || akurasi < 0.0 || akurasi > 100.0) {
            response.sendRedirect(formTujuan);
            return;
        }

        String namaAman = namaModel.trim().replace("'", "''");
        String algoAman = algoritma.trim().replace("'", "''");

        JDBC db = new JDBC();
        if (db.isConnected) {
            if ("upd".equals(menu)) {
                if (idParam != null && !idParam.trim().isEmpty()) {
                    String idAman = idParam.trim().replace("'", "''");
                    db.runQuery("UPDATE eksperimen SET nama_model = '" + namaAman
                            + "', algoritma = '" + algoAman
                            + "', akurasi = " + akurasi
                            + " WHERE id = '" + idAman + "'");
                }
            } else {
                db.runQuery("INSERT INTO eksperimen (nama_model, algoritma, akurasi) VALUES ('"
                        + namaAman + "', '" + algoAman + "', " + akurasi + ")");
            }
            db.disconnect();
        }

        response.sendRedirect("daftareksperimen.jsp");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}