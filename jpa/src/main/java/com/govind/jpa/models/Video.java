package com.govind.jpa.models;

import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.Polymorphism;
import org.hibernate.annotations.PolymorphismType;

@EqualsAndHashCode(callSuper = true)
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder // to access the parent class fields, use @SuperBuilder
//@DiscriminatorValue("V")
// @PrimaryKeyJoinColumn(name = "video_id") // --> works with joined strategy rename the primary key
@Polymorphism(type = PolymorphismType.EXPLICIT) // -> BaseClass can query it explicitly only when required
public class Video extends Resource {

    private int length;

}
