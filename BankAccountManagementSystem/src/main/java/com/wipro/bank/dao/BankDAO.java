package com.wipro.bank.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import com.wipro.bank.bean.BankBean;
import com.wipro.bank.util.DBUtil;

public class BankDAO {
    public String createRecord(BankBean bankbean)
    {
    	String status ="FAIL";
    	Connection connection = DBUtil.getConnection();
    	try {
    		PreparedStatement ps= connection.prepareStatement("INSERT INTO BANKACCOUNT_TB VALUES (?,?,?,?,?,?,?)");
    		ps.setString(1,bankbean.getRecordId());
    		ps.setString(2,bankbean.getCustomerName());
    		ps.setString(3,bankbean.getAccountType());
    		ps.setDate(4,new Date(bankbean.getOpeningDate().getTime()));
    		ps.setInt(5,bankbean.getBalance());
    		ps.setString(6,bankbean.getContact());
    		ps.setString(7,bankbean.getRemarks());
    		int rows=ps.executeUpdate();
    		if(rows > 0)
    		{
    			status=bankbean.getRecordId();
    		}
    	}catch(SQLException e)
    	{
    		e.printStackTrace();
    	}
    	return status;
    }
    public BankBean fetchRecord(String customerName,java.util.Date openingDate)
    {
    	BankBean bean = new BankBean();
    	try {
    		Connection connection = DBUtil.getConnection();
    		PreparedStatement ps = connection.prepareStatement("SELECT * FROM BANKACCOUNT_TB WHERE CUSTOMERNAME=? AND OPENING_DATE=?");
    		ps.setString(1, customerName);
    		ps.setDate(2,new Date(openingDate.getTime()));
    		ResultSet rs = ps.executeQuery();
    		if(rs.next())
    		{
    			bean.setRecordId(rs.getString(1));
    			bean.setCustomerName(rs.getString(2));
    			bean.setAccountType(rs.getString(3));
    			bean.setOpeningDate(rs.getDate(4));
    			bean.setBalance(rs.getInt(5));
    			bean.setContact(rs.getString(6));
    			bean.setRemarks(rs.getString(7));
    		}
    	}catch(SQLException e)
    	{
    		e.printStackTrace();
    	}
    	return bean;
    }
    public String generateRecordID(String customerName,java.util.Date date)
    {
    	String recordId ="";
    	try {
    		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
    		String datePart = sdf.format(date);
    		String namePart=customerName.substring(0,2).toUpperCase();
    		Connection connection=DBUtil.getConnection();
    		PreparedStatement ps = connection.prepareStatement("SELECT BANKACCOUNT_SEQ.NEXTVAL FROM DUAL");
    		ResultSet rs = ps.executeQuery();
    		if(rs.next())
    		{
    			recordId = datePart + namePart + rs.getInt(1);
    		}
    	}catch(SQLException e)
    	{
    		e.printStackTrace();
    	}
    	return recordId;
    }
    public boolean recordExists(String customerName,java.util.Date date)
    {
    	boolean exists = false;
    	try {
    		Connection connection=DBUtil.getConnection();
    		PreparedStatement ps = connection.prepareStatement("SELECT RECORDID FROM BANKACCOUNT_TB WHERE CUSTOMERNAME=? AND OPENING_DATE=?");
    		ps.setString(1, customerName);
    		ps.setDate(2,new Date(date.getTime()));
    		ResultSet rs = ps.executeQuery();
    		if(rs.next())
    		{
    			exists = true;
    		}
    	}catch(SQLException e)
    	{
    		e.printStackTrace();
    	}
    	return exists;
    }
    public List<BankBean> fetchAllRecords()
    {
    	List<BankBean> list = new ArrayList<>();
    	try {
    		Connection connection = DBUtil.getConnection();
    		PreparedStatement ps = connection.prepareStatement("SELECT * FROM BANKACCOUNT_TB");
    		ResultSet rs = ps.executeQuery();
    		while(rs.next())
    		{
    			BankBean bean = new BankBean();
    			bean.setRecordId(rs.getString(1));
    			bean.setCustomerName(rs.getString(2));
    			bean.setAccountType(rs.getString(3));
    			bean.setOpeningDate(rs.getDate(4));
    			bean.setBalance(rs.getInt(5));
    			bean.setContact(rs.getString(6));
    			bean.setRemarks(rs.getString(7));
    			list.add(bean);
    		}
    	}catch(SQLException e)
    	{
    		e.printStackTrace();
    	}
    	return list;
    }
}
