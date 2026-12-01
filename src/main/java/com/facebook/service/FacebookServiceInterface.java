package com.facebook.service;

import java.util.ArrayList;
import java.util.List;

import com.facebook.entity.FacebookUser;

public interface FacebookServiceInterface {

	int createprofileService(FacebookUser fu);

	FacebookUser viewProfileService(FacebookUser fu);

	boolean editProfileService(FacebookUser fu);

	boolean deleteProfileService(FacebookUser fu);

	List<FacebookUser> viewAllProfileService();

	boolean sendFriendRequest(FacebookUser fu);

	boolean editProfileAddressService(FacebookUser fc);

	boolean editProfilePasswordService(FacebookUser fc);

}
