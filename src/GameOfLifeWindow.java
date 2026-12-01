import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Scanner;

public class GameOfLifeWindow {
    static MatrixLife matrixLife;
    static JPanel[][] panels;
    static int height;
    static int weight;
    static Timer timer;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите высоту: ");
        height = scanner.nextInt();

        System.out.print("Введите ширину: ");
        weight = scanner.nextInt();

        matrixLife = new MatrixLife(height, weight);
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < weight; j++) {
                matrixLife.set_cell(i, j, new Cell(false));
            }
        }

        createWindow();

        timer = new Timer(300, e -> {
            matrixLife.make_iteration(timer);
            updateColors();
        });

        readConsoleCommands(scanner);
    }

    static void createWindow() {
        JFrame frame = new JFrame("Игра «Жизнь»");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new GridLayout(height, weight));

        panels = new JPanel[height][weight];

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < weight; j++) {
                JPanel cellPanel = new JPanel();
                cellPanel.setBackground(Color.GRAY);
                cellPanel.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));

                final int row = i;
                final int col = j;

                cellPanel.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mousePressed(MouseEvent e) {
                        boolean currentState = matrixLife.get_cell(row, col).is_alive();
                        boolean newState = !currentState;

                        matrixLife.set_cell(row, col, new Cell(newState));
                        cellPanel.setBackground(newState ? Color.GREEN : Color.GRAY);
                    }
                });

                panels[i][j] = cellPanel;
                frame.add(cellPanel);
            }
        }

        frame.setVisible(true);
    }

    static void updateColors() {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < weight; j++) {
                if (matrixLife.get_cell(i, j).is_alive()) {
                    panels[i][j].setBackground(Color.GREEN);
                } else {
                    panels[i][j].setBackground(Color.GRAY);
                }
            }
        }
    }

    static void readConsoleCommands(Scanner scanner) {
        System.out.println("\nКоманды (или кликайте мышкой по клеткам):");
        System.out.println("  set <i> <j> <1|0> — изменить клетку");
        System.out.println("  start             — запустить игру");
        System.out.println("  stop              — остановить игру");
        System.out.println("  step              — сделать 1 шаг");
        System.out.println("  exit              — выйти\n");

        while (true) {
            String command = scanner.next().toLowerCase();

            if (command.equals("set")) {
                int i = scanner.nextInt();
                int j = scanner.nextInt();
                int state = scanner.nextInt();

                if (i >= 0 && i < height && j >= 0 && j < weight && (state == 0 || state == 1)) {
                    boolean isAlive = (state == 1);
                    matrixLife.set_cell(i, j, new Cell(isAlive));
                    updateColors();
                    System.out.println("Готово.");
                } else {
                    System.out.println("Неверные координаты или значение!");
                }

            } else if (command.equals("start")) {
                timer.start();
                System.out.println("Игра запущена.");

            } else if (command.equals("stop")) {
                timer.stop();
                System.out.println("Игра остановлена.");

            } else if (command.equals("step")) {
                matrixLife.make_iteration();
                updateColors();
                System.out.println("Сделан 1 шаг.");

            } else if (command.equals("exit")) {
                System.exit(0);

            } else {
                System.out.println("Неизвестная команда.");
            }
        }
    }
}
