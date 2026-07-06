package com.pradeeksha.employeemanagement.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pradeeksha.employeemanagement.model.Employee;
import com.pradeeksha.employeemanagement.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class EmployeeControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Autowired
	private EmployeeRepository employeeRepository;

	@BeforeEach
	void setUp() {
		employeeRepository.deleteAll();
	}

	@Test
	void createAndGetEmployee() throws Exception {
		Employee employee = new Employee("Pradeeksha Patel", "pradeek@example.com", "Engineering", "Backend Developer");

		String response = mockMvc.perform(post("/api/employees")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(employee)))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.name").value("Pradeeksha Patel"))
				.andReturn()
				.getResponse()
				.getContentAsString();

		Employee saved = objectMapper.readValue(response, Employee.class);

		mockMvc.perform(get("/api/employees/" + saved.getId()))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.email").value("pradeek@example.com"));
	}

	@Test
	void updateEmployee() throws Exception {
		Employee saved = employeeRepository.save(
				new Employee("John Doe", "john@example.com", "HR", "Recruiter")
		);

		Employee updated = new Employee("John Doe", "john.doe@example.com", "HR", "Senior Recruiter");

		mockMvc.perform(put("/api/employees/" + saved.getId())
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(updated)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.jobTitle").value("Senior Recruiter"));
	}

	@Test
	void deleteEmployee() throws Exception {
		Employee saved = employeeRepository.save(
				new Employee("Jane Doe", "jane@example.com", "Finance", "Analyst")
		);

		mockMvc.perform(delete("/api/employees/" + saved.getId()))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.message", containsString("deleted successfully")));
	}

	@Test
	void getEmployeeByInvalidIdReturnsNotFound() throws Exception {
		mockMvc.perform(get("/api/employees/999"))
				.andExpect(status().isNotFound())
				.andExpect(jsonPath("$.message", containsString("Employee not found")));
	}

}
