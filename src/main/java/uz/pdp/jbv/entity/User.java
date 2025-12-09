package uz.pdp.jbv.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import uz.pdp.jbv.validation.ValidUserPhoneNumber;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @NotBlank
    @Email
    @Column(name = "u_email", unique = true, nullable = false)
    private String email;

    @Size(min = 13, max = 13)
    @ValidUserPhoneNumber // telefon raqamni tekshirish
    @Column(name = "phone_number", unique = true, nullable = false)
    private String phoneNumber;
}
