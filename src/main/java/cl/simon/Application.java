package cl.simon;
import org.springframework.boot.*;import org.springframework.boot.autoconfigure.*;import org.springframework.context.annotation.*;import org.springframework.beans.factory.annotation.Value;import org.springframework.security.config.annotation.web.builders.HttpSecurity;import org.springframework.security.config.http.SessionCreationPolicy;import org.springframework.security.web.SecurityFilterChain;import org.springframework.security.oauth2.jwt.*;import org.springframework.security.oauth2.jose.jws.MacAlgorithm;import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;import com.nimbusds.jose.jwk.source.ImmutableSecret;import javax.crypto.spec.SecretKeySpec;import java.nio.charset.StandardCharsets;
@SpringBootApplication public class Application {
 public static void main(String[] args){SpringApplication.run(Application.class,args);}
 @Bean BCryptPasswordEncoder passwords(){return new BCryptPasswordEncoder();}
 @Bean SecretKeySpec key(@Value("${app.jwt-secret}") String secret){if(secret.length()<32)throw new IllegalArgumentException("JWT_SECRET mínimo 32 caracteres");return new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8),"HmacSHA256");}
 @Bean JwtDecoder decoder(SecretKeySpec key){return NimbusJwtDecoder.withSecretKey(key).macAlgorithm(MacAlgorithm.HS256).build();}
 @Bean JwtEncoder encoder(SecretKeySpec key){return new NimbusJwtEncoder(new ImmutableSecret<>(key));}
 @Bean SecurityFilterChain security(HttpSecurity http)throws Exception{return http.csrf(c->c.disable()).sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS)).authorizeHttpRequests(a->a.requestMatchers(org.springframework.http.HttpMethod.GET,"/api/productos","/api/imagenes/**","/api/health").permitAll().requestMatchers(org.springframework.http.HttpMethod.POST,"/api/auth/login","/api/auth/register").permitAll().anyRequest().authenticated()).oauth2ResourceServer(o->o.jwt(j->{})).build();}
 @Bean ApplicationRunner initialAdmin(org.springframework.jdbc.core.JdbcTemplate db, BCryptPasswordEncoder passwords){
  return args -> {
   if(db.queryForObject("SELECT COUNT(*) FROM usuarios WHERE email=?", Integer.class, "admin@duoc.cl")==0){
    db.update("INSERT INTO usuarios(nombre,apellidos,email,password_hash,rol) VALUES(?,?,?,?,?)", "Administrador", "Duoc", "admin@duoc.cl", passwords.encode("1234"), "admin");
   }
  };
 }
}
