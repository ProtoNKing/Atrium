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
import atrium.world.block.defence.*;

import static mindustry.type.ItemStack.*;

public class AtriumDefence{

  public static Block
    copperBarrier, copperBarrierLarge;
  
    public static void load(){
         copperBarrier = new AtriumBarrier("copper-barrier"){{
             requirements(Category.defense, with(Items.copper, 6));
             health = 380;
         }};
         copperBarrierLarge = new AtriumBarrier("copper-barrier-large"){{
             requirements(Category.defense, with(Items.copper, 24));
             health = 380*4;
             size = 2;
             autotile = true;
         }};
    }
}
  
