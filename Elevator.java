public class Elevator {
	private int topFloor;
	private int currentFloor = 1;
	private int floorsTravelled = 0;
	
	Elevator(int topF) {
		topFloor = topF;
	}
	
	public int getCurrentFloor() {
		return currentFloor;
	}
	public int getFloorsTravelled() {
		return floorsTravelled;
	}
	
	public boolean goTo(int floor) {
		if (floor >= 1 && floor <= topFloor && floor != currentFloor) {
			floorsTravelled += Math.abs(floor - currentFloor);
			currentFloor = floor;
			return true;
		}
		return false;
	}
	public String toString() {
		return "Floor " + currentFloor + " of " + topFloor;
	}


}
