package org.example.session11;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.*;

class ShippingFeeCalculatorTest {

    private final ShippingFeeCalculator calculator = new ShippingFeeCalculator();

    @Test
    @DisplayName("Cân nặng <= 1kg, khoảng cách < 10km")
    void testWeightLessThanOrEqual1kg_DistanceLessThan10km() {
        double fee = calculator.calculateFee(1.0, 5.0);
        assertThat(fee).isEqualTo(50000);
    }

    @Test
    @DisplayName("Cân nặng số nguyên > 1kg, khoảng cách 10-50km")
    void testIntegerWeightGreaterThan1_Distance10to50() {
        double fee = calculator.calculateFee(3.0, 25.0);
        assertThat(fee).isEqualTo(50000 + 2 * 10000 + 25 * 5000); // 70.000 + 125.000 = 195.000
    }

    @ParameterizedTest
    @CsvSource({
            "1.5, 60, 60000",     // 1.5kg = 60.000đ
            "2.3, 120, 120000",   // 2.3kg = 120.000đ
            "0.8, 8, 50000"       // < 1kg
    })
    @DisplayName("Cân nặng số lẻ và khoảng cách > 50km")
    void testDecimalWeightAndLongDistance(double weight, double distance, double expectedFee) {
        double fee = calculator.calculateFee(weight, distance);
        assertThat(fee).isEqualTo(expectedFee);
    }

    @Test
    @DisplayName("Kiểm tra điểm biên khoảng cách: 10km và 50km")
    void testBoundaryDistance() {
        assertThat(calculator.calculateFee(1.0, 10.0)).isEqualTo(50000 + 10 * 5000);
        assertThat(calculator.calculateFee(1.0, 50.0)).isEqualTo(50000 + 50 * 4000);
    }

    @Test
    @DisplayName("Kiểm tra input không hợp lệ")
    void testInvalidInput() {
        assertThatThrownBy(() -> calculator.calculateFee(0, 10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");

        assertThatThrownBy(() -> calculator.calculateFee(5, -1))
                .isInstanceOf(IllegalArgumentException.class);
    }
}