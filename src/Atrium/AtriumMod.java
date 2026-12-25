package atrium;

import arc.*;
import arc.util.*;
import mindustry.game.EventType.*;
import mindustry.mod.*;
import mindustry.ui.dialogs.*;
import atrium.content.blocks.*;
import atrium.content.*;
import mindustry.gen.*;


public class AtriumMod extends Mod{

    public AtriumMod(){
        Log.info("Loaded atrium");

        //listen for game load event
        /* Events.on(ClientLoadEvent.class, e -> {
            //show dialog upon startup
            Time.runTask(10f, () -> {
                BaseDialog dialog = new BaseDialog("loaded frog");
                dialog.cont.add("behold").row();
                //mod sprites are prefixed with the mod name (this mod is called 'example-java-mod' in its config)
                dialog.cont.image(Core.atlas.find("Atrium-frog")).pad(20f).row();
                dialog.cont.button("I see", dialog::hide).size(100f, 50f);
                dialog.show();
            }); */
        //});
    }

    @Override
    public void loadContent(){
        Log.info("Project Atrium Loaded");
        AtriumDefenseBlocks.load();
        AtriumSpecialBlocks.load();
        AtriumProducerBlocks.load();
        AtriumConsumerBlocks.load();
        AtriumStorageBlocks.load();
        AtriumFactoryBlocks.load();
        AtriumEnvironmentBlocks.load();
        AtriumUnitBlocks.load();
        AtriumLogicBlocks.load();
        AtriumItems.load();
        // i think this is how you do it
     /* KrathaTeams.load();
        KrathaItems.load();
        KrathaLiquids.load();
        KrathaWeathers.load();
        KrathaStatusEffects.load();
        KrathaUnitTypes.load();
        KrathaBlocks.load();
        KrathaPlanets.load();
        KrathaSectorPresets.load();
        KrathaTechTree.load(); 
      */
    }

}
