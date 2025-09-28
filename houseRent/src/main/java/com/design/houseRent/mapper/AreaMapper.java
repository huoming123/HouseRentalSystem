package com.design.houseRent.mapper;

import com.design.houseRent.pojo.Area;
import java.util.List;
import com.design.houseRent.dto.Page;
import org.apache.ibatis.annotations.Param;
/**
 * (Area)表数据库访问层
 *
 * @author makejava
 */
public interface AreaMapper {
 
    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Area queryById(Integer id);
    
        /**
     * 分页查询数据
     *
     * @param 
     * @return 实例对象
     */
    List<Area> getPageSearchByCondition(@Param("page") Page<Area> page);
    /**
     * 分页查询数据 查询总条数
     *
     * @param 
     * @return 实例对象
     */
    Integer getPageSearchCount(@Param("page") Page<Area> page);


    /**
     * 新增数据
     *
     * @param area 实例对象
     * @return 影响行数
     */
    int increased(Area area);




    /**
     * 修改数据
     *
     * @param area 实例对象
     * @return 影响行数
     */
    int edit(Area area);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Integer id);

    List<Area> getAreaList();
}

