package org.BsXinQin.kinswathe.client.hud;

import org.BsXinQin.kinswathe.client.hud.host.GameSafeHud;

/**
 * kinssaba 接入 Wathe 通用 HUD API 的注册入口。
 *
 * <p>这里只负责聚合，具体 HUD 按各自功能放在对应子包。</p>
 */
public final class KinsHudHandlers {
    private KinsHudHandlers() {
    }

    public static void register() {
        GameSafeHud.register();
    }
}
