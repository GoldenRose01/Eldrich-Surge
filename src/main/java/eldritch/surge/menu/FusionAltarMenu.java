package eldritch.surge.menu;

import eldritch.surge.block.EldritchBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class FusionAltarMenu extends AbstractContainerMenu {
    private final ContainerLevelAccess access;
    private final SimpleContainer slotsContainer = new SimpleContainer(2);
    private final int[] state = new int[5];

    public FusionAltarMenu(int id, Inventory inventory, BlockPos pos) {
        this(id, inventory, ContainerLevelAccess.create(inventory.player.level(), pos));
    }

    public FusionAltarMenu(int id, Inventory inventory, ContainerLevelAccess access) {
        super(EldritchMenus.FUSION_ALTAR_MENU, id);
        this.access = access;

        addSlot(new Slot(slotsContainer, 0, 168, 58, Slot.Section.INPUT) {
            @Override
            public int getMaxStackSize() {
                return 1;
            }
        });
        addSlot(new Slot(slotsContainer, 1, 236, 46, Slot.Section.SECOND_INPUT) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return stack.is(Items.NETHER_STAR);
            }
        });

        addStandardInventorySlots(inventory, 57, 134);
        for (int i = 0; i < state.length; i++) {
            addDataSlot(DataSlot.shared(state, i));
        }
    }

    public int selectedRecipe() {
        return state[0];
    }

    public boolean canFuse() {
        return state[1] == 1;
    }

    public boolean hasMissingWarning() {
        return state[2] == 1;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack result = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot != null && slot.hasItem()) {
            ItemStack stack = slot.getItem();
            result = stack.copy();
            if (index < 2) {
                if (!this.moveItemStackTo(stack, 2, this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else if (stack.is(Items.NETHER_STAR)) {
                if (!this.moveItemStackTo(stack, 1, 2, false)) {
                    return ItemStack.EMPTY;
                }
            } else if (!this.moveItemStackTo(stack, 0, 1, false)) {
                return ItemStack.EMPTY;
            }

            if (stack.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }
        return result;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(this.access, player, EldritchBlocks.FUSION_ALTAR);
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        this.access.execute((level, pos) -> this.clearContainer(player, this.slotsContainer));
    }
}
