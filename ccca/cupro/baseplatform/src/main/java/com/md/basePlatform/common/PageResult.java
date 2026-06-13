package com.md.basePlatform.common;

/**
 * 分页响应结果类
 */
import java.util.List;

public class PageResult<T> {
    
    private Long total;
    private Integer pages;
    private Integer current;
    private Integer size;
    private List<T> records;
    
    public PageResult() {
    }
    
    public PageResult(Long total, Integer current, Integer size, List<T> records) {
        this.total = total;
        this.current = current;
        this.size = size;
        this.records = records;
        this.pages = (int) Math.ceil((double) total / size);
    }
    
    public Long getTotal() {
        return total;
    }
    
    public void setTotal(Long total) {
        this.total = total;
    }
    
    public Integer getPages() {
        return pages;
    }
    
    public void setPages(Integer pages) {
        this.pages = pages;
    }
    
    public Integer getCurrent() {
        return current;
    }
    
    public void setCurrent(Integer current) {
        this.current = current;
    }
    
    public Integer getSize() {
        return size;
    }
    
    public void setSize(Integer size) {
        this.size = size;
    }
    
    public List<T> getRecords() {
        return records;
    }
    
    public void setRecords(List<T> records) {
        this.records = records;
    }
}
