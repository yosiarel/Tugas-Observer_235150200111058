import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        WeatherData weatherData = new WeatherData();

        SwingUtilities.invokeLater(() -> {
            WeatherStationUI ui = new WeatherStationUI(weatherData);
            ui.setVisible(true);
        });
    }
}