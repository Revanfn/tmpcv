package service;

import converter.UnitConverter;
import exception.InconvertibleUnitException;
import model.Measurement;
import unit.Unit;

import java.util.Objects;

public class UnitConversionService {
    private UnitConverter converter;

    public UnitConversionService(UnitConverter initialConverter) {
        this.converter = initialConverter;
    }

    public Measurement convert(Measurement source, Unit targetUnit) {
        Objects.requireNonNull(source, "For a Measurement to be convertible it must not be null");
        Objects.requireNonNull(targetUnit, "For a Measurement to be convertible to another unit, the given unit must not be null");
        try {
            return converter.convert(source, targetUnit);
        } catch (InconvertibleUnitException e) {
            System.out.printf("An Error occurred while trying to convert value from '%s' to '%s' %n. Error message: '%s'", source.getUnit(), targetUnit, e.getMessage());
        }
        return new Measurement(source);
    }

    public void setConverter(UnitConverter converter) {
        this.converter = converter;
    }
}
