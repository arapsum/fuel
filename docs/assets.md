# Asset provenance

Food photos were generated specifically for Fuel with the built-in `image_gen.imagegen` tool, with opaque backgrounds. Prompts are also embedded as PNG metadata.

| Asset | Use | Prompt |
| --- | --- | --- |
| `app/src/main/res/drawable-nodpi/chicken_bowl.png` | Food-detail hero and lunch thumbnail | [Chicken bowl](prompts/chicken_bowl.txt) |
| `app/src/main/res/drawable-nodpi/overnight_oats.png` | Breakfast thumbnail and food detail | [Overnight oats](prompts/overnight_oats.txt) |
| `app/src/main/res/drawable-nodpi/greek_yogurt.png` | Breakfast thumbnail and food detail | [Greek yogurt](prompts/greek_yogurt.txt) |

Font: `app/src/main/res/font/manrope.ttf`, from the Google Fonts Manrope package, reused from the existing Verdant project. License: `docs/Manrope-OFL.txt`. Actual variable-font weights 400–800 are used.

The reference is the nutrition UI image supplied in the conversation. Images are newly generated assets; UI screens are native Compose code.
