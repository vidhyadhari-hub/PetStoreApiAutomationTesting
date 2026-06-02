package api.test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.AssertJUnit;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.userEndPoints2;
import api.payloads.User;
import io.restassured.response.Response;

public class Usertest2 {
	Faker fake;
	User userpayload;
	public Logger logger;
	
	@BeforeClass
	public void setupdata() {
		fake=new Faker();
		userpayload=new User();
		userpayload.setId(fake.idNumber().hashCode());
		userpayload.setUsername(fake.name().username());
		userpayload.setFirstname(fake.name().firstName());
		userpayload.setEmail(fake.internet().safeEmailAddress());
		userpayload.setLastname(fake.name().lastName());
		userpayload.setPhone(fake.phoneNumber().cellPhone());
		userpayload.setPassword(fake.internet().password(1, 5));
		logger=LogManager.getLogger(this.getClass());
		
		
	}
	@Test(priority=1)
	public void testPostuser() {
		logger.info("posting user");
		Response res=userEndPoints2.createUser(userpayload);
		res.then().log().all();
		AssertJUnit.assertEquals(res.getStatusCode(),200);
		
		
	}
	@Test(priority=2)
	public void testgetUser() {
		System.out.println(this.userpayload.getUsername());
		Response res=userEndPoints2.readUser(this.userpayload.getUsername(),this.userpayload.getPassword());
		res.then().log().all();
		AssertJUnit.assertEquals(res.getStatusCode(),200);
	}
	@Test(priority=3)
	public void testputUser() {
		fake=new Faker();
		//userpayload=new User();
		userpayload.setFirstname(fake.name().firstName());
		userpayload.setEmail(fake.internet().safeEmailAddress());
		userpayload.setLastname(fake.name().lastName());
		Response res=userEndPoints2.updateUser(userpayload,this.userpayload.getUsername());
		res.then().log().all();
		AssertJUnit.assertEquals(res.getStatusCode(),200);
		Response res1=userEndPoints2.readUser(this.userpayload.getUsername(),this.userpayload.getPassword());
		AssertJUnit.assertEquals(res1.getStatusCode(),200);
		
	}
	@Test(priority=4)
	public void testdeleteUser() {
		Response res=userEndPoints2.deleteUser(this.userpayload.getUsername());
		res.then().log().body();
		AssertJUnit.assertEquals(res.getStatusCode(),200);
	}
	

}
