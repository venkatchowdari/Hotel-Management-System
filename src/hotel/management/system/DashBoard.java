package hotel.management.system;

import javax.swing.*;
import java.awt.*;

public class DashBoard extends JFrame {
    DashBoard(){
        setBounds(0, 0, 1550,1000);
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/third.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1550, 1000, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);

        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 1550, 1000);
        add(image);

        JLabel text = new JLabel("THE TAJ GROUP WELCOMES YOU");
        text.setBounds(300, 80,1000,50);
        text.setForeground(Color.white);
        text.setFont(new Font("Tahoma", Font.PLAIN, 46));
        image.add(text);

        JMenuBar mb = new JMenuBar();
        mb.setBounds(0,0,1550,30);
        image.add(mb);

        JMenu hotel = new JMenu("HOTEL MANAGEMENT");
        hotel.setForeground(Color.red);
        mb.add(hotel);

        JMenuItem reception = new JMenuItem("Reception");
        hotel.add(reception);

        JMenu admin = new JMenu("ADMIN");
        admin.setForeground(Color.blue);
        mb.add(admin);

        JMenuItem addEmployee = new JMenuItem("ADD EMPLOYEE");
        admin.add(addEmployee);

        JMenuItem addRoom = new JMenuItem("ADD ROOM");
        admin.add(addRoom);

        JMenuItem addDrive = new JMenuItem("ADD DRIVER");
        admin.add(addDrive);

        setVisible(true);
    }

    public static void main(String[] args){
        new DashBoard();
    }
}
