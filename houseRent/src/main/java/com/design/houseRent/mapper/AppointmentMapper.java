package com.design.houseRent.mapper;

import com.design.houseRent.pojo.Appointment;
import java.util.List;
import com.design.houseRent.dto.Page;
import org.apache.ibatis.annotations.Param;
/**
 * (Appointment)表数据库访问层
 *
 * @author makejava
 * @since
 */
public interface AppointmentMapper {
 
    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Appointment queryById(Integer id);
    
        /**
     * 分页查询数据
     *
     * @param 
     * @return 实例对象
     */
    List<Appointment> getPageListByCondition(@Param("page") Page<Appointment> page);
    /**
     * 分页查询数据 查询总条数
     *
     * @param 
     * @return 实例对象
     */
    Integer getPageListCount(@Param("page") Page<Appointment> page);


    /**
     * 新增数据
     *
     * @param appointment 实例对象
     * @return 影响行数
     */
    int insert(Appointment appointment);




    /**
     * 修改数据
     *
     * @param appointment 实例对象
     * @return 影响行数
     */
    int update(Appointment appointment);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Integer id);


    List<Appointment> getByHouseIdAndName(Integer housesId, String appointmentName);
}

