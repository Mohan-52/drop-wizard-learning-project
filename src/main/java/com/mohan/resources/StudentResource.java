package com.mohan.resources;

import com.mohan.model.Student;
import com.mohan.service.StudentService;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.checkerframework.dataflow.qual.Pure;

import java.util.List;

@Path("/students")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class StudentResource {
    private final StudentService studentService;

    public StudentResource(StudentService studentService){
        this.studentService=studentService;
    }

    @POST
    public Response create( Student student){
        return Response.status(Response.Status.CREATED)
                .entity(studentService.create(student))
                .build();
    }

    @GET
    public List<Student> getAll(){
        return studentService.getAll();
    }

    @GET
    @Path("/{id}")
    public Student getById(@PathParam("id") Long id){
        return studentService.getById(id);
    }

    @PUT
    @Path("/{id}")
    public Student update(@PathParam("id") Long id, Student student){
        return studentService.update(id, student);
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id){
        studentService.delete(id);
        return Response.noContent().build();
    }
}
