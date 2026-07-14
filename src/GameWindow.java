import javax.swing.JFrame;

public class GameWindow extends JFrame {
    
    public GameWindow(){

        setTitle("Sand Simulation");
       
        setSize(800, 700);
            // setSize(
            //     World.COLS * World.CELL_SIZE,
            //     World.ROWS * World.CELL_SIZE+4
            // );

        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        add(new GamePanel());

        setVisible(true);

    }

}
