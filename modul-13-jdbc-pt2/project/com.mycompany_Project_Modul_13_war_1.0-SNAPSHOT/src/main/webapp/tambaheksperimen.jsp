<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Tambah Eksperimen</title>
    </head>
    <body>
        <h2>Tambah Eksperimen Model</h2>

        <%
            if ("1".equals(request.getParameter("error"))) {
                out.print("<p style='color:red;'>Input tidak valid! Pastikan Nama Model &amp; Algoritma terisi, serta Akurasi berupa angka antara 0 sampai 100.</p>");
            }
        %>

        <form method="post" action="EksperimenServlet">
            Nama Model: <input type="text" name="nama_model" maxlength="50" required /><br /><br />
            Algoritma: <input type="text" name="algoritma" maxlength="30" required /><br /><br />
            Akurasi (%): <input type="number" step="any" min="0" max="100" name="akurasi" required /><br /><br />
            <input type="submit" value="Simpan" />
            &nbsp;
            <a href="daftareksperimen.jsp">Kembali ke Daftar Eksperimen</a>
        </form>
    </body>
</html>