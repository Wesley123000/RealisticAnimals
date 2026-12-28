import os
import random
from PIL import Image

OUT_PATH = "src/main/resources/assets/realisticanimals/textures/entity/realistic_cow.png"
os.makedirs(os.path.dirname(OUT_PATH), exist_ok=True)

img = Image.new("RGBA", (256, 256), (0, 0, 0, 0))
px = img.load()
rng = random.Random(42)

WHITE = (244, 242, 236, 255)
BLACK = (27, 27, 29, 255)
PINK = (229, 165, 173, 255)
NOSTRIL = (91, 56, 62, 255)
UDDER_PINK = (229, 181, 186, 255)
UDDER_SHADE = (209, 152, 160, 255)
TEAT_PINK = (201, 130, 141, 255)
EYE_DARK = (17, 17, 20, 255)
EYE_RIM = (44, 34, 30, 255)
HOOF_BLACK = (33, 32, 32, 255)
HOOF_RIM = (56, 54, 53, 255)
EAR_INNER = (58, 45, 46, 255)
TAIL_GRAY = (46, 46, 50, 255)


def jitter(color, amount=6):
    r, g, b, a = color
    d = rng.randint(-amount, amount)
    return (
        max(0, min(255, r + d)),
        max(0, min(255, g + d)),
        max(0, min(255, b + d)),
        a,
    )


def fill_rect(x, y, w, h, color, noise=5):
    for j in range(y, y + h):
        for i in range(x, x + w):
            px[i, j] = jitter(color, noise) if noise > 0 else color


def fill_box(u, v, w, h, d, color, noise=5):
    fill_rect(u + d, v, w, d, color, noise)              # Top (-Y)
    fill_rect(u + d + w, v, w, d, color, noise)          # Bottom (+Y)
    fill_rect(u, v + d, d, h, color, noise)              # Right (-X)
    fill_rect(u + d, v + d, w, h, color, noise)          # Front (-Z)
    fill_rect(u + d + w, v + d, d, h, color, noise)      # Left (+X)
    fill_rect(u + 2 * d + w, v + d, w, h, color, noise)  # Back (+Z)


def paint_pixels(ox, oy, coords, color, noise=4):
    for dx, dy in coords:
        px[ox + dx, oy + dy] = jitter(color, noise) if noise > 0 else color


# ===== BODY (0, 0) | 11x10x21 =====
fill_box(0, 0, 11, 10, 21, WHITE, noise=5)

# Right side (-X): ox=0, oy=21 (dx=0 is rump, dx=20 is chest)
right_patches = [
    # Rear hip oval patch
    (2, 2), (3, 2), (4, 2), (2, 3), (3, 3), (4, 3), (3, 4), (4, 4),
    # Large diagonal mid-rib/flank patch
    (9, 0), (10, 0), (11, 0), (12, 0),
    (8, 1), (9, 1), (10, 1), (11, 1), (12, 1), (13, 1),
    (8, 2), (9, 2), (10, 2), (11, 2), (12, 2), (13, 2),
    (7, 3), (8, 3), (9, 3), (10, 3), (11, 3), (12, 3),
    (7, 4), (8, 4), (9, 4), (10, 4), (11, 4),
    (6, 5), (7, 5), (8, 5), (9, 5), (10, 5),
    (7, 6), (8, 6), (9, 6),
    # Shoulder / lower neck patch
    (15, 1), (16, 1), (17, 1), (18, 1),
    (15, 2), (16, 2), (17, 2), (18, 2), (19, 2),
    (15, 3), (16, 3), (17, 3), (18, 3), (19, 3), (20, 3),
    (16, 4), (17, 4), (18, 4), (19, 4), (20, 4),
    (17, 5), (18, 5), (19, 5), (20, 5),
    (18, 6), (19, 6), (20, 6),
]
paint_pixels(0, 21, right_patches, BLACK)

# Left side (+X): ox=32, oy=21 (dx=0 is chest, dx=20 is rump)
left_patches = [
    # Front shoulder patch
    (0, 2), (1, 2), (2, 2), (3, 2), (4, 2),
    (0, 3), (1, 3), (2, 3), (3, 3), (4, 3), (5, 3),
    (0, 4), (1, 4), (2, 4), (3, 4), (4, 4),
    (1, 5), (2, 5), (3, 5),
    # Broad central saddle patch
    (8, 0), (9, 0), (10, 0), (11, 0), (12, 0),
    (7, 1), (8, 1), (9, 1), (10, 1), (11, 1), (12, 1), (13, 1),
    (8, 2), (9, 2), (10, 2), (11, 2), (12, 2), (13, 2), (14, 2),
    (8, 3), (9, 3), (10, 3), (11, 3), (12, 3), (13, 3),
    (9, 4), (10, 4), (11, 4), (12, 4),
    (10, 5), (11, 5),
    # Small rear hip patch
    (16, 2), (17, 2), (18, 2), (16, 3), (17, 3), (18, 3), (17, 4),
]
paint_pixels(32, 21, left_patches, BLACK)

# Top back (ox=21, oy=0, 11x21) — connects side saddle patches over spine
top_patches = [
    (0, 8), (1, 8), (2, 8), (3, 8),
    (0, 9), (1, 9), (2, 9), (3, 9), (4, 9),
    (0, 10), (1, 10), (2, 10), (3, 10), (4, 10),
    (1, 11), (2, 11), (3, 11), (4, 11),
    (7, 8), (8, 8), (9, 8), (10, 8),
    (6, 9), (7, 9), (8, 9), (9, 9), (10, 9),
    (7, 10), (8, 10), (9, 10), (10, 10),
    (8, 11), (9, 11), (10, 11),
]
paint_pixels(21, 0, top_patches, BLACK)

# Front chest (ox=21, oy=21, 11x10) — black shoulder wrap flanking white brisket
for y in range(2, 7):
    for x in (0, 1, 9, 10):
        px[21 + x, 21 + y] = jitter(BLACK, 4)

# ===== NECK (72, 0) | 7x7x6 =====
fill_box(72, 0, 7, 7, 6, WHITE, noise=5)
# Right side of neck (72..77, 6..12)
fill_rect(72, 8, 6, 4, BLACK, noise=4)
# Left side of neck (85..90, 6..12)
fill_rect(85, 8, 6, 4, BLACK, noise=4)
# Bottom throat (85..91, 0..5)
fill_rect(85, 0, 7, 6, BLACK, noise=4)
# Front neck edges framing white dewlap
fill_rect(78, 8, 2, 4, BLACK, noise=4)
fill_rect(83, 8, 2, 4, BLACK, noise=4)

# ===== HEAD (106, 0) | 6x6x5 =====
fill_box(106, 0, 6, 6, 5, BLACK, noise=4)
# White crown center strip on top (111..116, 0..4)
fill_rect(113, 0, 2, 5, WHITE, noise=4)
# Classic Holstein white blaze down front face (111..116, 5..10)
paint_pixels(111, 5, [
    (2, 0), (3, 0),
    (1, 1), (2, 1), (3, 1), (4, 1),
    (2, 2), (3, 2),
    (2, 3), (3, 3),
    (2, 4), (3, 4),
    (2, 5), (3, 5),
], WHITE, noise=4)
# Small white cheek touch near jaw edge
paint_pixels(106, 5, [(3, 5), (4, 5)], WHITE, noise=4)
paint_pixels(117, 5, [(0, 5), (1, 5)], WHITE, noise=4)

# ===== MUZZLE (136, 0) | 5x3x3 =====
fill_box(136, 0, 5, 3, 3, PINK, noise=5)
# Nostrils on front face (139..143, 3..5)
px[140, 4] = NOSTRIL
px[142, 4] = NOSTRIL

# ===== EARS (160, 0) & (174, 0) | 3x2x1 =====
fill_box(160, 0, 3, 2, 1, BLACK, noise=4)
px[162, 2] = EAR_INNER
fill_box(174, 0, 3, 2, 1, BLACK, noise=4)
px[176, 2] = EAR_INNER

# ===== EYES (190, 0) & (200, 0) | 1x1x1 =====
fill_box(190, 0, 1, 1, 1, EYE_DARK, noise=0)
px[191, 0] = EYE_RIM
fill_box(200, 0, 1, 1, 1, EYE_DARK, noise=0)
px[201, 0] = EYE_RIM

# ===== UDDER (72, 20) | 4x3x4 & TEATS (94, 20) | 1x1x1 =====
fill_box(72, 20, 4, 3, 4, UDDER_PINK, noise=4)
fill_rect(80, 20, 4, 4, UDDER_SHADE, noise=3)  # Slightly darker underside
fill_box(94, 20, 1, 1, 1, TEAT_PINK, noise=3)

# ===== TAIL: upperTail (106, 20), lowerTail shaft (116, 20), tuft (126, 20) =====
fill_box(106, 20, 1, 7, 1, WHITE, noise=4)
fill_box(116, 20, 1, 6, 1, WHITE, noise=4)
fill_box(126, 20, 2, 3, 2, BLACK, noise=5)
paint_pixels(126, 22, [(1, 0), (4, 1), (6, 2)], TAIL_GRAY, noise=4)

# ===== LEGS =====
# Upper legs (y=40): front 3x5x3, back 3x5x4
fill_box(0, 40, 3, 5, 3, WHITE, noise=4)   # Front Left Upper
fill_box(18, 40, 3, 5, 3, WHITE, noise=4)  # Front Right Upper
fill_box(36, 40, 3, 5, 4, WHITE, noise=4)  # Back Left Upper
fill_box(56, 40, 3, 5, 4, WHITE, noise=4)  # Back Right Upper

# Lower legs (y=56): 2x5x2
fill_box(0, 56, 2, 5, 2, WHITE, noise=4)   # Front Left Lower
fill_box(14, 56, 2, 5, 2, WHITE, noise=4)  # Front Right Lower
fill_box(28, 56, 2, 5, 2, WHITE, noise=4)  # Back Left Lower
fill_box(42, 56, 2, 5, 2, WHITE, noise=4)  # Back Right Lower
# Subtle Holstein black knee spot on Front Right Lower leg matching photo
paint_pixels(14, 58, [(1, 0), (2, 0), (3, 0), (2, 1)], BLACK, noise=3)

# Hooves (y=70): 2x2x3
for hoof_u in (0, 16, 32, 48):
    fill_box(hoof_u, 70, 2, 2, 3, HOOF_BLACK, noise=3)
    # Subtle lighter coronet band along upper rim
    fill_rect(hoof_u, 73, 10, 1, HOOF_RIM, noise=2)

img.save(OUT_PATH)
print(f"Generated {OUT_PATH} ({img.size[0]}x{img.size[1]})")
