package com.facebook.service;

import java.util.ArrayList;
import java.util.List;

import com.facebook.dao.FacebookDAO;
import com.facebook.dao.FacebookDAOInterface;
import com.facebook.entity.FacebookUser;

public class FacebookService implements FacebookServiceInterface{

	public int createprofileService(FacebookUser fu) {
		FacebookDAOInterface fd = new FacebookDAO();
		int i = fd.createprofileDAO(fu);
		return i;
	}

	public FacebookUser viewProfileService(FacebookUser fu) {
		FacebookDAOInterface fd = new FacebookDAO();
		FacebookUser i = fd.viewProfileDAO(fu);
		return i;
	}

	public boolean editProfileService(FacebookUser fu) {
		FacebookDAOInterface fd = new FacebookDAO();
		boolean ans = fd.editProfileDAO(fu);
		return ans;
	}

	public boolean deleteProfileService(FacebookUser fu) {
		FacebookDAOInterface fd = new FacebookDAO();
		boolean ans = fd.deleteProfileDAO(fu);
		return ans;
	}

	public List<FacebookUser> viewAllProfileService() {
		// TODO Auto-generated method stub
		FacebookDAOInterface fd = new FacebookDAO();
		List<FacebookUser> fu = fd.viewAllProfileDAO();
		return fu;
	}

	public boolean sendFriendRequest(FacebookUser fu) {
		FacebookDAOInterface fd = new FacebookDAO();
		boolean ans = fd.sendFriendRequest(fu);
		return ans;
	}

	@Override
	public boolean editProfileAddressService(FacebookUser fc) {
		FacebookDAOInterface fd = new FacebookDAO();
		boolean ans = fd.editProfileAddressDAO(fc);
		return false;
	}

	@Override
	public boolean editProfilePasswordService(FacebookUser fc) {
		FacebookDAOInterface fd = new FacebookDAO();
		boolean ans = fd.editProfilePasswordDAO(fc);
		return false;
	}

}
