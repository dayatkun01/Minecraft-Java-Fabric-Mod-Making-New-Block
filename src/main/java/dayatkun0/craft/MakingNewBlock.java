package dayatkun0.craft;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MakingNewBlock implements ModInitializer {
	public static final String ModID = "making-new-block";
	public static final Logger Console = LoggerFactory.getLogger(ModID);

	@Override
	public void onInitialize() {
		Console.info("Making-New-Block succesfuly loaded with new tool " + ItemModifier.Items.Tools.LIGHTNING_SWORD + "&" + ItemModifier.Items.Food.LIGHTNING_APPLE + "&" + ItemModifier.ModBlock.LIGHTNING_BLOCK);

	}
}