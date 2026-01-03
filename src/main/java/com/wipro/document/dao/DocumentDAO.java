package com.wipro.document.dao;

import java.sql.Connection;
import java.util.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import com.wipro.document.bean.DocumentBean;
import com.wipro.document.util.DBUtil;

public class DocumentDAO {
	private static Connection con;
	private static PreparedStatement pst;

	public String createRecord(DocumentBean bean) {
		try {
			con = DBUtil.getConnection();
			pst = con.prepareStatement("Insert into Document_tb values(?,?,?,?,?,?,?)");
			pst.setString(1, bean.getDocumentId());
			pst.setString(2, bean.getTitle());
			pst.setString(3, bean.getType());
			pst.setString(4, bean.getSubmitter());
			pst.setDate(5,new java.sql.Date(bean.getSubmitDate().getTime()));
			pst.setString(6, bean.getStatus());
			pst.setString(7, bean.getRemarks());
			int row = pst.executeUpdate();
			if (row > 0) {
				return "success";
			}

		} catch (Exception e) {
			System.out.println(e);
		}
		return "fail";
	}

	public DocumentBean fetchRecord(String title, Date submitDate) {
		DocumentBean bean = null;
		try {
			con = DBUtil.getConnection();
			pst = con.prepareStatement("Select * from Document_tb where Title=? AND Submitdate=?");
			pst.setString(1, title);
			pst.setDate(2, new java.sql.Date(submitDate.getTime()));
			ResultSet rs = pst.executeQuery();
			while (rs.next()) {
				bean = new DocumentBean();
				bean.setDocumentId(rs.getString("Document_id"));
				bean.setTitle(rs.getString("Title"));
				bean.setType(rs.getString("Type"));
				bean.setSubmitter(rs.getString("Submitter"));
				bean.setSubmitDate(rs.getDate("SubmitDate"));
				bean.setStatus(rs.getString("Status"));
				bean.setRemarks(rs.getString("Remarks"));
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return bean;
	}

	public boolean recordExists(String title, Date submitDate) {
		try {
			con = DBUtil.getConnection();
			pst = con.prepareStatement("Select * from Document_tb where Title=? AND Submitdate=?");
			pst.setString(1, title);
			pst.setDate(2, new java.sql.Date(submitDate.getTime()));
			ResultSet rs = pst.executeQuery();
			return rs.next();
		} catch (Exception e) {
			System.out.println(e);
		}
		return false;
	}

	public List<DocumentBean> fetchAllRecords() {
		ArrayList<DocumentBean> list = new ArrayList<>();
		try {
			con = DBUtil.getConnection();
			pst = con.prepareStatement("Select * from Document_tb ");
			ResultSet rs = pst.executeQuery();
			while (rs.next()) {
				DocumentBean bean = new DocumentBean();
				bean.setDocumentId(rs.getString("Document_id"));
				bean.setTitle(rs.getString("Title"));
				bean.setType(rs.getString("Type"));
				bean.setSubmitter(rs.getString("Submitter"));
				bean.setSubmitDate(rs.getDate("SubmitDate"));
				bean.setStatus(rs.getString("Status"));
				bean.setRemarks(rs.getString("Remarks"));
				list.add(bean);
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return list;
	}

	public String generateDocumentID(String title, Date submitDate) {
		String documentId = "";
		try {
			DateFormat f = new SimpleDateFormat("yyyyMMdd");
			String temp = f.format(submitDate);
			String titlePart = title.substring(0, 2).toUpperCase();
			con = DBUtil.getConnection();
			pst = con.prepareStatement("SELECT DOCUMENT_SEQ.NEXTVAL FROM DUAL");
			ResultSet rs = pst.executeQuery();
			if (rs.next()) {
				documentId = temp + titlePart + rs.getInt(1);
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return documentId;
	}
}
