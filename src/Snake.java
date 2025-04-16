import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;

public class Snake {
    int rows = 25;
    int columns = 25;
    JPanel[][] cells = new JPanel[rows][columns];
    String Direction = "";
    String prevDirection = "";
    Position apple = new Position(12, 18);
    JFrame  jf, GameOver;
    JPanel LayoutView;
    public void RunGame(){
        jf = new JFrame("My Snake Game");
        jf.setSize(800,  800);
        LayoutView = new JPanel();
        LayoutView.setLayout(new GridLayout(rows, columns));
        SnakeList sn = new SnakeList();
        sn.AddBeginning(new Position(14,16));
        sn.AddBeginning(new Position(14,15));
        sn.AddBeginning(new Position(14,14));
        sn.AddBeginning(new Position(14,13));
        GameOver = new JFrame("Game is over");
        GameOver.setLayout(new FlowLayout());
        GameOver.setSize(600, 500);
        GameOver.getContentPane().setBackground(Color.darkGray);

        JLabel label = new JLabel("Game Over!");
        label.setForeground(Color.white);
        GameOver.add(label);

        JButton button = new JButton("Play Again");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                GameOver.dispose();
                jf.setVisible(true);
            }
        });
        GameOver.add(button);



        for(int i = 0;i<rows; i++){
            for(int j=0;j<columns;j++){
                JPanel jPanel = new JPanel();
                jPanel.setBackground(Color.black);
                jPanel.setBorder(BorderFactory.createLineBorder(Color.white, 1));
                cells[i][j] = jPanel;
                LayoutView.add(jPanel);
            }
        }
        jf.add(LayoutView);
        jf.setVisible(true);

        Timer timer = new Timer(150, e -> {
            render(sn);
            move(sn);
        });
        timer.start();
        jf.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()){
                    case KeyEvent.VK_UP: if(!prevDirection.equals("DOWN")){Direction = "UP";} break;
                    case KeyEvent.VK_DOWN: if(!prevDirection.equals("UP")){Direction = "DOWN";} break;
                    case KeyEvent.VK_RIGHT: if(!prevDirection.equals("LEFT")){Direction = "RIGHT";} break;
                    case KeyEvent.VK_LEFT: if(!prevDirection.equals("RIGHT")){Direction = "LEFT";} break;
                }
            }
        });

    }
    public void render(SnakeList sn){
        for(int i = 0;i<rows; i++) {
            for (int j = 0; j < columns; j++) {
                cells[i][j].setBackground(Color.black);
            }
        }
        node current = sn.head;
        while(current!= null){
            int x = current.value.x;
            int y = current.value.y;
            cells[x][y].setBackground(Color.red);
            cells[apple.x][apple.y].setBackground(Color.green);
            current = current.next;

        }

    }
    public void GameOver(){

    }
    public Position return_postion(){
        int l;
        int m;
        Random random = new Random();
        l = random.nextInt(rows);
        m = random.nextInt(columns);
        Position pos = new Position(l, m);
        return pos;
    }
    public void move(SnakeList sn){
        node head = sn.head;
        int x = head.value.x;
        int y = head.value.y;
        if(Direction.equals("")){
            return;
        }else{
            switch (Direction){
                case "LEFT": {
                    if(y>0){
                        y = y - 1;
                    } else {
                        y = columns - 1;
                    }
                    break;
                }
                case "RIGHT": {
                    if(y<(columns-1)){
                        y = y + 1;
                    } else {
                        y = 0;
                    }
                    break;
                }
                case "UP": {
                    if(x>0){
                        x = x - 1;
                    } else {
                        x = rows - 1;
                    }
                    break;
                }
                case "DOWN": {
                    if(x<(rows-1)){
                        x = x + 1;
                    } else {
                        x = 0;
                    }
                    break;
                }
            }

            node temp = sn.head;
            while(temp!=null){
                if(temp.value.x == x && temp.value.y == y){
                    sn.head = null;
                    sn.AddBeginning(new Position(14,16));
                    sn.AddBeginning(new Position(14,15));
                    sn.AddBeginning(new Position(14,14));
                    sn.AddBeginning(new Position(14,13));
                    jf.dispose();
                    GameOver.setVisible(true);
                    return;
                }
                temp= temp.next;
            }
            sn.AddBeginning(new Position(x, y));
            prevDirection = Direction;
            if(apple.x == x && apple.y == y){
                apple = return_postion();
            } else {
                sn.RemoveEnd();
            }
        }
    }
//    public void move(SnakeList sn) {
//        node current = sn.head;
//        while (current != null) {
//            if (Direction == "") {
//                if (current.value.y > 0) {
//                    current.value.y = current.value.y - 1;
//                } else {
//                    current.value.y = columns - 1;
//                }
//            } else {
//                switch (Direction) {
//                    case "UP": {
//                        if(current.value.x>0){
//                            current.value.x = current.value.x - 1;
//                        } else {
//                            current.value.x = rows - 1;
//                        } break;
//                    }
//                    case "DOWN": {
//                        if(current.value.x<25){
//                            current.value.x = current.value.x + 1;
//                        } else {
//                            current.value.x = 0;
//                        } break;
//                    }
//                    case "LEFT": {
//                        if(current.value.y>0){
//                            current.value.y = current.value.y - 1;
//                        } else {
//                            current.value.y = columns - 1;
//                        } break;
//                    }
//                    case "RIGHT": {
//                        if(current.value.y<25){
//                            current.value.y = current.value.y + 1;
//                        } else {
//                            current.value.y = 0;
//                        } break;
//                    }
//                }
//            }
//            current = current.next;
//        }
//    }

}
