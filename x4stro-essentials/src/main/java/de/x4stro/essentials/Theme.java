package de.x4stro.essentials;

import java.util.List;

/** Ein Design = ein paar Farben (ARGB). Neue Designs einfach unten in ALL ergänzen. */
public record Theme(String name, int bg, int border, int text, int accent) {

	public static final List<Theme> ALL = List.of(
		new Theme("Sakura",   0xE0281A2E, 0xFFB57EDC, 0xFFFFFFFF, 0xFFFF8AD8),
		new Theme("Dunkel",   0xE0151515, 0xFF555555, 0xFFFFFFFF, 0xFF55FFFF),
		new Theme("Ozean",    0xE00B1F33, 0xFF2E86DE, 0xFFE8F4FF, 0xFF48DBFB),
		new Theme("Wald",     0xE0102418, 0xFF2ECC71, 0xFFEAFFF1, 0xFFA8E063),
		new Theme("Lava",     0xE0301008, 0xFFE74C3C, 0xFFFFF0EA, 0xFFFFA502),
		new Theme("Hell",     0xE0F2F2F2, 0xFF888888, 0xFF202020, 0xFF2D6CDF)
	);

	public static Theme get(int index) {
		if (index < 0 || index >= ALL.size()) index = 0;
		return ALL.get(index);
	}
}
