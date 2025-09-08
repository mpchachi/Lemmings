package tp1.logic;


public class Position {
	private int col;
	private int row;

	public Position(int row, int col) {
		this.row = row;
		this.col = col;
	}

	public int getCol() {
		return col;
	}

	public void setCol(int col) {
		this.col = col;
	}

	public int getRow() {
		return row;
	}
	
	public void setRow(int row) {
		this.row = row;
	}
	
	public Position move(Direction dir) {
        Position pos = new Position(this.row + dir.getY(), this.col + dir.getX());
        return pos;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Position other = (Position) obj;
        return col == other.col && row == other.row;
    }
    
    public boolean isInBoard() {
        return 0 <= col && col < Game.DIM_X && 0 <= row && row < Game.DIM_Y;
    }
}
