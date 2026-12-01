package com.facebook.dao;

import java.util.ArrayList;
import java.util.List;

import com.facebook.entity.FacebookUser;

public interface FacebookDAOInterface {

	int createprofileDAO(FacebookUser fu);

	FacebookUser viewProfileDAO(FacebookUser fu);

	boolean editProfileDAO(FacebookUser fu);

	boolean deleteProfileDAO(FacebookUser fu);
	List<FacebookUser> viewAllProfileDAO();

	boolean sendFriendRequest(FacebookUser fu);

	boolean editProfileAddressDAO(FacebookUser fc);

	boolean editProfilePasswordDAO(FacebookUser fc);

}
