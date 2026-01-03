package com.wipro.document.servlet;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import com.wipro.document.bean.DocumentBean;
import com.wipro.document.service.Administrator;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class MainServlet
 */
@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	public String addRecord(HttpServletRequest request) {
		try {
			DocumentBean bean = new DocumentBean();

			bean.setTitle(request.getParameter("title"));
			bean.setType(request.getParameter("type"));
			bean.setSubmitter(request.getParameter("submitter"));
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Date submitDate = sdf.parse(request.getParameter("submitDate"));
			bean.setSubmitDate(submitDate);

			bean.setStatus(request.getParameter("status"));
			bean.setRemarks(request.getParameter("remarks"));

			Administrator admin = new Administrator();
			return admin.addRecord(bean);

		} catch (Exception e) {
			System.out.println(e);
			return null;
		}

	}

	public DocumentBean viewRecord(HttpServletRequest request) {
		try {
			String title = request.getParameter("title");

			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Date submitDate = sdf.parse(request.getParameter("submitDate"));

			Administrator admin = new Administrator();
			return admin.viewRecord(title, submitDate);

		} catch (Exception e) {
			System.out.println(e);
			return null;
		}
	}

	public List<DocumentBean> viewAllRecords(HttpServletRequest request) {

		Administrator admin = new Administrator();
		return admin.viewAllRecords();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		String operation = request.getParameter("operation");

		if (operation.equals("newRecord")) {

			String result = addRecord(request);

			if (result.equals("FAIL")|| result.equals("Invalid Input")) {
				response.sendRedirect("error.html");
			} else {
				response.sendRedirect("success.html");
			}

		} else if (operation.equals("viewRecord")) {

			DocumentBean bean = viewRecord(request);
			request.setAttribute("bean", bean);

			RequestDispatcher rd = request.getRequestDispatcher("displayDocument.jsp");
			rd.forward(request, response);

		} else if (operation.equals("viewAllRecords")) {

			List<DocumentBean> list = viewAllRecords(request);
			request.setAttribute("list", list);

			RequestDispatcher rd = request.getRequestDispatcher("displayAllDocuments.jsp");
			rd.forward(request, response);
		}
	}

}
