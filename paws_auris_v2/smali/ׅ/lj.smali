.class public abstract Lׅ/lj;
.super Landroid/widget/FrameLayout;
.source "_"


# static fields
.field public static final H:[I


# instance fields
.field public final A:Z

.field public final B:Z

.field public final K:Lׅ/g7;

.field public final x:Landroid/graphics/Rect;

.field public final y:Landroid/graphics/Rect;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const v0, 0x1010031

    .line 2
    .line 3
    .line 4
    filled-new-array {v0}, [I

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sput-object v0, Lׅ/lj;->H:[I

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 10

    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/Rect;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/lj;->x:Landroid/graphics/Rect;

    .line 10
    .line 11
    new-instance v1, Landroid/graphics/Rect;

    .line 12
    .line 13
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lׅ/lj;->y:Landroid/graphics/Rect;

    .line 17
    .line 18
    new-instance v1, Lׅ/g7;

    .line 19
    .line 20
    invoke-direct {v1, p0}, Lׅ/g7;-><init>(Lׅ/lj;)V

    .line 21
    .line 22
    .line 23
    iput-object v1, p0, Lׅ/lj;->K:Lׅ/g7;

    .line 24
    .line 25
    sget-object v2, Lׅ/g91;->В:[I

    .line 26
    .line 27
    const v3, 0x7f0e074c

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, p2, v2, p3, v3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const/4 p2, 0x2

    .line 35
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 36
    .line 37
    .line 38
    move-result p3

    .line 39
    const/4 v2, 0x3

    .line 40
    const/4 v3, 0x0

    .line 41
    if-eqz p3, :cond_0

    .line 42
    .line 43
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    move-result-object p3

    .line 52
    sget-object v4, Lׅ/lj;->H:[I

    .line 53
    .line 54
    invoke-virtual {p3, v4}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 55
    .line 56
    .line 57
    move-result-object p3

    .line 58
    invoke-virtual {p3, v3, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    invoke-virtual {p3}, Landroid/content/res/TypedArray;->recycle()V

    .line 63
    .line 64
    .line 65
    new-array p3, v2, [F

    .line 66
    .line 67
    invoke-static {v4, p3}, Landroid/graphics/Color;->colorToHSV(I[F)V

    .line 68
    .line 69
    .line 70
    aget p2, p3, p2

    .line 71
    .line 72
    const/high16 p3, 0x3f000000    # 0.5f

    .line 73
    .line 74
    cmpl-float p2, p2, p3

    .line 75
    .line 76
    if-lez p2, :cond_1

    .line 77
    .line 78
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    const p3, 0x7f0a002e

    .line 83
    .line 84
    .line 85
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getColor(I)I

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    goto :goto_0

    .line 90
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    const p3, 0x7f0a002d

    .line 95
    .line 96
    .line 97
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getColor(I)I

    .line 98
    .line 99
    .line 100
    move-result p2

    .line 101
    :goto_0
    invoke-static {p2}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    :goto_1
    const/4 p3, 0x0

    .line 106
    invoke-virtual {p1, v2, p3}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    const/4 v4, 0x4

    .line 111
    invoke-virtual {p1, v4, p3}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    const/4 v5, 0x5

    .line 116
    invoke-virtual {p1, v5, p3}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 117
    .line 118
    .line 119
    move-result p3

    .line 120
    const/4 v5, 0x7

    .line 121
    invoke-virtual {p1, v5, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    iput-boolean v5, p0, Lׅ/lj;->B:Z

    .line 126
    .line 127
    const/4 v6, 0x6

    .line 128
    const/4 v7, 0x1

    .line 129
    invoke-virtual {p1, v6, v7}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 130
    .line 131
    .line 132
    move-result v6

    .line 133
    iput-boolean v6, p0, Lׅ/lj;->A:Z

    .line 134
    .line 135
    const/16 v8, 0x8

    .line 136
    .line 137
    invoke-virtual {p1, v8, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 138
    .line 139
    .line 140
    move-result v8

    .line 141
    const/16 v9, 0xa

    .line 142
    .line 143
    invoke-virtual {p1, v9, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 144
    .line 145
    .line 146
    move-result v9

    .line 147
    iput v9, v0, Landroid/graphics/Rect;->left:I

    .line 148
    .line 149
    const/16 v9, 0xc

    .line 150
    .line 151
    invoke-virtual {p1, v9, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 152
    .line 153
    .line 154
    move-result v9

    .line 155
    iput v9, v0, Landroid/graphics/Rect;->top:I

    .line 156
    .line 157
    const/16 v9, 0xb

    .line 158
    .line 159
    invoke-virtual {p1, v9, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 160
    .line 161
    .line 162
    move-result v9

    .line 163
    iput v9, v0, Landroid/graphics/Rect;->right:I

    .line 164
    .line 165
    const/16 v9, 0x9

    .line 166
    .line 167
    invoke-virtual {p1, v9, v8}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 168
    .line 169
    .line 170
    move-result v8

    .line 171
    iput v8, v0, Landroid/graphics/Rect;->bottom:I

    .line 172
    .line 173
    cmpl-float v0, v4, p3

    .line 174
    .line 175
    if-lez v0, :cond_2

    .line 176
    .line 177
    move p3, v4

    .line 178
    :cond_2
    invoke-virtual {p1, v3, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 179
    .line 180
    .line 181
    invoke-virtual {p1, v7, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 182
    .line 183
    .line 184
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 185
    .line 186
    .line 187
    new-instance p1, Lׅ/lj1;

    .line 188
    .line 189
    invoke-direct {p1, p2, v2}, Lׅ/lj1;-><init>(Landroid/content/res/ColorStateList;F)V

    .line 190
    .line 191
    .line 192
    iput-object p1, v1, Lׅ/g7;->A:Ljava/lang/Object;

    .line 193
    .line 194
    invoke-virtual {p0, p1}, Landroid/view/View;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {p0, v7}, Landroid/view/View;->setClipToOutline(Z)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {p0, v4}, Landroid/view/View;->setElevation(F)V

    .line 201
    .line 202
    .line 203
    iget-object p1, v1, Lׅ/g7;->A:Ljava/lang/Object;

    .line 204
    .line 205
    check-cast p1, Landroid/graphics/drawable/Drawable;

    .line 206
    .line 207
    check-cast p1, Lׅ/lj1;

    .line 208
    .line 209
    iget p2, p1, Lׅ/lj1;->х:F

    .line 210
    .line 211
    cmpl-float p2, p3, p2

    .line 212
    .line 213
    if-nez p2, :cond_3

    .line 214
    .line 215
    iget-boolean p2, p1, Lׅ/lj1;->Х:Z

    .line 216
    .line 217
    if-ne p2, v5, :cond_3

    .line 218
    .line 219
    iget-boolean p2, p1, Lׅ/lj1;->X:Z

    .line 220
    .line 221
    if-ne p2, v6, :cond_3

    .line 222
    .line 223
    goto :goto_2

    .line 224
    :cond_3
    iput p3, p1, Lׅ/lj1;->х:F

    .line 225
    .line 226
    iput-boolean v5, p1, Lׅ/lj1;->Х:Z

    .line 227
    .line 228
    iput-boolean v6, p1, Lׅ/lj1;->X:Z

    .line 229
    .line 230
    const/4 p2, 0x0

    .line 231
    invoke-virtual {p1, p2}, Lׅ/lj1;->B(Landroid/graphics/Rect;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 235
    .line 236
    .line 237
    :goto_2
    if-nez v5, :cond_4

    .line 238
    .line 239
    invoke-virtual {v1, v3, v3, v3, v3}, Lׅ/g7;->h(IIII)V

    .line 240
    .line 241
    .line 242
    return-void

    .line 243
    :cond_4
    iget-object p1, v1, Lׅ/g7;->A:Ljava/lang/Object;

    .line 244
    .line 245
    check-cast p1, Landroid/graphics/drawable/Drawable;

    .line 246
    .line 247
    check-cast p1, Lׅ/lj1;

    .line 248
    .line 249
    iget p2, p1, Lׅ/lj1;->х:F

    .line 250
    .line 251
    iget p1, p1, Lׅ/lj1;->В:F

    .line 252
    .line 253
    invoke-static {p2, p1, v6}, Lׅ/mj1;->В(FFZ)F

    .line 254
    .line 255
    .line 256
    move-result p3

    .line 257
    float-to-double v2, p3

    .line 258
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 259
    .line 260
    .line 261
    move-result-wide v2

    .line 262
    double-to-int p3, v2

    .line 263
    invoke-static {p2, p1, v6}, Lׅ/mj1;->B(FFZ)F

    .line 264
    .line 265
    .line 266
    move-result p1

    .line 267
    float-to-double p1, p1

    .line 268
    invoke-static {p1, p2}, Ljava/lang/Math;->ceil(D)D

    .line 269
    .line 270
    .line 271
    move-result-wide p1

    .line 272
    double-to-int p1, p1

    .line 273
    invoke-virtual {v1, p3, p1, p3, p1}, Lׅ/g7;->h(IIII)V

    .line 274
    .line 275
    .line 276
    return-void
.end method

.method public static synthetic B(Lׅ/lj;IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/FrameLayout;->setPadding(IIII)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onMeasure(II)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->onMeasure(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final setPadding(IIII)V
    .locals 0

    .line 1
    return-void
.end method

.method public final setPaddingRelative(IIII)V
    .locals 0

    .line 1
    return-void
.end method
