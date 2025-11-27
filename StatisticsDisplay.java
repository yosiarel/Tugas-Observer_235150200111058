import java.awt.*;
import javax.swing.*;

public class StatisticsDisplay extends BaseDisplayPanel {
    private float maxTemp = 0.0f;
    private float minTemp = 200;
    private float tempSum = 0.0f;
    private int numReadings;
    private Subject weatherData;
    private JLabel avgLabel;

    public StatisticsDisplay(Subject weatherData) {
        super("Statistik Suhu", "📊", new Color(88, 101, 242), new Color(138, 151, 255));
        this.weatherData = weatherData;
        weatherData.registerObserver(this);
        
        JPanel avgPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        avgPanel.setOpaque(false);
        JLabel avgIcon = new JLabel("📈  ");
        avgIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 22));
        JLabel avgText = new JLabel("Avg: ");
        avgText.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        avgText.setForeground(Color.WHITE);
        avgLabel = new JLabel("--°F");
        avgLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        avgLabel.setForeground(Color.WHITE);
        avgPanel.add(avgIcon);
        avgPanel.add(avgText);
        avgPanel.add(avgLabel);
        avgPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        contentPanel.add(Box.createVerticalStrut(15));
        contentPanel.add(avgPanel);
    }

    @Override
    public void update(float temp, float humidity, float pressure) {
        tempSum += temp;
        numReadings++;

        if (temp > maxTemp) {
            maxTemp = temp;
        }
        if (temp < minTemp) {
            minTemp = temp;
        }

        display();
    }

    @Override
    public void display() {
        avgLabel.setText(String.format("%.1f°F", (tempSum / numReadings)));
    }
}