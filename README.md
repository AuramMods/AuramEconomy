# AuramEconomy

AuramEconomy owns EMC valuation, recipe capture, the ProjectE mapper, machine thermals, Jade integration and price sync.

Install `AuramEconomy-1.0.0.jar` on both sides with AuramCore 1.0.433 or later and AuramAtmos 1.x. Older releases of Core already include this functionality. Core passes its existing server config builder to `EconomyConfig.define` so the `projecte` settings stay in `auram-server.toml`. The initial spec supplies defaults during early class loading. Keep `auram:emc_economy`, `config/auram/emc` and `AuramEconomyMapper` unchanged. See [EMC economy](docs/EMC_ECONOMY.md) for fixtures and reports. Equivalence progression and procedural recipe substitutions are separate.

Build for Minecraft 1.20.1 and Forge 47.4.10 with Java 17 and `./gradlew clean build --no-daemon`. Publish the reobfuscated `AuramEconomy-<version>.jar` from `build/libs`, not a development or slim jar. Set `mod_version` in `gradle.properties` for later releases.
