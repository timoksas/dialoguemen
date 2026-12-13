package com.dialoguemenu;

import net.minecraft.resources.ResourceLocation;

/** Идентификаторы сетевых пакетов (сервер -> клиент). */
public final class Packets {
	/** Сервер просит клиента открыть диалог. Содержимое: строка с id диалога. */
	public static final ResourceLocation OPEN = new ResourceLocation(DialogueMenuMod.MOD_ID, "open");

	private Packets() {
	}
}
