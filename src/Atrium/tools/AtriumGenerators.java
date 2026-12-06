package atrium.tools;

import arc.*;
import arc.files.*;
import arc.func.*;
import arc.graphics.*;
import arc.graphics.g2d.*;
import arc.math.*;
import arc.math.geom.*;
import arc.struct.*;
import arc.util.*;
import arc.util.noise.*;
import mindustry.ctype.*;
import mindustry.entities.part.*;
import mindustry.game.*;
import mindustry.gen.*;
import mindustry.graphics.*;
import mindustry.type.*;
import mindustry.world.*;
import mindustry.world.blocks.*;
import mindustry.world.blocks.environment.*;
import mindustry.world.blocks.legacy.*;

import java.util.concurrent.*;

import static mindustry.Vars.*;
import static mindustry.tools.ImagePacker.*;


public class AtriumGenerators{

  public static void run(){
        ObjectMap<Block, Pixmap> gens = new ObjectMap<>();

        generate("autotiles", () -> {
            for(Block block : content.blocks().select(b -> (b.isFloor() && b.asFloor().autotile) || (b instanceof StaticWall && ((StaticWall)b).autotile))){
                int variants = block instanceof Floor f && f.autotileVariants > 1 ? f.autotileVariants : 1;
                for(int v = 0; v < variants; v++){
                    Fi basePath = new Fi("../../../assets-raw/sprites_out/blocks/environment/" + block.name + "-autotile" + (variants <= 1 ? "" : "" + (v+1)) + ".png"), iconPath = basePath.parent().child(block.name + ".png");

                    if(basePath.exists()){
                        int variant = v;
                        //theoretically this might not finish in time, but I doubt that will ever happen
                        mainExecutor.submit(() -> {
                            try{
                                ImageTileGenerator.generate(basePath, block.name + (variants <= 1 ? "" : "-" + (variant+1)), new Fi("../../../assets-raw/sprites_out/blocks/environment"));
                            }catch(Throwable e){
                                Log.err("Failed to autotile: " + block.name, e);
                            }finally{
                                //the raw autotile source image must never be included, it isn't useful
                                basePath.delete();
                            }
                        });

                        if(v == 0){
                            //save the bottom right region as the "main" sprite for previews
                            Pixmap out = new Pixmap(basePath);
                            Pixmap cropped = out.crop(32, 32, 32, 32);
                            if(!iconPath.exists()){
                                iconPath.writePng(cropped);
                            }
                            out.dispose();
                            gens.put(block, cropped);
                        }
                    }else{
                        Log.warn("Autotile block '@' not found: @", block.name, basePath.absolutePath());
                    }
                }
            }
        });
                    
}
