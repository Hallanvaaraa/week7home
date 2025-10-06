package entity;

import jakarta.persistence.AttributeConverter;

public class BalanceConverter implements AttributeConverter<Double, Integer> {
    @Override
    public Integer convertToDatabaseColumn(Double attribute) {
        return attribute == null ? null : (int) (attribute * 100);
    }

    @Override
    public Double convertToEntityAttribute(Integer dbData) {
        return dbData == null ? null : dbData / 100.0;
    }

}
