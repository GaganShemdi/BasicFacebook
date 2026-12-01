package com.facebook.com;

import java.util.Scanner;

import com.facebook.controller.FacebookController;
import com.facebook.controller.FacebookControllerInterface;

public class FacebookView {

	public static void main(String[] args) {
		String ss = "y";
		Scanner sc = new Scanner(System.in);
		while(ss.equals("y")) {
			
			
			System.out.println("$$$$$$$$$$$$$$$$$$$MAIN MENU$$$$$$$$$$$$$$$$");
			System.out.println("1. Create Profile");
			System.out.println("2. View Profile");
			System.out.println("3. Edit Profile");
			System.out.println("4. Delete Profile");
			System.out.println("5. View All Profile");
			System.out.println("6. Send Friend Request");
			
			
			FacebookControllerInterface fc = new FacebookController();
			int res = sc.nextInt();
			switch(res) {
			case 1: fc.createProfileController();
				break;
			case 2: fc.viewProfileController();
				break;
			case 3:fc.editProfileController();
				break;
			case 4:fc.deleteProfileController();
				break;
			case 5:fc.viewAllProfileController();
				break;
			case 6:fc.sendFriendRequestController();
				break;
			default:
					System.out.println("Enter a valid choice");
			}
			
			
			System.out.println("Do you want to continue press (y/n)?");
			ss=sc.next();
		}

	}

}
