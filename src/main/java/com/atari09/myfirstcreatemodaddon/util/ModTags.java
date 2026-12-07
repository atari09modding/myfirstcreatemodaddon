package com.atari09.myfirstcreatemodaddon.util;

import com.atari09.myfirstcreatemodaddon.MyFirstCreateAddonMod;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModTags {

    public static class Items{
        public static final TagKey<Item> ORES = createTag("ores");

        private static TagKey<Item> createTag(String name){
            return ItemTags.create(MyFirstCreateAddonMod.res(name));
        }

    }
}
