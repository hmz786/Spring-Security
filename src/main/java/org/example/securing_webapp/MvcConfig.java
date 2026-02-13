package org.example.securing_webapp;

import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;

@Configuration
// Dit à Spring : "Lis cette classe au démarrage, elle contient de la configuration"
public class MvcConfig implements WebMvcConfigurer {

    // On implémente WebMvcConfigurer pour pouvoir personnaliser le comportement MVC
    @Override
    // On remplace (override) la méthode de Spring pour ajouter nos propres routes
    public void addViewControllers(ViewControllerRegistry registry){
        // Spring nous donne un "registre" où on peut enregistrer des URLs
        registry.addViewController("/home").setViewName("home");
        registry.addViewController("/").setViewName("home");
        registry.addViewController("/hello").setViewName("hello");
        registry.addViewController("/login").setViewName("login");
    }

}
