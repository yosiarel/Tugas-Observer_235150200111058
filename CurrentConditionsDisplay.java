import java.awt.*;
import javax.swing.*;

public class CurrentConditionsDisplay extends BaseDisplayPanel {
    private float temperature;
    private float humidity;
    private Subject weatherData;
    private JLabel tempLabel;
    private JLabel humidityLabel;
    private JLabel descLabel;

    public CurrentConditionsDisplay(Subject weatherData) {
        super("Kondisi Saat Ini", "🌡️", new Color(255, 107, 107), new Color(255, 157, 157));
        this.weatherData = weatherData;
        weatherData.registerObserver(this);
        
        JPanel tempPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        tempPanel.setOpaque(false);
        JLabel tempIcon = new JLabel("🌡️  ");
        tempIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 22));
        tempLabel = new JLabel("--°F");
        tempLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        tempLabel.setForeground(Color.WHITE);
        tempPanel.add(tempIcon);
        tempPanel.add(tempLabel);
        tempPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JPanel humidityPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        humidityPanel.setOpaque(false);
        JLabel humidityIcon = new JLabel("💧  ");
        humidityIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 22));
        humidityLabel = new JLabel("--%");
        humidityLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        humidityLabel.setForeground(Color.WHITE);
        humidityPanel.add(humidityIcon);
        humidityPanel.add(humidityLabel);
        humidityPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        descLabel = new JLabel("Temperature & Humidity");
        descLabel.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        descLabel.setForeground(new Color(255, 255, 255, 200));
        descLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        contentPanel.add(Box.createVerticalStrut(5));
        contentPanel.add(tempPanel);
        contentPanel.add(Box.createVerticalStrut(15));
        contentPanel.add(humidityPanel);
        contentPanel.add(Box.createVerticalStrut(18));
        contentPanel.add(descLabel);
    }

    @Override
    public void update(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        display();
    }

    @Override
    public void display() {
        tempLabel.setText(String.format("%.1f°F", temperature));
        humidityLabel.setText(String.format("%.1f%%", humidity));
    }
}
