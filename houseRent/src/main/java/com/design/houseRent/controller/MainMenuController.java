package com.design.houseRent.controller;

import com.design.houseRent.pojo.MainMenu;
import com.design.houseRent.pojo.res.RestFulBean;
import com.design.houseRent.service.MainMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * (MainMenu)表控制层
 *
 * @author make
 * @since
 */
@RestController
@RequestMapping("/mainMenu")
public class MainMenuController {
    /**
     * 服务对象
     */
    @Autowired
    private MainMenuService mainMenuService;

    /**
     * 获取菜单
     *
     *
     * @return Map<Object, Object>
     */
    @PostMapping("/menu")
    public RestFulBean<List<MainMenu>> getMenuTree(@RequestBody MainMenu mainMenu) throws Exception {
        return mainMenuService.getMenuTree(mainMenu);
    }

}

