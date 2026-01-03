package com.wipro.document.bean;

import java.util.Date;

public class DocumentBean {

	private String documentId;
	private String title;
	private String type;
	private String submitter;
	private Date submitDate;
	private String status;
	private String remarks;

	public DocumentBean() {
		super();
	}

	public DocumentBean(String documentId, String title, String type, String submitter, Date submitDate, String status,
			String remarks) {
		super();
		this.documentId = documentId;
		this.title = title;
		this.type = type;
		this.submitter = submitter;
		this.submitDate = submitDate;
		this.status = status;
		this.remarks = remarks;
	}

	public String getDocumentId() {
		return documentId;
	}

	public void setDocumentId(String documentId) {
		this.documentId = documentId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getSubmitter() {
		return submitter;
	}

	public void setSubmitter(String submitter) {
		this.submitter = submitter;
	}

	public Date getSubmitDate() {
		return (Date)submitDate;
	}

	public void setSubmitDate(Date submitDate) {
		this.submitDate = (Date)submitDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	@Override
	public String toString() {
		return "DocumentBean [documentId=" + documentId + ", title=" + title + ", type=" + type + ", submitter="
				+ submitter + ", submitDate=" + submitDate + ", status=" + status + ", remarks=" + remarks + "]";
	}

}
