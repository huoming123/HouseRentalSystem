package com.design.houseRent.mapper;

import com.design.houseRent.pojo.Houses;
import java.util.List;
import com.design.houseRent.dto.Page;
import org.apache.ibatis.annotations.Param;
/**
 * (Houses)表数据库访问层
 *
 * @author makejava
 * @since
 */
public interface HousesMapper {
 
    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Houses queryById(Integer id);
    
        /**
     * 分页查询数据
     *
     * @param 
     * @return 实例对象
     */
    List<Houses> getPageListByCondition(@Param("page") Page<Houses> page);
    /**
     * 分页查询数据 查询总条数
     *
     * @param 
     * @return 实例对象
     */
    Integer getPageListCount(@Param("page") Page<Houses> page);


    /**
     * 新增数据
     *
     * @param houses 实例对象
     * @return 影响行数
     */
    int insert(Houses houses);




    /**
     * 修改数据
     *
     * @param houses 实例对象
     * @return 影响行数
     */
    int update(Houses houses);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Integer id);

    List<Houses> getIndexList();

    List<Houses> getHouseList();

    List<Houses> getRentOutList();

    List<Houses> getUnletListList();

    List<Houses> getHouseListByUserId(Integer id);

    List<Houses> getHouseListByRenterId(Integer id);
}

