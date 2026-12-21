package atrium.world.block.defence;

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

        for(int y = split.length - 1; y >= 0 && index < 47; y--){
            for(int x = 0; x < split[y].length && index < 47; x++){
                autotileRegionsCustom[index++] = split[y][x];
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
