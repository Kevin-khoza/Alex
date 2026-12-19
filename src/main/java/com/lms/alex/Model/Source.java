package com.lms.alex.Model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Source {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;

    @Column(nullable = false)
    private String fileName ;

    @Column(nullable = false)
    private String filePath ;

    @Column(nullable = false)
    private String fileSize ;

    @Column(nullable = false)
    private String fileType ;
}
