package com.wipro.document.service;

import java.util.Date;
import java.util.List;

import com.wipro.document.bean.DocumentBean;
import com.wipro.document.dao.DocumentDAO;
import com.wipro.document.util.InvalidInputException;

public class Administrator {
	DocumentDAO dao = new DocumentDAO();

	public String addRecord(DocumentBean bean) {
		try {
			if (bean == null || bean.getTitle() == null || bean.getType() == null || bean.getSubmitter() == null
					|| bean.getSubmitDate() == null) {

				throw new InvalidInputException();
			}

			if (bean.getTitle().length() < 2) {
				throw new InvalidInputException();
			}

			if (bean.getType().length() < 2) {
				throw new InvalidInputException();
			}

			if (bean.getSubmitter().length() < 2) {
				throw new InvalidInputException();
			}
			if (dao.recordExists(bean.getTitle(), bean.getSubmitDate())) {
	                return "ALREADY EXISTS";
	        }
			String docId = dao.generateDocumentID(bean.getTitle(),bean.getSubmitDate());
			bean.setDocumentId(docId);
			 return dao.createRecord(bean);

		} catch (Exception e) {
			System.out.println(e);
			return "error";
		}
		
	}
	public DocumentBean viewRecord(String title, Date submitDate) {
        return dao.fetchRecord(title, submitDate);
    }
	public List<DocumentBean> viewAllRecords(){
		return dao.fetchAllRecords();
	}
}
