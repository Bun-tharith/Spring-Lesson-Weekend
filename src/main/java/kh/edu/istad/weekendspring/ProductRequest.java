package kh.edu.istad.weekendspring;

public record ProductRequest(
        String name ,
        String description ,
        Double price,
        Integer quantity
){
}
