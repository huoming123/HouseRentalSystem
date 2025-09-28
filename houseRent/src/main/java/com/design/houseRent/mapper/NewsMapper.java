package com.design.houseRent.mapper;

import com.design.houseRent.pojo.News;
import java.util.List;
import com.design.houseRent.dto.Page;
import org.apache.ibatis.annotations.Param;
/**
 * (News)表数据库访问层
 *
 * @author makejava
 * @since
 */
public interface NewsMapper {
 
    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    News queryById(Integer id);
    
        /**
     * 分页查询数据
     *
     * @param 
     * @return 实例对象
     */
    List<News> getPageListByCondition(@Param("page") Page<News> page);
    /**
     * 分页查询数据 查询总条数
     *
     * @param 
     * @return 实例对象
     */
    Integer getPageListCount(@Param("page") Page<News> page);


    /**
     * 新增数据
     *
     * @param news 实例对象
     * @return 影响行数
     */
    int insert(News news);




    /**
     * 修改数据
     *
     * @param news 实例对象
     * @return 影响行数
     */
    int update(News news);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Integer id);

    List<News> getIndexNewsList();
}

