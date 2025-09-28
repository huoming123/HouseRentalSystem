package com.design.houseRent.service;

import com.design.houseRent.pojo.Houses;
import com.design.houseRent.pojo.res.RestFulBean;
import com.design.houseRent.dto.Page;
import java.io.IOException;
import java.util.List;
import java.util.Map;
/**
 * (Houses)表服务接口
 *
 * @author makejava
 * @since
 */
public interface HousesService {
     
        /**
     * 分页查找数据
     *
     * @param //前端传来的参数
     * @return 实例对象
     */
     RestFulBean<Map> getList(Page<Houses> page)throws Exception;
    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    RestFulBean<Houses> queryById(Integer id) throws Exception ;


    /**
     * 新增数据
     *
     * @param houses 实例对象
     * @return 实例对象
     */
    RestFulBean<String> insert(Houses houses);

    /**
     * 修改数据
     *
     * @param houses 实例对象
     * @return 实例对象
     */
   RestFulBean<String> update(Houses houses);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    RestFulBean<String> deleteById(Integer id);

    RestFulBean<Map> getIndexList()throws Exception;

    RestFulBean<List<Houses>> getHouseList(Houses houses);

    RestFulBean<String> updateChecked(Houses houses);
}
