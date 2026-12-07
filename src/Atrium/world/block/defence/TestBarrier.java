import arc.Core;
import arc.graphics.g2d.TextureRegion;
import mindustry.world.blocks.TileBitmask;
import mindustry.world.blocks.defense.Wall;

public class TestBarrier extends Wall{
    TextureRegion[] autotileRegionsCustom;

    public TestBarrier(String name){
        super(name);
        autotile = false; // i will render my own regions
    }

    @Override
    public void load(){
        super.load();

        TextureRegion sheet = Core.atlas.find(name + "-autotile");
        TextureRegion[][] split = sheet.split(sheet.width / 12, sheet.height / 4);

        autotileRegionsCustom = new TextureRegion[47];
        int index = 0;

        for(int y = 0; y < split.length && index < 47; y++){
            for(int x = 0; x < split[y].length && index < 47; x++){
                autotileRegionsCustom[index++] = split[y][x];
            }
        }
    }

    public class TestBarrierBuild extends WallBuild{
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

    @Override
    public Class<? extends Building> getBuilding(){
        return TestBarrierBuild.class;
    }
}
