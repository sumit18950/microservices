package com.microservice.student_service.service;

//import com.microservice.student_service.Address;
import com.microservice.student_service.entity.Student;
//import com.microservice.student_service.repository.AddressRepository;
import com.microservice.student_service.feignclients.AddressFeignClient;
import com.microservice.student_service.repository.StudentRepository;
import com.microservice.student_service.request.CreateStudentRequest;
import com.microservice.student_service.response.AddressResponse;
import com.microservice.student_service.response.StudentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class StudentService {

	@Autowired
	StudentRepository studentRepository;

//    @Autowired
//    WebClient webClient;

    @Autowired
    AddressFeignClient addressFeignClient;

	public StudentResponse createStudent(CreateStudentRequest createStudentRequest) {

		Student student = new Student();
		student.setFirstName(createStudentRequest.getFirstName());
		student.setLastName(createStudentRequest.getLastName());
		student.setEmail(createStudentRequest.getEmail());
		
		student.setAddressId(createStudentRequest.getAddressId());
		student = studentRepository.save(student);
        StudentResponse studentResponse = new StudentResponse(student);

//        studentResponse.setAddressResponse(getAddressById(student.getAddressId()));
        studentResponse.setAddressResponse(addressFeignClient.getById(student.getAddressId()));

        return studentResponse;
	}
	
	public StudentResponse getById (long id) {
		Student student = studentRepository.findById(id).get();
        StudentResponse studentResponse = new StudentResponse(student);

//        studentResponse.setAddressResponse(getAddressById(student.getAddressId()));
        studentResponse.setAddressResponse(addressFeignClient.getById(student.getAddressId()));


        return studentResponse;

	}

//    public AddressResponse getAddressById(long addressId){
//        Mono<AddressResponse> addressResponse = webClient.get().uri("/getById/" + addressId).retrieve().bodyToMono(AddressResponse.class);
//
//        return addressResponse.block();
//    }
}
