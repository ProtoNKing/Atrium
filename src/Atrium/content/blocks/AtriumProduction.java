package atrium.content.blocks;

import arc.graphics.Color;
import mindustry.world.Block;
import mindustry.world.blocks.production.*;
import mindustry.world.meta.*;
import mindustry.type.Category;
import mindustry.type.ItemStack;
import mindustry.content.*;
import mindustry.graphics.*;
import mindustry.gen.Sounds;
import mindustry.content.*;
import mindustry.world.draw.*;
import mindustry.type.*;

import static mindustry.type.ItemStack.with;

public class AtriumProduction {
    public static Block
    copperKiln;
    
    public static void load() {
        
        copperKiln = new GenericCrafter("copper kiln"){{
            requirements(Category.crafting, with(Items.titanium, 60, Items.graphite, 30, Items.lead, 30));
            craftEffect = Fx.smeltsmoke;
            outputItem = new ItemStack(Items.copper, 1);
            craftTime = 30f;
            size = 2;
            hasPower = hasItems = true;
            drawer = new DrawMulti(new DrawDefault(), new DrawFlame(Color.valueOf("ffc099")));
            ambientSound = Sounds.loopSmelter;
            ambientSoundVolume = 0.07f;

            consumeItems(with(Items.lead, 1, Items.sand, 1));
            consumePower(0.60f);
        }};
    }
}




  /*public static void load() {
        crusherDrill = new OreClusterDrill("crusher-drill"){{
            requirements(Category.production, with(KrathaItems.krathite, 10, KrathaItems.guartz, 5));
            consumePower(2/60f);
            consumeLiquid(Liquids.hydrogen, 0.05f).boost();
            
            drillTime = 28;
            drawRim = true;
            hasPower = true;
            tier = 3;
            size = 2;
            fogRadius = 0;
            squareSprite = false;
            researchCost = with(KrathaItems.krathite, 10, KrathaItems.guartz, 5);
        }};
        laserBore = new CliffDrill("laser-bore"){{
            requirements(Category.production, with(KrathaItems.krathite, 5, KrathaItems.guartz, 10));
            consumePower(2/60f);
            consumeLiquid(Liquids.hydrogen, 0.05f).boost();

            drillTime = 410;
            tier = 3;
            size = 2;
            squareSprite = false;
            researchCost = with(KrathaItems.krathite, 5, KrathaItems.guartz, 10);
        }}; */
