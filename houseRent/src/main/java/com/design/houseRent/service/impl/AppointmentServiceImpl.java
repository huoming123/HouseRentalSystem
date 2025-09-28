package com.design.houseRent.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.design.houseRent.mapper.HousesMapper;
import com.design.houseRent.pojo.Appointment;
import com.design.houseRent.mapper.AppointmentMapper;
import com.design.houseRent.pojo.Houses;
import com.design.houseRent.service.AppointmentService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import com.design.houseRent.pojo.res.RestFulBean;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.design.houseRent.util.PageUtil;
import com.design.houseRent.dto.Page;
/**
 * (Appointment)表服务实现类
 *
 * @author makejava
 * @since
 */
@Service("appointmentService")
public class AppointmentServiceImpl implements AppointmentService {
    @Autowired
    private AppointmentMapper appointmentMapper;
    @Autowired
    private HousesMapper housesMapper;
    @Autowired
    private ObjectMapper objectMapper;
         /**
     * 分页查询数据
     *
     * @param //前端传来的参数
     * @return 实例对象
     */
    @Override
    public RestFulBean<Map> getList(Page<Appointment> page) throws Exception{
        //mysql分页要先在外面计算好从第几条数据开始获取数据
        Integer pageNum =page.getPageNum();
        Integer startNum =(pageNum-1)* page.getPageSize();
        page.setStartNum(startNum);
        //根据前端传来的的条件进行查询  //分页查询
        List<Appointment> list= appointmentMapper.getPageListByCondition(page);
        if(list.size()>0){  //如果数据大于0  处理数据 然后返回前端显示
            for(Appointment appointment: list){
                Houses houses = housesMapper.queryById(appointment.getHousesId());//根据房源id获取房源基本信息
                appointment.setImagesUrl("http://localhost:8087/file/"+houses.getImages()); //房子照片
                appointment.setRent(houses.getRent());//房租

                appointment.setHouseName(houses.getHouseName());//小区名称
                appointment.setUserName(houses.getUserName());//房东
                appointment.setHouseType(houses.getHouseType());//户型
                //获取系统当前时间
                Date date = new Date();
                //将当前日期时间转为毫秒值
                long t1 = date.getTime();
                //前端传来的预约时间
                long t2 = appointment.getLookTime().getTime();
                if(t2-t1<0){  //判断预约看房时间是否大于当前系统时间  小于说明订单已经过期
                    appointment.setOrderStatus("订单已过期");
                }
                if(appointment.getDeletedAt()!=null){
                    appointment.setOrderStatus("订单已取消");
                }
            }
        }
        //根据条件查询数据的条数
        Integer count = appointmentMapper.getPageListCount(page);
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
    public RestFulBean<Appointment> queryById(Integer id) {
       Appointment appointment=this.appointmentMapper.queryById(id);
         return RestFulBean.succ(appointment);
    }

    /**
     * 新增数据
     *
     * @param appointment 实例对象
     * @return 实例对象
     */
    @Override
    public RestFulBean<String> insert(Appointment appointment) {
        //对前端传过来的值进行判空处理，如果为空，就返回对应的报错信息
        if(appointment.getTelephone()==null){
            return RestFulBean.error("手机号码不能为空");
        }
        if(appointment.getLookTime()==null){
            return RestFulBean.error("看房时间不能为空");
        }
        if(appointment.getTelephone().trim().length()!=11){
            return RestFulBean.error("请输入11位手机号码");
        }
        //手机号码只能是数字 用正则法则判断
        Pattern pattern = Pattern.compile("^[-+]?(([0-9]+)([.]([0-9]+))?|([.]([0-9]+))?)$");
        Matcher isNum = pattern.matcher(appointment.getTelephone().trim());
        if(!isNum.matches()){  //如果不等于true 则进去条件
            return RestFulBean.error("手机号码只能是数字"); //不是数字
        }
        //获取系统当前时间
        Date date = new Date();
        //将当前日期时间转为毫秒值
        long t1 = date.getTime();
        //前端传来的预约时间
        long t2 = appointment.getLookTime().getTime();
        if(t2-t1<0){  //判断预约时间是否大于当前系统时间
            return RestFulBean.error("预约时间不能小于当前系统时间");
        }
        //根据房源id跟预约人获取数据
        List<Appointment> appointmented  = appointmentMapper.getByHouseIdAndName(appointment.getHousesId(),appointment.getAppointmentName());
        //如果数据不为空 说明他已经预约了 判断看房时间是不是大于当前系统时间 大于的话说明还没过期
        if(appointmented.size()>0 &&appointmented.get(0).getLookTime().getTime()-t1>0){
            return RestFulBean.error("该房源你已经预约，请不要重复预约");
        }
        appointment.setDetail(JSONObject.toJSONString(appointment.getDetailObiect())); //将房源详情数据转化为json存到数据库
        this.appointmentMapper.insert(appointment);//执行数据库的新增语句
        return RestFulBean.succ("添加成功");
    }

    /**
     * 修改数据
     *
     * @param appointment 实例对象
     * @return 实例对象
     */
    @Override
     public RestFulBean<String> update(Appointment appointment) {
        this.appointmentMapper.update(appointment);//执行数据库的修改语句 根据id 修改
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
        this.appointmentMapper.deleteById(id);//执行数据库的删除语句 根据id 删除
         return RestFulBean.succ("删除成功");
    }
}
