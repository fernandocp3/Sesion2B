package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import pkg.Empleado;
import pkg.Empleado.TipoEmpleado;

class EmpleadoTest {
	
	private Empleado empleado;

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
	}

	@BeforeEach
	void setUp() throws Exception {
		empleado = new Empleado();
	}

	@AfterEach
	void tearDown() throws Exception {
	}

    @Test
    void testVendedor_Ventas999_SinPrima() {
        float valorEsperado = 2000; // salario base vendedor
        float valorReal = empleado.calculoNominaBruta(TipoEmpleado.Vendedor, 999, 0);
        assertEquals(valorEsperado, valorReal, 0.01);
    }

    @Test
    void testVendedor_Ventas1000_Prima100() {
        float valorEsperado = 2100; // base 2000 + prima 100
        float valorReal = empleado.calculoNominaBruta(TipoEmpleado.Vendedor, 1000, 0);
        assertEquals(valorEsperado, valorReal, 0.01);
    }

    @Test
    void testVendedor_Ventas1499_Prima100() {
        float valorEsperado = 2100;
        float valorReal = empleado.calculoNominaBruta(TipoEmpleado.Vendedor, 1499, 0);
        assertEquals(valorEsperado, valorReal, 0.01);
    }

    @Test
    void testVendedor_Ventas1500_Prima200() {
        float valorEsperado = 2200;
        float valorReal = empleado.calculoNominaBruta(TipoEmpleado.Vendedor, 1500, 0);
        assertEquals(valorEsperado, valorReal, 0.01);
    }

    @Test
    void testEncargado_Ventas999_SinPrima() {
        float valorEsperado = 2500; // salario base encargado
        float valorReal = empleado.calculoNominaBruta(TipoEmpleado.Encargado, 999, 0);
        assertEquals(valorEsperado, valorReal, 0.01);
    }

    @Test
    void testEncargado_Ventas1000_Prima100() {
        float valorEsperado = 2600; // base 2500 + prima 100
        float valorReal = empleado.calculoNominaBruta(TipoEmpleado.Encargado, 1000, 0);
        assertEquals(valorEsperado, valorReal, 0.01);
    }

    @Test
    void testEncargado_Ventas1499_Prima100() {
        float valorEsperado = 2600;
        float valorReal = empleado.calculoNominaBruta(TipoEmpleado.Encargado, 1499, 0);
        assertEquals(valorEsperado, valorReal, 0.01);
    }

    @Test
    void testEncargado_Ventas1500_Prima200() {
        float valorEsperado = 2700;
        float valorReal = empleado.calculoNominaBruta(TipoEmpleado.Encargado, 1500, 0);
        assertEquals(valorEsperado, valorReal, 0.01);
    }

    @Test
    void testVendedor_Con1HoraExtra() {
        float valorEsperado = 2130; // base 2000 + prima 100 + 1h extra (30)
        float valorReal = empleado.calculoNominaBruta(TipoEmpleado.Vendedor, 1000, 1);
        assertEquals(valorEsperado, valorReal, 0.01);
    }

    @Test
    void testEncargado_Con1HoraExtra() {
        float valorEsperado = 2730; // base 2500 + prima 200 + 1h extra (30)
        float valorReal = empleado.calculoNominaBruta(TipoEmpleado.Encargado, 1500, 1);
        assertEquals(valorEsperado, valorReal, 0.01);
    }

}
