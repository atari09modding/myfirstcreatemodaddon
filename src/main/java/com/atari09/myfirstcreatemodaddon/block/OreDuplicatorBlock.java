package com.atari09.myfirstcreatemodaddon.block;

import com.atari09.myfirstcreatemodaddon.block.entity.ModBlockEntityTypes;
import com.atari09.myfirstcreatemodaddon.block.entity.OreDuplicatorBlockEntity;
import com.simibubi.create.content.kinetics.base.HorizontalAxisKineticBlock;
import com.simibubi.create.content.kinetics.base.RotatedPillarKineticBlock;
import com.simibubi.create.foundation.block.IBE;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.BlockHitResult;

public class OreDuplicatorBlock extends RotatedPillarKineticBlock implements IBE<OreDuplicatorBlockEntity> {

    public static final DirectionProperty FACING;

    public OreDuplicatorBlock(Properties properties) {
        super(properties);
    }

    @Override
    public Direction.Axis getRotationAxis(BlockState state) {
        return state.getValue(AXIS);
    }

    @Override
    public boolean hasShaftTowards(LevelReader world, BlockPos pos, BlockState state, Direction face) {
        return face.getAxis() == state.getValue(AXIS);
    }

    @Override
    public Class<OreDuplicatorBlockEntity> getBlockEntityClass() {
        return OreDuplicatorBlockEntity.class;
    }

    @Override
    public BlockEntityType<? extends OreDuplicatorBlockEntity> getBlockEntityType() {
        return ModBlockEntityTypes.ORE_DUPLICATOR.get();
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        BlockEntity be = level.getBlockEntity(pos);
        if(!(be instanceof OreDuplicatorBlockEntity oreDuplicatorBlockEntity) || !player.getMainHandItem().isEmpty()) return InteractionResult.PASS;
        oreDuplicatorBlockEntity.inputInv.allowExtraction();
        player.setItemInHand(InteractionHand.MAIN_HAND,oreDuplicatorBlockEntity.inputInv.getStackInSlot(0));
        oreDuplicatorBlockEntity.inputInv.setStackInSlot(0, ItemStack.EMPTY);
        oreDuplicatorBlockEntity.inputInv.forbidExtraction();
        return InteractionResult.SUCCESS;

    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        BlockEntity be = level.getBlockEntity(pos);
        if(!(be instanceof OreDuplicatorBlockEntity oreDuplicatorBlockEntity) || player.getMainHandItem().isEmpty()) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;


        ItemStack remain = oreDuplicatorBlockEntity.inputInv.insertItem(0,player.getMainHandItem(),false);
        player.setItemInHand(InteractionHand.MAIN_HAND,remain);

        return ItemInteractionResult.SUCCESS;
    }

    static {
        FACING = BlockStateProperties.HORIZONTAL_FACING;
    }
}
