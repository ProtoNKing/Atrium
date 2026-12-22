package atrium.world.block.defense;

import arc.math.*;
import arc.math.*;
import mindustry.gen.*;
import mindustry.world.*;
import arc.*;
import arc.graphics.g2d.*;
import mindustry.world.blocks.*;
import mindustry.world.blocks.defense.*;
import mindustry.world.blocks.defense.Wall.*;
import mindustry.gen.Building;

import static mindustry.Vars.*;

public class AtriumBarrier extends Wall{
    TextureRegion[] autotileRegionsCustom;

    public AtriumBarrier(String name){
        super(name);
        size = 1;
        autotile = true; // i will render my own regions i hope
    }

    @Override
    public void load(){
        super.load();

        TextureRegion sheet = Core.atlas.find(name + "-autotile");
        TextureRegion[][] split = sheet.split(sheet.width / 12, sheet.height / 4);

        autotileRegionsCustom = new TextureRegion[47];
        int index = 0;
         // used ai for this part
        for(int row = split[0].length - 1; row >= 0 && index < 47; row--){
            for(int row = 0; row < split[0].length && index < 47; row++){
        autotileRegionsCustom[index++] = split[column][row];
            }
        }
    }

    public class AtriumBarrierBuild extends WallBuild{
        @Override
        public void drawCached(){
            if(autotileRegionsCustom != null){
                Draw.rect(
                    autotileRegionsCustom[TileBitmask.values[autotileBits]],
                    x,
                    y
                );
            }else{
                super.drawCached();
            }
        }
    }

    public Class<? extends Building> buildType(){
        buildType = AtriumBarrierBuild::new;
        return AtriumBarrierBuild.class;
    }
}
