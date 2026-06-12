        package org.indivaragroup.jdt17.rest.api.dto;

        import jakarta.validation.constraints.Email;
        import jakarta.validation.constraints.NotBlank;
        import jakarta.validation.constraints.Pattern;
        import jakarta.validation.constraints.Size;

        public record CustomerCreateRequest(

                @NotBlank
                @Size(min = 1, max = 50)
                @Pattern(
                        regexp = "^[A-Za-z ]+$",
                        message = "Name must only contain word and space"
                )
                String name,

                @NotBlank
                @Size(min = 1, max = 100)
                @Email
                String email,

                @NotBlank
                @Pattern(
                        regexp = "^(\\+62|08)\\d{8,13}$",
                        message = "Invalid phone number format"
                )
                String phone,

                @NotBlank
                @Size(min = 1, max = 500)
                String address


        ) {}
