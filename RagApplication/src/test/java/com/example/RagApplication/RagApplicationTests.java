package com.example.RagApplication;

import com.example.RagApplication.helper.Helper;
import com.example.RagApplication.service.ChatService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class RagApplicationTests {

	@Autowired
	private ChatService chatService;

	@Test
	void saveDataintoVector(){
		System.out.println("Saving data to database");
		chatService.saveData(Helper.getData());
		System.out.println("Data Save Success");
	}

}
