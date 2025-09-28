package com.design.houseRent.service;

import com.design.houseRent.pojo.MainMenu;
import com.design.houseRent.pojo.res.RestFulBean;

import java.util.List;

/**
 * (MainMenu)表服务接口
 *
 * @author make
 * @since
 */
public interface MainMenuService {
    /**
     * 获取系统菜单栏
     *
     * @param
     */
    RestFulBean<List<MainMenu>> getMenuTree(MainMenu mainMenu) throws Exception;

}
