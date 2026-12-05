package converter;

import enums.TempUnit;
import model.Temperature;

import java.util.Objects;

public class TemperatureConverter {

    public static Temperature convertTemperature(Temperature toConvert, TempUnit targetUnit) {
        Objects.requireNonNull(toConvert, "For a temperature to be convertible it must not be null");
        Objects.requireNonNull(targetUnit, "For a temperature to be convertible to another unit, the given unit must not be null");

        if (toConvert.getUnit().equals(targetUnit)) return new Temperature(toConvert);

        Temperature kelvinTemp = toKelvin(toConvert);
        return fromKelvin(kelvinTemp, targetUnit);
    }

    private static Temperature toKelvin(Temperature toConvert) {
        double amount = switch (toConvert.getUnit()) {
            case KELVIN -> toConvert.getAmount();
            case CELSIUS -> toConvert.getAmount() + 273.15;
            case FAHRENHEIT -> (toConvert.getAmount() - 32) * 5. / 9. + 273.15;
        };
        return new Temperature(amount, TempUnit.KELVIN);
    }

    private static Temperature fromKelvin(Temperature kelvinTemp, TempUnit targetUnit) {
        double amount = switch (targetUnit) {
            case CELSIUS -> kelvinTemp.getAmount() - 273.15;
            case FAHRENHEIT -> (kelvinTemp.getAmount() - 273.15) * 9. / 5. + 32;
            case KELVIN -> kelvinTemp.getAmount();
        };
        return new Temperature(amount, targetUnit);
    }
}
