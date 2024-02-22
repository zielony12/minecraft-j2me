package z12;

import javax.microedition.midlet.*;
import javax.microedition.lcdui.*;

import z12.Game;

public class GameMIDlet extends MIDlet {
	private Game game;
	private Display display;

	public void startApp() {
		display = Display.getDisplay(this);
		game = new Game(display);
		game.start();
		display.setCurrent(game);
	}

	public void pauseApp() {
	}

	public void destroyApp(boolean unconditional) {
		game.stop();
		game.cleanUp();
		game = null;
		System.gc();
	}
}