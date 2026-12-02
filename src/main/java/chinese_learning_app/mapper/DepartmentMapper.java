package chinese_learning_app.mapper;


import chinese_learning_app.dto.department.DepartmentDto;
import chinese_learning_app.entity.Department;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DepartmentMapper extends BaseMapper<Department, DepartmentDto> {
    DepartmentMapper INSTANCE = Mappers.getMapper(DepartmentMapper.class);
}