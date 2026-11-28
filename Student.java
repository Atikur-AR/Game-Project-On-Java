package Game_Project;

import javax.swing.ImageIcon;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.ImageObserver;

public class Student {

    private Image studentImage;

    private int x;
    private int y;

    private int width = 70;
    private int height = 50;

    public Student() {
        ImageIcon icon = new ImageIcon("E:\\Atikur\\Java\\Game_Project\\Images\\Student.png");
        studentImage = icon.getImage();
    }

    public void setPosition(int x, int y) {

        this.x = x;
        this.y = y;
    }

    public void draw(Graphics g, ImageObserver observer) {
        g.drawImage(studentImage, x, y, width, height, observer);
    }

}
