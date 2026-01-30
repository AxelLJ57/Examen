import java.util.Scanner;
public class Examen {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int menorh=0, menorm=0;
    int jovenh=0, jovenm=0;
    int adultojh=0, adultojm=0;
    int adultoh=0, adultom=0;
    int adulmayh=0, adulmaym=0;
    int edad;
    char genero;
    char salida='n';
    while (salida=='n') {
        System.out.println("Ingrese la edad");
        edad=sc.nextInt();
        System.out.println("Ingrese el genero (Hombre H, mujer M)");
        genero=sc.next().charAt(0);
        switch (edad) {
            case 1-15:
                if (genero=='h'||genero=='H') {
                    menorh=menorh+menorh;
                    menorh++;
                }else{
                    menorm=menorm+menorm;
                    menorm++;
                }
                break;
        case 16-21:
            if (genero=='h'||genero=='H') {
                jovenh=jovenh+jovenh;
                jovenh++;
            }else{
                jovenm=jovenm+jovenm;
                jovenm++;
            }
            break;
            case 22-30:
                if (genero=='h'||genero=='H') {
                    adultojh=adultojh+adultojh;
                    adultojh++;
                }else{
                    adultojm=adultojm+adultojm;
                    adultojm++;
                }
                break;
                case 31-60:
                    if (genero=='h'||genero=='H') {
                        adultoh=adultoh+adultoh;
                        adultoh++;
                    }else{
                        adultom=adultom+adultom;
                        adultom++;
                    }
                    break;
                    case 60-1000:
                        if (genero=='h'||genero=='H') {
                            adulmayh=adulmayh+adulmayh;
                            adulmayh++;
                        }else{
                            adulmaym=adulmaym+adulmaym;
                            adulmaym++;
                        }
                        break;
            default:
                System.out.println("Opcion invalida");
                break;
        }
        System.out.println("¿Desea registrar a otra persona?");
    }

    }
}

