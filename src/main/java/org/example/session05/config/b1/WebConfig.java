package org.example.session05.config.b1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.spring6.templateresolver.SpringResourceTemplateResolver;
import org.thymeleaf.spring6.view.ThymeleafViewResolver;
import org.thymeleaf.templatemode.TemplateMode;

@Configuration
@EnableWebMvc
@ComponentScan("org.example.session05")
public class WebConfig {
    @Bean
    public SpringResourceTemplateResolver templateResolver() {
        SpringResourceTemplateResolver resolver = new SpringResourceTemplateResolver();
//b1        resolver.setPrefix("/WEB-INF/templates/");
        resolver.setPrefix("/WEB-INF/views/");
        resolver.setSuffix(".html");
        resolver.setTemplateMode(TemplateMode.HTML);
        resolver.setCharacterEncoding("UTF-8");
        return resolver;
    }
    @Bean
    public SpringTemplateEngine templateEngine() {
        SpringTemplateEngine engine = new SpringTemplateEngine();
        engine.setTemplateResolver(templateResolver());

      // b4 đkí  engine.addDialect(new nz.net.ultraq.thymeleaf.layoutdialect.LayoutDialect());
        return engine;
    }
    @Bean
    public ThymeleafViewResolver viewResolver() {
        ThymeleafViewResolver resolver = new ThymeleafViewResolver();
        resolver.setTemplateEngine(templateEngine());
        resolver.setCharacterEncoding("UTF-8");
        return resolver;
    }
}
// lỗi giao diện
// 1.Nguyên nhân lỗi
// Hệ thống thêm Thymeleaf vào dự án JSP nhưng cấu hình sai TemplateResolver
// lỗi 1: sai thư mục template
// cấu hính sử dụng /WEB-INF/views là thư mục dành cho JSP
// Thymeleaf yêu cầu /WEB-INF/templates/
// lỗi 2: sai phần mở rộng file
// TemplateResolver đặt suffix.jsp trong khi Thymeleaf yêu cầu xử lý file html
