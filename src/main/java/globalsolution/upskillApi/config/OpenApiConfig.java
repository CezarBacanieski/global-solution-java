package globalsolution.upskillApi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Upskilling/Reskilling - O Futuro do Trabalho")
                        .version("1.0.0")
                        .description("""
                                API RESTful para plataforma de Upskilling/Reskilling voltada ao futuro do trabalho (2030+).
                                
                                Esta API permite:
                                - Cadastro e gerenciamento de usuários (profissionais)
                                - Criação e gerenciamento de trilhas de aprendizagem
                                - Gestão de competências do futuro
                                - Matrículas de usuários em trilhas
                                
                                Desenvolvida como parte da Global Solution 2025 - O Futuro do Trabalho.
                                Alinhada com os ODS 4 (Educação de Qualidade), 8 (Trabalho Decente), 9 (Inovação) e 10 (Redução das Desigualdades).
                                """)
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}