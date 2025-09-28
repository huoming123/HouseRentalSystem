package com.design.houseRent.service.impl;

import com.design.houseRent.mapper.MainMenuMapper;
import com.design.houseRent.pojo.MainMenu;
import com.design.houseRent.pojo.res.RestFulBean;
import com.design.houseRent.service.MainMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * (MainMenu)表服务实现类
 *
 * @author make
 * @since @since
 */
@Service("mainMenuService")
public class MainMenuServiceImpl implements MainMenuService {
    @Autowired
    private MainMenuMapper mainMenuMapper;



    /**
     * 获取菜单权限
     *
     * @param
     * @return Map<Object, Object>
     */
    @Override
    public RestFulBean<List<MainMenu>> getMenuTree(MainMenu mainMenu) throws Exception {
        //try catch 如果请求异常 则return 请求异常
        try {
            String role =mainMenu.getRole();
            List<MainMenu> mainMenued=mainMenuMapper.getMenuTree(role);
            return RestFulBean.succ(mainMenued);
        } catch (Exception e) {
            e.printStackTrace();
            return RestFulBean.error("请求异常");
        }
    }


}
