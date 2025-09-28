package com.design.houseRent.controller;

import com.design.houseRent.pojo.Appointment;
import com.design.houseRent.service.AppointmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import com.design.houseRent.pojo.res.RestFulBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.design.houseRent.dto.Page;
import java.io.IOException;
import java.util.Map;
/**
 * (Appointment)表控制层
 *
 * @author makejava
 * @since
 */
@RestController
@RequestMapping("/appointment")
public class AppointmentController {
    /**
     * 服务对象
     */
    @Autowired
    private AppointmentService appointmentService;
    
     /**
     * 分页查询
     *
     * @param //前端传来的参数
     * @return 单条数据
     */
   @PostMapping("/get/page/list")
    public RestFulBean<Map> getList(@RequestBody Page<Appointment>page) throws Exception{
        return this.appointmentService.getList(page);
    }
    /**
     * 通过主键查询单条数据
     *
     * @param id 主键
     * @return 单条数据
     */
   @PostMapping("/get/by/id")
    public RestFulBean<Appointment> queryById(@RequestBody Appointment appointment) {
        return this.appointmentService.queryById(appointment.getId());
    }

    /**
     * 新增数据
     *
     * @param appointment 实体
     * @return 新增结果
     */
    @PostMapping("/add")
    public RestFulBean<String> add(@RequestBody Appointment appointment) {
        return this.appointmentService.insert(appointment);
    }

    /**
     * 编辑数据
     *
     * @param appointment 实体
     * @return 编辑结果
     */
    @PostMapping("/update")
    public RestFulBean<String> edit(@RequestBody Appointment appointment) {
        return this.appointmentService.update(appointment);
    }

    /**
     * 删除数据
     *
     * @param id 主键
     * @return 删除是否成功
     */
   @PostMapping("/delete")
    public RestFulBean<String> deleteById(@RequestBody Appointment appointment) {
        return this.appointmentService.deleteById(appointment.getId());
    }

}

