hotfix: fixes a mixin crash

# Changelog

This release ports Farmer's Delight v1.3.5 from NeoForge. In parity with that, this release will also only be released for 1.21.1 and above. Ports to 26.1, 26.3, and 26.4 will follow shortly..

## 1.3.5

### Additions
- Block/item tags: 
    - `farmersdelight:stoves` - The block tag is used for a few features similar to campfires;

### Updates
- Rope Fences and Fence Gates are now tagged as `minecraft:fences` and `minecraft:fence_gates` respectively;
- Added information recipes to EMI, based on the existing JEI ones (thanks, Cassian!);
- Canvas Rugs now display a correct block break overlay, instead of hiding it (thanks, JerryLu086!);
- Tomatoes can now spread a bone meal boost to other vines above and below them when mature (thanks, JerryLu086!);
- Handheld skillet changes (thanks, JerryLu086!):
  - Now renders with an enchantment glint on the player model;
  - Now renders the food on the item icon again;

### Fixes
- Fixed Villagers not being able to compost seeds from this mod;
- Fixed Cooking Pot not counting craft statistics when serving meals from the output slot;
- Fixed Wild Rice spawning in beaches (hopefully);
- Fixed Wild Tomatoes spawning in Mushroom Fields, and possibly other biomes they shouldn't be in;
- Fixed Tomatoes growing beyond 3 blocks and wasting bone meal under some conditions (thanks, JerryLu086!);
- Fixed Stoves being unaffected by splash water and modded firestarters (thanks, JerryLu086!);

### Translations
- Added:
  - ry_ua (thanks, mykhailolyzhechko!);
- Updated:
  - de_de (thanks, Bricky33!);
  - es_mx (thanks, cerealconjugo!);
  - fr_fr (thanks, squeletoon27!);
  - id_id (thanks, Kayyz1603!);
  - tr_tr (thanks, aleimoon!);
  - uk_ua (thanks, hikarosato);
