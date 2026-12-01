import java.util.HashSet;
import java.util.Set;
import javax.swing.Timer;
import java.lang.StringBuilder;

public class MatrixLife {
    private Cell[][] matrix;
    private Set<String> history_matrices = new HashSet<>();

    private int height, weight;

    public MatrixLife(int height, int weight) {
        this.matrix = new Cell[height][weight];
        this.height = height;
        this.weight = weight;

        for (int i = 0; i < this.height; i++) {
            for (int j = 0; j < this.weight; j++) {
                this.matrix[i][j] = new Cell(false);
            }
        }

        this.add_matrix_to_history();

    }

    public void clear_history() {
        this.history_matrices = new HashSet<>();
    }

    public void set_cell(int i, int j, Cell new_cell) {
        this.matrix[i][j] = new_cell;
        this.clear_history();
        this.add_matrix_to_history();
    }

    public int get_height() {
        return this.height;
    }

    public int get_weight() {
        return this.weight;
    }

    public Cell get_cell(int i, int j) {
        return this.matrix[i][j];
    }

    public int get_up_height(int i) {
        if (i + 1 < this.height) {
            return i + 1;
        } else {
            return 0;
        }
    }

    public int get_up_weight(int j) {
        if (j + 1 < this.weight) {
            return j + 1;
        } else {
            return 0;
        }
    }

    public int get_down_height(int i) {
        if (i - 1 >= 0) {
            return i - 1;
        } else {
            return this.height - 1;
        }
    }

    public int get_down_weight(int j) {
        if (j - 1 >= 0) {
            return j - 1;
        } else {
            return this.weight - 1;
        }
    }

    // ---
    public int get_up_height(int i, int k) {
        k--;
        if (k == 0) {
            return get_up_height(i);
        }
        return get_up_height(i, k);
    }

    public int get_up_weight(int j, int k) {
        k--;
        if (k == 0) {
            return get_up_weight(j);
        }
        return get_up_weight(j, k);
    }

    public int get_down_height(int i, int k) {
        k--;
        if (k == 0) {
            return get_down_height(i);
        }
        return get_down_height(i, k);
    }

    public int get_down_weight(int j, int k) {
        k--;
        if (k == 0) {
            return get_down_weight(j);
        }
        return get_down_weight(j, k);
    }

    public boolean equals(MatrixLife comparsion_matrix) {
        if (comparsion_matrix.get_height() != this.get_height()
                || comparsion_matrix.get_weight() != this.get_weight()) {
            return false;
        }
        for (int i = 0; i < this.height; i++) {
            for (int j = 0; j < this.weight; j++) {
                if (!this.get_cell(i, j).equals(comparsion_matrix.get_cell(i, j))) {
                    return false;
                }
            }

        }
        return true;
    }

    public int count_of_alive_neighbors(int i, int j) {

        int k_alive_neighbors = 0;

        k_alive_neighbors += this.matrix[this.get_up_height(i)][this.get_up_weight(j)].is_alive() ? 1 : 0;
        k_alive_neighbors += this.matrix[this.get_down_height(i)][this.get_down_weight(j)].is_alive() ? 1 : 0;
        k_alive_neighbors += this.matrix[this.get_up_height(i)][this.get_down_weight(j)].is_alive() ? 1 : 0;
        k_alive_neighbors += this.matrix[this.get_down_height(i)][this.get_up_weight(j)].is_alive() ? 1 : 0;
        k_alive_neighbors += this.matrix[this.get_down_height(i)][j].is_alive() ? 1 : 0;
        k_alive_neighbors += this.matrix[this.get_up_height(i)][j].is_alive() ? 1 : 0;
        k_alive_neighbors += this.matrix[i][this.get_down_weight(j)].is_alive() ? 1 : 0;
        k_alive_neighbors += this.matrix[i][this.get_up_weight(j)].is_alive() ? 1 : 0;

        return k_alive_neighbors;
    }

    public void print_console() {
        for (int i = 0; i < this.height; i++) {
            for (int j = 0; j < this.weight; j++) {
                System.out.print(matrix[i][j].get_printable());
                System.out.print(" ");
            }
            System.out.println();
        }
    }

    public int get_count_iterations() {
        return this.history_matrices.size();
    }

    public boolean add_matrix_to_history() {
        StringBuilder sb = new StringBuilder(this.height * this.weight);

        for (int i = 0; i < this.height; i++) {
            for (int j = 0; j < this.weight; j++) {
                sb.append(this.matrix[i][j].is_alive() ? 1 : 0);
            }
        }
        return this.history_matrices.add(sb.toString());
    }

    public boolean make_iteration() {
        Cell[][] next_matrix = new Cell[this.height][this.weight];

        for (int i = 0; i < this.height; i++) {
            for (int j = 0; j < this.weight; j++) {
                int k_alive_neighbors = this.count_of_alive_neighbors(i, j);
                boolean is_alive_now = this.matrix[i][j].is_alive();
                if (!is_alive_now && k_alive_neighbors == 3) {
                    next_matrix[i][j] = new Cell(true);
                } else {
                    if (k_alive_neighbors > 3 || k_alive_neighbors < 2) {
                        next_matrix[i][j] = new Cell(false);
                    } else {
                        next_matrix[i][j] = new Cell(this.matrix[i][j].is_alive());
                    }
                }
            }
        }
        this.matrix = next_matrix;
        return add_matrix_to_history();
    }

    public boolean make_iteration(Timer timer) {
        boolean correct = this.make_iteration();
        if (!correct) {
            timer.stop();
            System.out.println("Игра проиграна, был повтор таблицы или пустая таблица");
            System.out.println("Жизнь выжила кол-во итераций - " + this.get_count_iterations());
            System.out.println("Игра остановлена");
            this.clear_history();
            this.add_matrix_to_history();
        }
        return correct;

    }

}