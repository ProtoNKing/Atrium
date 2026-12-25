package Atrium.content;

import arc.graphics.Color;
import mindustry.content.Items;
import mindustry.type.Item;
import atrium.world.*;

import static arc.graphics.Color.*;

import static mindustry.content.Items.erekirItems;
import static mindustry.content.Items.serpuloItems;


public class AtriumItems {

    public static Item

  // Early game items
  clayRocks, clayChunk, clayBrick, hardenedClayBrick;
    
    public static void load() {
      clayRocks = new Item("clay-rocks", Color.valueOf("8966ff")) {{
      // ToDo, Replace Plsceholder color
        
      }};
      clayChunk = new Item("clay-chunks", Color.valueOf("8966ff")) {{
      // ToDo, Replace Plsceholder color
        
      }};
      clayBrick = new Item("clay-bricks", Color.valueOf("8966ff")) {{
      // ToDo, Replace Plsceholder color
        hardness = 2;
      }};
      hardenedClayBrick = new Item("hardened-clay-rocks", Color.valueOf("8966ff")) {{
      // ToDo, Replace Plsceholder color
        hardness = 3;
      }};
      AtriumItems.addAll(
        clayRocks, clayChunk, clayBrick, hardenedClayBrick
      );

      AtriumItems.add(
        Items.titanium, Items.coal, Items.sand, Items.tungsten
      );

      AtriumOnlyItems.addAll(AtriumItems).removeAll(serploItems);
      AtriumOnlyItems.addAll(AtriumItems).removeAll(erekirItems);
          
      }
}
