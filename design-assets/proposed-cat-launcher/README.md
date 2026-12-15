# RYMUSIX — Cat launcher redesign comparison

This branch stages the proposed cat-sketch launcher redesign for review. It does **not** replace runtime resources yet.

## Before / after

| Area | Current `main` | Proposed direction |
|---|---|---|
| Launcher artwork | RYMUSIX play/flame/headphone glyph | User-provided graphite cat mascot |
| Adaptive icon | Existing vector foreground/inset | Transparent cat artwork centered inside Android safe zone |
| Legacy launcher | Existing density-specific WebP/PNG artwork | Density-specific PNG/WebP generated from the same master |
| Monochrome icon | Existing monochrome vector | Monochrome cat silhouette (requires a separately prepared mask) |
| Splash animation | Existing animated-vector sequence | Keep current animation until a cat-specific animation is designed |

## Proposed asset layout

The prepared asset pack contains:
- `rymusix_cat_master_1024.png`
- `mipmap-mdpi/ic_launcher_fg_rymusix.png`, `ic_launcher.webp`, `ic_launcher_round.webp`, `ic_launcher_static.png`
- Equivalent files for `hdpi`, `xhdpi`, `xxhdpi`, and `xxxhdpi`

## Review notes

- The sketch's pencil texture and transparent background are preserved.
- The image is scaled to fit the launcher safe area; no crop should cut off the ears or shoulders.
- Existing background color and adaptive-icon XML are retained for the first comparison pass.
- The original artwork remains available in `design-assets/original/`.
- The animated splash resource is intentionally unchanged in this pass.

## Integration status

**Review staging only.** Runtime launcher resources have not been replaced on this branch yet. The generated binary package is available in the ChatGPT conversation as `rymusix_cat_launcher_assets.zip`; attach/copy its contents into this branch for a complete visual PR before merging.
