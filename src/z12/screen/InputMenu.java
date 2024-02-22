package z12.screen;

import z12.gfx.Color;
import z12.gfx.Font;
import z12.gfx.Screen;
import z12.sound.Sound;

public class InputMenu extends Menu {
	private int selected = 0;
	private Menu parent;
	private int target; // For testing purposes it's only for ints yet.

	private static final String[] options = { "Accept", "Cancel" };

	public InputMenu(Menu parent, int target) {
		this.parent = parent;
		this.target = target;
	}

	public void tick() {
		if (input.up.clicked) selected--;
		if (input.down.clicked) selected++;

		int len = options.length;
		if (selected < 0) selected += len;
		if (selected >= len) selected -= len;

		if (input.attack.clicked || input.menu.clicked) {
			if (selected == 0) {
			}
			if (selected == 1) {
				game.setMenu(parent);
			}
		}
	}

	public void render(Screen screen) {
		screen.clear(0);

		for (int i = 0; i < options.length; i++) {
			String msg = options[i];
			int col = Color.get(0, 222, 222, 222);
			if (i == selected) {
				msg = "> " + msg + " <";
				col = Color.get(0, 555, 555, 555);
			}
			Font.draw(msg, screen, (screen.w - msg.length() * 8) / 2, (8 + i) * 8, col);
		}

		Font.draw("Input: ", screen, 0, 0, Color.get(0, 222, 222, 222));
		Font.draw("" + target, screen, (screen.w - new String("" + target).length() * 8) / 2, 20, Color.get(0, 555, 555, 555));
	}
}