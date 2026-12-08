# BetterVillagerTrades icon

## The icon

`docs/icon/icon.png` is the current icon. Its SHA-256 is `8ff7bda71439ddb312a827510d956a6490379de762e0f3a1b59af5d718b0d965`.

## Making the icon

The icon is deterministic Pillow pixel art. Its regeneration reads only render.py and the textures in sources/ that it loads. The committed output scene or metadata is kept when the render writes one. Files for rejected candidates, earlier icons, capture harnesses, verification runs and duplicate round-3 copies were removed because this render does not read them.

## Regenerating

```sh
cd docs/icon/provenance && python3 render.py
```

Compare the regenerated pixels with the committed icon. Blender renders in this repository were run headless on CPU.
