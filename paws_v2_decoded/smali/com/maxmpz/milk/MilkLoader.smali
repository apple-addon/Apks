.class public final Lcom/maxmpz/milk/MilkLoader;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:I

.field public final B:Landroid/content/Context;

.field public final C:Landroid/graphics/Matrix;

.field public H:Ljava/lang/String;

.field public K:I

.field public final O:Landroid/graphics/Paint;

.field public P:[Lׅ/i0;

.field public final X:F

.field public final c:Landroid/graphics/RectF;

.field public o:I

.field public p:Landroid/graphics/Bitmap;

.field public final x:F

.field public y:F

.field public final А:Landroid/content/pm/PackageManager;

.field public В:J

.field public К:I

.field public Н:I

.field public О:I

.field public Р:Z

.field public final С:Landroid/graphics/RectF;

.field public final Х:F

.field public final о:Landroid/graphics/Paint;

.field public final р:Lׅ/vg;

.field public у:F

.field public final х:I


# direct methods
.method public constructor <init>(Landroid/content/Context;IIFFF)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    new-array v0, v0, [Lׅ/i0;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/maxmpz/milk/MilkLoader;->P:[Lׅ/i0;

    .line 8
    .line 9
    new-instance v0, Lׅ/vg;

    .line 10
    .line 11
    invoke-direct {v0}, Lׅ/vg;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/maxmpz/milk/MilkLoader;->р:Lׅ/vg;

    .line 15
    .line 16
    new-instance v1, Landroid/graphics/Paint;

    .line 17
    .line 18
    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, Lcom/maxmpz/milk/MilkLoader;->O:Landroid/graphics/Paint;

    .line 22
    .line 23
    new-instance v1, Landroid/graphics/Paint;

    .line 24
    .line 25
    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Lcom/maxmpz/milk/MilkLoader;->о:Landroid/graphics/Paint;

    .line 29
    .line 30
    const/high16 v1, -0x80000000

    .line 31
    .line 32
    iput v1, p0, Lcom/maxmpz/milk/MilkLoader;->o:I

    .line 33
    .line 34
    new-instance v1, Landroid/graphics/Matrix;

    .line 35
    .line 36
    invoke-direct {v1}, Landroid/graphics/Matrix;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object v1, p0, Lcom/maxmpz/milk/MilkLoader;->C:Landroid/graphics/Matrix;

    .line 40
    .line 41
    new-instance v1, Landroid/graphics/RectF;

    .line 42
    .line 43
    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object v1, p0, Lcom/maxmpz/milk/MilkLoader;->С:Landroid/graphics/RectF;

    .line 47
    .line 48
    new-instance v1, Landroid/graphics/RectF;

    .line 49
    .line 50
    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object v1, p0, Lcom/maxmpz/milk/MilkLoader;->c:Landroid/graphics/RectF;

    .line 54
    .line 55
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, Lcom/maxmpz/milk/MilkLoader;->B:Landroid/content/Context;

    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    iput-object p1, p0, Lcom/maxmpz/milk/MilkLoader;->А:Landroid/content/pm/PackageManager;

    .line 66
    .line 67
    const/high16 p1, -0x1000000

    .line 68
    .line 69
    or-int/2addr p1, p2

    .line 70
    iput p1, p0, Lcom/maxmpz/milk/MilkLoader;->A:I

    .line 71
    .line 72
    iput p3, p0, Lcom/maxmpz/milk/MilkLoader;->х:I

    .line 73
    .line 74
    iput p4, p0, Lcom/maxmpz/milk/MilkLoader;->Х:F

    .line 75
    .line 76
    iput p5, p0, Lcom/maxmpz/milk/MilkLoader;->X:F

    .line 77
    .line 78
    iput p6, p0, Lcom/maxmpz/milk/MilkLoader;->x:F

    .line 79
    .line 80
    iget-object p1, v0, Lׅ/vg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 81
    .line 82
    sget-object p2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 83
    .line 84
    iput-object p2, p1, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 85
    .line 86
    const/4 p1, 0x1

    .line 87
    iput p1, v0, Lׅ/vg;->A:I

    .line 88
    .line 89
    return-void
.end method

.method private static native native_create(Landroid/content/res/AssetManager;Ljava/lang/String;Ljava/lang/String;IIII)J
.end method

.method private static native native_load_aa(JLandroid/graphics/Bitmap;IFFFFF)J
.end method

.method private native native_load_preset_by_uri(JLjava/lang/String;Ljava/lang/String;IIZ)J
.end method

.method private static native native_release(J)V
.end method

.method private static native native_set_renderer_egl_context(JJ)Z
.end method


# virtual methods
.method public final A(Lׅ/bm;Lׅ/rt0;)Lcom/maxmpz/milk/В;
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    :try_start_0
    iget-wide v2, v1, Lcom/maxmpz/milk/MilkLoader;->В:J

    .line 6
    .line 7
    const-wide/16 v5, 0x0

    .line 8
    .line 9
    cmp-long v7, v2, v5

    .line 10
    .line 11
    if-eqz v7, :cond_23

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    move-object/from16 v2, p1

    .line 16
    .line 17
    check-cast v2, Lׅ/ah;

    .line 18
    .line 19
    invoke-virtual {v2}, Lׅ/ah;->A()Landroid/graphics/Bitmap;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v2, 0x0

    .line 25
    :goto_0
    invoke-static {v2}, Lׅ/wg;->А(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    iget v3, v1, Lcom/maxmpz/milk/MilkLoader;->К:I

    .line 30
    .line 31
    sget-object v7, Lׅ/rt0;->y:Lׅ/rt0;

    .line 32
    .line 33
    if-ne v0, v7, :cond_1

    .line 34
    .line 35
    const/4 v7, 0x1

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/4 v7, 0x0

    .line 38
    :goto_1
    if-eqz v7, :cond_2

    .line 39
    .line 40
    if-nez v2, :cond_2

    .line 41
    .line 42
    const/4 v10, 0x1

    .line 43
    goto :goto_2

    .line 44
    :cond_2
    const/4 v10, 0x0

    .line 45
    :goto_2
    iget v11, v0, Lׅ/rt0;->B:I

    .line 46
    .line 47
    if-ltz v11, :cond_3

    .line 48
    .line 49
    iget-object v12, v1, Lcom/maxmpz/milk/MilkLoader;->P:[Lׅ/i0;

    .line 50
    .line 51
    array-length v13, v12

    .line 52
    if-ge v11, v13, :cond_3

    .line 53
    .line 54
    aget-object v11, v12, v11

    .line 55
    .line 56
    goto :goto_3

    .line 57
    :catchall_0
    move-exception v0

    .line 58
    goto/16 :goto_13

    .line 59
    .line 60
    :cond_3
    const/4 v11, 0x0

    .line 61
    :goto_3
    iget v12, v1, Lcom/maxmpz/milk/MilkLoader;->y:F

    .line 62
    .line 63
    iget v13, v1, Lcom/maxmpz/milk/MilkLoader;->у:F

    .line 64
    .line 65
    iget v14, v1, Lcom/maxmpz/milk/MilkLoader;->Х:F

    .line 66
    .line 67
    iget v15, v1, Lcom/maxmpz/milk/MilkLoader;->X:F

    .line 68
    .line 69
    move-wide/from16 v16, v5

    .line 70
    .line 71
    iget v5, v1, Lcom/maxmpz/milk/MilkLoader;->x:F

    .line 72
    .line 73
    if-eqz v11, :cond_4

    .line 74
    .line 75
    const/4 v6, 0x1

    .line 76
    goto :goto_4

    .line 77
    :cond_4
    const/4 v6, 0x0

    .line 78
    :goto_4
    const/4 v4, 0x0

    .line 79
    const v19, -0xededee

    .line 80
    .line 81
    .line 82
    if-eqz v6, :cond_9

    .line 83
    .line 84
    iget v5, v11, Lׅ/i0;->x:I

    .line 85
    .line 86
    if-eqz v5, :cond_5

    .line 87
    .line 88
    const/high16 v6, -0x1000000

    .line 89
    .line 90
    or-int v19, v5, v6

    .line 91
    .line 92
    :cond_5
    iget v5, v11, Lׅ/i0;->А:I

    .line 93
    .line 94
    if-ltz v5, :cond_6

    .line 95
    .line 96
    move v3, v5

    .line 97
    :cond_6
    iget v5, v11, Lׅ/i0;->B:F

    .line 98
    .line 99
    cmpl-float v6, v5, v4

    .line 100
    .line 101
    if-ltz v6, :cond_7

    .line 102
    .line 103
    move v13, v5

    .line 104
    :cond_7
    iget v5, v11, Lׅ/i0;->В:F

    .line 105
    .line 106
    cmpl-float v6, v5, v4

    .line 107
    .line 108
    if-ltz v6, :cond_8

    .line 109
    .line 110
    move v12, v5

    .line 111
    :cond_8
    iget v14, v11, Lׅ/i0;->х:F

    .line 112
    .line 113
    iget v15, v11, Lׅ/i0;->Х:F

    .line 114
    .line 115
    iget v5, v11, Lׅ/i0;->X:F
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 116
    .line 117
    move/from16 v6, v19

    .line 118
    .line 119
    goto :goto_5

    .line 120
    :cond_9
    const v6, -0xededee

    .line 121
    .line 122
    .line 123
    :goto_5
    iget-object v4, v1, Lcom/maxmpz/milk/MilkLoader;->р:Lׅ/vg;

    .line 124
    .line 125
    if-eqz v2, :cond_b

    .line 126
    .line 127
    if-nez v7, :cond_b

    .line 128
    .line 129
    :try_start_1
    instance-of v8, v11, Lׅ/j0;

    .line 130
    .line 131
    if-nez v8, :cond_a

    .line 132
    .line 133
    iget v8, v1, Lcom/maxmpz/milk/MilkLoader;->х:I

    .line 134
    .line 135
    const/4 v9, -0x1

    .line 136
    if-ne v8, v9, :cond_a

    .line 137
    .line 138
    iget v8, v1, Lcom/maxmpz/milk/MilkLoader;->K:I

    .line 139
    .line 140
    const/4 v9, 0x1

    .line 141
    if-ne v8, v9, :cond_b

    .line 142
    .line 143
    :cond_a
    invoke-virtual {v1, v2, v0, v11}, Lcom/maxmpz/milk/MilkLoader;->B(Landroid/graphics/Bitmap;Lׅ/rt0;Lׅ/i0;)Landroid/graphics/Bitmap;

    .line 144
    .line 145
    .line 146
    move-result-object v8

    .line 147
    move/from16 v20, v3

    .line 148
    .line 149
    goto/16 :goto_d

    .line 150
    .line 151
    :cond_b
    if-nez v2, :cond_d

    .line 152
    .line 153
    :cond_c
    :goto_6
    move/from16 v20, v3

    .line 154
    .line 155
    :goto_7
    const/4 v3, 0x0

    .line 156
    goto :goto_c

    .line 157
    :cond_d
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 158
    .line 159
    .line 160
    move-result v8

    .line 161
    if-lez v8, :cond_c

    .line 162
    .line 163
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 164
    .line 165
    .line 166
    move-result v8

    .line 167
    if-gtz v8, :cond_e

    .line 168
    .line 169
    goto :goto_6

    .line 170
    :cond_e
    invoke-virtual {v1, v0}, Lcom/maxmpz/milk/MilkLoader;->X(Lׅ/rt0;)I

    .line 171
    .line 172
    .line 173
    move-result v8

    .line 174
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 175
    .line 176
    .line 177
    move-result v9

    .line 178
    if-gt v9, v8, :cond_10

    .line 179
    .line 180
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 181
    .line 182
    .line 183
    move-result v9
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 184
    if-le v9, v8, :cond_f

    .line 185
    .line 186
    goto :goto_8

    .line 187
    :cond_f
    const/4 v9, 0x0

    .line 188
    goto :goto_9

    .line 189
    :cond_10
    :goto_8
    const/4 v9, 0x1

    .line 190
    :goto_9
    :try_start_2
    sget v11, Landroid/os/Build$VERSION;->SDK_INT:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 191
    .line 192
    move/from16 v20, v3

    .line 193
    .line 194
    const/16 v3, 0x1a

    .line 195
    .line 196
    if-lt v11, v3, :cond_11

    .line 197
    .line 198
    :try_start_3
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 199
    .line 200
    .line 201
    move-result-object v3

    .line 202
    sget-object v11, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    .line 203
    .line 204
    if-ne v3, v11, :cond_11

    .line 205
    .line 206
    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 207
    .line 208
    const/4 v11, 0x0

    .line 209
    :try_start_4
    invoke-virtual {v2, v3, v11}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    .line 210
    .line 211
    .line 212
    move-result-object v3

    .line 213
    if-nez v3, :cond_12

    .line 214
    .line 215
    goto :goto_7

    .line 216
    :catchall_1
    :goto_a
    nop

    .line 217
    goto :goto_7

    .line 218
    :catchall_2
    const/4 v11, 0x0

    .line 219
    goto :goto_a

    .line 220
    :cond_11
    const/4 v11, 0x0

    .line 221
    move-object v3, v2

    .line 222
    :cond_12
    if-eqz v9, :cond_14

    .line 223
    .line 224
    if-nez v20, :cond_13

    .line 225
    .line 226
    const/4 v9, 0x1

    .line 227
    goto :goto_b

    .line 228
    :cond_13
    const/4 v9, 0x0

    .line 229
    :goto_b
    iget-object v11, v4, Lׅ/vg;->K:Landroid/graphics/Paint;

    .line 230
    .line 231
    invoke-virtual {v11, v9}, Landroid/graphics/Paint;->setFilterBitmap(Z)V

    .line 232
    .line 233
    .line 234
    iput v8, v4, Lׅ/vg;->B:I

    .line 235
    .line 236
    iput v8, v4, Lׅ/vg;->А:I

    .line 237
    .line 238
    invoke-static {v3, v4}, Lׅ/wg;->B(Landroid/graphics/Bitmap;Lׅ/vg;)Landroid/graphics/Bitmap;

    .line 239
    .line 240
    .line 241
    move-result-object v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 242
    goto :goto_c

    .line 243
    :catchall_3
    move/from16 v20, v3

    .line 244
    .line 245
    goto :goto_a

    .line 246
    :cond_14
    :goto_c
    move-object v8, v3

    .line 247
    :goto_d
    if-nez v10, :cond_16

    .line 248
    .line 249
    :try_start_5
    iget v3, v1, Lcom/maxmpz/milk/MilkLoader;->Н:I

    .line 250
    .line 251
    if-lez v3, :cond_16

    .line 252
    .line 253
    sget-object v3, Lׅ/rt0;->x:Lׅ/rt0;

    .line 254
    .line 255
    if-ne v0, v3, :cond_15

    .line 256
    .line 257
    iget-boolean v0, v1, Lcom/maxmpz/milk/MilkLoader;->Р:Z

    .line 258
    .line 259
    if-eqz v0, :cond_16

    .line 260
    .line 261
    :cond_15
    const/4 v9, 0x1

    .line 262
    goto :goto_e

    .line 263
    :cond_16
    const/4 v9, 0x0

    .line 264
    :goto_e
    if-eqz v10, :cond_19

    .line 265
    .line 266
    iget-object v0, v1, Lcom/maxmpz/milk/MilkLoader;->p:Landroid/graphics/Bitmap;

    .line 267
    .line 268
    if-nez v0, :cond_17

    .line 269
    .line 270
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 271
    .line 272
    const/4 v3, 0x1

    .line 273
    invoke-static {v3, v3, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    iput-object v0, v1, Lcom/maxmpz/milk/MilkLoader;->p:Landroid/graphics/Bitmap;

    .line 278
    .line 279
    :cond_17
    iget v0, v1, Lcom/maxmpz/milk/MilkLoader;->О:I

    .line 280
    .line 281
    if-eq v0, v6, :cond_18

    .line 282
    .line 283
    iget-object v0, v1, Lcom/maxmpz/milk/MilkLoader;->p:Landroid/graphics/Bitmap;

    .line 284
    .line 285
    invoke-virtual {v0, v6}, Landroid/graphics/Bitmap;->eraseColor(I)V

    .line 286
    .line 287
    .line 288
    iput v6, v1, Lcom/maxmpz/milk/MilkLoader;->О:I

    .line 289
    .line 290
    :cond_18
    iget-object v8, v1, Lcom/maxmpz/milk/MilkLoader;->p:Landroid/graphics/Bitmap;

    .line 291
    .line 292
    const/high16 v5, 0x3f800000    # 1.0f

    .line 293
    .line 294
    const/high16 v14, -0x40800000    # -1.0f

    .line 295
    .line 296
    const/4 v4, 0x0

    .line 297
    const/4 v5, 0x0

    .line 298
    const/high16 v6, 0x3f800000    # 1.0f

    .line 299
    .line 300
    const/high16 v7, 0x3f800000    # 1.0f

    .line 301
    .line 302
    const/high16 v10, 0x3f800000    # 1.0f

    .line 303
    .line 304
    goto :goto_12

    .line 305
    :cond_19
    const/4 v3, 0x1

    .line 306
    if-eqz v7, :cond_20

    .line 307
    .line 308
    if-eqz v8, :cond_1c

    .line 309
    .line 310
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    sget-object v7, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 315
    .line 316
    if-ne v0, v7, :cond_1c

    .line 317
    .line 318
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->hasAlpha()Z

    .line 319
    .line 320
    .line 321
    move-result v0

    .line 322
    if-nez v0, :cond_1c

    .line 323
    .line 324
    if-eqz v9, :cond_1a

    .line 325
    .line 326
    if-eq v8, v2, :cond_1c

    .line 327
    .line 328
    :cond_1a
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 329
    .line 330
    const/16 v7, 0x1a

    .line 331
    .line 332
    if-ge v0, v7, :cond_1b

    .line 333
    .line 334
    goto :goto_11

    .line 335
    :cond_1b
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->getColorSpace()Landroid/graphics/ColorSpace;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    if-eqz v0, :cond_20

    .line 340
    .line 341
    invoke-virtual {v0}, Landroid/graphics/ColorSpace;->isSrgb()Z

    .line 342
    .line 343
    .line 344
    move-result v0

    .line 345
    if-eqz v0, :cond_1c

    .line 346
    .line 347
    goto :goto_11

    .line 348
    :cond_1c
    if-eqz v8, :cond_1d

    .line 349
    .line 350
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->getWidth()I

    .line 351
    .line 352
    .line 353
    move-result v0

    .line 354
    goto :goto_f

    .line 355
    :cond_1d
    const/4 v0, 0x1

    .line 356
    :goto_f
    if-eqz v8, :cond_1e

    .line 357
    .line 358
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->getHeight()I

    .line 359
    .line 360
    .line 361
    move-result v3

    .line 362
    :cond_1e
    sget-object v7, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 363
    .line 364
    invoke-static {v0, v3, v7}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 365
    .line 366
    .line 367
    move-result-object v0

    .line 368
    iget-object v3, v4, Lׅ/vg;->К:Landroid/graphics/Canvas;

    .line 369
    .line 370
    invoke-virtual {v3, v0}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 371
    .line 372
    .line 373
    invoke-virtual {v3, v6}, Landroid/graphics/Canvas;->drawColor(I)V

    .line 374
    .line 375
    .line 376
    if-eqz v8, :cond_1f

    .line 377
    .line 378
    const/4 v4, 0x0

    .line 379
    const/4 v6, 0x0

    .line 380
    invoke-virtual {v3, v8, v6, v6, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 381
    .line 382
    .line 383
    goto :goto_10

    .line 384
    :cond_1f
    const/4 v4, 0x0

    .line 385
    :goto_10
    invoke-virtual {v3, v4}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 386
    .line 387
    .line 388
    move-object v8, v0

    .line 389
    :cond_20
    :goto_11
    move v10, v5

    .line 390
    move v6, v12

    .line 391
    move v7, v13

    .line 392
    move v4, v15

    .line 393
    move/from16 v5, v20

    .line 394
    .line 395
    :goto_12
    if-eqz v9, :cond_21

    .line 396
    .line 397
    invoke-virtual {v1, v8, v2}, Lcom/maxmpz/milk/MilkLoader;->В(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 398
    .line 399
    .line 400
    move-result-object v8

    .line 401
    :cond_21
    iget-wide v2, v1, Lcom/maxmpz/milk/MilkLoader;->В:J

    .line 402
    .line 403
    move v9, v4

    .line 404
    move-object v4, v8

    .line 405
    move v8, v14

    .line 406
    invoke-static/range {v2 .. v10}, Lcom/maxmpz/milk/MilkLoader;->native_load_aa(JLandroid/graphics/Bitmap;IFFFFF)J

    .line 407
    .line 408
    .line 409
    move-result-wide v2

    .line 410
    cmp-long v0, v2, v16

    .line 411
    .line 412
    if-eqz v0, :cond_23

    .line 413
    .line 414
    new-instance v0, Lcom/maxmpz/milk/В;

    .line 415
    .line 416
    invoke-direct {v0, v2, v3}, Lcom/maxmpz/milk/В;-><init>(J)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 417
    .line 418
    .line 419
    if-eqz p1, :cond_22

    .line 420
    .line 421
    invoke-interface/range {p1 .. p1}, Lׅ/bm;->В()V

    .line 422
    .line 423
    .line 424
    :cond_22
    return-object v0

    .line 425
    :cond_23
    if-eqz p1, :cond_24

    .line 426
    .line 427
    invoke-interface/range {p1 .. p1}, Lׅ/bm;->В()V

    .line 428
    .line 429
    .line 430
    :cond_24
    const/16 v18, 0x0

    .line 431
    .line 432
    return-object v18

    .line 433
    :goto_13
    if-eqz p1, :cond_25

    .line 434
    .line 435
    invoke-interface/range {p1 .. p1}, Lׅ/bm;->В()V

    .line 436
    .line 437
    .line 438
    :cond_25
    throw v0
.end method

.method public final B(Landroid/graphics/Bitmap;Lׅ/rt0;Lׅ/i0;)Landroid/graphics/Bitmap;
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object/from16 v3, p2

    .line 10
    .line 11
    invoke-virtual {v0, v3}, Lcom/maxmpz/milk/MilkLoader;->X(Lׅ/rt0;)I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/16 v3, 0x80

    .line 17
    .line 18
    :goto_0
    new-instance v4, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    new-instance v5, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    if-nez v6, :cond_1e

    .line 33
    .line 34
    sget-object v6, Lׅ/vp0;->К:Lׅ/q21;

    .line 35
    .line 36
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    sget-object v6, Lׅ/yz1;->A:Lׅ/yz1;

    .line 40
    .line 41
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    sget-object v6, Lׅ/yz1;->х:Lׅ/yz1;

    .line 45
    .line 46
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    sget-object v6, Lׅ/yz1;->Х:Lׅ/yz1;

    .line 50
    .line 51
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    sget-object v6, Lׅ/yz1;->X:Lׅ/yz1;

    .line 55
    .line 56
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    sget-object v6, Lׅ/yz1;->x:Lׅ/yz1;

    .line 60
    .line 61
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    sget-object v6, Lׅ/yz1;->y:Lׅ/yz1;

    .line 65
    .line 66
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    if-lez v3, :cond_1

    .line 70
    .line 71
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 76
    .line 77
    .line 78
    move-result v7

    .line 79
    invoke-static {v6, v7}, Ljava/lang/Math;->max(II)I

    .line 80
    .line 81
    .line 82
    move-result v6

    .line 83
    if-le v6, v3, :cond_1

    .line 84
    .line 85
    int-to-double v7, v3

    .line 86
    int-to-double v9, v6

    .line 87
    div-double/2addr v7, v9

    .line 88
    goto :goto_1

    .line 89
    :cond_1
    const-wide/high16 v7, -0x4010000000000000L    # -1.0

    .line 90
    .line 91
    :goto_1
    const-wide/16 v9, 0x0

    .line 92
    .line 93
    const/4 v3, 0x0

    .line 94
    cmpg-double v6, v7, v9

    .line 95
    .line 96
    if-gtz v6, :cond_2

    .line 97
    .line 98
    move-object v7, v1

    .line 99
    goto :goto_2

    .line 100
    :cond_2
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 101
    .line 102
    .line 103
    move-result v6

    .line 104
    int-to-double v9, v6

    .line 105
    mul-double v9, v9, v7

    .line 106
    .line 107
    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    .line 108
    .line 109
    .line 110
    move-result-wide v9

    .line 111
    double-to-int v6, v9

    .line 112
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 113
    .line 114
    .line 115
    move-result v9

    .line 116
    int-to-double v9, v9

    .line 117
    mul-double v9, v9, v7

    .line 118
    .line 119
    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    .line 120
    .line 121
    .line 122
    move-result-wide v7

    .line 123
    double-to-int v7, v7

    .line 124
    invoke-static {v1, v6, v7, v3}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    .line 125
    .line 126
    .line 127
    move-result-object v6

    .line 128
    move-object v7, v6

    .line 129
    :goto_2
    new-instance v6, Lׅ/mm;

    .line 130
    .line 131
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getWidth()I

    .line 132
    .line 133
    .line 134
    move-result v10

    .line 135
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getHeight()I

    .line 136
    .line 137
    .line 138
    move-result v14

    .line 139
    mul-int v8, v10, v14

    .line 140
    .line 141
    new-array v8, v8, [I

    .line 142
    .line 143
    const/4 v11, 0x0

    .line 144
    const/4 v12, 0x0

    .line 145
    const/4 v9, 0x0

    .line 146
    move v13, v10

    .line 147
    invoke-virtual/range {v7 .. v14}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 151
    .line 152
    .line 153
    move-result v9

    .line 154
    if-eqz v9, :cond_3

    .line 155
    .line 156
    const/4 v5, 0x0

    .line 157
    goto :goto_3

    .line 158
    :cond_3
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 159
    .line 160
    .line 161
    move-result v9

    .line 162
    new-array v9, v9, [Lׅ/q21;

    .line 163
    .line 164
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    check-cast v5, [Lׅ/q21;

    .line 169
    .line 170
    :goto_3
    invoke-direct {v6, v8, v5}, Lׅ/mm;-><init>([I[Lׅ/q21;)V

    .line 171
    .line 172
    .line 173
    if-eq v7, v1, :cond_4

    .line 174
    .line 175
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->recycle()V

    .line 176
    .line 177
    .line 178
    :cond_4
    iget-object v1, v6, Lׅ/mm;->X:Ljava/lang/Object;

    .line 179
    .line 180
    check-cast v1, Ljava/util/ArrayList;

    .line 181
    .line 182
    new-instance v5, Landroid/util/SparseBooleanArray;

    .line 183
    .line 184
    invoke-direct {v5}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 185
    .line 186
    .line 187
    new-instance v6, Lׅ/h9;

    .line 188
    .line 189
    invoke-direct {v6, v3}, Lׅ/wu1;-><init>(I)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 193
    .line 194
    .line 195
    move-result v7

    .line 196
    const/high16 v8, -0x80000000

    .line 197
    .line 198
    const/4 v9, 0x0

    .line 199
    const/4 v11, 0x0

    .line 200
    :goto_4
    if-ge v9, v7, :cond_6

    .line 201
    .line 202
    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v12

    .line 206
    check-cast v12, Lׅ/r21;

    .line 207
    .line 208
    iget v13, v12, Lׅ/r21;->х:I

    .line 209
    .line 210
    if-le v13, v8, :cond_5

    .line 211
    .line 212
    move-object v11, v12

    .line 213
    move v8, v13

    .line 214
    :cond_5
    add-int/lit8 v9, v9, 0x1

    .line 215
    .line 216
    goto :goto_4

    .line 217
    :cond_6
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 218
    .line 219
    .line 220
    move-result v7

    .line 221
    const/4 v8, 0x0

    .line 222
    :goto_5
    const/4 v12, 0x1

    .line 223
    if-ge v8, v7, :cond_15

    .line 224
    .line 225
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v13

    .line 229
    check-cast v13, Lׅ/yz1;

    .line 230
    .line 231
    iget-object v14, v13, Lׅ/yz1;->А:[F

    .line 232
    .line 233
    iget-object v15, v13, Lׅ/yz1;->В:[F

    .line 234
    .line 235
    const/16 p2, 0x0

    .line 236
    .line 237
    array-length v3, v14

    .line 238
    const/16 v16, 0x0

    .line 239
    .line 240
    const/4 v10, 0x0

    .line 241
    const/16 v17, 0x0

    .line 242
    .line 243
    :goto_6
    if-ge v10, v3, :cond_8

    .line 244
    .line 245
    aget v18, v14, v10

    .line 246
    .line 247
    cmpl-float v19, v18, v16

    .line 248
    .line 249
    if-lez v19, :cond_7

    .line 250
    .line 251
    add-float v17, v17, v18

    .line 252
    .line 253
    :cond_7
    add-int/lit8 v10, v10, 0x1

    .line 254
    .line 255
    goto :goto_6

    .line 256
    :cond_8
    cmpl-float v3, v17, v16

    .line 257
    .line 258
    if-eqz v3, :cond_a

    .line 259
    .line 260
    array-length v3, v14

    .line 261
    const/4 v10, 0x0

    .line 262
    :goto_7
    if-ge v10, v3, :cond_a

    .line 263
    .line 264
    aget v18, v14, v10

    .line 265
    .line 266
    cmpl-float v19, v18, v16

    .line 267
    .line 268
    if-lez v19, :cond_9

    .line 269
    .line 270
    div-float v18, v18, v17

    .line 271
    .line 272
    aput v18, v14, v10

    .line 273
    .line 274
    :cond_9
    add-int/lit8 v10, v10, 0x1

    .line 275
    .line 276
    goto :goto_7

    .line 277
    :cond_a
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 278
    .line 279
    .line 280
    move-result v3

    .line 281
    const/4 v10, 0x0

    .line 282
    const/4 v14, 0x0

    .line 283
    const/16 v17, 0x0

    .line 284
    .line 285
    :goto_8
    if-ge v10, v3, :cond_13

    .line 286
    .line 287
    invoke-virtual {v1, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v18

    .line 291
    const/16 p1, 0x2

    .line 292
    .line 293
    move-object/from16 v9, v18

    .line 294
    .line 295
    check-cast v9, Lׅ/r21;

    .line 296
    .line 297
    invoke-virtual {v9}, Lׅ/r21;->B()[F

    .line 298
    .line 299
    .line 300
    move-result-object v18

    .line 301
    aget v19, v18, v12

    .line 302
    .line 303
    const/16 v20, 0x1

    .line 304
    .line 305
    iget-object v12, v13, Lׅ/yz1;->B:[F

    .line 306
    .line 307
    aget v21, v15, p2

    .line 308
    .line 309
    cmpl-float v21, v19, v21

    .line 310
    .line 311
    if-ltz v21, :cond_11

    .line 312
    .line 313
    aget v21, v15, p1

    .line 314
    .line 315
    cmpg-float v19, v19, v21

    .line 316
    .line 317
    if-gtz v19, :cond_11

    .line 318
    .line 319
    aget v18, v18, p1

    .line 320
    .line 321
    aget v19, v12, p2

    .line 322
    .line 323
    cmpl-float v19, v18, v19

    .line 324
    .line 325
    if-ltz v19, :cond_11

    .line 326
    .line 327
    aget v19, v12, p1

    .line 328
    .line 329
    cmpg-float v18, v18, v19

    .line 330
    .line 331
    if-gtz v18, :cond_11

    .line 332
    .line 333
    move-object/from16 v18, v1

    .line 334
    .line 335
    iget v1, v9, Lׅ/r21;->A:I

    .line 336
    .line 337
    invoke-virtual {v5, v1}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 338
    .line 339
    .line 340
    move-result v1

    .line 341
    if-nez v1, :cond_10

    .line 342
    .line 343
    invoke-virtual {v9}, Lׅ/r21;->B()[F

    .line 344
    .line 345
    .line 346
    move-result-object v1

    .line 347
    move-object/from16 v19, v1

    .line 348
    .line 349
    if-eqz v11, :cond_b

    .line 350
    .line 351
    iget v1, v11, Lׅ/r21;->х:I

    .line 352
    .line 353
    :goto_9
    move/from16 v21, v3

    .line 354
    .line 355
    goto :goto_a

    .line 356
    :cond_b
    const/4 v1, 0x1

    .line 357
    goto :goto_9

    .line 358
    :goto_a
    iget-object v3, v13, Lׅ/yz1;->А:[F

    .line 359
    .line 360
    aget v22, v3, p2

    .line 361
    .line 362
    const/high16 v23, 0x3f800000    # 1.0f

    .line 363
    .line 364
    cmpl-float v24, v22, v16

    .line 365
    .line 366
    if-lez v24, :cond_c

    .line 367
    .line 368
    aget v24, v19, v20

    .line 369
    .line 370
    aget v25, v15, v20

    .line 371
    .line 372
    sub-float v24, v24, v25

    .line 373
    .line 374
    invoke-static/range {v24 .. v24}, Ljava/lang/Math;->abs(F)F

    .line 375
    .line 376
    .line 377
    move-result v24

    .line 378
    sub-float v24, v23, v24

    .line 379
    .line 380
    mul-float v24, v24, v22

    .line 381
    .line 382
    goto :goto_b

    .line 383
    :cond_c
    const/16 v24, 0x0

    .line 384
    .line 385
    :goto_b
    aget v22, v3, v20

    .line 386
    .line 387
    cmpl-float v25, v22, v16

    .line 388
    .line 389
    if-lez v25, :cond_d

    .line 390
    .line 391
    aget v19, v19, p1

    .line 392
    .line 393
    aget v12, v12, v20

    .line 394
    .line 395
    sub-float v19, v19, v12

    .line 396
    .line 397
    invoke-static/range {v19 .. v19}, Ljava/lang/Math;->abs(F)F

    .line 398
    .line 399
    .line 400
    move-result v12

    .line 401
    sub-float v23, v23, v12

    .line 402
    .line 403
    mul-float v23, v23, v22

    .line 404
    .line 405
    goto :goto_c

    .line 406
    :cond_d
    const/16 v23, 0x0

    .line 407
    .line 408
    :goto_c
    aget v3, v3, p1

    .line 409
    .line 410
    cmpl-float v12, v3, v16

    .line 411
    .line 412
    if-lez v12, :cond_e

    .line 413
    .line 414
    iget v12, v9, Lׅ/r21;->х:I

    .line 415
    .line 416
    int-to-float v12, v12

    .line 417
    int-to-float v1, v1

    .line 418
    div-float/2addr v12, v1

    .line 419
    mul-float v12, v12, v3

    .line 420
    .line 421
    goto :goto_d

    .line 422
    :cond_e
    const/4 v12, 0x0

    .line 423
    :goto_d
    add-float v24, v24, v23

    .line 424
    .line 425
    add-float v24, v24, v12

    .line 426
    .line 427
    if-eqz v14, :cond_f

    .line 428
    .line 429
    cmpl-float v1, v24, v17

    .line 430
    .line 431
    if-lez v1, :cond_12

    .line 432
    .line 433
    :cond_f
    move-object v14, v9

    .line 434
    move/from16 v17, v24

    .line 435
    .line 436
    goto :goto_f

    .line 437
    :cond_10
    :goto_e
    move/from16 v21, v3

    .line 438
    .line 439
    goto :goto_f

    .line 440
    :cond_11
    move-object/from16 v18, v1

    .line 441
    .line 442
    goto :goto_e

    .line 443
    :cond_12
    :goto_f
    add-int/lit8 v10, v10, 0x1

    .line 444
    .line 445
    move-object/from16 v1, v18

    .line 446
    .line 447
    move/from16 v3, v21

    .line 448
    .line 449
    const/4 v12, 0x1

    .line 450
    goto/16 :goto_8

    .line 451
    .line 452
    :cond_13
    move-object/from16 v18, v1

    .line 453
    .line 454
    const/16 v20, 0x1

    .line 455
    .line 456
    if-eqz v14, :cond_14

    .line 457
    .line 458
    iget v1, v14, Lׅ/r21;->A:I

    .line 459
    .line 460
    const/4 v3, 0x1

    .line 461
    invoke-virtual {v5, v1, v3}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 462
    .line 463
    .line 464
    :cond_14
    invoke-virtual {v6, v13, v14}, Lׅ/wu1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 465
    .line 466
    .line 467
    add-int/lit8 v8, v8, 0x1

    .line 468
    .line 469
    move-object/from16 v1, v18

    .line 470
    .line 471
    const/4 v3, 0x0

    .line 472
    goto/16 :goto_5

    .line 473
    .line 474
    :cond_15
    const/16 p1, 0x2

    .line 475
    .line 476
    invoke-virtual {v5}, Landroid/util/SparseBooleanArray;->clear()V

    .line 477
    .line 478
    .line 479
    const/4 v1, -0x1

    .line 480
    iget v3, v0, Lcom/maxmpz/milk/MilkLoader;->х:I

    .line 481
    .line 482
    if-eq v3, v1, :cond_16

    .line 483
    .line 484
    goto :goto_10

    .line 485
    :cond_16
    const/4 v3, 0x1

    .line 486
    :goto_10
    instance-of v1, v2, Lׅ/j0;

    .line 487
    .line 488
    if-eqz v1, :cond_17

    .line 489
    .line 490
    move-object v1, v2

    .line 491
    check-cast v1, Lׅ/j0;

    .line 492
    .line 493
    iget v3, v1, Lׅ/j0;->y:I

    .line 494
    .line 495
    :cond_17
    iget v1, v0, Lcom/maxmpz/milk/MilkLoader;->A:I

    .line 496
    .line 497
    const/4 v2, 0x1

    .line 498
    if-eq v3, v2, :cond_1c

    .line 499
    .line 500
    const/4 v2, 0x2

    .line 501
    if-eq v3, v2, :cond_1b

    .line 502
    .line 503
    const/4 v2, 0x3

    .line 504
    if-eq v3, v2, :cond_1a

    .line 505
    .line 506
    const/4 v2, 0x4

    .line 507
    if-eq v3, v2, :cond_19

    .line 508
    .line 509
    const/4 v2, 0x5

    .line 510
    if-eq v3, v2, :cond_18

    .line 511
    .line 512
    sget-object v2, Lׅ/yz1;->A:Lׅ/yz1;

    .line 513
    .line 514
    invoke-virtual {v6, v2}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 515
    .line 516
    .line 517
    move-result-object v2

    .line 518
    check-cast v2, Lׅ/r21;

    .line 519
    .line 520
    if-eqz v2, :cond_1d

    .line 521
    .line 522
    iget v1, v2, Lׅ/r21;->A:I

    .line 523
    .line 524
    goto :goto_11

    .line 525
    :cond_18
    sget-object v2, Lׅ/yz1;->y:Lׅ/yz1;

    .line 526
    .line 527
    invoke-virtual {v6, v2}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 528
    .line 529
    .line 530
    move-result-object v2

    .line 531
    check-cast v2, Lׅ/r21;

    .line 532
    .line 533
    if-eqz v2, :cond_1d

    .line 534
    .line 535
    iget v1, v2, Lׅ/r21;->A:I

    .line 536
    .line 537
    goto :goto_11

    .line 538
    :cond_19
    sget-object v2, Lׅ/yz1;->x:Lׅ/yz1;

    .line 539
    .line 540
    invoke-virtual {v6, v2}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 541
    .line 542
    .line 543
    move-result-object v2

    .line 544
    check-cast v2, Lׅ/r21;

    .line 545
    .line 546
    if-eqz v2, :cond_1d

    .line 547
    .line 548
    iget v1, v2, Lׅ/r21;->A:I

    .line 549
    .line 550
    goto :goto_11

    .line 551
    :cond_1a
    sget-object v2, Lׅ/yz1;->X:Lׅ/yz1;

    .line 552
    .line 553
    invoke-virtual {v6, v2}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 554
    .line 555
    .line 556
    move-result-object v2

    .line 557
    check-cast v2, Lׅ/r21;

    .line 558
    .line 559
    if-eqz v2, :cond_1d

    .line 560
    .line 561
    iget v1, v2, Lׅ/r21;->A:I

    .line 562
    .line 563
    goto :goto_11

    .line 564
    :cond_1b
    sget-object v2, Lׅ/yz1;->Х:Lׅ/yz1;

    .line 565
    .line 566
    invoke-virtual {v6, v2}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 567
    .line 568
    .line 569
    move-result-object v2

    .line 570
    check-cast v2, Lׅ/r21;

    .line 571
    .line 572
    if-eqz v2, :cond_1d

    .line 573
    .line 574
    iget v1, v2, Lׅ/r21;->A:I

    .line 575
    .line 576
    goto :goto_11

    .line 577
    :cond_1c
    sget-object v2, Lׅ/yz1;->х:Lׅ/yz1;

    .line 578
    .line 579
    invoke-virtual {v6, v2}, Lׅ/wu1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 580
    .line 581
    .line 582
    move-result-object v2

    .line 583
    check-cast v2, Lׅ/r21;

    .line 584
    .line 585
    if-eqz v2, :cond_1d

    .line 586
    .line 587
    iget v1, v2, Lׅ/r21;->A:I

    .line 588
    .line 589
    :cond_1d
    :goto_11
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 590
    .line 591
    const/16 v3, 0x20

    .line 592
    .line 593
    invoke-static {v3, v3, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 594
    .line 595
    .line 596
    move-result-object v2

    .line 597
    iget-object v3, v0, Lcom/maxmpz/milk/MilkLoader;->р:Lׅ/vg;

    .line 598
    .line 599
    iget-object v4, v3, Lׅ/vg;->К:Landroid/graphics/Canvas;

    .line 600
    .line 601
    invoke-virtual {v4, v2}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 602
    .line 603
    .line 604
    sget-object v3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 605
    .line 606
    iget-object v9, v0, Lcom/maxmpz/milk/MilkLoader;->O:Landroid/graphics/Paint;

    .line 607
    .line 608
    invoke-virtual {v9, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 609
    .line 610
    .line 611
    invoke-virtual {v9, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 612
    .line 613
    .line 614
    const/high16 v7, 0x42000000    # 32.0f

    .line 615
    .line 616
    const/high16 v8, 0x42000000    # 32.0f

    .line 617
    .line 618
    const/4 v5, 0x0

    .line 619
    const/4 v6, 0x0

    .line 620
    invoke-virtual/range {v4 .. v9}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 621
    .line 622
    .line 623
    const/4 v1, 0x0

    .line 624
    invoke-virtual {v4, v1}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 625
    .line 626
    .line 627
    return-object v2

    .line 628
    :cond_1e
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 629
    .line 630
    const-string v2, "Bitmap is not valid"

    .line 631
    .line 632
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 633
    .line 634
    .line 635
    throw v1
.end method

.method public final X(Lׅ/rt0;)I
    .locals 3

    .line 1
    iget v0, p0, Lcom/maxmpz/milk/MilkLoader;->K:I

    .line 2
    .line 3
    iget p1, p1, Lׅ/rt0;->B:I

    .line 4
    .line 5
    if-ltz p1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/maxmpz/milk/MilkLoader;->P:[Lׅ/i0;

    .line 8
    .line 9
    array-length v2, v1

    .line 10
    if-ge p1, v2, :cond_0

    .line 11
    .line 12
    aget-object p1, v1, p1

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iget p1, p1, Lׅ/i0;->A:I

    .line 17
    .line 18
    if-lez p1, :cond_0

    .line 19
    .line 20
    move v0, p1

    .line 21
    :cond_0
    const/4 p1, 0x1

    .line 22
    if-ge v0, p1, :cond_1

    .line 23
    .line 24
    return p1

    .line 25
    :cond_1
    return v0
.end method

.method public final finalize()V
    .locals 5

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 2
    .line 3
    .line 4
    iget-wide v0, p0, Lcom/maxmpz/milk/MilkLoader;->В:J

    .line 5
    .line 6
    const-wide/16 v2, 0x0

    .line 7
    .line 8
    cmp-long v4, v0, v2

    .line 9
    .line 10
    if-nez v4, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    .line 14
    .line 15
    const-string v1, "Leaked native_context"

    .line 16
    .line 17
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw v0
.end method

.method public getAPKPathForPak(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/maxmpz/milk/MilkLoader;->А:Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, p1, v1}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object p1, p1, Landroid/content/pm/ApplicationInfo;->publicSourceDir:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    return-object p1

    .line 11
    :catch_0
    move-exception p1

    .line 12
    const-string v0, "MilkLoader"

    .line 13
    .line 14
    const-string v1, ""

    .line 15
    .line 16
    invoke-static {v0, v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 17
    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    return-object p1
.end method

.method public getAssetManagerForPak(Ljava/lang/String;)Landroid/content/res/AssetManager;
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/maxmpz/milk/MilkLoader;->А:Landroid/content/pm/PackageManager;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/content/pm/PackageManager;->getResourcesForApplication(Ljava/lang/String;)Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroid/content/res/Resources;->getAssets()Landroid/content/res/AssetManager;

    .line 8
    .line 9
    .line 10
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return-object p1

    .line 12
    :catch_0
    move-exception p1

    .line 13
    const-string v0, "MilkLoader"

    .line 14
    .line 15
    const-string v1, ""

    .line 16
    .line 17
    invoke-static {v0, v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    return-object p1
.end method

.method public final x(J)V
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/milk/MilkLoader;->В:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-eqz v4, :cond_0

    .line 8
    .line 9
    invoke-static {v0, v1, p1, p2}, Lcom/maxmpz/milk/MilkLoader;->native_set_renderer_egl_context(JJ)Z

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final А(Landroid/content/res/AssetManager;Ljava/lang/String;Ljava/lang/String;III)V
    .locals 7

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/milk/MilkLoader;->В:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-nez v4, :cond_1

    .line 8
    .line 9
    const v0, 0x8000

    .line 10
    .line 11
    .line 12
    and-int/2addr v0, p4

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lׅ/tt0;->O()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    or-int/2addr p4, v0

    .line 20
    :cond_0
    move v4, p4

    .line 21
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 22
    .line 23
    move-object v0, p1

    .line 24
    move-object v1, p2

    .line 25
    move-object v2, p3

    .line 26
    move v5, p5

    .line 27
    move v6, p6

    .line 28
    invoke-static/range {v0 .. v6}, Lcom/maxmpz/milk/MilkLoader;->native_create(Landroid/content/res/AssetManager;Ljava/lang/String;Ljava/lang/String;IIII)J

    .line 29
    .line 30
    .line 31
    move-result-wide p1

    .line 32
    iput-wide p1, p0, Lcom/maxmpz/milk/MilkLoader;->В:J

    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    new-instance p1, Ljava/lang/RuntimeException;

    .line 36
    .line 37
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 38
    .line 39
    .line 40
    throw p1
.end method

.method public final В(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    if-eqz v1, :cond_6

    .line 6
    .line 7
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x2

    .line 12
    if-lt v2, v3, :cond_6

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    const/4 v4, 0x0

    .line 16
    move-object/from16 v5, p2

    .line 17
    .line 18
    if-eq v1, v5, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isMutable()Z

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    if-nez v5, :cond_1

    .line 25
    .line 26
    :cond_0
    :try_start_0
    sget-object v5, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 27
    .line 28
    invoke-virtual {v1, v5, v2}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    .line 29
    .line 30
    .line 31
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    goto :goto_0

    .line 33
    :catch_0
    nop

    .line 34
    move-object v1, v4

    .line 35
    :goto_0
    if-nez v1, :cond_1

    .line 36
    .line 37
    return-object v4

    .line 38
    :cond_1
    iget-object v5, v0, Lcom/maxmpz/milk/MilkLoader;->р:Lׅ/vg;

    .line 39
    .line 40
    iget-object v6, v5, Lׅ/vg;->К:Landroid/graphics/Canvas;

    .line 41
    .line 42
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 43
    .line 44
    .line 45
    move-result v7

    .line 46
    const/4 v8, 0x0

    .line 47
    const/16 v9, 0x20

    .line 48
    .line 49
    if-ge v7, v9, :cond_2

    .line 50
    .line 51
    iget-object v7, v5, Lׅ/vg;->K:Landroid/graphics/Paint;

    .line 52
    .line 53
    invoke-virtual {v7, v8}, Landroid/graphics/Paint;->setFilterBitmap(Z)V

    .line 54
    .line 55
    .line 56
    iput v9, v5, Lׅ/vg;->B:I

    .line 57
    .line 58
    iput v9, v5, Lׅ/vg;->А:I

    .line 59
    .line 60
    invoke-static {v1, v5}, Lׅ/wg;->B(Landroid/graphics/Bitmap;Lׅ/vg;)Landroid/graphics/Bitmap;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    :cond_2
    invoke-virtual {v6, v1}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    iget v9, v0, Lcom/maxmpz/milk/MilkLoader;->Н:I

    .line 76
    .line 77
    iget-object v11, v0, Lcom/maxmpz/milk/MilkLoader;->о:Landroid/graphics/Paint;

    .line 78
    .line 79
    if-lez v9, :cond_5

    .line 80
    .line 81
    invoke-virtual {v11}, Landroid/graphics/Paint;->getShader()Landroid/graphics/Shader;

    .line 82
    .line 83
    .line 84
    move-result-object v9

    .line 85
    iget v10, v0, Lcom/maxmpz/milk/MilkLoader;->o:I

    .line 86
    .line 87
    iget v12, v0, Lcom/maxmpz/milk/MilkLoader;->Н:I

    .line 88
    .line 89
    const/4 v13, 0x0

    .line 90
    if-ne v10, v12, :cond_3

    .line 91
    .line 92
    instance-of v10, v9, Landroid/graphics/LinearGradient;

    .line 93
    .line 94
    if-eqz v10, :cond_3

    .line 95
    .line 96
    check-cast v9, Landroid/graphics/LinearGradient;

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_3
    int-to-float v9, v12

    .line 100
    const/high16 v10, 0x41200000    # 10.0f

    .line 101
    .line 102
    invoke-static {v9, v13, v10}, Lcom/maxmpz/utils/Utils;->H(FFF)F

    .line 103
    .line 104
    .line 105
    move-result v9

    .line 106
    const/high16 v10, 0x3f400000    # 0.75f

    .line 107
    .line 108
    const v12, 0x3dcccccd    # 0.1f

    .line 109
    .line 110
    .line 111
    invoke-static {v9, v10, v12}, Lcom/maxmpz/utils/Utils;->p(FFF)F

    .line 112
    .line 113
    .line 114
    move-result v10

    .line 115
    const/high16 v12, 0x3f800000    # 1.0f

    .line 116
    .line 117
    const v14, 0x3f59999a    # 0.85f

    .line 118
    .line 119
    .line 120
    invoke-static {v9, v12, v14}, Lcom/maxmpz/utils/Utils;->p(FFF)F

    .line 121
    .line 122
    .line 123
    move-result v12

    .line 124
    iget-object v14, v0, Lcom/maxmpz/milk/MilkLoader;->B:Landroid/content/Context;

    .line 125
    .line 126
    iget-object v15, v0, Lcom/maxmpz/milk/MilkLoader;->H:Ljava/lang/String;

    .line 127
    .line 128
    invoke-static {v14, v15}, Lׅ/qm;->В(Landroid/content/Context;Ljava/lang/String;)I

    .line 129
    .line 130
    .line 131
    move-result v14

    .line 132
    const v15, 0xffffff

    .line 133
    .line 134
    .line 135
    and-int/2addr v14, v15

    .line 136
    const/16 v15, 0xff

    .line 137
    .line 138
    const/16 v16, 0x1

    .line 139
    .line 140
    if-eqz v14, :cond_4

    .line 141
    .line 142
    const/high16 v2, 0x432a0000    # 170.0f

    .line 143
    .line 144
    const/16 v17, 0x2

    .line 145
    .line 146
    const/high16 v3, 0x437f0000    # 255.0f

    .line 147
    .line 148
    invoke-static {v9, v2, v3}, Lcom/maxmpz/utils/Utils;->p(FFF)F

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 153
    .line 154
    .line 155
    move-result v2

    .line 156
    and-int/2addr v15, v2

    .line 157
    goto :goto_1

    .line 158
    :cond_4
    const/16 v17, 0x2

    .line 159
    .line 160
    :goto_1
    shl-int/lit8 v2, v15, 0x18

    .line 161
    .line 162
    or-int/2addr v2, v14

    .line 163
    new-instance v18, Landroid/graphics/LinearGradient;

    .line 164
    .line 165
    filled-new-array {v8, v8, v2}, [I

    .line 166
    .line 167
    .line 168
    move-result-object v23

    .line 169
    const/4 v2, 0x3

    .line 170
    new-array v2, v2, [F

    .line 171
    .line 172
    aput v13, v2, v8

    .line 173
    .line 174
    aput v10, v2, v16

    .line 175
    .line 176
    aput v12, v2, v17

    .line 177
    .line 178
    sget-object v25, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 179
    .line 180
    const/16 v19, 0x0

    .line 181
    .line 182
    const/16 v20, 0x0

    .line 183
    .line 184
    const/16 v21, 0x0

    .line 185
    .line 186
    const/high16 v22, 0x44800000    # 1024.0f

    .line 187
    .line 188
    move-object/from16 v24, v2

    .line 189
    .line 190
    invoke-direct/range {v18 .. v25}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 191
    .line 192
    .line 193
    move-object/from16 v9, v18

    .line 194
    .line 195
    invoke-virtual {v11, v9}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 196
    .line 197
    .line 198
    iget v2, v0, Lcom/maxmpz/milk/MilkLoader;->Н:I

    .line 199
    .line 200
    iput v2, v0, Lcom/maxmpz/milk/MilkLoader;->o:I

    .line 201
    .line 202
    :goto_2
    iget-object v2, v0, Lcom/maxmpz/milk/MilkLoader;->C:Landroid/graphics/Matrix;

    .line 203
    .line 204
    invoke-virtual {v2}, Landroid/graphics/Matrix;->reset()V

    .line 205
    .line 206
    .line 207
    iget-object v3, v0, Lcom/maxmpz/milk/MilkLoader;->С:Landroid/graphics/RectF;

    .line 208
    .line 209
    const/high16 v8, 0x44800000    # 1024.0f

    .line 210
    .line 211
    invoke-virtual {v3, v13, v13, v8, v8}, Landroid/graphics/RectF;->set(FFFF)V

    .line 212
    .line 213
    .line 214
    int-to-float v5, v5

    .line 215
    int-to-float v7, v7

    .line 216
    iget-object v8, v0, Lcom/maxmpz/milk/MilkLoader;->c:Landroid/graphics/RectF;

    .line 217
    .line 218
    invoke-virtual {v8, v13, v13, v5, v7}, Landroid/graphics/RectF;->set(FFFF)V

    .line 219
    .line 220
    .line 221
    sget-object v5, Landroid/graphics/Matrix$ScaleToFit;->FILL:Landroid/graphics/Matrix$ScaleToFit;

    .line 222
    .line 223
    invoke-virtual {v2, v3, v8, v5}, Landroid/graphics/Matrix;->setRectToRect(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix$ScaleToFit;)Z

    .line 224
    .line 225
    .line 226
    invoke-virtual {v9, v2}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 227
    .line 228
    .line 229
    :cond_5
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 230
    .line 231
    .line 232
    move-result v2

    .line 233
    int-to-float v9, v2

    .line 234
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 235
    .line 236
    .line 237
    move-result v2

    .line 238
    int-to-float v10, v2

    .line 239
    const/4 v7, 0x0

    .line 240
    const/4 v8, 0x0

    .line 241
    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v6, v4}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 245
    .line 246
    .line 247
    :cond_6
    return-object v1
.end method

.method public final Х()V
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/milk/MilkLoader;->В:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-eqz v4, :cond_0

    .line 8
    .line 9
    invoke-static {v0, v1}, Lcom/maxmpz/milk/MilkLoader;->native_release(J)V

    .line 10
    .line 11
    .line 12
    iput-wide v2, p0, Lcom/maxmpz/milk/MilkLoader;->В:J

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final х(Ljava/lang/String;Ljava/lang/String;IIZ)Lcom/maxmpz/milk/MilkPresetRef;
    .locals 10

    .line 1
    iget-wide v1, p0, Lcom/maxmpz/milk/MilkLoader;->В:J

    .line 2
    .line 3
    const-wide/16 v8, 0x0

    .line 4
    .line 5
    cmp-long v0, v1, v8

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    move-object v0, p0

    .line 10
    move-object v3, p1

    .line 11
    move-object v4, p2

    .line 12
    move v5, p3

    .line 13
    move v6, p4

    .line 14
    move v7, p5

    .line 15
    invoke-direct/range {v0 .. v7}, Lcom/maxmpz/milk/MilkLoader;->native_load_preset_by_uri(JLjava/lang/String;Ljava/lang/String;IIZ)J

    .line 16
    .line 17
    .line 18
    move-result-wide p1

    .line 19
    cmp-long p3, p1, v8

    .line 20
    .line 21
    if-eqz p3, :cond_0

    .line 22
    .line 23
    new-instance p3, Lcom/maxmpz/milk/MilkPresetRef;

    .line 24
    .line 25
    invoke-direct {p3, p1, p2}, Lcom/maxmpz/milk/MilkPresetRef;-><init>(J)V

    .line 26
    .line 27
    .line 28
    return-object p3

    .line 29
    :cond_0
    const/4 p1, 0x0

    .line 30
    return-object p1
.end method
