package com.jobportal.Service;

import java.io.IOException;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

@Service
public class FileUploadService {
	
	// The 'final' keyword makes sure the object is set only once in the constructor.
	private final Cloudinary cloudinary;
	
	// Spring will automatically inject the values from application.properties here.
	public FileUploadService(
			@Value("${cloudinary.cloud_name}") String cloudName,
	        @Value("${cloudinary.api_key}") String apikey,
            @Value("${cloudinary.api_secret}") String apiSecret) {
				// We create the Cloudinary object here using the injected values.
				this.cloudinary = new Cloudinary(ObjectUtils.asMap(
						"cloud_name",cloudName,
						"api_key",apikey,
						"api_secret",apiSecret));
			}
	
	public String uploadFile(MultipartFile file , String folder) throws IOException{
		Map uploadResult = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.asMap("folder", folder));
		return(String) uploadResult.get("secure_url");
	}
}