package pkg;

public class Empleado {
	
	public enum TipoEmpleado{Vendedor, Encargado};
	float salarioBase = 0;
	float primas = 0;
	float extras = 0;
	
	
	public float calculoNominaBruta(TipoEmpleado tipo, float ventasMes, float hora) {
		//Determinar salario base
		if(tipo == TipoEmpleado.Vendedor) {
			salarioBase = 2000;
		} else if(tipo == TipoEmpleado.Encargado) {
			salarioBase = 2500;
		}
		
		//Determinar prima
		if(ventasMes >= 1500) {
			primas = 200;
		}else if(ventasMes>= 1000) {
			primas = 100;
		}
		
		//Determinar extras
		extras = hora * 30;
		
		return salarioBase + primas + extras;
	}
	
	public float calculoNominaNeta(TipoEmpleado tipo, float ventasMes, float horasExtra) {
	    float nominaBruta = calculoNominaBruta(tipo, ventasMes, horasExtra);
	    float retencion = 0;

	    // Determinar retención según tramos
	    if (nominaBruta < 1000) {
	        retencion = 0;
	    } else if (nominaBruta >= 1000 && nominaBruta <= 1500) {
	        retencion = 0.16f;
	    } else {
	        retencion = 0.18f;
	    }

	    float nominaNeta = nominaBruta - (nominaBruta * retencion);
	    return nominaNeta;
	}

}
