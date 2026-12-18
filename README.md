# Chicken Nerf (UNOFFICIAL)

Minecraft 1.21.1, NeoForge 21.1.268, Java 21. This is an unofficial alpha port.

## Port notes and attribution

Chicken Nerf by Will (supersaiyansubtlety). Unofficial AI-assisted NeoForge adaptation of original 1.1.1 Fabric/Quilt release.
Original: https://www.curseforge.com/minecraft/mc-mods/chicken-nerf/files/5694050
Exact MIT source: https://gitlab.com/supersaiyansubtlety/chicken_nerf/-/tree/848e4ffe72ee4e9a7e97ae7a01b6eea014a6f667
The original MIT copyright notice is intact; see LICENSE. This is not an update to VioletMistCloudDrift's older Chicken Nerf Reforged.
Vanilla chickens stop laying eggs by timer. Feed them as usual to produce 1–3 eggs by default instead of immediately producing a live chick.
Thrown vanilla eggs use the original geometric draw rule, default mean 0.6 before truncation, with the actual projectile's RNG rather than a
shared level RNG. A single impact is capped at 256 hatchlings to keep extreme settings from having unbounded work; large requested means
can therefore be reduced. Native Common config points: minLaidEggs, maxLaidEggs (each 0–10, order normalized), averageChickensFromEgg (0.01–100).
Preserves genuine server/client boundaries, normal egg hit effects and consumption, native breeding cooldown/XP and non-chicken offspring.
Respect other mods' explicit replacement offspring/cancellation. No Better Animals Plus integration or settings import, no third-party assets/dependencies.

## AI assistance

AI tools assisted with the compatibility port and release documentation.
