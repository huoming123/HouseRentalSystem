package com.design.houseRent.controller;

import com.design.houseRent.pojo.Renter;
import com.design.houseRent.pojo.Users;
import com.design.houseRent.service.RenterService;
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
 * (Renter)表控制层
 *
 * @author makejava
 */
@RestController
@RequestMapping("/renter")
public class RenterController {
    /**
     * 服务对象
     */
    @Autowired
    private RenterService renterService;
    
     /**
     * 分页查询
     *
     * @param //前端传来的参数
     * @return 单条数据
     */
   @PostMapping("/get/page/list")
    public RestFulBean<Map> getPageSearch(@RequestBody Page<Renter>page) throws Exception{
        return this.renterService.getPageSearch(page);
    }
    /**
     * 通过主键查询单条数据
     *
     * @param id 主键
     * @return 单条数据
     */
   @PostMapping("/query/by/id")
    public RestFulBean<Renter> queryById(@RequestBody Renter renter) {
        return this.renterService.queryById(renter.getId());
    }

    /**
     * 新增数据
     *
     * @param renter 实体
     * @return 新增结果
     */
    @PostMapping("/add")
    public RestFulBean<String> add(@RequestBody Renter renter) {
        return this.renterService.increased(renter);
    }

    /**
     * 编辑数据
     *
     * @param renter 实体
     * @return 编辑结果
     */
    @PostMapping("/update")
    public RestFulBean<String> edit(@RequestBody Renter renter) {
        return this.renterService.edit(renter);
    }

    /**
     * 删除数据
     *
     * @param id 主键
     * @return 删除是否成功
     */
   @PostMapping("/delete")
    public RestFulBean<String> deleteById(@RequestBody Renter renter) {
        return this.renterService.deleteById(renter.getId());
    }
    /**
     * 冻结房东
     *
     * @param id 主键
     * @return 删除是否成功
     */
    @PostMapping("/freezeRenter")
    public RestFulBean<String> freezeRenter(@RequestBody Renter renter) {
        return this.renterService.freezeRenter(renter);
    }

    /**
     * 解冻房东
     *
     * @param id 主键
     * @return 删除是否成功
     */
    @PostMapping("/unFreezedRenter")
    public RestFulBean<String> unFreezedRenter(@RequestBody Renter renter) {
        return this.renterService.unFreezedRenter(renter);
    }
}

