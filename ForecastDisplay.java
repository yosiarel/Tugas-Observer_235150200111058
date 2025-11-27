import java.awt.*;
import javax.swing.*;

public class ForecastDisplay extends BaseDisplayPanel {
    private float currentPressure = 29.92f;
    private float lastPressure;
    private Subject weatherData;
    private JLabel forecastLabel;
    private JLabel pressureLabel;
    private JLabel trendLabel;

    public ForecastDisplay(Subject weatherData) {
        super("Prakiraan Cuaca", "🔮", new Color(72, 187, 120), new Color(122, 237, 170));
        this.weatherData = weatherData;
        weatherData.registerObserver(this);
        
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        
        forecastLabel = new JLabel("Menunggu data...");
        forecastLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        forecastLabel.setForeground(Color.WHITE);
        forecastLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        pressureLabel = new JLabel("Tekanan: -- InHg");
        pressureLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        pressureLabel.setForeground(new Color(255, 255, 255, 230));
        pressureLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        trendLabel = new JLabel("");
        trendLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        trendLabel.setForeground(new Color(255, 255, 255, 245));
        trendLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(forecastLabel);
        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(pressureLabel);
        contentPanel.add(Box.createVerticalStrut(8));
        contentPanel.add(trendLabel);
    }

    @Override
    public void update(float temp, float humidity, float pressure) {
        lastPressure = currentPressure;
        currentPressure = pressure;
        display();
    }

    @Override
    public void display() {
        String forecast;
        String trend;
        
        if (currentPressure > lastPressure) {
            forecast = "Cuaca membaik!";
            trend = "Tekanan naik ↑";
        } else if (currentPressure == lastPressure) {
            forecast = "Sama seperti sebelumnya";
            trend = "Tekanan stabil →";
        } else {
            forecast = "Waspada hujan/dingin";
            trend = "Tekanan turun ↓";
        }
        
        forecastLabel.setText(forecast);
        pressureLabel.setText(String.format("Tekanan: %.2f InHg", currentPressure));
        trendLabel.setText(trend);
    }
}