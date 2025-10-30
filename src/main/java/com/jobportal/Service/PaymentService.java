package com.jobportal.Service;

import java.time.LocalDateTime;
import java.util.Base64;
import java.util.UUID;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import com.jobportal.DTO.PaymentRequestDTO;
import com.jobportal.DTO.PaymentResponseDTO;
import com.jobportal.Entity.Payment;
import com.jobportal.Enum.PaymentStatus;
import com.jobportal.Repository.PaymentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentService {
	
	//@Autowired
	private PaymentRepository paymentRepo;
	private InvoiceService invoiceService;	
	
	
	public PaymentResponseDTO processPayment(PaymentRequestDTO dto) {
		Payment pay = new Payment();
		pay.setUserId(dto.getUserId());
		pay.setPlanId(dto.getPlanId());
		pay.setAmount(dto.getAmount());
		pay.setPaymentStatus(PaymentStatus.SUCCESS);
		pay.setTransactionId(UUID.randomUUID().toString());
		pay.setTimeStamp(LocalDateTime.now());
		
		paymentRepo.save(pay);
		
		byte[] pdfBytes = invoiceService.generateInvoice(pay);
		
		MultiValueMap<String, Object> payload = new LinkedMultiValueMap<>();
		payload.add("to", "user@gmail.com");;
		payload.add("subject", "Your ZIDIO Connect Invoice");
		payload.add("body", "Dear User, \n\n Thank you for your payment. Please find your invoice");
		payload.add("pdfBytes", Base64.getEncoder().encodeToString(pdfBytes));
		
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		
		HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(payload,headers);
		
		RestTemplate restTemplate = new RestTemplate();
		restTemplate.postForObject(
				"http://localhost:8088/api/notify/send-invoice",
				requestEntity,
				String.class
				);
		
		PaymentResponseDTO response = new PaymentResponseDTO();
		response.setTransactionId(pay.getTransactionId());
		response.setPaymentStatus(pay.getPaymentStatus());
		response.setAmount(pay.getAmount());
		return response;
	}


}
