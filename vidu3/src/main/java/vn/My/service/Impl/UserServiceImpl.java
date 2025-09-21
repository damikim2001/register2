package vn.My.service.Impl;

import vn.My.service.UserService;
import vn.My.user.UserModel;
import vn.My.dao.Impl.UserDaoImpl;
import vn.My.dao.UserDao;

public class UserServiceImpl implements UserService {
	UserDao userDao = new UserDaoImpl();

	@Override
	public UserModel login(String username, String password) {
		UserModel user = this.FindUserService(username);
		if (user != null && password.equals(user.getPassword())) {
			return user;
		}
		return null;
	}

	@Override
	public UserModel FindUserService(String username) {
		return userDao.FindUserDao(username);
	}

	@Override
	public void insert(UserModel user) {
		userDao.insert(user);
	}
	@Override
	public boolean register(String email, String username, String fullname, String password, String phone) {
		if (userDao.checkExistUsername(username)) {
			return false;
		}
		long millis = System.currentTimeMillis();
		java.sql.Date date = new java.sql.Date(millis);
		userDao.insert(new UserModel(0, email, username, fullname, password, null, 2, phone));
		return true;

	}

	@Override
	public boolean checkExistEmail(String email) {
		return userDao.checkExistEmail(email);
	}

	@Override
	public boolean checkExistUsername(String username) {
		return userDao.checkExistUsername(username);
	}

	@Override
	public boolean checkExistPhone(String phone) {

		return userDao.checkExistPhone(phone);
	}

}
