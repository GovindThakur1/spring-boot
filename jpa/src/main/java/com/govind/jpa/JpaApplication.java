package com.govind.jpa;

import com.github.javafaker.Faker;
import com.govind.jpa.models.Author;
import com.govind.jpa.models.Video;
import com.govind.jpa.repositories.AuthorRepository;
import com.govind.jpa.repositories.VideoRepository;
import com.govind.jpa.specification.AuthorSpecification;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.domain.Specification;

@SpringBootApplication
public class JpaApplication {

    public static void main(String[] args) {
        SpringApplication.run(JpaApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(
            AuthorRepository repo,
            VideoRepository videoRepository
    ) {
        return args -> {

            // inserting random values into the author table using java faker dependency
            for (int i = 0; i < 50; i++) {
                Faker faker = new Faker();

                var author = Author.builder()
                        .firstName(faker.name().firstName())
                        .lastName(faker.name().lastName())
                        .age(faker.number().numberBetween(19, 80))
                        .email(faker.name().username() + "@gmail.com")
                        .build();
//                 repo.save(author);
            }


            // updating author with id 1
            /*var author = Author.builder()
                    .id(1)
                    .firstName("Govind")
                    .lastName("Thakur")
                    .age(32)
                    .email("contact@gmail.com")
                    .build();
            repo.save(author);*/


            // update author s set a.age = 22 where a.id = 1
            // using custom query method created inside AuthorRepository interface
//            System.out.println(repo.updateAuthor(222, 1));


            // updating all the authors using custom query created in repo
//            repo.updateAllAuthorsAges(44);


            // Finding using named query.
//            repo.findByNamedQuery(6).forEach(System.out::println);

            // updating using named query
//            repo.updateAllByNamedQuery(377);


            // testing out the specification
            // Running the specification

            Specification<Author> spec = Specification
                    .where(AuthorSpecification.hasAge(42))
                    .and(AuthorSpecification.firstNameStartsLike("T"));
            repo.findAll(spec).forEach(System.out::println);


        };
    }

}
