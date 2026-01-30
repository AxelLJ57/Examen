import java.util.Scanner;
public class Examen {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    final int EDAD =1;
    int menorh=0, menorm=0;
    int jovenh=0, jovenm=0;
    int adultojh=0, adultojm=0;
    int adultoh=0, adultom=0;
    int adulmayh=0, adulmaym=0;
    int edad;
    int hombrestotal=0;
    int mujerestotal=0;
    char genero;
    char salida='s';
    while (salida=='s') {
        System.out.println("Ingrese la edad");
        edad=sc.nextInt();
        System.out.println("Ingrese el genero (Hombre H, mujer M)");
        genero=sc.next().charAt(0);
        if (edad>=1&&edad<=15) {
                if (genero=='h'||genero=='H') {
                    System.out.println("Registrado con exito");
                    menorh=menorh+menorh;
                    menorh++;
                }else{
                                        System.out.println("Registrado con exito");

                    menorm=menorm+menorm;
                    menorm++;
                }
            }else if (edad>=16&&edad<=21) {
            if (genero=='h'||genero=='H') {
                                    System.out.println("Registrado con exito");

                jovenh=jovenh+jovenh;
                jovenh++;
            }else{
                                    System.out.println("Registrado con exito");

                jovenm=jovenm+jovenm;
                jovenm++;
            }
        }else if (edad>=22&&edad<=30) {
                if (genero=='h'||genero=='H') {
                                        System.out.println("Registrado con exito");

                    adultojh=adultojh+adultojh;
                    adultojh++;
                }else{
                                        System.out.println("Registrado con exito");

                    adultojm=adultojm+adultojm;
                    adultojm++;
                }
            }else if (edad>=31&&edad<=60) {
                    if (genero=='h'||genero=='H') {
                                            System.out.println("Registrado con exito");

                        adultoh=adultoh+adultoh;
                        adultoh++;
                    }else{
                                            System.out.println("Registrado con exito");

                        adultom=adultom+adultom;
                        adultom++;
                    }
                }else if (edad>=60) {
                        if (genero=='h'||genero=='H') {
                                                System.out.println("Registrado con exito");

                            adulmayh=adulmayh+adulmayh;
                            adulmayh++;
                        }else{
                                                System.out.println("Registrado con exito");

                            adulmaym=adulmaym+adulmaym;
                            adulmaym++;
                        }
                    }else{
                        
                System.out.println("Opcion invalida");
        }
        switch (genero) {
            case 'h':
                case 'H':
                hombrestotal=menorh+jovenh+adultojh+adultoh+adulmayh;
                break;
        case 'm':
            case 'M':
                mujerestotal=menorm+jovenm+adultojm+adultom+adulmaym;
                break;
            default:
                System.out.println("Genero invalido");
                break;
        }
        System.out.println("¿Desea registrar a otra persona?");
    salida=sc.next().charAt(0);
    }
    System.out.println("El total de hombres es "+hombrestotal);
    System.out.println("El total de mujeres es "+mujerestotal);
    }
}

