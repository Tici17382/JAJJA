package cl.bernimod;

import net.minecraft.util.Unit;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.level.Level;

/** Hereda del Warden: oscuridad, olfato, vibraciones, golpes y estallido sónico. */
public class Berni extends Warden {
    public Berni(EntityType<? extends Berni> tipo, Level nivel) {
        super(tipo, nivel);
    }

    public static AttributeSupplier.Builder atributos() {
        return Warden.createAttributes()
                .add(Attributes.MAX_HEALTH, 90.0)   // 45 corazones
                .add(Attributes.ARMOR, 0.0);
    }

    @Override
    protected void customServerAiStep() {
        // Nunca se entierra
        getBrain().setMemoryWithExpiry(MemoryModuleType.DIG_COOLDOWN, Unit.INSTANCE, 1200L);
        super.customServerAiStep();
    }

    @Override
    public void tick() {
        super.tick();
        // Si fue reemplazado por el cuarto BERNI, desaparece (aunque estuviera lejos)
        if (level() instanceof net.minecraft.server.level.ServerLevel mundo && tickCount % 20 == 0
                && !Datos.de(mundo).bernis.contains(getUUID())) {
            discard();
        }
    }

    @Override
    public void die(DamageSource fuente) {
        super.die(fuente);
        if (level() instanceof net.minecraft.server.level.ServerLevel mundo) {
            Datos d = Datos.de(mundo);
            d.bernis.remove(getUUID());
            d.setDirty();
        }
    }

    @Override
    public boolean canTargetEntity(Entity objetivo) {
        if (objetivo instanceof Berni || objetivo instanceof Sofideb) return false;
        return super.canTargetEntity(objetivo);
    }

    @Override
    public boolean removeWhenFarAway(double distancia) {
        return false;
    }
}
