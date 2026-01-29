package com.bharath.springai.config;

import java.util.List;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class DataInitializer {
	
	@Autowired
	private VectorStore vectorStore;
	
	@PostConstruct
	public void init() {
		boolean initJobDocs = false;
		if (initJobDocs) {
			System.out.println("Initializing job listings data...");
			TextReader jobListReader = new TextReader(new ClassPathResource("job_listings.txt"));
			TokenTextSplitter tokenTextSplitter = new TokenTextSplitter(100,100,5,1000,true);
			List<Document> documents = tokenTextSplitter.split(jobListReader.get());
			vectorStore.add(documents);
			System.out.println("Job listings data initialized");
		}
		boolean initProdData = false;
		if (initProdData) {
			TextReader productDataReader = new TextReader(new ClassPathResource("product-data.txt"));
			TokenTextSplitter tokenTextSplitter = new TokenTextSplitter(100,100,5,1000,true);
			List<Document>  documents = tokenTextSplitter.split(productDataReader.get());
			vectorStore.add(documents);
		}
		boolean initLegalData = false;
		if (initLegalData) {
			TextReader productDataReader = new TextReader(new ClassPathResource("Legal_Document_Analysis_Data.txt"));
			TokenTextSplitter tokenTextSplitter = new TokenTextSplitter(100,100,5,1000,true);
			List<Document>  documents = tokenTextSplitter.split(productDataReader.get());
			vectorStore.add(documents);
		}
//		
//		TextReader supportDataReader = new TextReader(new ClassPathResource("support_tickets.txt"));
//		documents = tokenTextSplitter.split(supportDataReader.get());
//		vectorStore.add(documents);
		
	}

}
