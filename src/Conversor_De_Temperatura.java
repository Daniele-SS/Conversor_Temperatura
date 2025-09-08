import java.util.Scanner;

public class Conversor_De_Temperatura {

    public double temperaturaEmCelsius;
    public double temperaturaEmFahrenheit;
    public double temperaturaEmKelvin;

    public void obterDados() {
        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite a tempertura em Celsius: ");
        temperaturaEmCelsius = leitor.nextDouble();

        conveterTemperatura();
    }

    public void conveterTemperatura() {
        temperaturaEmFahrenheit = (temperaturaEmCelsius * 1.8) + 32;
        temperaturaEmKelvin = temperaturaEmCelsius + 273.15;
        exibirTemperaturas();
    }

    public void exibirTemperaturas(){
        System.out.println(temperaturaEmCelsius + "°C equivalem a:");
        System.out.println(temperaturaEmFahrenheit + "°F (Fahrenheit)");
        System.out.println(temperaturaEmKelvin + "°K (Kelvin)");

    }

}
