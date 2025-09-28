package com.design.houseRent.service;

import com.design.houseRent.pojo.Appointment;
import com.design.houseRent.pojo.res.RestFulBean;
import com.design.houseRent.dto.Page;
import java.io.IOException;
import java.util.Map;
/**
 * (Appointment)表服务接口
 *
 * @author makejava
 * @since
 */
public interface AppointmentService {
     
        /**
     * 分页查找数据
     *
     * @param //前端传来的参数
     * @return 实例对象
     */
     RestFulBean<Map> getList(Page<Appointment> page)throws Exception;
    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    RestFulBean<Appointment> queryById(Integer id);


    /**
     * 新增数据
     *
     * @param appointment 实例对象
     * @return 实例对象
     */
    RestFulBean<String> insert(Appointment appointment);

    /**
     * 修改数据
     *
     * @param appointment 实例对象
     * @return 实例对象
     */
   RestFulBean<String> update(Appointment appointment);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    RestFulBean<String> deleteById(Integer id);

}
