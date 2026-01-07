package com.codegnan.web;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.util.List;

import com.codegnan.dto.License;
import com.codegnan.service.LicenseService;
import com.codegnan.service.LicenseServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("*.do")
public class ControllerServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    LicenseService service = new LicenseServiceImpl();

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String uri = req.getRequestURI();
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        if (uri.endsWith("list.do")) {
            List<License> list = service.getAllLicenses();
            out.println("<html><body><center>");
            out.println("<h2>Driving Licenses</h2>");
            out.println("<table border='1'>");
            out.println("<tr><th>No</th><th>Name</th><th>DOB</th><th>Vehicle</th><th>Expiry</th></tr>");

            for (License l : list) {
                out.println("<tr>");
                out.println("<td>"+l.getLicNo()+"</td>");
                out.println("<td>"+l.getHolderName()+"</td>");
                out.println("<td>"+l.getDob()+"</td>");
                out.println("<td>"+l.getVehicleType()+"</td>");
                out.println("<td>"+l.getExpiryDate()+"</td>");
                out.println("</tr>");
            }
            out.println("</table></center></body></html>");
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String uri = req.getRequestURI();

        if (uri.endsWith("add.do")) {
            License l = new License(
                Integer.parseInt(req.getParameter("licNo")),
                req.getParameter("holderName"),
                Date.valueOf(req.getParameter("dob")),
                req.getParameter("vehicleType"),
                Date.valueOf(req.getParameter("expiryDate"))
            );
            redirect(service.addLicense(l), req, res);
        }

        else if (uri.endsWith("search.do")) {
            int licNo = Integer.parseInt(req.getParameter("licNo"));
            License license = service.getLicenseById(licNo);
            if (license == null)
                req.getRequestDispatcher("notexisted.html").forward(req,res);
            else {
                PrintWriter out = res.getWriter();
                out.println("<html><body><center>");
                out.println("<h2>License Details</h2>");
                out.println("<p>"+license.getHolderName()+"</p>");
                out.println("</center></body></html>");
            }
        }

        else if (uri.endsWith("editform.do")) {
            int licNo = Integer.parseInt(req.getParameter("licNo"));
            License license = service.getLicenseById(licNo);
            if (license == null)
                req.getRequestDispatcher("notexisted.html").forward(req,res);
            else
                printEditForm(res.getWriter(), license);
        }

        else if (uri.endsWith("update.do")) {
            License license = new License(
                Integer.parseInt(req.getParameter("licNo")),
                req.getParameter("holderName"),
                Date.valueOf(req.getParameter("dob")),
                req.getParameter("vehicleType"),
                Date.valueOf(req.getParameter("expiryDate"))
            );
            redirect(service.updateLicense(license), req, res);
        }

        else if (uri.endsWith("delete.do")) {
            redirect(service.deleteLicense(
                Integer.parseInt(req.getParameter("licNo"))), req, res);
        }
    }

    private void printEditForm(PrintWriter out, License l) {
        out.println("<html><body><center>");
        out.println("<h2>Edit License</h2>");
        out.println("<form action='update.do' method='post'>");
        out.println("<input type='hidden' name='licNo' value='"+l.getLicNo()+"'>");
        out.println("<input name='holderName' value='"+l.getHolderName()+"'><br>");
        out.println("<input type='date' name='dob' value='"+l.getDob()+"'><br>");
        out.println("<input name='vehicleType' value='"+l.getVehicleType()+"'><br>");
        out.println("<input type='date' name='expiryDate' value='"+l.getExpiryDate()+"'><br>");
        out.println("<input type='submit' value='Update'>");
        out.println("</form></center></body></html>");
    }

    private void redirect(String status,
                          HttpServletRequest req,
                          HttpServletResponse res)
            throws ServletException, IOException {

        switch (status) {
            case "success" -> req.getRequestDispatcher("success.html").forward(req,res);
            case "existed" -> req.getRequestDispatcher("existed.html").forward(req,res);
            default -> req.getRequestDispatcher("failure.html").forward(req,res);
        }
    }
}