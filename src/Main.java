import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String codigo;
		String nombre;
		double precio=0.0;
		boolean preciovalido;
		String categoria;
		boolean categoriavalida;
		String categoriamayuscula;
		
		do {
			System.out.println("ingrese codigo");
			codigo = sc.nextLine().trim();
			if(codigo.isBlank()) {
				System.out.println("ERROR:Codigo no puede estar vacio");
			}else if(codigo.matches("^[A-Za-z0-9]{8}$")) {
				System.out.println("codigo valido");
				}else {
					System.out.println("ERROR:codigo debe tener 8 digitos");
				}
			}while(codigo.isBlank()||!codigo.matches("^[A-Za-z0-9]{8}$"));
		
		do {
			System.out.println("ingrese nombre");
			nombre = sc.nextLine().trim();
			if(nombre.isBlank()) {
				System.out.println("ERROR:nombre no puede estar vacio");
				}else if(nombre.length()<3||nombre.length()>50){
					System.out.println("ERROR: nombre invalido. nombre debe tener mas de 2 digitos");
				}else{
			}
		}while(nombre.isBlank()||nombre.length()<3||nombre.length()>50);
		
		do {
			System.out.println("ingrese precio");
			if(sc.hasNextDouble()){
				 precio=sc.nextDouble();
				 sc.nextLine();
				  if(precio>0) {
					  preciovalido=true;
					  System.out.println("el precio es: "+precio);
				  }else {
					  preciovalido=false;
					  System.out.println("debe ingresar un numero positivo");
				  }
			}else {
				 preciovalido=false;
				 System.out.println("debe ingresar un numero");
				 sc.nextLine();
			}
		
			}while(preciovalido==false);
		do {
			System.out.println("ingrese categoria");
			categoria = sc.nextLine().trim();
			if(categoria.isBlank()) {
				System.out.println("categoria no puede estar vacio");
				categoriavalida=false;
			}else if(categoria.contains(" ")) {
				System.out.println("categoria no puede tener espacios");
				categoriavalida=false;
			}else {
				categoriamayuscula=categoria.toUpperCase();
				if(categoriamayuscula.equals("HOGAR")||(categoriamayuscula.equals("TECNO")||(categoriamayuscula.equals("ALIMENTOS")))) {
					categoriavalida=true;
				}else {
					categoriavalida=false;
					System.out.println("error. las categorias deben ser HOGAR, TECNO,ALIMENTOS");
				}
			}
		}while(categoriavalida==false);
		
		System.out.println("nombre de producto: "+nombre);
		System.out.println("codigo de producto: "+codigo);
		System.out.println("precio de producto: "+precio);
		System.out.println("categoria de producto: "+categoria);
		
}
	
}
		


		