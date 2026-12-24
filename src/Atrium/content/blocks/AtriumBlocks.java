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
import mindustry.world.blocks.defense.*;
import mindustry.world.blocks.environment.*;
import atrium.world.block.defense.*;

import static mindustry.type.ItemStack.*;

public class AtriumBlocks{

  public static Block
  // Walls
    hardenedClayBarrier;
  
    public static void load(){
         hardenedClayBarrier = new AtriumBarrier ("Hardened Clay Barrier"){{
             requirements(Category.defense, with(Items.copper, 6));
             health = 520;
             autotile = true;
         }};
         
    }
}
  
