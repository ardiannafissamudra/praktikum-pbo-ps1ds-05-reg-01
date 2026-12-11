<%@page import="classes.JDBC, java.sql.ResultSet"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Daftar Eksperimen</title>
    </head>
    <body>
        <h2>Daftar Eksperimen Model</h2>

        <p><a href="tambaheksperimen.jsp">+ Tambah Eksperimen</a></p>

        <%
            int totalEksperimen = 0;
            double rataAkurasi = 0.0;
            double maksAkurasi = 0.0;

            JDBC db = new JDBC();
            if (db.isConnected) {
                ResultSet rsStat = db.getData(
                        "SELECT COUNT(*) AS total_data, "
                        + "COALESCE(AVG(akurasi), 0) AS rata_akurasi, "
                        + "COALESCE(MAX(akurasi), 0) AS maks_akurasi "
                        + "FROM eksperimen");
                if (rsStat != null && rsStat.next()) {
                    totalEksperimen = rsStat.getInt("total_data");
                    rataAkurasi = rsStat.getDouble("rata_akurasi");
                    maksAkurasi = rsStat.getDouble("maks_akurasi");
                }
        %>

        <div style="margin-bottom: 16px; padding: 10px; border: 1px solid #ccc; width: fit-content;">
            <strong>Ringkasan Statistik:</strong><br />
            Jumlah Total Eksperimen: <strong><%=totalEksperimen%></strong><br />
            Rata-rata Akurasi (%): <strong><%=String.format("%.2f", rataAkurasi)%></strong><br />
            Akurasi Tertinggi (%): <strong><%=String.format("%.2f", maksAkurasi)%></strong>
        </div>

        <table border="1" cellpadding="6" cellspacing="0">
            <tr>
                <th>ID</th>
                <th>Nama Model</th>
                <th>Algoritma</th>
                <th>Akurasi (%)</th>
                <th>Status</th>
                <th>Aksi</th>
            </tr>
            <%
                ResultSet rsData = db.getData("SELECT * FROM eksperimen ORDER BY id ASC");
                while (rsData != null && rsData.next()) {
                    int idExp = rsData.getInt("id");
                    String modelExp = rsData.getString("nama_model");
                    String algoExp = rsData.getString("algoritma");
                    double accExp = rsData.getDouble("akurasi");
                    String statusExp = (accExp >= 80.0) ? "Baik" : "Perlu Ditingkatkan";

                    out.print("<tr>");
                    out.print("<td>" + idExp + "</td>");
                    out.print("<td>" + modelExp + "</td>");
                    out.print("<td>" + algoExp + "</td>");
                    out.print("<td>" + accExp + "</td>");
                    out.print("<td>" + statusExp + "</td>");
                    out.print("<td><a href='editeksperimen.jsp?id=" + idExp + "'>Update</a></td>");
                    out.print("</tr>");
                }
                db.disconnect();
            } else {
                out.print("<p>" + db.message + "</p>");
        %>
        <table border="1" cellpadding="6" cellspacing="0">
            <tr>
                <th>ID</th>
                <th>Nama Model</th>
                <th>Algoritma</th>
                <th>Akurasi (%)</th>
                <th>Status</th>
                <th>Aksi</th>
            </tr>
            <%
            }
            %>
        </table>
    </body>
</html>