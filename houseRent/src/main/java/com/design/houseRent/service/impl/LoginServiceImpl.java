package com.design.houseRent.service.impl;

import com.design.houseRent.mapper.ManagerMapper;
import com.design.houseRent.mapper.RenterMapper;
import com.design.houseRent.mapper.UsersMapper;
import com.design.houseRent.pojo.Manager;
import com.design.houseRent.pojo.Renter;
import com.design.houseRent.pojo.Users;
import com.design.houseRent.pojo.res.RestFulBean;
import com.design.houseRent.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("LoginService")
public class LoginServiceImpl implements LoginService {
    @Autowired
    private UsersMapper usersMapper;
    @Autowired
    private ManagerMapper managerMapper;
    @Autowired
    private RenterMapper renterMapper;
    @Override
    public RestFulBean<Users> login(Users users) throws Exception {
        if(users.getTelephone()==null)
        {
            return RestFulBean.error("账号不能为空");
        }
        if(users.getPassword()==null)
        {
            return RestFulBean.error("密码不能为空");
        }
        if(users.getRole()==null)
        {
            return RestFulBean.error("角色不能为空");
        }
        Users user =new Users(); //new一个用户对象
        user.setRole(users.getRole());
        if(users.getRole().equals("租客")) //判断角色是否等于租客
        {
            Users usered =usersMapper.getByTelephone(users.getTelephone());//根据手机号码获取租客数据
            if(usered==null){
                return RestFulBean.error("租客账户不存在");
            }
            if(usered.getFreeze()==0){
                return RestFulBean.error("账号已被冻结");
            }
            //赋值
            user.setId(usered.getId());
            user.setUserName(usered.getUserName());
            user.setTelephone(usered.getTelephone());
            user.setPassword(usered.getPassword());
        }
        if(users.getRole().equals("房东")) //判断角色是否等于房东
        {
            Renter rentered =renterMapper.getByTelephone(users.getTelephone());//根据手机号码获取房东数据
            if(rentered==null){
                return RestFulBean.error("房东账户不存在");
            }
            if(rentered.getFreeze()==0){
                return RestFulBean.error("账号已被冻结");
            }
            //赋值
            user.setId(rentered.getId());
            user.setUserName(rentered.getUserName());
            user.setTelephone(rentered.getTelephone());
            user.setPassword(rentered.getPassword());
        }
        if(users.getRole().equals("管理员")) //判断角色是否等于管理员
        {
            Manager manager =managerMapper.getByTelephone(users.getTelephone());//根据手机号码获取管理员数据
            if(manager==null){
                return RestFulBean.error("该管理员用户不存在");
            }
            if(manager.getFreeze()==0){
                return RestFulBean.error("账号已被冻结");
            }
            //赋值
            user.setId(manager.getId());
            user.setUserName(manager.getUserName());
            user.setPassword(manager.getPassword());
        }
        //判断密码跟数据库是否一样
        if(users.getPassword().equals(user.getPassword())){
            return RestFulBean.succ(user); //如果密码一样将用户对象放回到前端
        }
        else{
            return RestFulBean.error("密码错误");
        }
    }
}
