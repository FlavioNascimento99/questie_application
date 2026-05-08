package br.edu.ifpb.pweb2.raceapp.config;

import br.edu.ifpb.pweb2.raceapp.interceptor.AdminInterceptor;
import br.edu.ifpb.pweb2.raceapp.interceptor.AuthInterceptor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@RequiredArgsConstructor
public class WebConfig implements WebMvcConfigurer {

    private final AuthInterceptor authInterceptor;
    private final AdminInterceptor adminInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authInterceptor)
                .addPathPatterns("/**")
            .excludePathPatterns("/login", "/css/**", "/js/**", "/images/**");

        registry.addInterceptor(adminInterceptor)
            .addPathPatterns("/race/create", "/race/*/edit", "/race/*/questions/**", "/race/*/details", "/categories/**", "/admin/**");
    }

    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }

}
