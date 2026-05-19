package com.hospital.servlet;
import com.hospital.dao.HospitalDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet("/DeletePatientServlet")
public class DeletePatientServlet extends  HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
			try {
			int id = Integer.parseInt(request.getParameter("patientID"));
			boolean ok = new HospitalDAO().deletePatient(id);
			request.setAttribute("message",
			ok ? "Patient deleted successfully!" : "Patient ID not found.");
			request.setAttribute("msgType", ok ? "success" : "danger");
			} catch (Exception e) {
			request.setAttribute("message", "Invalid Patient ID.");
			request.setAttribute("msgType", "danger");
			}
			request.getRequestDispatcher("patientdelete.jsp").forward(request, response);
			}
			}

