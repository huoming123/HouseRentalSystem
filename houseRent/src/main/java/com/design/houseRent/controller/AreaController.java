package com.design.houseRent.controller;

import com.design.houseRent.pojo.Announcement;
import com.design.houseRent.pojo.Area;
import com.design.houseRent.service.AreaService;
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
 * (Area)表控制层
 *
 * @author makejava
 */
@RestController
@RequestMapping("/area")
public class AreaController {
    /**
     * 服务对象
     */
    @Autowired
    private AreaService areaService;
    
     /**
     * 分页查询
     *
     * @param //前端传来的参数
     * @return 单条数据
     */
   @PostMapping("/get/page/list")
    public RestFulBean<Map> getPageSearch(@RequestBody Page<Area>page) throws Exception{
        return this.areaService.getPageSearch(page);
    }
    /**
     * 通过主键查询单条数据
     *
     * @param id 主键
     * @return 单条数据
     */
   @PostMapping("/query/by/id")
    public RestFulBean<Area> queryById(@RequestBody Area area) {
        return this.areaService.queryById(area.getId());
    }

    /**
     * 新增数据
     *
     * @param area 实体
     * @return 新增结果
     */
    @PostMapping("/add")
    public RestFulBean<String> add(@RequestBody Area area) {
        return this.areaService.increased(area);
    }

    /**
     * 编辑数据
     *
     * @param area 实体
     * @return 编辑结果
     */
    @PostMapping("/update")
    public RestFulBean<String> edit(@RequestBody Area area) {
        return this.areaService.edit(area);
    }

    /**
     * 删除数据
     *
     * @param id 主键
     * @return 删除是否成功
     */
   @PostMapping("/delete")
    public RestFulBean<String> deleteById(@RequestBody Area area) {
        return this.areaService.deleteById(area.getId());
    }
    /**
     * 获取地区信息数据
     *
     * @param id 主键
     * @return 删除是否成功
     */
    @PostMapping("/get/area/list")
    public RestFulBean<List<Area>> getAreaList() throws Exception{
        return this.areaService.getAreaList();
    }
}

