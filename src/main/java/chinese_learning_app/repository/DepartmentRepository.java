package chinese_learning_app.repository;

import chinese_learning_app.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface DepartmentRepository extends JpaRepository<Department, Long>, JpaSpecificationExecutor<Department> {
    Department findByName(String name);

    List<Department> findByPathStartingWithOrderByPathAsc(String path);
}
