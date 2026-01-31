package com.ai.loebq.exception;

import com.ai.loebq.common.BaseResponse;
import com.ai.loebq.common.ResultUtils;
import com.ai.loebq.exception.enums.ErrorCode;
import io.swagger.v3.oas.annotations.Hidden;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/***
 * 全局异常处理器
 *
 * 注意!由于本项目使用的 Spring Boot 版本>= 3.4、
 * 并且是OpenAPI3 版本的 Knife4j，这会导致@RestcontrollerAdvice注解不兼容，
 * 所以必须给这个类加上 @eHidden注解，不被 Swagger 加载。虽然网上也有其他的解决方案，但这种方法是最直接有效的。
 *
 * @author Mr.Liu
 * @date 2026/1/31 15:12
 */
@Hidden
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public BaseResponse<?> businessExceptionHandler(BusinessException e) {
        log.error("BusinessException", e);
        return ResultUtils.error(e.getCode(), e.getMessage());
    }

    @ExceptionHandler(RuntimeException.class)
    public BaseResponse<?> runtimeExceptionHandler(RuntimeException e) {
        log.error("RuntimeException", e);
        return ResultUtils.error(ErrorCode.SYSTEM_ERROR, "系统错误");
    }
}
