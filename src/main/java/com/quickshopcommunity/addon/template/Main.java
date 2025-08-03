package com.quickshopcommunity.addon.template;
/*
 * QuickShop - Hikari
 * Copyright (C) 2025 Daniel "creatorfromhell" Vidmar
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */

import com.ghostchu.quickshop.QuickShopBukkit;
import com.ghostchu.quickshop.api.QuickShopAPI;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Main
 *
 * @author creatorfromhell
 * @since 1.0.0.0
 */
public class Main extends JavaPlugin {

  @Override
  public void onEnable() {

    final QuickShopAPI api = QuickShopAPI.getInstance();
    final QuickShopBukkit instance = (QuickShopBukkit)QuickShopAPI.getPluginInstance();
  }
}