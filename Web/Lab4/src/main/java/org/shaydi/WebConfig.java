package org.shaydi;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.*;
import org.springframework.web.servlet.config.annotation.*;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.spring6.templateresolver.SpringResourceTemplateResolver;
import org.thymeleaf.spring6.view.ThymeleafViewResolver;
import org.thymeleaf.templatemode.TemplateMode;

@Configuration
@EnableWebMvc
@ComponentScan("org.shaydi")
public class WebConfig implements WebMvcConfigurer {

    private final ApplicationContext ctx;
    public WebConfig(ApplicationContext ctx) { this.ctx = ctx; }

    @Bean
    public SpringResourceTemplateResolver templateResolver() {
        var r = new SpringResourceTemplateResolver();
        r.setApplicationContext(ctx);
        r.setPrefix("/WEB-INF/");
        r.setSuffix(".html");
        r.setTemplateMode(TemplateMode.HTML);
        r.setCharacterEncoding("UTF-8");
        return r;
    }

    @Bean
    public SpringTemplateEngine templateEngine() {
        var e = new SpringTemplateEngine();
        e.setTemplateResolver(templateResolver());
        return e;
    }

    @Override
    public void configureViewResolvers(ViewResolverRegistry registry) {
        var v = new ThymeleafViewResolver();
        v.setTemplateEngine(templateEngine());
        v.setCharacterEncoding("UTF-8");
        registry.viewResolver(v);
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/*.css", "/*.js")
                .addResourceLocations("/");
    }
}