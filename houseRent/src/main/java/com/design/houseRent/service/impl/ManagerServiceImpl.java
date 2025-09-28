package com.design.houseRent.service.impl;

import com.design.houseRent.mapper.RenterMapper;
import com.design.houseRent.pojo.Manager;
import com.design.houseRent.mapper.ManagerMapper;
import com.design.houseRent.pojo.Renter;
import com.design.houseRent.pojo.Users;
import com.design.houseRent.service.ManagerService;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import com.design.houseRent.pojo.res.RestFulBean;
import java.util.List;
import java.util.Map;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.design.houseRent.util.PageUtil;
import com.design.houseRent.dto.Page;
/**
 * (Manager)表服务实现类
 *
 * @author makejava
 */
@Service("managerService")
public class ManagerServiceImpl implements ManagerService {
    @Autowired
    private ManagerMapper managerMapper;
    @Autowired
    private RenterMapper renterMapper;
         /**
     * 分页查询数据
     *
     * @param //前端传来的参数
     * @return 实例对象
     */
    @Override
    public RestFulBean<Map> getPageSearch(Page<Manager> page) throws Exception{
        //mysql分页要先在外面计算好从第几条数据开始获取数据
        Integer pageNum =page.getPageNum();
        Integer startNum =(pageNum-1)* page.getPageSize();
        page.setStartNum(startNum);
        //根据前端传来的的条件进行查询  //分页查询
        List<Manager> list= managerMapper.getPageSearchByCondition(page);
        if(list.size()>0){  //如果数据大于0 用for循环把照片的完整路劲返回前端显示
            for(Manager manager: list){
               
            }
        }
        //根据条件查询数据的条数
        Integer count = managerMapper.getPageSearchCount(page);
        //拿到总条数进行分页处理
        Map<Object, Object> map = PageUtil.pagingPrepare(page, count);
        //最后把查询到的数据用map返回前显示
        map.put("list",list);
        return RestFulBean.succ(map);
    }
    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public RestFulBean<Manager> queryById(Integer id) {
       Manager manager=this.managerMapper.queryById(id);
         return RestFulBean.succ(manager);
    }

    /**
     * 新增数据
     *
     * @param manager 实例对象
     * @return 实例对象
     */
    @Override
    public RestFulBean<String> increased(Manager manager) {
        if(manager.getUserName()==null){//对前端传过来的值进行判空处理，如果为空，就返回对应的报错信息
            return RestFulBean.error("用户名不能为空");
        }
        if(manager.getPassword()==null){
            return RestFulBean.error("密码不能为空");
        }
        if(manager.getTelephone()==null)
        {
            return RestFulBean.error("手机号码不能为空");
        }
        if(manager.getTelephone().trim().length()!=11){
            return RestFulBean.error("请输入11位手机号码");
        }
        //手机号码只能是数字 用正则法则判断
        Pattern pattern = Pattern.compile("^[-+]?(([0-9]+)([.]([0-9]+))?|([.]([0-9]+))?)$");
        Matcher isNum = pattern.matcher(manager.getTelephone().trim());
        if(!isNum.matches()){  //如果不等于true 则进去条件
            return RestFulBean.error("手机号码只能是数字"); //不是数字
        }
        Manager managered =managerMapper.getByTelephone(manager.getTelephone());//根据手机号查询该手机号是否注册了
        if(managered!=null){ //如果不为空 说明手机号已经注册
            return RestFulBean.error("该手机号已经注册");
        }
        this.managerMapper.increased(manager);//执行数据库的新增语句
        return RestFulBean.succ("注册 成功");
    }

    /**
     * 修改数据
     *
     * @param manager 实例对象
     * @return 实例对象
     */
    @Override
     public RestFulBean<String> edit(Manager manager) {
        this.managerMapper.edit(manager);//执行数据库的修改语句 根据id 修改
        return RestFulBean.succ("修改成功"); 
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public RestFulBean<String> deleteById(Integer id) {
        this.managerMapper.deleteById(id);//执行数据库的删除语句 根据id 删除
         return RestFulBean.succ("删除成功");
    }

    @Override
    public RestFulBean<String> updatePassword(Users users) {

        if(users.getRole().equals("管理员")){
            Manager manager=this.managerMapper.queryById(users.getId());
            //判断旧密码跟数据库是否一样
            if(!users.getOldPassword().equals(manager.getPassword())){
                return RestFulBean.error("旧密码错误");
            }
            manager.setPassword(users.getNewsPassword());
            this.managerMapper.edit(manager);//执行数据库的修改语句 根据id 修改
        }
        if(users.getRole().equals("房东")){
            Renter renter=this.renterMapper.queryById(users.getId());
            if(!users.getOldPassword().equals(renter.getPassword())){
                return RestFulBean.error("旧密码错误");
            }
            renter.setPassword(users.getNewsPassword());
            this.renterMapper.edit(renter);//执行数据库的修改语句 根据id 修改
        }

        return RestFulBean.succ("修改成功");
    }

}
