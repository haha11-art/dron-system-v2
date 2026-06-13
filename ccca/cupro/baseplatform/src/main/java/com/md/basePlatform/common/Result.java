package com.md.basePlatform.common;

/**
 * 统一响应结果类 - 封装API返回数据
 * 
 * 作用：
 * 1. 统一所有API的响应格式
 * 2. 便于前端统一处理响应数据
 * 3. 包含状态码、消息和数据三部分
 * 
 * 使用泛型<T>，可以返回任意类型的数据
 * 
 * 响应格式示例：
 * {
 *   "code": 200,
 *   "message": "success",
 *   "data": { ... }
 * }
 */
public class Result<T> {
    
    private Integer code;     // 状态码：200表示成功，500表示失败
    private String message;   // 提示信息：成功或失败的原因
    private T data;          // 响应数据：泛型，可以是任意类型
    
    /**
     * 无参构造方法
     */
    public Result() {
    }
    
    /**
     * 全参构造方法
     * @param code 状态码
     * @param message 提示信息
     * @param data 响应数据
     */
    public Result(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }
    
    // Getter和Setter方法
    public Integer getCode() {
        return code;
    }
    
    public void setCode(Integer code) {
        this.code = code;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public T getData() {
        return data;
    }
    
    public void setData(T data) {
        this.data = data;
    }
    
    /**
     * 成功响应（无数据）
     * @return Result对象
     */
    public static <T> Result<T> success() {
        return new Result<>(200, "success", null);
    }
    
    /**
     * 成功响应（带数据）
     * @param data 响应数据
     * @return Result对象
     */
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "success", data);
    }
    
    /**
     * 成功响应（带消息和数据）
     * @param message 成功消息
     * @param data 响应数据
     * @return Result对象
     */
    public static <T> Result<T> success(String message, T data) {
        return new Result<>(200, message, data);
    }
    
    /**
     * 失败响应（自定义状态码）
     * @param code 错误状态码
     * @param message 错误消息
     * @return Result对象
     */
    public static <T> Result<T> error(Integer code, String message) {
        return new Result<>(code, message, null);
    }
    
    /**
     * 失败响应（默认500状态码）
     * @param message 错误消息
     * @return Result对象
     */
    public static <T> Result<T> error(String message) {
        return new Result<>(500, message, null);
    }
}
