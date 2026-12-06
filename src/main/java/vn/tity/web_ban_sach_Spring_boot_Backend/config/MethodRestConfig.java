package vn.tity.web_ban_sach_Spring_boot_Backend.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.metamodel.Type;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;
import org.springframework.http.HttpMethod;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import vn.tity.web_ban_sach_Spring_boot_Backend.entity.Category;
import vn.tity.web_ban_sach_Spring_boot_Backend.entity.User;

@Configuration
public class MethodRestConfig implements RepositoryRestConfigurer {

    @Autowired
    private EntityManager entityManager;

    @Override
    public void configureRepositoryRestConfiguration(
            RepositoryRestConfiguration config, CorsRegistry cors) {

        // Cho phép trả về ID của tất cả Entity
        config.exposeIdsFor(
                entityManager.getMetamodel()
                        .getEntities()
                        .stream()
                        .map(Type::getJavaType)
                        .toArray(Class[]::new)
        );

        // Chặn các phương thức thay đổi dữ liệu Category
        HttpMethod[] disableMethod = {
                HttpMethod.POST,
                HttpMethod.PUT,
                HttpMethod.PATCH,
                HttpMethod.DELETE
        };

        disableHttpMethod(Category.class, config, disableMethod);

        // Không cho phép xóa User
        HttpMethod[] deleteMethod = {
                HttpMethod.DELETE
        };

        disableHttpMethod(User.class, config, deleteMethod);
    }

    private void disableHttpMethod(
            Class<?> c,
            RepositoryRestConfiguration config,
            HttpMethod[] methods) {

        config.getExposureConfiguration()
                .forDomainType(c)
                .withItemExposure((metadata, httpMethods) ->
                        httpMethods.disable(methods))
                .withCollectionExposure((metadata, httpMethods) ->
                        httpMethods.disable(methods));
    }
}