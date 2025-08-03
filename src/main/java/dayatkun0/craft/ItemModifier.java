package dayatkun0.craft;

import dayatkun0.craft.block.LIGHTNING_BLOCK;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.block.*;
import net.minecraft.component.type.ConsumableComponents;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.item.*;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class ItemModifier {

    public static Block register (String name, Function <AbstractBlock.Settings, Block> BlockFactory, AbstractBlock.Settings settings, Boolean ShouldRegisterItem) {
        RegistryKey<net.minecraft.block.Block> BlockKey = RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(MakingNewBlock.ModID, name));
        Block block = BlockFactory.apply(settings.registryKey(BlockKey));

        if (ShouldRegisterItem) {
            RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MakingNewBlock.ModID, name));

            BlockItem blockItem = new BlockItem(block, new Item.Settings().registryKey(itemKey));
            Registry.register(Registries.ITEM, itemKey, blockItem);
        }

        return Registry.register(Registries.BLOCK, BlockKey, block);
    }
        public static Item register (String name, Function < Item.Settings, Item > itemFactory, Item.Settings settings){
            RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MakingNewBlock.ModID, name));

            Item item = itemFactory.apply(settings.registryKey(itemKey));

            Registry.register(Registries.ITEM, itemKey, item);
            return item;
        }
    public class ItemToolMaterial {
        public static final ToolMaterial LIGHTNING_SWORD = new ToolMaterial(
                BlockTags.INCORRECT_FOR_WOODEN_TOOL,
                32000,
                20.0f,
                -2f,
                30,
                ItemTags.WOODEN_TOOL_MATERIALS
        );
    }
    public class ItemRegistryKeys {
        public class ItemGroups {
            public static final RegistryKey<ItemGroup> SWORD = net.minecraft.registry.RegistryKey.of(Registries.ITEM_GROUP.getKey(), Identifier.of(MakingNewBlock.ModID, "sword"));
        }
    }
    public class ItemFoodMaterial {
        public static final FoodComponent LIGHTNING_APPLE = (new FoodComponent.Builder())
                .nutrition(20)
                .saturationModifier(20f)
                .build();
    }

    public class Items {
        public class Tools {
            public static final Item LIGHTNING_SWORD = register("lightning_sword", Item::new, new Item.Settings().sword(ItemToolMaterial.LIGHTNING_SWORD, 1000.0F, 100F));
        }
        public class Food {
            public static final Item LIGHTNING_APPLE = register("lightning_apple", Item::new, new Item.Settings().food(ItemFoodMaterial.LIGHTNING_APPLE, ConsumableComponents.FOOD));
        }
    }
    public class ModBlock {
        public static final Block LIGHTNING_BLOCK = register("lightning_block",(settings) -> new LIGHTNING_BLOCK(settings), AbstractBlock.Settings.create().solid().burnable().strength(5.0f, 6.0f).nonOpaque(), Boolean.TRUE);
    }

    public static void Initialize() {


        Registry.register(Registries.ITEM_GROUP, ItemRegistryKeys.ItemGroups.SWORD, FabricItemGroup.builder()
            .icon(() -> new ItemStack(Items.Tools.LIGHTNING_SWORD))
            .displayName(Text.translatable("ItemGroup." + MakingNewBlock.ModID))
            .build());
    }
}
