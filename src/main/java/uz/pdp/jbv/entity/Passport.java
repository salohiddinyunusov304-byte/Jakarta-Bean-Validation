package uz.pdp.jbv.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import uz.pdp.jbv.validation.ValidPassportSeriya;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@Entity
@Table(name = "passports")
public class Passport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Column(name = "u_country", nullable = false)
    private String country;

    @Column(name = "u_seriya", nullable = false, unique = true)
    @ValidPassportSeriya // ozimiz yaratgan validator
    private String seriya;

    @Column(name = "u_jshir",  nullable = false, updatable = false, unique = true)
    private String jshir;

    @NotNull(message = "Expired Date null bolmasligi kerak...")
    @Column(name = "expiry Date",  nullable = false)
    @Size(min = 10, max = 10)
    private String expiryDate;

    @NotNull
    @PositiveOrZero
    @Column(name = "u_age")
    @Min(value = 18,message = "Yosh 18 dan kichik bolmasin")
    private Integer age;
}
