//create the class polynomial
public class Polynomial{
	double[] coef;

// if thwre is no argument
public Polynomial(){
	coef = new double[1];
	coef[0] = 0;
}

// set the coeficent 
public Polynomial(double[] setcoef){
	coef = new double[setcoef.length];
	for (int i = 0; i < setcoef.length; i++){
		coef[i] = setcoef[i];
	}
}

// add method
public Polynomial add(Polynomial p){
	int maxlen = coef.length;
	if (p.coef.length > maxlen){
		maxlen = p.coef.length;
	}
	double[] sum = new double[maxlen];
	
	for (int i = 0; i < maxlen; i++) {
		double a = i < coef.length ? coef[i] : 0;
		double b = i < p.coef.length ? p.coef[i] : 0;
		sum[i] = a + b;
		}
	return new Polynomial(sum);
}

//evaluatee
public double evaluate(double x){
	double result = 0;
	double power = 1;

	for (int i = 0; i < coef.length; i++){
	result += coef[i] * power;
	power *= x;
	}

	return result;
}

//has root method
public boolean hasRoot(double x){
	return evaluate(x) == 0;
  }
}
