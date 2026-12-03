package com.smarthire.ai.service;

import java.io.IOException;
import java.io.ByteArrayInputStream;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.xwpf.extractor.XWPFWordExtractor;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.springframework.stereotype.Service;

@Service
public class ResumeTextExtractionService {

	public String extractText(byte[]fileData,String fileName)throws IOException{
		
		String extractedText=null;
		
		if(fileName.toLowerCase().endsWith(".pdf")) {
			
			try(PDDocument document=Loader.loadPDF(fileData)){
				
				PDFTextStripper stripper=new PDFTextStripper();
				extractedText=stripper.getText(document);
			}
		}else if(fileName.toLowerCase().endsWith(".docx")) {
			
			try(XWPFDocument document= new XWPFDocument(new ByteArrayInputStream(fileData));
					    XWPFWordExtractor extractor=new XWPFWordExtractor(document)){
				
				extractedText= extractor.getText();
			}
			
		}else {
			throw new IllegalArgumentException("Only PDF and DOCX files are supported");
		}
		if(extractedText==null || extractedText.isBlank()) {
			throw new IllegalArgumentException("unable to extract text.please upload a readable resume");
			
		}
		return extractedText;
	}
	
	
	
}
