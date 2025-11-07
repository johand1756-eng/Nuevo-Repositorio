	package complejos;
	
	public class NumeroComplejo {
	    private int parteReal;
	    private int parteImaginaria;
	
	    public NumeroComplejo(int parteReal, int parteImaginaria) {
	        this.parteReal = parteReal;
	        this.parteImaginaria = parteImaginaria;
	    }
	
	    public int getParteReal() {
	        return parteReal;
	    }
	
	    public int getParteImaginaria() {
	        return parteImaginaria;
	    }
	
	    public NumeroComplejo sumar(NumeroComplejo otro) {
	        return new NumeroComplejo(
	            this.parteReal + otro.parteReal,
	            this.parteImaginaria + otro.parteImaginaria
	        );
	    }
	
	    @Override
	    public String toString() {
	        return "(" + parteReal + ", " + parteImaginaria + "i)";
	    }
	}
