import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class WeatherStationUI extends JFrame {

    private WeatherData weatherData;

    public WeatherStationUI(WeatherData weatherData) {
        this.weatherData = weatherData;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("🌤️ Weather Station - Observer Pattern");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth();
                int h = getHeight();
                Color color1 = new Color(135, 206, 250);
                Color color2 = new Color(176, 224, 230);
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, h, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };
        mainPanel.setBorder(new EmptyBorder(25, 25, 25, 25));

        JPanel headerPanel = new JPanel();
        headerPanel.setOpaque(false);
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        
        JLabel titleLabel = new JLabel("☁️ Weather Station");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(new Color(25, 25, 112));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subtitleLabel = new JLabel("Real-time Weather Monitoring with Observer Pattern");
        subtitleLabel.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        subtitleLabel.setForeground(new Color(70, 70, 112));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        headerPanel.add(titleLabel);
        headerPanel.add(Box.createVerticalStrut(5));
        headerPanel.add(subtitleLabel);
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        JPanel displayArea = new JPanel();
        displayArea.setLayout(new FlowLayout(FlowLayout.CENTER, 25, 25));
        displayArea.setOpaque(false);

        CurrentConditionsDisplay currentDisplay = new CurrentConditionsDisplay(weatherData);
        StatisticsDisplay statisticsDisplay = new StatisticsDisplay(weatherData);
        ForecastDisplay forecastDisplay = new ForecastDisplay(weatherData);

        displayArea.add(currentDisplay.getPanel());
        displayArea.add(statisticsDisplay.getPanel());
        displayArea.add(forecastDisplay.getPanel());
        
        mainPanel.add(displayArea, BorderLayout.CENTER);

        JPanel controlPanel = createControlPanel();
        mainPanel.add(controlPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        
        pack();
        setLocationRelativeTo(null);
    }

    private JPanel createControlPanel() {
        JPanel box = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth();
                int h = getHeight();
                Color color1 = new Color(255, 255, 255, 240);
                Color color2 = new Color(240, 248, 255, 240);
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, h, color2);
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, w, h, 20, 20);
            }
        };
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 149, 237), 2),
            new EmptyBorder(20, 25, 20, 25)
        ));
        box.setOpaque(false);

        JLabel lblControl = new JLabel("🎛️ Panel Sensor (Subject Controller)");
        lblControl.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblControl.setForeground(new Color(25, 25, 112));
        lblControl.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel grid = new JPanel(new GridLayout(3, 2, 15, 15));
        grid.setOpaque(false);
        grid.setBorder(new EmptyBorder(15, 0, 15, 0));

        Font labelFont = new Font("Segoe UI", Font.BOLD, 13);
        Color labelColor = new Color(60, 60, 100);
        
        JLabel tempLabel = new JLabel("🌡️ Temperature (F):");
        tempLabel.setFont(labelFont);
        tempLabel.setForeground(labelColor);
        
        JLabel humidityLabel = new JLabel("💧 Humidity (%):");
        humidityLabel.setFont(labelFont);
        humidityLabel.setForeground(labelColor);
        
        JLabel pressureLabel = new JLabel("⏲️ Pressure (InHg):");
        pressureLabel.setFont(labelFont);
        pressureLabel.setForeground(labelColor);

        JTextField txtTemp = new JTextField("80", 10);
        JTextField txtHumidity = new JTextField("65", 10);
        JTextField txtPressure = new JTextField("30.4", 10);
        
        Font textFieldFont = new Font("Segoe UI", Font.PLAIN, 13);
        for (JTextField field : new JTextField[]{txtTemp, txtHumidity, txtPressure}) {
            field.setFont(textFieldFont);
            field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 220), 1),
                new EmptyBorder(5, 10, 5, 10)
            ));
        }

        grid.add(tempLabel);
        grid.add(txtTemp);
        grid.add(humidityLabel);
        grid.add(txtHumidity);
        grid.add(pressureLabel);
        grid.add(txtPressure);

        JButton btnUpdate = new JButton("🔄 Perbarui Data Cuaca");
        btnUpdate.setBackground(new Color(67, 160, 71));
        btnUpdate.setForeground(Color.WHITE);
        btnUpdate.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnUpdate.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnUpdate.setFocusPainted(false);
        btnUpdate.setBorder(new EmptyBorder(12, 30, 12, 30));
        btnUpdate.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnUpdate.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnUpdate.setBackground(new Color(56, 142, 60));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnUpdate.setBackground(new Color(67, 160, 71));
            }
        });
        
        btnUpdate.addActionListener(e -> {
            try {
                float temp = Float.parseFloat(txtTemp.getText());
                float humidity = Float.parseFloat(txtHumidity.getText());
                float pressure = Float.parseFloat(txtPressure.getText());
                
                weatherData.setMeasurements(temp, humidity, pressure);
                
                JOptionPane.showMessageDialog(this, 
                    "✅ Data cuaca berhasil diperbarui!", 
                    "Sukses", 
                    JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, 
                    "❌ Input harus berupa angka!\nContoh: 80, 65, 30.4", 
                    "Error Input", 
                    JOptionPane.ERROR_MESSAGE);
            }
        });

        box.add(lblControl);
        box.add(Box.createVerticalStrut(15));
        box.add(grid);
        box.add(Box.createVerticalStrut(15));
        box.add(btnUpdate);
        return box;
    }
}