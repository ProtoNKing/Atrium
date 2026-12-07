package atrium.content.blocks;

import arc.graphics.*;
import arc.graphics.g2d.*;
import arc.math.*;
import mindustry.content.*;
import mindustry.entities.bullet.*;
import mindustry.gen.*;
import mindustry.graphics.*;
import mindustry.type.*;
import mindustry.world.*;
import mindustry.world.blocks.defense.*;
import mindustry.world.blocks.defense.turrets.*;
import mindustry.world.draw.*;
import atrium.world.block.defence.*;
import atrium.content.blocks.*;

import static mindustry.type.ItemStack.*;

public class AtriumDefence {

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
         }};
    }
}
  
