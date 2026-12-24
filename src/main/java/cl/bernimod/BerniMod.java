package cl.bernimod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.message.v1.ServerMessageEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.commands.Commands;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Item;

public class BerniMod implements ModInitializer {
    public static final String ID = "bernimod";
    public static EntityType<Berni> BERNI;
    public static EntityType<Sofideb> SOFIDEB;
    public static EntityType<HuevoLanzado> HUEVO_LANZADO;
    public static Item HUEVO;
    public static SoundEvent MUSICA;

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(ID, path);
    }

    @Override
    public void onInitialize() {
        HUEVO = Registry.register(BuiltInRegistries.ITEM, id("huevo_sorpresa"),
                new HuevoItem(new Item.Properties().stacksTo(16)));
        BERNI = Registry.register(BuiltInRegistries.ENTITY_TYPE, id("berni"),
                EntityType.Builder.<Berni>of(Berni::new, MobCategory.MONSTER)
                        .sized(0.6f, 1.95f).fireImmune().clientTrackingRange(16).build("berni"));
        SOFIDEB = Registry.register(BuiltInRegistries.ENTITY_TYPE, id("sofideb"),
                EntityType.Builder.<Sofideb>of(Sofideb::new, MobCategory.MONSTER)
                        .sized(0.6f, 1.95f).fireImmune().clientTrackingRange(16).build("sofideb"));
        HUEVO_LANZADO = Registry.register(BuiltInRegistries.ENTITY_TYPE, id("huevo_lanzado"),
                EntityType.Builder.<HuevoLanzado>of(HuevoLanzado::new, MobCategory.MISC)
                        .sized(0.25f, 0.25f).clientTrackingRange(4).updateInterval(10).build("huevo_lanzado"));
        MUSICA = Registry.register(BuiltInRegistries.SOUND_EVENT, id("musica_sofideb"),
                SoundEvent.createVariableRangeEvent(id("musica_sofideb")));

        FabricDefaultAttributeRegistry.register(BERNI, Berni.atributos());
        FabricDefaultAttributeRegistry.register(SOFIDEB, Sofideb.atributos());

        ServerTickEvents.END_SERVER_TICK.register(Aventura::tick);
        ServerLifecycleEvents.SERVER_STOPPING.register(server -> Aventura.limpiar());
        ServerMessageEvents.ALLOW_CHAT_MESSAGE.register((message, sender, params) -> {
            Sofideb.responder(sender, message.signedContent());
            return true;
        });

        // Comandos de prueba (requieren trucos activados)
        CommandRegistrationCallback.EVENT.register((dispatcher, registry, env) -> dispatcher.register(
                Commands.literal("berni").requires(s -> s.hasPermission(2))
                        .then(Commands.literal("saltar").executes(c -> {
                            Aventura.saltarPreparacion(c.getSource().getServer());
                            c.getSource().sendSuccess(() -> Component.literal("Preparación saltada"), false);
                            return 1;
                        }))
                        .then(Commands.literal("aparecer").executes(c -> {
                            Aventura.aparecerBerni(c.getSource().getPlayerOrException());
                            return 1;
                        }))
                        .then(Commands.literal("mansion").executes(c -> {
                            Aventura.irAMansion(c.getSource().getPlayerOrException());
                            return 1;
                        }))));
    }
}
