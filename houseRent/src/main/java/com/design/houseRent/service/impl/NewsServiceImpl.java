package com.design.houseRent.service.impl;

import com.design.houseRent.pojo.News;
import com.design.houseRent.mapper.NewsMapper;
import com.design.houseRent.service.NewsService;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import com.design.houseRent.pojo.res.RestFulBean;
import java.util.List;
import java.util.Map;
import java.io.IOException;
import com.design.houseRent.util.PageUtil;
import com.design.houseRent.dto.Page;
/**
 * (News)表服务实现类
 *
 * @author makejava
 * @since
 */
@Service("newsService")
public class NewsServiceImpl implements NewsService {
    @Autowired
    private NewsMapper newsMapper;
         /**
     * 分页查询数据
     *
     * @param //前端传来的参数
     * @return 实例对象
     */
    @Override
    public RestFulBean<Map> getList(Page<News> page) throws Exception{
        //mysql分页要先在外面计算好从第几条数据开始获取数据
        Integer pageNum =page.getPageNum();
        Integer startNum =(pageNum-1)* page.getPageSize();
        page.setStartNum(startNum);
        //根据前端传来的的条件进行查询  //分页查询
        List<News> list= newsMapper.getPageListByCondition(page);
        if(list.size()>0){  //如果数据大于0 用for循环把照片的完整路劲返回前端显示
            for(News news: list){
                news.setImagesUrl("http://localhost:8087/file/"+news.getImages());
            }
        }
        //根据条件查询数据的条数
        Integer count = newsMapper.getPageListCount(page);
        //拿到总条数进行分页处理
        Map<Object, Object> map = PageUtil.pagingPrepare(page, count);
        //最后把查询到的数据用map返回前显示
        map.put("list",list);
        return RestFulBean.succ(map);
    }
    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public RestFulBean<News> queryById(Integer id) {
       News news=this.newsMapper.queryById(id);
        news.setImagesUrl("http://localhost:8087/file/"+news.getImages());
         return RestFulBean.succ(news);
    }

    /**
     * 新增数据
     *
     * @param news 实例对象
     * @return 实例对象
     */
    @Override
    public RestFulBean<String> insert(News news) {
        if(news.getTitle()==null){
            return RestFulBean.error("资讯标题不能为空");
        }
        if(news.getContent()==null){
            return RestFulBean.error("资讯内容不能为空");
        }
        this.newsMapper.insert(news);//执行数据库的新增语句
        return RestFulBean.succ("添加成功");
    }

    /**
     * 修改数据
     *
     * @param news 实例对象
     * @return 实例对象
     */
    @Override
     public RestFulBean<String> update(News news) {
        this.newsMapper.update(news);//执行数据库的修改语句 根据id 修改
        return RestFulBean.succ("修改成功"); 
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public RestFulBean<String> deleteById(Integer id) {
        this.newsMapper.deleteById(id);//执行数据库的删除语句 根据id 删除
         return RestFulBean.succ("删除成功");
    }
}
