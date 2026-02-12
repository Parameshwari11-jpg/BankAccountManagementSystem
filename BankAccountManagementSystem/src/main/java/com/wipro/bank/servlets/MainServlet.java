package com.wipro.bank.servlets;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.wipro.bank.bean.BankBean;
import com.wipro.bank.service.Administrator;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	Administrator admin = new Administrator();
	public String addRecord(HttpServletRequest request)
	{
		try {
			BankBean bean = new BankBean();
			bean.setCustomerName(request.getParameter("customerName"));
			bean.setAccountType(request.getParameter("accountType"));
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Date date = sdf.parse(request.getParameter("openingDate"));
			bean.setOpeningDate(date);
			bean.setBalance(Integer.parseInt(request.getParameter("balance")));
			bean.setContact(request.getParameter("contact"));
			bean.setRemarks(request.getParameter("remarks"));
			return admin.addRecord(bean);
		}catch(Exception e)
		{
			return "FAIL";
		}
	}
	public BankBean viewRecord(HttpServletRequest request)
	{
		try {
			String name=request.getParameter("customerName");
			SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
			Date date = sdf.parse(request.getParameter("openingDate"));
			return admin.viewRecord(name, date);
		}catch(Exception e)
		{
			return null;
		}
	}
	public List<BankBean> viewAllRecords(HttpServletRequest request)
	{
		return admin.viewAllRecords();
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String operation = request.getParameter("operation");
		if(operation.equals("Add Record"))
		{
			String result = addRecord(request);
			if(result.equals("FAIL") || result.equals("Invalid Input"))
			{
				response.sendRedirect("error.html");
			}
			else
			{
				response.sendRedirect("success.html");
			}
		}
		
		else if(operation.equals("viewRecord"))
		{
			BankBean bean = viewRecord(request);
			RequestDispatcher rd = request.getRequestDispatcher("displayAccount.jsp");
			if(bean == null)
			{
				request.setAttribute("message","No matching records exists!Please try again!");
			}
			else
			{
				request.setAttribute("bankBean",bean);
			}
			rd.forward(request, response);
		}
		else if(operation.equals("viewAllRecords"))
		{
			List<BankBean> list = viewAllRecords(request);
			if(list.isEmpty())
			{
				request.setAttribute("message","No records available!");
				RequestDispatcher rd = request.getRequestDispatcher("displayAllAccounts.jsp");
				rd.forward(request, response);
			}
			else
			{
				request.setAttribute("accountList",list);
				RequestDispatcher rd = request.getRequestDispatcher("displayAllAccounts.jsp");
				rd.forward(request, response);
			}
		}
	}
}
