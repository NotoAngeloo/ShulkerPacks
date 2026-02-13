package me.angeloo.shulkerpacks;


import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.block.ShulkerBox;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.material.MaterialData;


public class ShulkerListener implements Listener {

    private ShulkerPacks main;

    public ShulkerListener(ShulkerPacks main){
        this.main = main;
    }

    @EventHandler
    public void onShulkerInteract(PlayerInteractEvent event) {
        if(event.getAction() == Action.LEFT_CLICK_AIR ||
                event.getAction() == Action.LEFT_CLICK_BLOCK ||
                event.getAction() == Action.PHYSICAL) return;

        Player player = event.getPlayer();
        ItemStack main = player.getInventory().getItemInMainHand();
        ItemStack off = player.getInventory().getItemInOffHand();

        if(openShulker(player, main)) {
            event.setCancelled(true);
            return;
        }

        if(openShulker(player, off)) {
            event.setCancelled(true);
        }
    }

    private boolean openShulker(Player player, ItemStack item) {
        if(!isShulkerBox(item)) return false;

        if(item.getItemMeta() instanceof BlockStateMeta meta) {
            if(meta.getBlockState() instanceof ShulkerBox box) {
                Inventory inv = box.getInventory();

                // Open inventory
                player.openInventory(inv);

                // Listen for inventory close to save back
                player.getServer().getPluginManager().registerEvents(new Listener() {
                    @EventHandler
                    public void onClose(InventoryCloseEvent e) {
                        if(e.getPlayer().equals(player) && e.getInventory().equals(inv)) {
                            // Save contents back
                            box.getInventory().setContents(inv.getContents());
                            meta.setBlockState(box);
                            item.setItemMeta(meta);
                            HandlerList.unregisterAll(this); // remove listener
                        }
                    }
                },main);

                return true;
            }
        }

        return false;
    }

    private boolean isShulkerBox(ItemStack item){
        return getShulkerContents(item).length != 0;
    }

    private ItemStack[] getShulkerContents(ItemStack item){

        if(item == null){
            return new ItemStack[0];
        }

        if(!(item.getItemMeta() instanceof BlockStateMeta meta)){
            return new ItemStack[0];
        }

        if(!(meta.getBlockState() instanceof ShulkerBox box)){
            return new ItemStack[0];
        }

        Inventory inv = box.getInventory();

        return inv.getContents();

    }


}
