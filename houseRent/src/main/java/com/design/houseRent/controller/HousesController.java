package com.design.houseRent.controller;

import com.design.houseRent.pojo.Houses;
import com.design.houseRent.service.HousesService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import com.design.houseRent.pojo.res.RestFulBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.design.houseRent.dto.Page;
import java.io.IOException;
import java.util.List;
import java.util.Map;
/**
 * (Houses)表控制层
 *
 * @author makejava
 * @since
 */
@RestController
@RequestMapping("/houses")
public class HousesController {
    /**
     * 服务对象
     */
    @Autowired
    private HousesService housesService;
    
     /**
     * 分页查询
     *
     * @param //前端传来的参数
     * @return 单条数据
     */
   @PostMapping("/get/page/list")
    public RestFulBean<Map> getList(@RequestBody Page<Houses>page) throws Exception{
        return this.housesService.getList(page);
    }
    /**
     * 通过主键查询单条数据
     *
     * @param id 主键
     * @return 单条数据
     */
   @PostMapping("/get/by/id")
    public RestFulBean<Houses> queryById(@RequestBody Houses houses) throws Exception {
        return this.housesService.queryById(houses.getId());
    }

    /**
     * 新增数据
     *
     * @param houses 实体
     * @return 新增结果
     */
    @PostMapping("/add")
    public RestFulBean<String> add(@RequestBody Houses houses) {
        return this.housesService.insert(houses);
    }

    /**
     * 编辑数据
     *
     * @param houses 实体
     * @return 编辑结果
     */
    @PostMapping("/update")
    public RestFulBean<String> edit(@RequestBody Houses houses) {
        return this.housesService.update(houses);
    }

    /**
     * 删除数据
     *
     * @param id 主键
     * @return 删除是否成功
     */
   @PostMapping("/delete")
    public RestFulBean<String> deleteById(@RequestBody Houses houses) {
        return this.housesService.deleteById(houses.getId());
    }
    /**
     * 获取首页数据
     *
     * @param
     * @return
     */
    @PostMapping("/get/index/list")
    public RestFulBean<Map> getIndexList() throws Exception{
        return this.housesService.getIndexList();
    }

    /**
     * 获取房源信息
     *
     * @param
     * @return
     */
    @PostMapping("/getHouseList")
    public RestFulBean<List<Houses>> getHouseList(@RequestBody Houses houses) throws Exception{
        return this.housesService.getHouseList(houses);
    }
    //修改审核状态
    @PostMapping("/update/checked")
    public RestFulBean<String> updateChecked(@RequestBody Houses houses) {
        return this.housesService.updateChecked(houses);
    }
}

