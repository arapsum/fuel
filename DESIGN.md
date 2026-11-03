---
name: Fuel
description: Native dark nutrition UI following the supplied reference.
colors:
  background: "#030908"
  surface: "#0A1214"
  raised: "#101A1D"
  green-surface: "#071A11"
  green: "#75FF63"
  green-dim: "#183E25"
  text: "#F5F7F6"
  muted: "#A4B2B7"
  faint: "#788A92"
  border: "#26342F"
  track: "#202D32"
  protein: "#FF5E7D"
  carbs: "#FFBE32"
  fat: "#429BFF"
  fibre: "#59EE6B"
  orange: "#FF9B3E"
  purple: "#A98AFF"
typography:
  display-large: { fontFamily: Manrope, fontSize: 42sp, lineHeight: 49sp, fontWeight: 800 }
  display-medium: { fontFamily: Manrope, fontSize: 36sp, lineHeight: 43sp, fontWeight: 800 }
  display-small: { fontFamily: Manrope, fontSize: 32sp, lineHeight: 39sp, fontWeight: 700 }
  headline-large: { fontFamily: Manrope, fontSize: 28sp, lineHeight: 35sp, fontWeight: 700 }
  headline-medium: { fontFamily: Manrope, fontSize: 25sp, lineHeight: 32sp, fontWeight: 700 }
  headline-small: { fontFamily: Manrope, fontSize: 22sp, lineHeight: 29sp, fontWeight: 700 }
  title-large: { fontFamily: Manrope, fontSize: 20sp, lineHeight: 27sp, fontWeight: 700 }
  title-medium: { fontFamily: Manrope, fontSize: 17sp, lineHeight: 24sp, fontWeight: 700 }
  title-small: { fontFamily: Manrope, fontSize: 14sp, lineHeight: 21sp, fontWeight: 600 }
  body-large: { fontFamily: Manrope, fontSize: 14sp, lineHeight: 22sp, fontWeight: 500 }
  body-medium: { fontFamily: Manrope, fontSize: 12sp, lineHeight: 19sp, fontWeight: 500 }
  body-small: { fontFamily: Manrope, fontSize: 10sp, lineHeight: 16sp, fontWeight: 500 }
  label-large: { fontFamily: Manrope, fontSize: 14sp, lineHeight: 21sp, fontWeight: 700 }
  label-medium: { fontFamily: Manrope, fontSize: 11sp, lineHeight: 18sp, fontWeight: 600 }
  label-small: { fontFamily: Manrope, fontSize: 9sp, lineHeight: 15sp, fontWeight: 600 }
rounded: { small: 12dp, medium: 18dp, large: 22dp, extra-large: 28dp, pill: 100% }
spacing: { tight: 8dp, row: 12dp, section: 16dp, screen: 18dp }
components:
  button-primary: { backgroundColor: "{colors.green}", textColor: "{colors.background}", rounded: "{rounded.pill}", height: 54dp }
  input: { backgroundColor: "{colors.surface}", textColor: "{colors.text}", rounded: "{rounded.medium}" }
  navigation: { backgroundColor: "{colors.surface}", textColor: "{colors.green}", rounded: "{rounded.pill}", height: 74dp }
  day-tab: { backgroundColor: "{colors.green-dim}", textColor: "{colors.green}", rounded: "{rounded.pill}", height: 48dp }
  nutrition-card: { backgroundColor: "{colors.surface}", textColor: "{colors.text}", rounded: "{rounded.large}" }
---

## Overview
**Creative North Star: "Good food. Good energy."**
Follow the user's reference: near-black ground, luminous green actions, outlined cards, colorful nutrients, and warm food photography. Build entirely in Jetpack Compose with illustrative data.

## Colors
Green identifies actions, selection, fibre, and calorie progress. Protein is pink, carbs amber, and fat blue. Use shared FuelColors and Material roles. Foreground tokens meet contrast on the dark surfaces; avoid decorative glows and dynamic-color overrides.

## Typography
Theme.kt is authoritative. Bundle Manrope with actual variable weights 400–800; use 500 body, 600 labels, and 700–800 prominent values and headings. Shared tracking is −0.25sp. The stronger weights preserve the user's earlier preference.

## Layout
Dashboard and diary use 18dp side margins; details and secondary screens use 20dp. The bottom navigation surface is 74dp high with a central 54dp camera action. At 700dp, use a rail and center content within 540dp. Respect status, navigation, and keyboard insets. Scroll each destination and retain its state when returning from details or another tab.

## Elevation & Depth
Use one subtle 1dp outline per card and the near-black surface hierarchy. Avoid additional drop shadows; the camera action has zero elevation. The hero's dark overlay keeps controls legible over the photograph.

## Shapes
Use 12/18/22/28dp corners, pill controls, circular icon backgrounds, and rounded photo thumbnails. Preserve the reference's outlined nested macro tiles inside the main calorie panel.

## Components
Reuse FuelCard, MacroBar, QuantityControl, FoodPhoto, NutritionRing, and GreenButton. Keep colorful macro bars consistent across screens. Day and navigation tabs expose selection. A logged food carries its actual meal group; logging it in another group must not change the original group. Food photos are bundled assets with embedded generation provenance.

## Do's and Don'ts
Preserve the reference and Android Back behavior. Keep sample nutrition clearly described in About/Profile and docs. Do not claim demo scan/voice flows use real recognition. The source review's six findings were resolved. The two instrumented tests passed on the Samsung SM_G990E at font scales 0.9 and 1.3; all six reference-screen captures received a ship verdict for that phone scope. See docs/testing.md for evidence and coverage.
