package org.example.securing_webapp;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.LogoutConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

// Cette classe sert à configurer la sécurité de l'application

@Configuration   // Dit à Spring que cette classe contient de la configuration
@EnableWebSecurity  // Active le système de sécurité web de Spring
public class WebSecurityConfig {

    // Déclare un Bean qui contient toutes les règles de sécurité
    @Bean  //un objet que Spring crée, garde en mémoire et gère pour toi automatiquement
    SecurityFilterChain securityFilterChain(HttpSecurity http){
        http
                // ====== PARTIE AUTORISATION ======
                .authorizeHttpRequests((requests) -> requests
                        // Autorise tout le monde à accéder à "/" et "/home"
                        .requestMatchers("/", "/home").permitAll()
                        // Toutes les autres URLs nécessitent une connexion
                        .anyRequest().authenticated()
                )
                // ====== PARTIE LOGIN ======
                .formLogin((form) -> form
                        // Utilise une page login personnalisée située à /login
                        .loginPage("/login")
                        // Tout le monde peut accéder à la page login
                        .permitAll()
                )
                // ====== PARTIE LOGOUT ======
                .logout(LogoutConfigurer::permitAll);
        // Permet à tout utilisateur connecté de se déconnecter

        // On construit et retourne la configuration de sécurité
        return http.build();
    }

    // ====== ENCODER DE MOT DE PASSE ======
    @Bean
    PasswordEncoder passwordEncoder(){
        // Utilise BCrypt pour sécuriser (crypter) les mots de passe
        return new BCryptPasswordEncoder();
    }

    // ====== UTILISATEUR EN MEMOIRE ======
    @Bean
    UserDetailsService userDetailsService(PasswordEncoder encoder){
        // Encode le mot de passe "password"
        String password = encoder.encode("password");
        UserDetails user = User.withUsername("user").password(password).roles("USER").build();
        // Stocke cet utilisateur en mémoire
        return new InMemoryUserDetailsManager(user);
    }
}
