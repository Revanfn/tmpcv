package converter;

import exception.InconvertibleUnitException;
import model.Measurement;
import unit.TempUnit;
import unit.Unit;

import java.util.Objects;

public class TemperatureConverter implements UnitConverter {

    public Measurement convertTemperature(Measurement toConvert, TempUnit targetUnit) {
        TempUnit sourceUnit = (TempUnit) toConvert.getUnit();
        if (sourceUnit == targetUnit) {
            return new Measurement(toConvert);
        }

        double kelvinTemp = toKelvin(toConvert.getAmount(), sourceUnit);
        double targetTemp = fromKelvin(kelvinTemp, targetUnit);

        return new Measurement(targetTemp, targetUnit);
    }

    @Override
    public void validateConversionInput(Measurement toConvert, Unit targetUnit) throws InconvertibleUnitException {
        Objects.requireNonNull(toConvert, "For a Measurement to be convertible it must not be null");
        Objects.requireNonNull(targetUnit, "For a Measurement to be convertible to another unit, the given unit must not be null");

        Unit sourceUnit = toConvert.getUnit();
        if (!this.supportsConversion(sourceUnit, targetUnit)) {
            throw new InconvertibleUnitException(String.format("Temperature conversion was invoked with invalid Units: '%s' (source), '%s' (target)", sourceUnit, targetUnit));
        }
    }

    private double toKelvin(double value, TempUnit sourceUnit) {
        return switch (sourceUnit) {
            case KELVIN -> value;
            case CELSIUS -> value + 273.15;
            case FAHRENHEIT -> (value - 32) * 5. / 9. + 273.15;
        };
    }

    private double fromKelvin(double kelvinValue, TempUnit targetUnit) {
        return switch (targetUnit) {
            case CELSIUS -> kelvinValue - 273.15;
            case FAHRENHEIT -> (kelvinValue - 273.15) * 9. / 5. + 32;
            case KELVIN -> kelvinValue;
        };
    }

    @Override
    public boolean supportsConversion(Unit source, Unit target) {
        return source instanceof TempUnit && target instanceof TempUnit;
    }

    @Override
    public Measurement convert(Measurement source, Unit targetUnit) throws InconvertibleUnitException {
        validateConversionInput(source, targetUnit);
        return convertTemperature(source, (TempUnit) targetUnit);
    }
}
