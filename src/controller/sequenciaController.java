package controller;

import dev.gsgs.PilhaString;

public class sequenciaController {
	PilhaString p = new PilhaString();
	PilhaString ord = new PilhaString();
	PilhaString pFinal = new PilhaString();
	
	public sequenciaController() {
		super();
	}
	
	public void mostrar() {
		sequenciaOperacoes();
		
		while(!ord.isEmpty()) {
			try {
				System.out.print(ord.pop() + " ");
			} catch (Exception e3) {
				System.err.println(e3.getMessage());
			} 
		}
		
//		System.out.println("\n");
//		while(!pFinal.isEmpty()) {
//			try {
//				System.out.println(pFinal.pop() + " ");
//			} catch (Exception e4) {
//				System.err.println(e4.getMessage());
//			} 
//		}
	}
	
	private void sequenciaOperacoes() {
		pilhaCompleta();
		
		while(!p.isEmpty()) {
			
			try {
				if(p.top() == "W" || p.top() == "R") {
					ord.push(p.pop());
				} else {
					if(p.top() == "H") {
						p.pop();
						pFinal.push(p.pop());
						pFinal.push("M");
					} else if(p.top() == "J") {
						p.pop();
						pFinal.push("K");
					} else {
						
						pFinal.push(p.pop());
					}
					
				}
				
			} catch (Exception e) {
				System.err.println(e.getMessage());
			}
			
		}
		
	}

	private void pilhaCompleta() {

		p.push("J");
		p.push("G");
		p.push("R");
		p.push("B");
		p.push("H");
		p.push("L");
		p.push("W");
	}

}
