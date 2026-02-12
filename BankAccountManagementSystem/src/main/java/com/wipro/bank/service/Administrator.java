package com.wipro.bank.service;

import java.util.Date;
import java.util.List;

import com.wipro.bank.bean.BankBean;
import com.wipro.bank.dao.BankDAO;
import com.wipro.bank.util.InvalidInputException;

public class Administrator {
	BankDAO dao = new BankDAO();
	public String addRecord(BankBean bankBean)
	{
		try {
			if(bankBean == null ||
				bankBean.getCustomerName() == null ||
				bankBean.getOpeningDate() == null )
			{
				throw new InvalidInputException();
			}
			if(bankBean.getCustomerName().length() < 2)
			{
				return "Invalid Customer Name";
			}
			if(bankBean.getOpeningDate().after(new Date()))
			{
				return "Invalid Date";
			}
			if(dao.recordExists(bankBean.getCustomerName(),bankBean.getOpeningDate()))
			{
				return "Already Exists";
			}
			String id = dao.generateRecordID(bankBean.getCustomerName(),bankBean.getOpeningDate());
			bankBean.setRecordId(id);
			return dao.createRecord(bankBean);
		}catch(InvalidInputException e)
		{
			return "Invalid Input";
		}
	}
	public BankBean viewRecord(String customerName,Date openingDate)
	{
		return dao.fetchRecord(customerName,openingDate);
	}
	public List<BankBean> viewAllRecords()
	{
		return dao.fetchAllRecords();
	}
}
