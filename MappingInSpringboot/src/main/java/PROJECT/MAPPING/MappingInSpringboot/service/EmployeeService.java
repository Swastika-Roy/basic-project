package PROJECT.MAPPING.MappingInSpringboot.service;

import PROJECT.MAPPING.MappingInSpringboot.dto.EmployeeDto;
import PROJECT.MAPPING.MappingInSpringboot.entity.Employee;
import PROJECT.MAPPING.MappingInSpringboot.exception.ResourceNotFound;
import PROJECT.MAPPING.MappingInSpringboot.exception.ResourceNotFound;
import PROJECT.MAPPING.MappingInSpringboot.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;

    @PostConstruct
    public void init() {
        // Skip ID mapping when copying DTO to entity
        modelMapper.typeMap(EmployeeDto.class, Employee.class)
                .addMappings(mapper -> mapper.skip(Employee::setId));
    }

    public EmployeeDto getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Employee not found with id: " + id));
        return modelMapper.map(employee, EmployeeDto.class);
    }

    public EmployeeDto createNewEmploye(EmployeeDto employeeDto) {
        Employee newEmployee = modelMapper.map(employeeDto, Employee.class);
        Employee savedEmployee = employeeRepository.save(newEmployee);
        return modelMapper.map(savedEmployee, EmployeeDto.class);
    }

    public EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Employee not found with id: " + id));

        modelMapper.map(employeeDto, employee); // now safely copies everything *except ID*

        Employee updatedEmployee = employeeRepository.save(employee);
        return modelMapper.map(updatedEmployee, EmployeeDto.class);
    }

    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
}
