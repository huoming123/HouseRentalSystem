package com.design.houseRent.mapper;

import com.design.houseRent.pojo.Renter;
import java.util.List;
import com.design.houseRent.dto.Page;
import com.design.houseRent.pojo.Users;
import org.apache.ibatis.annotations.Param;
/**
 * (Renter)表数据库访问层
 *
 * @author makejava
 */
public interface RenterMapper {
 
    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Renter queryById(Integer id);
    
        /**
     * 分页查询数据
     *
     * @param 
     * @return 实例对象
     */
    List<Renter> getPageSearchByCondition(@Param("page") Page<Renter> page);
    /**
     * 分页查询数据 查询总条数
     *
     * @param 
     * @return 实例对象
     */
    Integer getPageSearchCount(@Param("page") Page<Renter> page);


    /**
     * 新增数据
     *
     * @param renter 实例对象
     * @return 影响行数
     */
    int increased(Renter renter);




    /**
     * 修改数据
     *
     * @param renter 实例对象
     * @return 影响行数
     */
    int edit(Renter renter);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Integer id);

    Renter getByTelephone(String telephone);
}

