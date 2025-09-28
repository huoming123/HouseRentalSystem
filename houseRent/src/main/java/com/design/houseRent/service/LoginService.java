package com.design.houseRent.service;

import com.design.houseRent.pojo.Users;
import com.design.houseRent.pojo.res.RestFulBean;

public interface LoginService {

    RestFulBean<Users> login(Users users) throws Exception;
}
