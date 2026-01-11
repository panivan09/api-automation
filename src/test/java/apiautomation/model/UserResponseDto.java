package apiautomation.model;

public record UserResponseDto(
        int id,
        String name,
        String username,
        String email,
        AddressDto address,
        String phone,
        String website,
        CompanyDto company
) {
}
