package dev.handziur.app;

public class Main {
    public static void main(String[] args) {
        var dto = new HandziurCodegenObject();

        dto.setUsername("Dev");
        dto.setEmail("handziur@dmyt.ro");

        try {
            HandziurRuntimeValidator.validateState(dto);
            System.out.println("unreachable state");
        } catch (Exception e) {
            System.out.println("caught expected error: " + e.getMessage());
        }

        dto.setUsername("handziurdmytro");

        try {
            HandziurRuntimeValidator.validateState(dto);
            System.out.println("validation passed successfully");
        } catch (Exception e) {
            System.out.println("unexpected error: " + e.getMessage());
        }
    }
}
