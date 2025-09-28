package com.design.houseRent.pojo;

import java.io.Serializable;
import java.util.Date;

/**
 * (MainMenu)实体类
 *
 * @author make
 * @since
 */
public class MainMenu implements Serializable {
    private static final long serialVersionUID = 965948750555037215L;
     /**
     * 主键 自增id 唯一标识
     */
    private Integer id;
     /**
     * 序号
     */
    private Integer seq;
     /**
     * 菜单名
     */
    private String menuName;
     /**
     * 菜单路劲
     */
    private String menuUrl;
     /**
     * 创建人
     */
    private String createdBy;
     /**
     * 创建时间
     */
    private Date createdAt;

    private String  icon;
    private String  role;

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getSeq() {
        return seq;
    }

    public void setSeq(Integer seq) {
        this.seq = seq;
    }

    public String getMenuName() {
        return menuName;
    }

    public void setMenuName(String menuName) {
        this.menuName = menuName;
    }

    public String getMenuUrl() {
        return menuUrl;
    }

    public void setMenuUrl(String menuUrl) {
        this.menuUrl = menuUrl;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

}

