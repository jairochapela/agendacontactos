package cursojava.agendacontactos;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class ConfiguracionSeguridad {
    
    /**
     * Configura las reglas de seguridad para la aplicación web, especificando
     * las rutas que requieren autenticación y la configuración de la página de login.
     * También se detalla el comportamiento después de un login exitoso y la configuración del logout.
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/login").permitAll() // Permitir acceso a la página de login sin autenticación
                .anyRequest().authenticated() // Cualquier otra página requiere autenticación
            )
            .formLogin(form -> form
                .loginPage("/login")    // Página de login personalizada en ruta /login
                .defaultSuccessUrl("/", true)  // Redirigir al inicio después del login exitoso
                .permitAll()  // Permitir acceso a la página de login sin autenticación   
            )
            .logout(logout -> logout.permitAll()); // Permitir a todos los usuarios cerrar sesión
            
        return http.build();
    }


    /**
     * Configura el codificador de contraseñas utilizando BCrypt, para que las
     * contraseñas de la aplicación estén cifradas en el almacenamiento.
     */
    @Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

    /**
     * Define los detalles de usuarios que pueden acceder a la aplicación.
     * En este caso, se crea un usuario en memoria con nombre "user" y contraseña "123456".
     */
	@Bean
	UserDetailsService userDetailsService(PasswordEncoder encoder) {
		String password = encoder.encode("123456");
		UserDetails user = User.withUsername("user").password(password).roles("USER").build();
		return new InMemoryUserDetailsManager(user);
	}
}
