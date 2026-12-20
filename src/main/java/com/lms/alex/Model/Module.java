package com.lms.alex.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.*;


@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "modules")
public class Module {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;

    @Column(nullable = false)
    private String name ;

    @Column(nullable = false)
    private String description ;

    @Column(nullable = false)
    @Size(min = 1 , max = 10 )
    private String code ;


    @ManyToMany(mappedBy = "modules" )
    private List<User> attenders = new ArrayList<>() ;

    private Date createdAt ;

    @OneToMany(mappedBy = "module" , cascade = CascadeType.ALL ,orphanRemoval = true)
    private List<Chapter> chapters = new ArrayList<>() ;


}
