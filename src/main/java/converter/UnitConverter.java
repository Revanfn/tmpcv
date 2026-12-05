package converter;

import exception.InconvertibleUnitException;
import model.Measurement;
import unit.Unit;

public interface UnitConverter {
    boolean supportsConversion(Unit source, Unit target);

    void validateConversionInput(Measurement toConvert, Unit targetUnit) throws InconvertibleUnitException;

    Measurement convert(Measurement source, Unit targetUnit) throws InconvertibleUnitException;
}
