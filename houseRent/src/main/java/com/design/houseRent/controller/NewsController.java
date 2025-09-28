package com.design.houseRent.controller;

import com.design.houseRent.pojo.News;
import com.design.houseRent.service.NewsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import com.design.houseRent.pojo.res.RestFulBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.design.houseRent.dto.Page;
import java.io.IOException;
import java.util.Map;
/**
 * (News)表控制层
 *
 * @author makejava
 * @since
 */
@RestController
@RequestMapping("/news")
public class NewsController {
    /**
     * 服务对象
     */
    @Autowired
    private NewsService newsService;
    
     /**
     * 分页查询
     *
     * @param //前端传来的参数
     * @return 单条数据
     */
   @PostMapping("/get/page/list")
    public RestFulBean<Map> getList(@RequestBody Page<News>page) throws Exception{
        return this.newsService.getList(page);
    }
    /**
     * 通过主键查询单条数据
     *
     * @param id 主键
     * @return 单条数据
     */
   @PostMapping("/get/by/id")
    public RestFulBean<News> queryById(@RequestBody News news) {
        return this.newsService.queryById(news.getId());
    }

    /**
     * 新增数据
     *
     * @param news 实体
     * @return 新增结果
     */
    @PostMapping("/add")
    public RestFulBean<String> add(@RequestBody News news) {
        return this.newsService.insert(news);
    }

    /**
     * 编辑数据
     *
     * @param news 实体
     * @return 编辑结果
     */
    @PostMapping("/update")
    public RestFulBean<String> edit(@RequestBody News news) {
        return this.newsService.update(news);
    }

    /**
     * 删除数据
     *
     * @param id 主键
     * @return 删除是否成功
     */
   @PostMapping("/delete")
    public RestFulBean<String> deleteById(@RequestBody News news) {
        return this.newsService.deleteById(news.getId());
    }

}

