package example;                      // which folder this belongs to

import mindustry.content.Blocks;
import mindustry.content.Items;       // game things we borrow
import mindustry.content.TechTree;
import mindustry.type.Category;
import mindustry.type.ItemStack;
import mindustry.world.blocks.production.Drill;

public class ModBlocks {
    public static Drill copperMiner;

    public static void load() {
        copperMiner = new Drill("copper-miner"){{
            requirements(Category.production, ItemStack.with(Items.copper, 35));
            size = 2;
            tier = 1;
            drillTime = 300f;

        }};

        new TechTree.TechNode(Blocks.mechanicalDrill.techNode, copperMiner, ItemStack.with(Items.copper, 150));

    }
}