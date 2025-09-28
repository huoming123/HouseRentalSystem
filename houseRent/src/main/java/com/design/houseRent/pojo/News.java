package com.design.houseRent.pojo;

import java.io.Serializable;

/**
 * (News)实体类
 *
 * @author makejava
 * @since
 */
public class News implements Serializable {
    private static final long serialVersionUID = 146867408910328165L;
     /**
     * 主键id
     */
    private Integer id;
     /**
     * 标题
     */
    private String title;
     /**
     * 封面照片
     */
    private String images;
    private String imagesUrl;
     /**
     * 内容
     */
    private String content;
     /**
     * 发布时间
     */
    private String publishTime;
     /**
     * 详情内容段落1
     */
    private String content1;
     /**
     * 详情内容段落2
     */
    private String content2;
     /**
     * 详情内容段落3
     */
    private String content3;
     /**
     * 是否显示 1 为显示 0 为隐藏
     */
    private Integer showIn;
    private String topDesc;

    public String getTopDesc() {
        return topDesc;
    }

    public void setTopDesc(String topDesc) {
        this.topDesc = topDesc;
    }

    public String getImagesUrl() {
        return imagesUrl;
    }

    public void setImagesUrl(String imagesUrl) {
        this.imagesUrl = imagesUrl;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getImages() {
        return images;
    }

    public void setImages(String images) {
        this.images = images;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getPublishTime() {
        return publishTime;
    }

    public void setPublishTime(String publishTime) {
        this.publishTime = publishTime;
    }

    public String getContent1() {
        return content1;
    }

    public void setContent1(String content1) {
        this.content1 = content1;
    }

    public String getContent2() {
        return content2;
    }

    public void setContent2(String content2) {
        this.content2 = content2;
    }

    public String getContent3() {
        return content3;
    }

    public void setContent3(String content3) {
        this.content3 = content3;
    }

    public Integer getShowIn() {
        return showIn;
    }

    public void setShowIn(Integer showIn) {
        this.showIn = showIn;
    }

}

