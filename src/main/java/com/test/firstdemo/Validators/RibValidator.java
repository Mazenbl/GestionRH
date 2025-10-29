package com.test.firstdemo.Validators;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class RibValidator implements ConstraintValidator<ValidRib, String> {
    @Override
    public boolean isValid(String rib, ConstraintValidatorContext context) {
        if (rib == null || rib.length() != 24) {
            return false;
        }

        // Vérifie que ça commence par TN
        if (!rib.startsWith("TN")) {
            return false;
        }

        // Vérifie que les 22 caractères suivants sont bien numériques
        String digitsPart = rib.substring(2);
        if (!digitsPart.matches("\\d{22}")) {
            return false;
        }

        // Si besoin : valider les 20 derniers chiffres comme un RIB local
        try {
            String rib20 = digitsPart.substring(2); // Exclut les 2 chiffres de la clé IBAN
            if (rib20.length() != 20) {
                return false;
            }

            String bankCode = rib20.substring(0, 2);
            String branchCode = rib20.substring(2, 5);
            String accountNumber = rib20.substring(5, 18);
            String key = rib20.substring(18, 20);

            int keyValue = Integer.parseInt(key);
            return keyValue >= 0 && keyValue <= 99;
        } catch (NumberFormatException | StringIndexOutOfBoundsException e) {
            return false;
        }
    }

}
