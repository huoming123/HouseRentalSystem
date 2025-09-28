package com.design.houseRent.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.design.houseRent.mapper.NewsMapper;
import com.design.houseRent.pojo.Houses;
import com.design.houseRent.mapper.HousesMapper;
import com.design.houseRent.pojo.News;
import com.design.houseRent.service.HousesService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import com.design.houseRent.pojo.res.RestFulBean;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.design.houseRent.util.PageUtil;
import com.design.houseRent.dto.Page;
/**
 * (Houses)表服务实现类
 *
 * @author makejava
 * @since
 */
@Service("housesService")
public class HousesServiceImpl implements HousesService {
    @Autowired
    private HousesMapper housesMapper;
    @Autowired
    private NewsMapper newsMapper;
    @Autowired
    private ObjectMapper objectMapper;
         /**
     * 分页查询数据
     *
     * @param //前端传来的参数
     * @return 实例对象
     */
    @Override
    public RestFulBean<Map> getList(Page<Houses> page) throws Exception{
        //mysql分页要先在外面计算好从第几条数据开始获取数据
        Integer pageNum =page.getPageNum();
        Integer startNum =(pageNum-1)* page.getPageSize();
        page.setStartNum(startNum);
        //根据前端传来的的条件进行查询  //分页查询
        List<Houses> list= housesMapper.getPageListByCondition(page);
        if(list.size()>0){  //如果数据大于0 用for循环把照片的完整路劲返回前端显示
            for(Houses houses: list){
                houses.setImagesUrl("http://localhost:8087/file/"+houses.getImages());
                if(houses.getChecked()==0){ //发布的房子未审核就可以编辑
                    houses.setDisabled(false);
                }
                else{
                    houses.setDisabled(true);
                }
            }
        }
        //根据条件查询数据的条数
        Integer count = housesMapper.getPageListCount(page);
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
    public RestFulBean<Houses> queryById(Integer id) throws Exception {
        ArrayList imgsList =new ArrayList();
        Houses houses=this.housesMapper.queryById(id); //根据id查询详情
        houses.setImagesUrl("http://localhost:8087/file/"+houses.getImages()); //把封面照片完整照片路劲返回给前端
        if(houses.getImagesList()!=null){//对详情照片进行处理
            ArrayList imageList = objectMapper.readValue(houses.getImagesList(), ArrayList.class);//获取查询返回的详情照片
            for(int i=0;i<imageList.size();i++)
            {
                //返回一个完整的本地照片路劲
                String aa ="http://localhost:8087/file/"+imageList.get(i);
                imgsList.add(aa);
            }
            houses.setImgsList(imgsList); //最后把处理好的详情照片set到houses对象中返回给前端
        }
         return RestFulBean.succ(houses);
    }

    /**
     * 新增数据
     *
     * @param houses 实例对象
     * @return 实例对象
     */
    @Override
    public RestFulBean<String> insert(Houses houses) {
        //对前端传来的参数进行判空 如果为空 则返回对应的报错信息
        if(houses.getTitle()==null){
            return RestFulBean.error("标题不能为空");
        }
        if(houses.getTelephone()==null){
            return RestFulBean.error("手机号码不能为空");
        }
        if(houses.getTelephone().trim().length()!=11){
            return RestFulBean.error("请输入11位手机号码");
        }
        //手机号码只能是数字 用正则法则判断
        Pattern pattern = Pattern.compile("^[-+]?(([0-9]+)([.]([0-9]+))?|([.]([0-9]+))?)$");
        Matcher isNum = pattern.matcher(houses.getTelephone().trim());
        if(!isNum.matches()){  //如果不等于true 则进去条件
            return RestFulBean.error("手机号码只能是数字"); //不是数字
        }
        if(houses.getImages()==null){
            return RestFulBean.error("封面照片不能为空");
        }
        if(houses.getRent()==null){
            return RestFulBean.error("租金不能为空");
        }
        if(houses.getHouseType()==null){
            return RestFulBean.error("户型不能为空");
        }
        if(houses.getRentType()==null){
            return RestFulBean.error("押金类型不能为空");
        }
        if(houses.getImgsList().size()==0){
            return RestFulBean.error("详情照片至少上传一张照片");
        }
        houses.setImagesList(JSONObject.toJSONString(houses.getImgsList())); //把数组详情照片转化为字符串存到数据库
        this.housesMapper.insert(houses);//执行数据库的新增语句
        return RestFulBean.succ("添加成功");
    }

    /**
     * 修改数据
     *
     * @param houses 实例对象
     * @return 实例对象
     */
    @Override
     public RestFulBean<String> update(Houses houses) {
        if(houses.getImgsList().size()!=0){
            houses.setImagesList(JSONObject.toJSONString(houses.getImgsList()));
        }
        this.housesMapper.update(houses);//执行数据库的修改语句 根据id 修改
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
        this.housesMapper.deleteById(id);//执行数据库的删除语句 根据id 删除
         return RestFulBean.succ("删除成功");
    }

    @Override
    public RestFulBean<Map> getIndexList() throws Exception {
        Map result =  new HashMap();//定义一个map对象
        List<Houses> list =  housesMapper.getIndexList(); //获取首页在线房源的数据
        if(list.size()>0){  //数据大于0表示有数据才进去
            for(Houses houses: list) //for循环遍历 把封面的照片完整路劲返回给前端
            {
                houses.setImagesUrl("http://localhost:8087/file/"+houses.getImages());

            }
        }
        result.put("houseList",list); //把在线房源的数据加到map对象里面 返回给前端
        List<News> newList =  newsMapper.getIndexNewsList();//获取首页下新闻的数据
        for(News news: newList) //for循环遍历 把新闻的照片完整路劲返回给前端
        {
            news.setImagesUrl("http://localhost:8087/file/"+news.getImages());

        }
        result.put("newsList",newList); //把新闻的数据加到map对象里面 返回给前端

        return RestFulBean.succ(result); //返回数据
    }

    @Override
    public RestFulBean<List<Houses>> getHouseList(Houses houses) {
        List<Houses> list =housesMapper.getHouseListByRenterId(houses.getRenterId());
        return RestFulBean.succ(list); //返回数据
    }

    @Override
    public RestFulBean<String> updateChecked(Houses houses) {
        this.housesMapper.update(houses);//执行数据库的修改语句 根据id 修改
        return RestFulBean.succ("修改成功");
    }
}
