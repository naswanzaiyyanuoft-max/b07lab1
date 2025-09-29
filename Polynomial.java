//create the class polynomial
public class Polynomial{
	double[] coef;
	int[] exp;

// if thwre is no argument
public Polynomial(){
	coef = new double[1];
	coef[0] = 0;
	exp = new int[1];
	exp[0] = 0;
}

// set the coeficent 
public Polynomial(double[] setcoef, int[] setexp){ 
	coef = new double[setcoef.length]; 
	exp = new int[setexp.length]; 
	for (int i = 0; i < setcoef.length; i++){ 
		coef[i] = setcoef[i]; exp[i] = setexp[i]; 
	} 
}

// add method (NEEDS TO BE UPDATED FOR EXP)*******
public Polynomial add(Polynomial p){
	int size = coef.length + p.coef.length;
	double[] tempcoef = new double[size];
	int[] tempexp = new int[size];
	int index = 0;

	for(int i = 0; i < coef.length; i++){
		tempcoef[index] = coef[i];
		tempexp[index] = exp[i];
		index++;
	}
	
	for (int i = 0; i < p.coef.length; i++){
		boolean found = false;
		for (int j = 0; j < index; j++){
		if (p.exp[i] == tempexp[j]){
			tempcoef[j] = tempcoef[j] + p.coef[i];
			found = true;
			break;	
			}
		}
		if (!found){
			tempcoef[index] = p.coef[i];
			tempexp[index] = p.exp[i];
			index++;
		}
	}
		
	double[] finalcoef = new double[index];
	int[] finalexp = new int[index];
			
	for (int i = 0; i < index; i++){
		finalcoef[i] = tempcoef[i];
		finalexp[i] = tempexp[i];
	}
	return new Polynomial(finalcoef, finalexp);
}

//evaluatee
public double evaluate(double x){
	double result = 0;

	for (int i = 0; i < coef.length; i++){
	result += coef[i] * Math.pow(x, exp[i]);
	}

	return result;
}

//has root method
public boolean hasRoot(double x){
	return evaluate(x) == 0;
  }

//multiply method
public Polynomial multiply(Polynomial p){
	int size = coef.length * p.coef.length;
	double[] tempcoef = new double[size];
	int[] tempexp = new int[size];
	int index = 0;

	for (int i = 0; i < coef.length; i++){
		for (int j = 0; j < p.coef.length; j++){
			double newcoef = coef[i] * p.coef[j];
			int newexp = exp[i] + p.exp[j];

			boolean found = false;
			for (int k = 0; k < index; k++){
				if(tempexp[k] == newexp){
					tempcoef[k] += newcoef;
					found = true; 
					break;
				}
			}
			if(!found){
				tempcoef[index] = newcoef;
				tempexp[index] = newexp;
				index++;
			}	
		}
	}
	double[] finalcoef = new double[index];
	int[] finalexp = new int[index];
	for(int i = 0; i < index; i++){
		finalcoef[i] = tempcoef[i];
		finalexp[i] = tempexp[i];
	}
	
	return new Polynomial(finalcoef, finalexp);
}


}

// I tried to understand the other requirements, but could not wrap my head around it. 

