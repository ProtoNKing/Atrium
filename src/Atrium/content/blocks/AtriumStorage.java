package atrium.content.blocks;

import arc.graphics.Color;
import mindustry.content;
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
import mindustry.world.blocks.storage.*;


import static mindustry.type.ItemStack.with;

public class AtriumStorage {
  public static Block
  coreIgnition;
  
  public static void load() {


    
        coreIgnition = new CoreBlock("core-ignition"){{
                    requirements(Category.effect, with(Items.copper, 100));
                    size = 2;
                    isFirstTier = true;
                    squareSprite = false;
                    itemCapacity = 3000;
                    health = 3550;
                    unitType = unitType.alpha;
                    alwaysUnlocked = true;
    }};       
  }
}
