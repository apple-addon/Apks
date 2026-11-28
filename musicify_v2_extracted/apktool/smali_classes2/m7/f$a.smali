.class public final Lm7/f$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm7/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static varargs a(ZII[Landroid/widget/ImageView;)V
    .locals 1

    .line 1
    invoke-static {p1, p2, p0}, Lcom/apple/android/music/utils/F;->a(IIZ)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p0}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string p1, "valueOf(...)"

    .line 10
    .line 11
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    array-length p1, p3

    .line 15
    const/4 p2, 0x0

    .line 16
    :goto_0
    if-ge p2, p1, :cond_0

    .line 17
    .line 18
    aget-object v0, p3, p2

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 p2, p2, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-void
.end method

.method public static varargs b(Landroid/content/res/ColorStateList;[Landroid/widget/ImageView;)V
    .locals 3

    .line 1
    const-string v0, "tintList"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "views"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    array-length v0, p1

    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    if-ge v1, v0, :cond_0

    .line 14
    .line 15
    aget-object v2, p1, v1

    .line 16
    .line 17
    invoke-virtual {v2, p0}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 18
    .line 19
    .line 20
    add-int/lit8 v1, v1, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public static c(Landroid/content/Context;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;)Lm7/f;
    .locals 7

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    :goto_0
    move v2, p0

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    const p1, 0x7f060031

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1}, Landroid/content/Context;->getColor(I)I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    goto :goto_0

    .line 17
    :goto_1
    sget-object p0, Lm7/c;->g:Lm7/c$a;

    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    invoke-static {v2, p2}, Lm7/c$a;->b(ILcom/apple/android/music/mediaapi/models/internals/Artwork;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    new-instance p0, Lcom/apple/android/music/utils/F$e;

    .line 27
    .line 28
    invoke-static {v2}, Landroid/graphics/Color;->red(I)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    invoke-static {v2}, Landroid/graphics/Color;->green(I)I

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    invoke-static {v2}, Landroid/graphics/Color;->blue(I)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/utils/F$e;-><init>(III)V

    .line 41
    .line 42
    .line 43
    sget-object p1, Lcom/apple/android/music/utils/F;->a:Lcom/apple/android/music/utils/F;

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    invoke-static {p0}, Lcom/apple/android/music/utils/F;->m(Lcom/apple/android/music/utils/F$e;)Lcom/apple/android/music/utils/F$d;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-static {p0}, Lcom/apple/android/music/utils/F$d;->a(Lcom/apple/android/music/utils/F$d;)Lcom/apple/android/music/utils/F$d;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iget p0, p0, Lcom/apple/android/music/utils/F$d;->b:F

    .line 57
    .line 58
    const p2, 0x3e051eb8    # 0.13f

    .line 59
    .line 60
    .line 61
    cmpl-float p0, p0, p2

    .line 62
    .line 63
    const/4 p2, 0x1

    .line 64
    if-lez p0, :cond_1

    .line 65
    .line 66
    iget p0, p1, Lcom/apple/android/music/utils/F$d;->a:F

    .line 67
    .line 68
    int-to-float v0, p2

    .line 69
    const v3, 0x3de147ae    # 0.11f

    .line 70
    .line 71
    .line 72
    mul-float/2addr v3, p0

    .line 73
    add-float/2addr v3, v0

    .line 74
    div-float/2addr p0, v3

    .line 75
    iput p0, p1, Lcom/apple/android/music/utils/F$d;->a:F

    .line 76
    .line 77
    iget p0, p1, Lcom/apple/android/music/utils/F$d;->b:F

    .line 78
    .line 79
    const v3, 0x3f666666    # 0.9f

    .line 80
    .line 81
    .line 82
    mul-float/2addr v3, p0

    .line 83
    add-float/2addr v3, v0

    .line 84
    div-float/2addr p0, v3

    .line 85
    iput p0, p1, Lcom/apple/android/music/utils/F$d;->b:F

    .line 86
    .line 87
    :cond_1
    iget p0, p1, Lcom/apple/android/music/utils/F$d;->a:F

    .line 88
    .line 89
    const v0, 0x3e3851ec    # 0.18f

    .line 90
    .line 91
    .line 92
    cmpg-float p0, p0, v0

    .line 93
    .line 94
    if-gez p0, :cond_2

    .line 95
    .line 96
    iput v0, p1, Lcom/apple/android/music/utils/F$d;->a:F

    .line 97
    .line 98
    :cond_2
    invoke-static {p1}, Lcom/apple/android/music/utils/F;->k(Lcom/apple/android/music/utils/F$d;)Lcom/apple/android/music/utils/F$e;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    iget p1, p0, Lcom/apple/android/music/utils/F$e;->c:I

    .line 103
    .line 104
    iget v3, p0, Lcom/apple/android/music/utils/F$e;->a:I

    .line 105
    .line 106
    iget p0, p0, Lcom/apple/android/music/utils/F$e;->b:I

    .line 107
    .line 108
    invoke-static {v3, p0, p1}, Landroid/graphics/Color;->rgb(III)I

    .line 109
    .line 110
    .line 111
    move-result p0

    .line 112
    invoke-static {p0}, Lcom/apple/android/music/utils/F;->b(I)F

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    const v3, 0x3e19999a    # 0.15f

    .line 117
    .line 118
    .line 119
    cmpl-float v3, p1, v3

    .line 120
    .line 121
    const/high16 v4, -0x1000000

    .line 122
    .line 123
    if-lez v3, :cond_3

    .line 124
    .line 125
    if-eqz v1, :cond_3

    .line 126
    .line 127
    const/high16 v3, 0x3e800000    # 0.25f

    .line 128
    .line 129
    mul-float/2addr p1, v3

    .line 130
    invoke-static {p1, p0, v4}, Lcom/apple/android/music/utils/F;->l(FII)I

    .line 131
    .line 132
    .line 133
    move-result p0

    .line 134
    :cond_3
    move v3, p0

    .line 135
    new-instance p0, Lcom/apple/android/music/utils/F$e;

    .line 136
    .line 137
    invoke-static {v2}, Landroid/graphics/Color;->red(I)I

    .line 138
    .line 139
    .line 140
    move-result p1

    .line 141
    invoke-static {v2}, Landroid/graphics/Color;->green(I)I

    .line 142
    .line 143
    .line 144
    move-result v5

    .line 145
    invoke-static {v2}, Landroid/graphics/Color;->blue(I)I

    .line 146
    .line 147
    .line 148
    move-result v6

    .line 149
    invoke-direct {p0, p1, v5, v6}, Lcom/apple/android/music/utils/F$e;-><init>(III)V

    .line 150
    .line 151
    .line 152
    invoke-static {p0}, Lcom/apple/android/music/utils/F;->m(Lcom/apple/android/music/utils/F$e;)Lcom/apple/android/music/utils/F$d;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    invoke-static {p0}, Lcom/apple/android/music/utils/F$d;->a(Lcom/apple/android/music/utils/F$d;)Lcom/apple/android/music/utils/F$d;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    iget p1, p0, Lcom/apple/android/music/utils/F$d;->a:F

    .line 161
    .line 162
    cmpg-float p1, p1, v0

    .line 163
    .line 164
    if-gez p1, :cond_4

    .line 165
    .line 166
    iput v0, p0, Lcom/apple/android/music/utils/F$d;->a:F

    .line 167
    .line 168
    :cond_4
    iget p1, p0, Lcom/apple/android/music/utils/F$d;->a:F

    .line 169
    .line 170
    const v0, 0x3e99999a    # 0.3f

    .line 171
    .line 172
    .line 173
    invoke-static {p1, v0}, Ljava/lang/Math;->min(FF)F

    .line 174
    .line 175
    .line 176
    move-result p1

    .line 177
    iput p1, p0, Lcom/apple/android/music/utils/F$d;->a:F

    .line 178
    .line 179
    iget p1, p0, Lcom/apple/android/music/utils/F$d;->b:F

    .line 180
    .line 181
    const/high16 v0, 0x3e000000    # 0.125f

    .line 182
    .line 183
    invoke-static {p1, v0}, Ljava/lang/Math;->min(FF)F

    .line 184
    .line 185
    .line 186
    move-result p1

    .line 187
    iput p1, p0, Lcom/apple/android/music/utils/F$d;->b:F

    .line 188
    .line 189
    invoke-static {p0}, Lcom/apple/android/music/utils/F;->k(Lcom/apple/android/music/utils/F$d;)Lcom/apple/android/music/utils/F$e;

    .line 190
    .line 191
    .line 192
    move-result-object p0

    .line 193
    iget p1, p0, Lcom/apple/android/music/utils/F$e;->c:I

    .line 194
    .line 195
    iget v0, p0, Lcom/apple/android/music/utils/F$e;->a:I

    .line 196
    .line 197
    iget p0, p0, Lcom/apple/android/music/utils/F$e;->b:I

    .line 198
    .line 199
    invoke-static {v0, p0, p1}, Landroid/graphics/Color;->rgb(III)I

    .line 200
    .line 201
    .line 202
    move-result p0

    .line 203
    if-eqz v1, :cond_5

    .line 204
    .line 205
    const/4 v4, -0x1

    .line 206
    :cond_5
    new-instance p1, Lcom/apple/android/music/utils/F$e;

    .line 207
    .line 208
    invoke-static {v2}, Landroid/graphics/Color;->red(I)I

    .line 209
    .line 210
    .line 211
    move-result v0

    .line 212
    invoke-static {v2}, Landroid/graphics/Color;->green(I)I

    .line 213
    .line 214
    .line 215
    move-result v5

    .line 216
    invoke-static {v2}, Landroid/graphics/Color;->blue(I)I

    .line 217
    .line 218
    .line 219
    move-result v6

    .line 220
    invoke-direct {p1, v0, v5, v6}, Lcom/apple/android/music/utils/F$e;-><init>(III)V

    .line 221
    .line 222
    .line 223
    invoke-static {p1}, Lcom/apple/android/music/utils/F;->m(Lcom/apple/android/music/utils/F$e;)Lcom/apple/android/music/utils/F$d;

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    iget p1, p1, Lcom/apple/android/music/utils/F$d;->a:F

    .line 228
    .line 229
    new-instance v0, Lui/a;

    .line 230
    .line 231
    const v5, 0x3ca3d70a    # 0.02f

    .line 232
    .line 233
    .line 234
    const v6, 0x3db851ec    # 0.09f

    .line 235
    .line 236
    .line 237
    invoke-direct {v0, v5, v6}, Lui/a;-><init>(FF)V

    .line 238
    .line 239
    .line 240
    sget-object v5, Lm7/i$c;->a:Lm7/i$c;

    .line 241
    .line 242
    invoke-static {p1, v0, v5, p2}, Lcom/apple/android/music/library3/librarypin/p;->l(FLui/a;Lm7/i;Z)F

    .line 243
    .line 244
    .line 245
    move-result p1

    .line 246
    if-nez v1, :cond_6

    .line 247
    .line 248
    const p2, 0x3d8f5c29    # 0.07f

    .line 249
    .line 250
    .line 251
    sub-float/2addr p1, p2

    .line 252
    const/4 p2, 0x0

    .line 253
    invoke-static {p2, p1}, Ljava/lang/Math;->max(FF)F

    .line 254
    .line 255
    .line 256
    move-result p1

    .line 257
    :cond_6
    invoke-static {p1, v4}, Lcom/apple/android/music/utils/F;->e(FI)I

    .line 258
    .line 259
    .line 260
    move-result v5

    .line 261
    invoke-static {v2}, Lcom/apple/android/music/utils/F;->b(I)F

    .line 262
    .line 263
    .line 264
    new-instance v0, Lm7/f;

    .line 265
    .line 266
    move v4, p0

    .line 267
    invoke-direct/range {v0 .. v5}, Lm7/f;-><init>(ZIIII)V

    .line 268
    .line 269
    .line 270
    return-object v0
.end method

.method public static d()Lm7/f;
    .locals 8

    .line 1
    invoke-static {}, Lcom/apple/android/music/U;->a()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f060031

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/Context;->getColor(I)I

    .line 9
    .line 10
    .line 11
    move-result v4

    .line 12
    sget-object v0, Lm7/c;->g:Lm7/c$a;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-static {v4, v0}, Lm7/c$a;->b(ILcom/apple/android/music/mediaapi/models/internals/Artwork;)Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    new-instance v2, Lm7/f;

    .line 23
    .line 24
    const/4 v7, 0x0

    .line 25
    move v5, v4

    .line 26
    move v6, v4

    .line 27
    invoke-direct/range {v2 .. v7}, Lm7/f;-><init>(ZIIII)V

    .line 28
    .line 29
    .line 30
    return-object v2
.end method
