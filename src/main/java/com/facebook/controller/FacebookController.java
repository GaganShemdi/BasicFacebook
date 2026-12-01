package com.facebook.controller;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

import com.facebook.dao.FacebookDAO;
import com.facebook.entity.FacebookUser;
import com.facebook.service.FacebookService;
import com.facebook.service.FacebookServiceInterface;
import com.facebook.utility.SortByAddress;
import com.facebook.utility.SortByName;

public class FacebookController implements FacebookControllerInterface {

	public void createProfileController() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the name of the user : ");
		String name = sc.next();
		
		System.out.println("Enter the password of the user : ");
		String password = sc.next();
		
		System.out.println("Enter the email of the user : ");
		String email = sc.next();
		
		System.out.println("Enter the address of the user : ");
		String address = sc.next();
		
		FacebookUser fu = new FacebookUser();
		fu.setName(name);
		fu.setPassword(password);
		fu.setEmail(email);
		fu.setAddress(address);
		
		FacebookServiceInterface fs = new FacebookService();
		int i = fs.createprofileService(fu);
		
		if(i>0) {
			System.out.println("Profile has been created successfully");
		}else {
			System.out.println("Profile Creation was not possible");
		}
		
	}

	public void viewProfileController() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the email to find the profile :");
		String email =sc.next();
		
		FacebookUser fu = new FacebookUser();
		fu.setEmail(email);
		
		FacebookServiceInterface fs = new FacebookService();
		FacebookUser i = fs.viewProfileService(fu);
		
		if(i!=null) {
			System.out.println("$$$$$$$PROFILE DETAILS$$$$$$$$$");
			System.out.println("Name : "+ i.getName());
			System.out.println("Name : "+ i.getPassword());
			System.out.println("Name : "+ i.getEmail());
			System.out.println("Name : "+ i.getAddress());
		}else {
			System.out.println("The data not found");
		}
		
	}

	public void editProfileController() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the email to find the profile : ");
		String email =sc.next();
		
		FacebookUser fu = new FacebookUser();
		fu.setEmail(email);
		
		FacebookServiceInterface fs = new FacebookService();
		
		FacebookUser fc = fs.viewProfileService(fu);
		
		if(fc!=null) {
			System.out.println("*********************************");
			System.out.println("Your Old Details are : ");
			System.out.println("*********************************");
			System.out.println("Name : " + fc.getName());
			System.out.println("Password : " + fc.getPassword());
			System.out.println("Email : " + fc.getEmail());
			System.out.println("Address : " + fc.getAddress());
			System.out.println("");
			System.out.println("*********************************");
			System.out.println("Edit Record Menu : ");
			System.out.println("Press 1 to Edit Password");
			System.out.println("Press 2 to Edit Address");
			System.out.println("Enter Choice to Edit : ");
			int ec = sc.nextInt();
			
			switch(ec) {
			case 1: editPassword(fc);
				break;
			case 2:editAddress(fc);
			break;
			default:System.out.println("Enter a valid choice");
			}
		}
		else {
			System.out.println("The User does not exist in the database");
		}
		
		
		
	}

	

	private void editAddress(FacebookUser fc) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the new address : ");
		String address = sc.next();
		
		fc.setAddress(address);
		
		FacebookServiceInterface fs= new FacebookService();
		boolean b = fs.editProfileAddressService(fc);
		
		
	}

	private void editPassword(FacebookUser fc) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the new password : ");
		String password = sc.next();
		
		fc.setPassword(password);
		
		FacebookServiceInterface fs= new FacebookService();
		boolean b = fs.editProfilePasswordService(fc);
		
		
	}

	public void deleteProfileController() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the email to delete the profile : ");
		String email = sc.next();

        FacebookUser fu = new FacebookUser();
        fu.setEmail(email);
        
        FacebookServiceInterface fs = new FacebookService();
        boolean ans = fs.deleteProfileService(fu);
        
        if(ans) {
        	System.out.println("The Profile has been deleted");
        }
		
	}

	public void viewAllProfileController() {
		FacebookServiceInterface fs = new FacebookService();
		List<FacebookUser> fu = fs.viewAllProfileService();
		
		if(fu!=null) {
			Scanner sc = new Scanner(System.in);
			System.out.println("**********************");
			System.out.println("Choose on how to view the profile : ");
			System.out.println("1. Sort according to the Name");
			System.out.println("2. Sort according to the Address");
			
			int res = sc.nextInt();
			switch(res) {
			case 1:Collections.sort(fu, new SortByName());
					System.out.println("*******SORTED BY NAME**************");
					for(FacebookUser f:fu) {
						System.out.println("********************************");
						System.out.println("Name : "+f.getName());
						System.out.println("Password : "+f.getPassword());
						System.out.println("Email : "+f.getEmail());
						System.out.println("Address : "+f.getAddress());
					}
				break;
			case 2: Collections.sort(fu, new SortByAddress());
			System.out.println("*******SORTED BY ADDRESS**************");
			for(FacebookUser f:fu) {
				System.out.println("********************************");
				System.out.println("Name : "+f.getName());
				System.out.println("Password : "+f.getPassword());
				System.out.println("Email : "+f.getEmail());
				System.out.println("Address : "+f.getAddress());
			}
				break;
				default: System.out.println("Enter the valid choice : ");
				
			}
			
			
			
			
		}else {
			System.out.println("No User exists in the database");
		}
		
	}

	public void sendFriendRequestController() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the username to send request to : ");
		String name = sc.next();

        FacebookUser fu = new FacebookUser();
        fu.setName(name);
        
        FacebookServiceInterface fs = new FacebookService();
        boolean ans = fs.sendFriendRequest(fu);
        
        if(ans) {
        	System.out.println("The Request has been sent ");
        }else {
        	System.out.println("The request has not been sent");
        }
		
	}
	
}
