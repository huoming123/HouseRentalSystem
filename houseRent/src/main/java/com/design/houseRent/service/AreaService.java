package com.design.houseRent.service;

import com.design.houseRent.pojo.Area;
import com.design.houseRent.pojo.res.RestFulBean;
import com.design.houseRent.dto.Page;
import java.io.IOException;
import java.util.List;
import java.util.Map;
/**
 * (Area)表服务接口
 *
 * @author makejava
 */
public interface AreaService {
     
        /**
     * 分页查找数据
     *
     * @param //前端传来的参数
     * @return 实例对象
     */
     RestFulBean<Map> getPageSearch(Page<Area> page)throws Exception;
    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    RestFulBean<Area> queryById(Integer id);


    /**
     * 新增数据
     *
     * @param area 实例对象
     * @return 实例对象
     */
    RestFulBean<String> increased(Area area);

    /**
     * 修改数据
     *
     * @param area 实例对象
     * @return 实例对象
     */
   RestFulBean<String> edit(Area area);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    RestFulBean<String> deleteById(Integer id);

    RestFulBean<List<Area>> getAreaList();
}
