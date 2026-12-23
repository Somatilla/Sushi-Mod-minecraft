package name.modid.client.dataGen;

import name.modid.block.customBlocks;
import name.modid.items.customItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;

public class customModelProvider  extends FabricModelProvider {
    public customModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(net.minecraft.client.data.models.BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createTrivialCube(customBlocks.Test_Block);
    }

    @Override
    public void generateItemModels(net.minecraft.client.data.models.ItemModelGenerators itemModelGenerators) {
    itemModelGenerators.generateFlatItem(customItems.salmonSushi, ModelTemplates.FLAT_ITEM);
    }
}
