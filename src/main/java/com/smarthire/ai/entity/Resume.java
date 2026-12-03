package com.smarthire.ai.entity;

import java.util.Arrays;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
@Entity
public class Resume {

	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	
	private String filename;
	@Lob
	@Column(columnDefinition="LONGBLOB")
	private byte[] fileData;
	@Column(columnDefinition="TEXT")
	private String jobDescription;
	private String email;
	 
	public Resume(Long id, String filename, byte[] fileData,
			          String jobDescription,String email) {
		super();
		this.id = id;
		this.filename = filename;
		this.fileData = fileData;
		this.jobDescription=jobDescription;
		this.email=email;
	}

	public Resume() {
		
	}
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public byte[] getFileData() {
		return fileData;
	}
	public void setFileData(byte[] fileData) {
		this.fileData = fileData;
	}
	
	public String getJobDescription() {
		return jobDescription;
	}

	public void setJobDescription(String jobDescription) {
		this.jobDescription = jobDescription;
	}
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	@Override
	public String toString() {
		return "Resume [id=" + id + ", filename=" + filename + ", fileData=" + Arrays.toString(fileData)
				+ ", jobDescription=" + jobDescription + ", email=" + email + "]";
	}
	

}
