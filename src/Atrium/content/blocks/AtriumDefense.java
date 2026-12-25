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
import atrium.world.block.defense.*;
import atrium.content.*;

import static mindustry.type.ItemStack.*;

public class AtriumDefence{

  public static Block
  // Walls
    hardenedClayBarrier;
  
    public static void load(){
         hardenedClayBarrier = new AtriumBarrier ("Hardened Clay Barrier"){{
             requirements(Category.defense, with(AtriumItems.hardenedClayBricks, 2; AtriumItems.clayBricks, 4));
             health = 280;
             autotile = true;
         }};
         
    }
}
  
