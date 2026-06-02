package api.test;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.userEndPoints;
import api.payloads.User;
import api.utilities.dataProvider;
import io.restassured.response.Response;

public class datadriventest {
	@Test(priority=1,dataProvider="Data",dataProviderClass=dataProvider.class)
	public void testpostuser(String userID,String userName,String firstName,String lastName,String email,String password,String phonenumber) {
		User userpayload=new User();
		userpayload.setId((int) Double.parseDouble(userID));
		//userpayload.setId(Integer.parseInt(userID));
		userpayload.setUsername(userName);
		userpayload.setFirstname(firstName);
		userpayload.setLastname(lastName);
		userpayload.setEmail(email);
		userpayload.setPassword(password);
		userpayload.setPhone(phonenumber);
		Response res=userEndPoints.createUser(userpayload);
		AssertJUnit.assertEquals(res.getStatusCode(),200);
			
	}
	@Test(priority=2,dataProvider="UserNames",dataProviderClass=dataProvider.class)
	public void deleteuserbyname(String username) {
		Response res=userEndPoints.deleteUser(username);
		AssertJUnit.assertEquals(res.getStatusCode(),200);
		
	}

}
