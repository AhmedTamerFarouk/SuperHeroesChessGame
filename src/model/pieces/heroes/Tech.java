package model.pieces.heroes;

import java.awt.Point;

import model.game.Direction;
import model.game.Game;
import model.game.Player;
import model.pieces.Piece;
import exceptions.InvalidPowerTargetException;
import exceptions.InvalidPowerUseException;
import exceptions.UnallowedMovementException;
import exceptions.WrongTurnException;

public class Tech extends ActivatablePowerHero {

	public Tech(Player player, Game game, String name) {
		super(player, game, name);
	}

	@Override
	public void moveUp() throws UnallowedMovementException {
		throw new UnallowedMovementException("Cant move in this Direction",this, Direction.UP);
	}

	@Override
	public void moveDown() throws UnallowedMovementException {
		throw new UnallowedMovementException("Cant move in this Direction",this, Direction.DOWN);
	}

	@Override
	public void moveRight() throws UnallowedMovementException {
		throw new UnallowedMovementException("Cant move in this Direction",this, Direction.RIGHT);
	}

	@Override
	public void moveLeft() throws UnallowedMovementException {
		throw new UnallowedMovementException("Cant move in this Direction",this, Direction.LEFT);
	}

	@Override
	public void usePower(Direction d, Piece target, Point newPos)
			throws InvalidPowerUseException, WrongTurnException {

		super.usePower(d, target, newPos);

		// Teleport
		if (newPos != null) {

			if (target.getOwner() == getOwner()) {

				if (getGame().getCellAt(newPos.x, newPos.y).getPiece() != null) {
					throw new InvalidPowerTargetException("Cant teleport to an occupied cell",this, target);
				} else {

					getGame().getCellAt(newPos.x, newPos.y).setPiece(target);
					getGame().getCellAt(target.getPosI(), target.getPosJ())
							.setPiece(null);
					target.setPosI(newPos.x);
					target.setPosJ(newPos.y);
					setPowerUsed(true);

				}
			} else {
				throw new InvalidPowerTargetException("Can't teleport an enemy piece",this, target);
			}
		} else {

			// Hack Power
			if (target instanceof Hero && target.getOwner() != this.getOwner()) {

				if (target instanceof Armored) {

					if (((Armored) target).isArmorUp()) {
						((Armored) target).setArmorUp(false);
						setPowerUsed(true);
					} else
						throw new InvalidPowerTargetException("Power isn't used correctly", this,
								target);
				} 

				if (target instanceof ActivatablePowerHero) {

					if (!((ActivatablePowerHero) target).isPowerUsed()) {
						((ActivatablePowerHero) target).setPowerUsed(true);
						setPowerUsed(true);
					} else {
						throw new InvalidPowerTargetException("Power isn't used correctly", this,target);
					}
				}
			}

			// Restore Power
			if (target instanceof Hero && target.getOwner() == this.getOwner()) {

				if (target instanceof Armored) {

					if (!((Armored) target).isArmorUp()) {
						((Armored) target).setArmorUp(true);
						setPowerUsed(true);
					} else
						throw new InvalidPowerTargetException("Power isn't used correctly", this,
								target);

				}

				if (target instanceof ActivatablePowerHero) {

					if (((ActivatablePowerHero) target).isPowerUsed()) {
						((ActivatablePowerHero) target).setPowerUsed(false);
						setPowerUsed(true);
					} else {
						throw new InvalidPowerTargetException("Power isn't used correctly", this,
								target);
					}
				}
			}
		}
	}

	@Override
	public String toString() {
		return "Tech";
	}
}
