public class Cell {
    boolean alive;

    public Cell(boolean alive) {
        this.alive = alive;
    }

    public boolean is_alive() {
        return this.alive;
    }
    public boolean equals(Cell comparsion_cell){
        return comparsion_cell.is_alive() == this.is_alive();
    }

    public String get_printable() {
        if (this.is_alive()) {
            return "1";
        } else {
            return "0";
        }
    }
}
