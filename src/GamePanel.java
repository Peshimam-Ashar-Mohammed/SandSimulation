import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import javax.swing.JPanel;
import javax.swing.Timer;

public class GamePanel extends JPanel {

    private World world = new World();

    public GamePanel() {

        setBackground(Color.BLACK);

        addMouseListener(new MouseAdapter() {

            @Override
            public void mousePressed(MouseEvent e) {

                placeSand(e.getX(), e.getY());

            }

        });

        addMouseMotionListener(new MouseMotionAdapter() {

            @Override
            public void mouseDragged(MouseEvent e) {

                placeSand(e.getX(), e.getY());

            }

        });

        new Timer(16, e -> {

            updateWorld();
            repaint();

        }).start();
    }

    private void placeSand(int x, int y) {

        int col = x / World.CELL_SIZE;
        int row = y / World.CELL_SIZE;

        if (row >= 0 && row < World.ROWS &&
            col >= 0 && col < World.COLS) {

            world.grid[row][col] = World.SAND;
        }

    }

    public void updateWorld() {

        for (int row = World.ROWS - 2; row >= 0; row--) {

            for (int col = 0; col < World.COLS; col++) {

                if (world.grid[row][col] == World.SAND) {

                    if (world.grid[row + 1][col] == World.AIR) {

                        world.grid[row + 1][col] = World.SAND;
                        world.grid[row][col] = World.AIR;

                    }

                }

            }

        }

    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        for (int row = 0; row < World.ROWS; row++) {

            for (int col = 0; col < World.COLS; col++) {

                if (world.grid[row][col] == World.SAND) {

                    g.setColor(Color.YELLOW);

                } else if (world.grid[row][col] == World.STONE) {

                    g.setColor(Color.GRAY);

                } else {

                    continue;

                }

                g.fillRect(
                        col * World.CELL_SIZE,
                        row * World.CELL_SIZE,
                        World.CELL_SIZE,
                        World.CELL_SIZE);

            }

        }

    }

}