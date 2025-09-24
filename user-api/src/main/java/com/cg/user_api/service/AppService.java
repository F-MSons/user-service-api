package com.cg.user_api.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.cg.user_api.model.User;
import com.cg.user_api.model.UserData;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import static java.util.stream.Collectors.toList;

@Service
public class AppService {
	@Value("${web.app.inbound.url}")
	private String url;
	@Autowired
	private RestTemplate restTemplate;

	  public List<User> getOtherApiCall() throws JsonMappingException, JsonProcessingException{ 
		  ResponseEntity<String> response = restTemplate.exchange(url,HttpMethod.GET,null,String.class); 
		  ObjectMapper mapper = new ObjectMapper();
		  UserData users = mapper.readValue(response.getBody(), UserData.class);
		  List<User> usersList = users.getUsers();
		  List<String> uList = usersList.stream().map(User::getName).collect(toList());
		  return usersList;
	  }
	 

    public UserData getApiCall() throws JsonProcessingException {
    // Call the API and get the response as a String
    String jsonResponse = restTemplate.getForObject(url, String.class);
    // Convert JSON string to List<User>
    ObjectMapper mapper = new ObjectMapper();
    UserData users = mapper.readValue(jsonResponse, UserData.class);

    return users;
}

}
