package notnekodev.resize;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public final class Resize extends JavaPlugin {

    @Override
    public void onEnable() {
        this.getLifecycleManager().registerEventHandler(
                LifecycleEvents.COMMANDS,
                commands -> {
                    commands.registrar().register(
                            Commands.literal("resize")
                                    .then(Commands.argument("height", IntegerArgumentType.integer(155, 245))
                                            .executes(ctx -> {
                                                Player player = (Player) ctx.getSource().getSender();
                                                int input = IntegerArgumentType.getInteger(ctx, "height");

                                                double scale = input / 187.6;

                                                AttributeInstance attr =
                                                        player.getAttribute(Attribute.GENERIC_SCALE);

                                                if (attr != null) {
                                                    attr.setBaseValue(scale);
                                                }

                                                player.sendMessage("Scale set to " + scale);
                                                return 1;
                                            })
                                    ).build()
                    );
                }
        );
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
