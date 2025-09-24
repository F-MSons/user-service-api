package com.cg.user_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cg.user_api.model.User;
import com.cg.user_api.model.UserData;
import com.cg.user_api.service.AppService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;

@RestController
@RequestMapping("/api")
public class AppController {
	 @Autowired
	 private AppService service;

	 @GetMapping
	 public ResponseEntity<List<User>> getData() throws JsonMappingException, JsonProcessingException{
	 List<User> res = service.getOtherApiCall(); 
	 return new ResponseEntity<>(res,HttpStatus.OK);
	 }
	 
	
	 @GetMapping("/call")	
	 public ResponseEntity<UserData> getApiData() throws JsonProcessingException{
		 UserData res = service.getApiCall();
		 return new ResponseEntity<>(res,HttpStatus.OK);
	 }
}
