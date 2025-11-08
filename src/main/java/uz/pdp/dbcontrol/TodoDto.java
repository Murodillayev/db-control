package uz.pdp.dbcontrol;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TodoDto {
    private Integer id;
    private String title;
    private String description;
    private Boolean completed;

}


// Docker
// Docker image
// Docker container
// Docker hub
// Docker file


// bu plugin
// Docker compose


// 1. localhost:5432   (test_db)

// 2. docker( container1( localhost:5432 (test2_db) )


// localhost:5432 -> 1


// 1. localhost:5432   (test_db)

// 2. docker( :5432 container1( localhost:5432 (test2_db) )

// localhost:5432 -> 1 (or conflict)


// 1. localhost:5432   (test_db)

// 2. docker( :1111 container1( localhost:5432 (test2_db) )

// localhost:1111 -> 2






