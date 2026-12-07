package com.atari09.myfirstcreatemodaddon.block.entity;

import com.atari09.myfirstcreatemodaddon.util.Lang;
import com.atari09.myfirstcreatemodaddon.util.ModTags;
import com.simibubi.create.api.equipment.goggles.IHaveGoggleInformation;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.belt.behaviour.DirectBeltInputBehaviour;
import com.simibubi.create.content.processing.basin.BasinInventory;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.inventory.CapManipulationBehaviourBase;
import com.simibubi.create.foundation.blockEntity.behaviour.inventory.InvManipulationBehaviour;
import com.simibubi.create.foundation.item.SmartInventory;
import com.simibubi.create.foundation.utility.CreateLang;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.IItemHandlerModifiable;
import net.neoforged.neoforge.items.wrapper.CombinedInvWrapper;

import javax.annotation.Nullable;
import java.util.List;

public class OreDuplicatorBlockEntity extends KineticBlockEntity implements IHaveGoggleInformation {

    public static final float STRESS_IMPACT = 8.0f;

    public SmartInventory inputInv;
    public SmartInventory outputInv;
    private boolean contentsChanged;
    protected IItemHandlerModifiable itemCapability;
    private int progress;
    private final int maxprogress = 256;

    public OreDuplicatorBlockEntity(BlockEntityType<?> typeIn, BlockPos pos, BlockState state) {
        super(typeIn, pos, state);
        inputInv = new SmartInventory(1, this){
            @Override
            public boolean isItemValid(int slot, ItemStack stack) {
                if(!stack.is(ModTags.Items.ORES)) return false;
                return super.isItemValid(slot, stack);
            }

            @Override
            public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
                if(isItemValid(slot,stack)) return super.insertItem(slot, stack, simulate);
                return stack;
            }
        }.withMaxStackSize(1).forbidExtraction();
        inputInv.whenContentsChanged($ -> contentsChanged = true);
        outputInv = new SmartInventory(1,this).forbidInsertion().withMaxStackSize(64);
        itemCapability = new CombinedInvWrapper(inputInv, outputInv);
        contentsChanged = true;
        progress = 0;
    }

    @Override
    public void tick() {
        super.tick();
        int inc =(int) (Math.abs(getSpeed())/5);
        boolean success = !inputInv.getStackInSlot(0).is(ItemStack.EMPTY.getItem());

        if(progress>=maxprogress){
            progress = 0;
            success = tryOreDuplication();

        }
        if(success) {
            progress += inc;
            //System.out.println("progress: "+progress);
        } else progress=0;
    }

    private boolean tryOreDuplication(){
        if(outputInv.getStackInSlot(0).getMaxStackSize() >= outputInv.getStackInSlot(0).getCount() + 1){
            if(outputInv.getStackInSlot(0).is(inputInv.getItem(0).getItem())) {
                outputInv.getStackInSlot(0).grow(1);
                return true;
            } else if (outputInv.getStackInSlot(0).is(ItemStack.EMPTY.getItem())){
                outputInv.setStackInSlot(0,new ItemStack(inputInv.getStackInSlot(0).getItem(),1));
                return true;
            }

        }
        return false;
    }

    @Override
    protected void write(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket) {
        super.write(compound, registries, clientPacket);
        compound.put("InputInventory", inputInv.serializeNBT(registries));
        compound.put("OutputInventory", outputInv.serializeNBT(registries));
    }

    @Override
    protected void read(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket) {
        super.read(compound, registries, clientPacket);
        inputInv.deserializeNBT(registries, compound.getCompound("InputInventory"));
        outputInv.deserializeNBT(registries, compound.getCompound("OutputInventory"));
    }


    /**
     * Adds custom lines to the Engineer's Goggles overlay. Calling super keeps the base
     * kinetic stress readout, then we append the SU this block is drawing at its current
     * speed. Returning true signals that the overlay has content to show.
     */
    @Override
    public boolean addToGoggleTooltip(List<Component> tooltip, boolean isPlayerSneaking) {
        super.addToGoggleTooltip(tooltip, isPlayerSneaking);

        int draw = (int) (Math.abs(getSpeed()) * STRESS_IMPACT);
        tooltip.add(Component.literal("    ")
                .append(Lang.translate(Lang.KINETIC_CONSUMING).withStyle(ChatFormatting.GRAY)));
        tooltip.add(Component.literal("        ")
                .append(Lang.translate(Lang.SU, draw).withStyle(ChatFormatting.AQUA)));

        boolean isEmpty = true;

        for (int i = 0; i < itemCapability.getSlots(); i++) {
            ItemStack stackInSlot = itemCapability.getStackInSlot(i);
            if (stackInSlot.isEmpty())
                continue;
            CreateLang.text("")
                    .add(Component.translatable(stackInSlot.getDescriptionId())
                            .withStyle(ChatFormatting.GRAY))
                    .add(CreateLang.text(" x" + stackInSlot.getCount())
                            .style(ChatFormatting.GREEN))
                    .forGoggles(tooltip, 1);
            isEmpty = false;
        }

        if (isEmpty) tooltip.remove(1);

        float progress_relative = (((float) progress)/((float) maxprogress));
        //System.out.println(progress_relative);
        String s = "Progress: §2";
        for(int f = 0; f<50;f++){
            if (f>=progress_relative*50) s = s+ "§r";
            s = s+ "|";
        }

        CreateLang.text("").add(Component.literal(s))
                .forGoggles(tooltip, 1);

        return true;
    }

    @Nullable
    public IItemHandler getItemHandler(@Nullable Direction side) {
        return itemCapability;
    }

    @Override
    public float calculateStressApplied() {
        return super.calculateStressApplied();
    }
}
