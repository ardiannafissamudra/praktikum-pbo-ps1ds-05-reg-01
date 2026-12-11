<%@page import="classes.JDBC, java.sql.ResultSet"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Edit Barang</title>
    </head>
    <body>
        <h2>Edit Barang</h2>
        <%
            String id = "";
            String nama = "";
            JDBC db = new JDBC();
            if (db.isConnected) {
                id = request.getParameter("id");
                if (id != null && !id.trim().isEmpty()) {
                    String idAman = id.trim().replace("'", "''");
                    ResultSet rs = db.getData("select * from barang where id_barang = '" + idAman + "'");
                    if (rs != null && rs.next()) {
                        nama = rs.getString("nama");
                    }
                }
                db.disconnect();
            } else {
                out.print(db.message + "<br />");
            }
        %>
        <form method="post" action="BarangServlet?m=upd&id=<%=id%>">
            Nama Barang: <input type="text" name="nama" value="<%=nama%>" required /> <br /><br />
            <input type="submit" value="Edit" />
            &nbsp;
            <a href="DaftarBarang.jsp">Batal</a>
        </form>
    </body>
</html>