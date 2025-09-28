package com.design.houseRent.service;

import com.design.houseRent.pojo.News;
import com.design.houseRent.pojo.res.RestFulBean;
import com.design.houseRent.dto.Page;
import java.io.IOException;
import java.util.Map;
/**
 * (News)表服务接口
 *
 * @author makejava
 * @since
 */
public interface NewsService {
     
        /**
     * 分页查找数据
     *
     * @param //前端传来的参数
     * @return 实例对象
     */
     RestFulBean<Map> getList(Page<News> page)throws Exception;
    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    RestFulBean<News> queryById(Integer id);


    /**
     * 新增数据
     *
     * @param news 实例对象
     * @return 实例对象
     */
    RestFulBean<String> insert(News news);

    /**
     * 修改数据
     *
     * @param news 实例对象
     * @return 实例对象
     */
   RestFulBean<String> update(News news);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    RestFulBean<String> deleteById(Integer id);

}
