package il.ac.tau.cs.software1.starfleet.controller;

import java.util.ArrayList;
import java.util.List;

import il.ac.tau.cs.software1.starfleet.StarfleetReport;
import il.ac.tau.cs.software1.starfleet.model.*;
import il.ac.tau.cs.software1.starfleet.view.*;

/*
 * The controller of Starfleet Command: it connects the model (a Fleet) with the view.
 *
 * The model does not know that a view exists, and the view does not know what to do with the
 * fleet. The controller is the only one that knows both: it tells the view what to show, and
 * it decides what happens to the fleet when the user asks for something.
 */
public class StarfleetController {

	private Fleet fleet;
	private StarfleetView view;

	public StarfleetController(Fleet fleet, StarfleetView view) {
		this.fleet = fleet;
		this.view = view;
		this.fleet.addListener(() -> refresh());
		view.setCommissionCallback((form) -> commission(form));
		view.setDecommissionCallback((ship) -> decommission(ship));
		view.setReportCallback(() -> report());
		refresh();
	}

	// Shows the current state of the fleet in the view: the ships, and the status line
	public void refresh() {
		List<Spaceship> ships = new ArrayList<>(fleet.getShips());
		int crewMembers = StarfleetManager.getTotalNumberOfFleetCrewMembers(ships);
		int maintenanceCost = StarfleetManager.getTotalMaintenanceCost(ships);
		String status = "Ships: " + ships.size()
				+ " | Crew members: " + crewMembers
				+ " | Annual maintenance cost: " + maintenanceCost;
		view.showShips(ships);
		view.showStatus(status);
	}

	// The user filled the "Commission Ship" form
	public void commission(ShipForm form) {
		String name = form.getName();
		if (name == null || name.isBlank()) {
			view.showError("A ship must have a name");
			return;
		}
		Spaceship ship = ShipFactory.create(form);
		if (!fleet.add(ship)) {
			view.showError("The fleet already has a ship named " + name);
		}
	}

	public void decommission(Spaceship ship) {
		if (ship == null) {
			view.showError("No ship is selected");
			return;
		}
		fleet.remove(ship);
	}

	public void report() {
		List<Spaceship> ships = new ArrayList<>(fleet.getShips());
		String report = StarfleetReport.create(ships);
		view.showReport(report);
	}
}