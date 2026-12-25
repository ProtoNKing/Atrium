package atrium.content.AtriumItems;

import arc.graphics.Color;
import mindustry.content.Items;
import mindustry.type.Item;


public class AtriumItems {

    public static Item

  // Early game items
  clayRocks, clayChunk, clayBrick, hardenedClayBrick;
    
    public static void load() {
      clayRocks = new Item("clay-rock", Color.valueOf("8966ff")) {{
      // ToDo, Replace Plsceholder color
        
      }};
      clayChunk = new Item("clay-chunk", Color.valueOf("8966ff")) {{
      // ToDo, Replace Plsceholder color
        
      }};
      clayBrick = new Item("clay-brick", Color.valueOf("8966ff")) {{
      // ToDo, Replace Plsceholder color
        hardness = 2;
      }};
      hardenedClayBrick = new Item("hardened-clay-brick", Color.valueOf("8966ff")) {{
      // ToDo, Replace Plsceholder color
        hardness = 3;
      }};
      AtriumItems.addAll(
        clayRock, clayChunk, clayBrick, hardenedClayBrick
      );

      AtriumItems.add(
        Items.titanium, Items.coal, Items.sand, Items.tungsten
      );

      AtriumOnlyItems.addAll(AtriumItems).removeAll(serploItems);
      AtriumOnlyItems.addAll(AtriumItems).removeAll(erekirItems);
          
      
      }
}
