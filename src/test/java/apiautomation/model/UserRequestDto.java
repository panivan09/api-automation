package apiautomation.model;

public record UserRequestDto(
        String name,
        String username,
        String email,
        AddressDto address,
        String phone,
        String website,
        CompanyDto company
) {
}
