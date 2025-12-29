/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import model.TransaksiModel;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.ResultSet;

@WebServlet("/ExportCsv")
public class ExportCsvServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/csv");
        response.setHeader(
            "Content-Disposition",
            "attachment; filename=laporan_transaksi.csv"
        );

        PrintWriter out = response.getWriter();

        out.println("No,Nama Barang,Jumlah,Tanggal");

        TransaksiModel tm = new TransaksiModel();
        ResultSet rs = tm.getLaporanTransaksi();

        int no = 1;
        try {
            while (rs.next()) {
                out.println(
                    no++ + "," +
                    rs.getString("nama_barang") + "," +
                    rs.getInt("jumlah") + "," +
                    rs.getTimestamp("tanggal")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        out.flush();
        out.close();
    }
}
