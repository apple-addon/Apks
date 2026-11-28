.class public final Lcom/auris/milk/MilkLoader;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:I

.field public final B:Landroid/content/Context;

.field public final C:Landroid/graphics/RectF;

.field public H:Ljava/lang/String;

.field public K:I

.field public O:I

.field public P:[Lׅ/f0;

.field public final X:F

.field public final o:Landroid/graphics/RectF;

.field public final p:Landroid/graphics/Paint;

.field public final x:F

.field public y:F

.field public final А:Landroid/content/pm/PackageManager;

.field public В:J

.field public К:I

.field public Н:I

.field public final О:Landroid/graphics/Paint;

.field public Р:Z

.field public final Х:F

.field public final о:Landroid/graphics/Matrix;

.field public final р:Lׅ/wg;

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
    const/4 v0, 0x2

    .line 5
    new-array v0, v0, [Lׅ/f0;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/auris/milk/MilkLoader;->P:[Lׅ/f0;

    .line 8
    .line 9
    new-instance v0, Lׅ/wg;

    .line 10
    .line 11
    invoke-direct {v0}, Lׅ/wg;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/auris/milk/MilkLoader;->р:Lׅ/wg;

    .line 15
    .line 16
    new-instance v1, Landroid/graphics/Paint;

    .line 17
    .line 18
    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, Lcom/auris/milk/MilkLoader;->p:Landroid/graphics/Paint;

    .line 22
    .line 23
    new-instance v1, Landroid/graphics/Paint;

    .line 24
    .line 25
    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Lcom/auris/milk/MilkLoader;->О:Landroid/graphics/Paint;

    .line 29
    .line 30
    const/high16 v1, -0x80000000

    .line 31
    .line 32
    iput v1, p0, Lcom/auris/milk/MilkLoader;->O:I

    .line 33
    .line 34
    new-instance v1, Landroid/graphics/Matrix;

    .line 35
    .line 36
    invoke-direct {v1}, Landroid/graphics/Matrix;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object v1, p0, Lcom/auris/milk/MilkLoader;->о:Landroid/graphics/Matrix;

    .line 40
    .line 41
    new-instance v1, Landroid/graphics/RectF;

    .line 42
    .line 43
    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object v1, p0, Lcom/auris/milk/MilkLoader;->o:Landroid/graphics/RectF;

    .line 47
    .line 48
    new-instance v1, Landroid/graphics/RectF;

    .line 49
    .line 50
    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object v1, p0, Lcom/auris/milk/MilkLoader;->C:Landroid/graphics/RectF;

    .line 54
    .line 55
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, Lcom/auris/milk/MilkLoader;->B:Landroid/content/Context;

    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    iput-object p1, p0, Lcom/auris/milk/MilkLoader;->А:Landroid/content/pm/PackageManager;

    .line 66
    .line 67
    const/high16 p1, -0x1000000

    .line 68
    .line 69
    or-int/2addr p1, p2

    .line 70
    iput p1, p0, Lcom/auris/milk/MilkLoader;->A:I

    .line 71
    .line 72
    iput p3, p0, Lcom/auris/milk/MilkLoader;->х:I

    .line 73
    .line 74
    iput p4, p0, Lcom/auris/milk/MilkLoader;->Х:F

    .line 75
    .line 76
    iput p5, p0, Lcom/auris/milk/MilkLoader;->X:F

    .line 77
    .line 78
    iput p6, p0, Lcom/auris/milk/MilkLoader;->x:F

    .line 79
    .line 80
    iget-object p1, v0, Lׅ/wg;->В:Landroid/graphics/BitmapFactory$Options;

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
    iput p1, v0, Lׅ/wg;->A:I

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
.method public final A(Lׅ/rm;Lׅ/wu0;)Lcom/auris/milk/В;
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    :try_start_0
    iget-wide v2, v1, Lcom/auris/milk/MilkLoader;->В:J

    .line 6
    .line 7
    const-wide/16 v5, 0x0

    .line 8
    .line 9
    cmp-long v7, v2, v5

    .line 10
    .line 11
    if-eqz v7, :cond_15

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    move-object/from16 v2, p1

    .line 16
    .line 17
    check-cast v2, Lׅ/bh;

    .line 18
    .line 19
    invoke-virtual {v2}, Lׅ/bh;->A()Landroid/graphics/Bitmap;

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
    invoke-static {v2}, Lׅ/xg;->А(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    iget v10, v1, Lcom/auris/milk/MilkLoader;->К:I

    .line 30
    .line 31
    iget v3, v0, Lׅ/wu0;->B:I

    .line 32
    .line 33
    if-ltz v3, :cond_1

    .line 34
    .line 35
    iget-object v7, v1, Lcom/auris/milk/MilkLoader;->P:[Lׅ/f0;

    .line 36
    .line 37
    array-length v8, v7

    .line 38
    if-ge v3, v8, :cond_1

    .line 39
    .line 40
    aget-object v3, v7, v3

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :catchall_0
    move-exception v0

    .line 44
    goto/16 :goto_9

    .line 45
    .line 46
    :cond_1
    const/4 v3, 0x0

    .line 47
    :goto_1
    iget v7, v1, Lcom/auris/milk/MilkLoader;->y:F

    .line 48
    .line 49
    iget v8, v1, Lcom/auris/milk/MilkLoader;->у:F

    .line 50
    .line 51
    iget v9, v1, Lcom/auris/milk/MilkLoader;->Х:F

    .line 52
    .line 53
    iget v11, v1, Lcom/auris/milk/MilkLoader;->X:F

    .line 54
    .line 55
    iget v12, v1, Lcom/auris/milk/MilkLoader;->x:F

    .line 56
    .line 57
    const/4 v13, 0x0

    .line 58
    const/4 v14, 0x1

    .line 59
    if-eqz v3, :cond_2

    .line 60
    .line 61
    const/4 v15, 0x1

    .line 62
    goto :goto_2

    .line 63
    :cond_2
    const/4 v15, 0x0

    .line 64
    :goto_2
    if-eqz v15, :cond_5

    .line 65
    .line 66
    iget v9, v3, Lׅ/f0;->B:F

    .line 67
    .line 68
    const/4 v11, 0x0

    .line 69
    cmpl-float v12, v9, v11

    .line 70
    .line 71
    if-ltz v12, :cond_3

    .line 72
    .line 73
    move v8, v9

    .line 74
    :cond_3
    iget v9, v3, Lׅ/f0;->В:F

    .line 75
    .line 76
    cmpl-float v11, v9, v11

    .line 77
    .line 78
    if-ltz v11, :cond_4

    .line 79
    .line 80
    move v7, v9

    .line 81
    :cond_4
    iget v9, v3, Lׅ/f0;->A:F

    .line 82
    .line 83
    iget v11, v3, Lׅ/f0;->х:F

    .line 84
    .line 85
    iget v12, v3, Lׅ/f0;->Х:F

    .line 86
    .line 87
    :cond_5
    move v15, v11

    .line 88
    move v11, v7

    .line 89
    move v7, v15

    .line 90
    move v15, v12

    .line 91
    move v12, v8

    .line 92
    if-eqz v2, :cond_8

    .line 93
    .line 94
    instance-of v8, v3, Lׅ/g0;

    .line 95
    .line 96
    if-nez v8, :cond_6

    .line 97
    .line 98
    iget v8, v1, Lcom/auris/milk/MilkLoader;->х:I

    .line 99
    .line 100
    const/16 v16, 0x0

    .line 101
    .line 102
    const/4 v4, -0x1

    .line 103
    if-ne v8, v4, :cond_7

    .line 104
    .line 105
    iget v4, v1, Lcom/auris/milk/MilkLoader;->K:I

    .line 106
    .line 107
    if-ne v4, v14, :cond_9

    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_6
    const/16 v16, 0x0

    .line 111
    .line 112
    :cond_7
    :goto_3
    invoke-virtual {v1, v2, v0, v3}, Lcom/auris/milk/MilkLoader;->B(Landroid/graphics/Bitmap;Lׅ/wu0;Lׅ/f0;)Landroid/graphics/Bitmap;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    move-wide/from16 v17, v5

    .line 117
    .line 118
    goto :goto_8

    .line 119
    :cond_8
    const/16 v16, 0x0

    .line 120
    .line 121
    :cond_9
    if-nez v2, :cond_b

    .line 122
    .line 123
    :catchall_1
    :cond_a
    :goto_4
    move-wide/from16 v17, v5

    .line 124
    .line 125
    :catchall_2
    :goto_5
    move-object/from16 v2, v16

    .line 126
    .line 127
    goto :goto_8

    .line 128
    :cond_b
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    if-lez v3, :cond_a

    .line 133
    .line 134
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 135
    .line 136
    .line 137
    move-result v3

    .line 138
    if-gtz v3, :cond_c

    .line 139
    .line 140
    goto :goto_4

    .line 141
    :cond_c
    invoke-virtual {v1, v0}, Lcom/auris/milk/MilkLoader;->X(Lׅ/wu0;)I

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 146
    .line 147
    .line 148
    move-result v4

    .line 149
    if-gt v4, v3, :cond_e

    .line 150
    .line 151
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 152
    .line 153
    .line 154
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 155
    if-le v4, v3, :cond_d

    .line 156
    .line 157
    goto :goto_6

    .line 158
    :cond_d
    const/4 v4, 0x0

    .line 159
    goto :goto_7

    .line 160
    :cond_e
    :goto_6
    const/4 v4, 0x1

    .line 161
    :goto_7
    :try_start_1
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 162
    .line 163
    move-wide/from16 v17, v5

    .line 164
    .line 165
    const/16 v5, 0x1a

    .line 166
    .line 167
    if-lt v8, v5, :cond_f

    .line 168
    .line 169
    :try_start_2
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 170
    .line 171
    .line 172
    move-result-object v5

    .line 173
    sget-object v6, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    .line 174
    .line 175
    if-ne v5, v6, :cond_f

    .line 176
    .line 177
    sget-object v5, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 178
    .line 179
    invoke-virtual {v2, v5, v13}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    if-nez v2, :cond_f

    .line 184
    .line 185
    goto :goto_5

    .line 186
    :cond_f
    if-eqz v4, :cond_11

    .line 187
    .line 188
    iget v4, v1, Lcom/auris/milk/MilkLoader;->К:I

    .line 189
    .line 190
    if-nez v4, :cond_10

    .line 191
    .line 192
    const/4 v13, 0x1

    .line 193
    :cond_10
    iget-object v4, v1, Lcom/auris/milk/MilkLoader;->р:Lׅ/wg;

    .line 194
    .line 195
    iget-object v5, v4, Lׅ/wg;->K:Landroid/graphics/Paint;

    .line 196
    .line 197
    invoke-virtual {v5, v13}, Landroid/graphics/Paint;->setFilterBitmap(Z)V

    .line 198
    .line 199
    .line 200
    iput v3, v4, Lׅ/wg;->B:I

    .line 201
    .line 202
    iput v3, v4, Lׅ/wg;->А:I

    .line 203
    .line 204
    invoke-static {v2, v4}, Lׅ/xg;->B(Landroid/graphics/Bitmap;Lׅ/wg;)Landroid/graphics/Bitmap;

    .line 205
    .line 206
    .line 207
    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 208
    :cond_11
    :goto_8
    :try_start_3
    iget v3, v1, Lcom/auris/milk/MilkLoader;->Н:I

    .line 209
    .line 210
    if-lez v3, :cond_13

    .line 211
    .line 212
    sget-object v3, Lׅ/wu0;->x:Lׅ/wu0;

    .line 213
    .line 214
    if-ne v0, v3, :cond_12

    .line 215
    .line 216
    iget-boolean v0, v1, Lcom/auris/milk/MilkLoader;->Р:Z

    .line 217
    .line 218
    if-eqz v0, :cond_13

    .line 219
    .line 220
    :cond_12
    invoke-virtual {v1, v2}, Lcom/auris/milk/MilkLoader;->В(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 221
    .line 222
    .line 223
    move-result-object v2

    .line 224
    :cond_13
    move v14, v7

    .line 225
    iget-wide v7, v1, Lcom/auris/milk/MilkLoader;->В:J

    .line 226
    .line 227
    move v13, v9

    .line 228
    move-object v9, v2

    .line 229
    invoke-static/range {v7 .. v15}, Lcom/auris/milk/MilkLoader;->native_load_aa(JLandroid/graphics/Bitmap;IFFFFF)J

    .line 230
    .line 231
    .line 232
    move-result-wide v2

    .line 233
    cmp-long v0, v2, v17

    .line 234
    .line 235
    if-eqz v0, :cond_16

    .line 236
    .line 237
    new-instance v0, Lcom/auris/milk/В;

    .line 238
    .line 239
    invoke-direct {v0, v2, v3}, Lcom/auris/milk/В;-><init>(J)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 240
    .line 241
    .line 242
    if-eqz p1, :cond_14

    .line 243
    .line 244
    invoke-interface/range {p1 .. p1}, Lׅ/rm;->В()V

    .line 245
    .line 246
    .line 247
    :cond_14
    return-object v0

    .line 248
    :cond_15
    const/16 v16, 0x0

    .line 249
    .line 250
    :cond_16
    if-eqz p1, :cond_17

    .line 251
    .line 252
    invoke-interface/range {p1 .. p1}, Lׅ/rm;->В()V

    .line 253
    .line 254
    .line 255
    :cond_17
    return-object v16

    .line 256
    :goto_9
    if-eqz p1, :cond_18

    .line 257
    .line 258
    invoke-interface/range {p1 .. p1}, Lׅ/rm;->В()V

    .line 259
    .line 260
    .line 261
    :cond_18
    throw v0
.end method

.method public final B(Landroid/graphics/Bitmap;Lׅ/wu0;Lׅ/f0;)Landroid/graphics/Bitmap;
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
    invoke-virtual {v0, v3}, Lcom/auris/milk/MilkLoader;->X(Lׅ/wu0;)I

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
    sget-object v6, Lׅ/qq0;->p:Lׅ/s31;

    .line 35
    .line 36
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    sget-object v6, Lׅ/tz1;->A:Lׅ/tz1;

    .line 40
    .line 41
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    sget-object v6, Lׅ/tz1;->х:Lׅ/tz1;

    .line 45
    .line 46
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    sget-object v6, Lׅ/tz1;->Х:Lׅ/tz1;

    .line 50
    .line 51
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    sget-object v6, Lׅ/tz1;->X:Lׅ/tz1;

    .line 55
    .line 56
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    sget-object v6, Lׅ/tz1;->x:Lׅ/tz1;

    .line 60
    .line 61
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    sget-object v6, Lׅ/tz1;->y:Lׅ/tz1;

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
    new-instance v6, Lׅ/dn;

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
    new-array v9, v9, [Lׅ/s31;

    .line 163
    .line 164
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    check-cast v5, [Lׅ/s31;

    .line 169
    .line 170
    :goto_3
    invoke-direct {v6, v8, v5}, Lׅ/dn;-><init>([I[Lׅ/s31;)V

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
    iget-object v1, v6, Lׅ/dn;->X:Ljava/lang/Object;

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
    new-instance v6, Lׅ/k9;

    .line 188
    .line 189
    invoke-direct {v6, v3}, Lׅ/lv1;-><init>(I)V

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
    check-cast v12, Lׅ/t31;

    .line 207
    .line 208
    iget v13, v12, Lׅ/t31;->х:I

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
    check-cast v13, Lׅ/tz1;

    .line 230
    .line 231
    iget-object v14, v13, Lׅ/tz1;->А:[F

    .line 232
    .line 233
    iget-object v15, v13, Lׅ/tz1;->В:[F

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
    check-cast v9, Lׅ/t31;

    .line 296
    .line 297
    invoke-virtual {v9}, Lׅ/t31;->B()[F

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
    iget-object v12, v13, Lׅ/tz1;->B:[F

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
    iget v1, v9, Lׅ/t31;->A:I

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
    invoke-virtual {v9}, Lׅ/t31;->B()[F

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
    iget v1, v11, Lׅ/t31;->х:I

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
    iget-object v3, v13, Lׅ/tz1;->А:[F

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
    iget v12, v9, Lׅ/t31;->х:I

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
    iget v1, v14, Lׅ/t31;->A:I

    .line 459
    .line 460
    const/4 v3, 0x1

    .line 461
    invoke-virtual {v5, v1, v3}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 462
    .line 463
    .line 464
    :cond_14
    invoke-virtual {v6, v13, v14}, Lׅ/lv1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v3, v0, Lcom/auris/milk/MilkLoader;->х:I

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
    instance-of v1, v2, Lׅ/g0;

    .line 487
    .line 488
    if-eqz v1, :cond_17

    .line 489
    .line 490
    move-object v1, v2

    .line 491
    check-cast v1, Lׅ/g0;

    .line 492
    .line 493
    iget v3, v1, Lׅ/g0;->X:I

    .line 494
    .line 495
    :cond_17
    iget v1, v0, Lcom/auris/milk/MilkLoader;->A:I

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
    sget-object v2, Lׅ/tz1;->A:Lׅ/tz1;

    .line 513
    .line 514
    invoke-virtual {v6, v2}, Lׅ/lv1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 515
    .line 516
    .line 517
    move-result-object v2

    .line 518
    check-cast v2, Lׅ/t31;

    .line 519
    .line 520
    if-eqz v2, :cond_1d

    .line 521
    .line 522
    iget v1, v2, Lׅ/t31;->A:I

    .line 523
    .line 524
    goto :goto_11

    .line 525
    :cond_18
    sget-object v2, Lׅ/tz1;->y:Lׅ/tz1;

    .line 526
    .line 527
    invoke-virtual {v6, v2}, Lׅ/lv1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 528
    .line 529
    .line 530
    move-result-object v2

    .line 531
    check-cast v2, Lׅ/t31;

    .line 532
    .line 533
    if-eqz v2, :cond_1d

    .line 534
    .line 535
    iget v1, v2, Lׅ/t31;->A:I

    .line 536
    .line 537
    goto :goto_11

    .line 538
    :cond_19
    sget-object v2, Lׅ/tz1;->x:Lׅ/tz1;

    .line 539
    .line 540
    invoke-virtual {v6, v2}, Lׅ/lv1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 541
    .line 542
    .line 543
    move-result-object v2

    .line 544
    check-cast v2, Lׅ/t31;

    .line 545
    .line 546
    if-eqz v2, :cond_1d

    .line 547
    .line 548
    iget v1, v2, Lׅ/t31;->A:I

    .line 549
    .line 550
    goto :goto_11

    .line 551
    :cond_1a
    sget-object v2, Lׅ/tz1;->X:Lׅ/tz1;

    .line 552
    .line 553
    invoke-virtual {v6, v2}, Lׅ/lv1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 554
    .line 555
    .line 556
    move-result-object v2

    .line 557
    check-cast v2, Lׅ/t31;

    .line 558
    .line 559
    if-eqz v2, :cond_1d

    .line 560
    .line 561
    iget v1, v2, Lׅ/t31;->A:I

    .line 562
    .line 563
    goto :goto_11

    .line 564
    :cond_1b
    sget-object v2, Lׅ/tz1;->Х:Lׅ/tz1;

    .line 565
    .line 566
    invoke-virtual {v6, v2}, Lׅ/lv1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 567
    .line 568
    .line 569
    move-result-object v2

    .line 570
    check-cast v2, Lׅ/t31;

    .line 571
    .line 572
    if-eqz v2, :cond_1d

    .line 573
    .line 574
    iget v1, v2, Lׅ/t31;->A:I

    .line 575
    .line 576
    goto :goto_11

    .line 577
    :cond_1c
    sget-object v2, Lׅ/tz1;->х:Lׅ/tz1;

    .line 578
    .line 579
    invoke-virtual {v6, v2}, Lׅ/lv1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 580
    .line 581
    .line 582
    move-result-object v2

    .line 583
    check-cast v2, Lׅ/t31;

    .line 584
    .line 585
    if-eqz v2, :cond_1d

    .line 586
    .line 587
    iget v1, v2, Lׅ/t31;->A:I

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
    iget-object v3, v0, Lcom/auris/milk/MilkLoader;->р:Lׅ/wg;

    .line 598
    .line 599
    iget-object v4, v3, Lׅ/wg;->К:Landroid/graphics/Canvas;

    .line 600
    .line 601
    invoke-virtual {v4, v2}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 602
    .line 603
    .line 604
    sget-object v3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 605
    .line 606
    iget-object v9, v0, Lcom/auris/milk/MilkLoader;->p:Landroid/graphics/Paint;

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

.method public final X(Lׅ/wu0;)I
    .locals 3

    .line 1
    iget v0, p0, Lcom/auris/milk/MilkLoader;->K:I

    .line 2
    .line 3
    iget p1, p1, Lׅ/wu0;->B:I

    .line 4
    .line 5
    if-ltz p1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auris/milk/MilkLoader;->P:[Lׅ/f0;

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
    iget p1, p1, Lׅ/f0;->А:I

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
    iget-wide v0, p0, Lcom/auris/milk/MilkLoader;->В:J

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
    iget-object v0, p0, Lcom/auris/milk/MilkLoader;->А:Landroid/content/pm/PackageManager;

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
    iget-object v0, p0, Lcom/auris/milk/MilkLoader;->А:Landroid/content/pm/PackageManager;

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
    iget-wide v0, p0, Lcom/auris/milk/MilkLoader;->В:J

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
    invoke-static {v0, v1, p1, p2}, Lcom/auris/milk/MilkLoader;->native_set_renderer_egl_context(JJ)Z

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final А(Landroid/content/res/AssetManager;Ljava/lang/String;Ljava/lang/String;III)V
    .locals 7

    .line 1
    iget-wide v0, p0, Lcom/auris/milk/MilkLoader;->В:J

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
    invoke-static {}, Lׅ/yu0;->о()I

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
    invoke-static/range {v0 .. v6}, Lcom/auris/milk/MilkLoader;->native_create(Landroid/content/res/AssetManager;Ljava/lang/String;Ljava/lang/String;IIII)J

    .line 29
    .line 30
    .line 31
    move-result-wide p1

    .line 32
    iput-wide p1, p0, Lcom/auris/milk/MilkLoader;->В:J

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

.method public final В(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    if-eqz v1, :cond_5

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
    if-lt v2, v3, :cond_5

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isMutable()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    const/4 v4, 0x1

    .line 19
    const/4 v5, 0x0

    .line 20
    if-nez v2, :cond_0

    .line 21
    .line 22
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 23
    .line 24
    invoke-virtual {v1, v2, v4}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-nez v1, :cond_0

    .line 29
    .line 30
    return-object v5

    .line 31
    :cond_0
    iget-object v2, v0, Lcom/auris/milk/MilkLoader;->р:Lׅ/wg;

    .line 32
    .line 33
    iget-object v6, v2, Lׅ/wg;->К:Landroid/graphics/Canvas;

    .line 34
    .line 35
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 36
    .line 37
    .line 38
    move-result v7

    .line 39
    const/4 v8, 0x0

    .line 40
    const/16 v9, 0x20

    .line 41
    .line 42
    if-ge v7, v9, :cond_1

    .line 43
    .line 44
    iget-object v7, v2, Lׅ/wg;->K:Landroid/graphics/Paint;

    .line 45
    .line 46
    invoke-virtual {v7, v8}, Landroid/graphics/Paint;->setFilterBitmap(Z)V

    .line 47
    .line 48
    .line 49
    iput v9, v2, Lׅ/wg;->B:I

    .line 50
    .line 51
    iput v9, v2, Lׅ/wg;->А:I

    .line 52
    .line 53
    invoke-static {v1, v2}, Lׅ/xg;->B(Landroid/graphics/Bitmap;Lׅ/wg;)Landroid/graphics/Bitmap;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    :cond_1
    invoke-virtual {v6, v1}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 65
    .line 66
    .line 67
    move-result v7

    .line 68
    iget v9, v0, Lcom/auris/milk/MilkLoader;->Н:I

    .line 69
    .line 70
    iget-object v11, v0, Lcom/auris/milk/MilkLoader;->О:Landroid/graphics/Paint;

    .line 71
    .line 72
    if-lez v9, :cond_4

    .line 73
    .line 74
    invoke-virtual {v11}, Landroid/graphics/Paint;->getShader()Landroid/graphics/Shader;

    .line 75
    .line 76
    .line 77
    move-result-object v9

    .line 78
    iget v10, v0, Lcom/auris/milk/MilkLoader;->O:I

    .line 79
    .line 80
    iget v12, v0, Lcom/auris/milk/MilkLoader;->Н:I

    .line 81
    .line 82
    const/4 v13, 0x0

    .line 83
    if-ne v10, v12, :cond_2

    .line 84
    .line 85
    instance-of v10, v9, Landroid/graphics/LinearGradient;

    .line 86
    .line 87
    if-eqz v10, :cond_2

    .line 88
    .line 89
    check-cast v9, Landroid/graphics/LinearGradient;

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_2
    int-to-float v9, v12

    .line 93
    const/high16 v10, 0x41200000    # 10.0f

    .line 94
    .line 95
    invoke-static {v9, v13, v10}, Lcom/auris/utils/Utils;->H(FFF)F

    .line 96
    .line 97
    .line 98
    move-result v9

    .line 99
    const/high16 v10, 0x3f400000    # 0.75f

    .line 100
    .line 101
    const v12, 0x3dcccccd    # 0.1f

    .line 102
    .line 103
    .line 104
    invoke-static {v9, v10, v12}, Lcom/auris/utils/Utils;->p(FFF)F

    .line 105
    .line 106
    .line 107
    move-result v10

    .line 108
    const/high16 v12, 0x3f800000    # 1.0f

    .line 109
    .line 110
    const v14, 0x3f59999a    # 0.85f

    .line 111
    .line 112
    .line 113
    invoke-static {v9, v12, v14}, Lcom/auris/utils/Utils;->p(FFF)F

    .line 114
    .line 115
    .line 116
    move-result v12

    .line 117
    iget-object v14, v0, Lcom/auris/milk/MilkLoader;->B:Landroid/content/Context;

    .line 118
    .line 119
    iget-object v15, v0, Lcom/auris/milk/MilkLoader;->H:Ljava/lang/String;

    .line 120
    .line 121
    invoke-static {v14, v15}, Lׅ/hn;->В(Landroid/content/Context;Ljava/lang/String;)I

    .line 122
    .line 123
    .line 124
    move-result v14

    .line 125
    const v15, 0xffffff

    .line 126
    .line 127
    .line 128
    and-int/2addr v14, v15

    .line 129
    const/16 v15, 0xff

    .line 130
    .line 131
    const/16 v16, 0x2

    .line 132
    .line 133
    if-eqz v14, :cond_3

    .line 134
    .line 135
    const/high16 v3, 0x432a0000    # 170.0f

    .line 136
    .line 137
    const/16 v17, 0x1

    .line 138
    .line 139
    const/high16 v4, 0x437f0000    # 255.0f

    .line 140
    .line 141
    invoke-static {v9, v3, v4}, Lcom/auris/utils/Utils;->p(FFF)F

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 146
    .line 147
    .line 148
    move-result v3

    .line 149
    and-int/2addr v15, v3

    .line 150
    goto :goto_0

    .line 151
    :cond_3
    const/16 v17, 0x1

    .line 152
    .line 153
    :goto_0
    shl-int/lit8 v3, v15, 0x18

    .line 154
    .line 155
    or-int/2addr v3, v14

    .line 156
    new-instance v18, Landroid/graphics/LinearGradient;

    .line 157
    .line 158
    filled-new-array {v8, v8, v3}, [I

    .line 159
    .line 160
    .line 161
    move-result-object v23

    .line 162
    const/4 v3, 0x3

    .line 163
    new-array v3, v3, [F

    .line 164
    .line 165
    aput v13, v3, v8

    .line 166
    .line 167
    aput v10, v3, v17

    .line 168
    .line 169
    aput v12, v3, v16

    .line 170
    .line 171
    sget-object v25, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 172
    .line 173
    const/16 v19, 0x0

    .line 174
    .line 175
    const/16 v20, 0x0

    .line 176
    .line 177
    const/16 v21, 0x0

    .line 178
    .line 179
    const/high16 v22, 0x44800000    # 1024.0f

    .line 180
    .line 181
    move-object/from16 v24, v3

    .line 182
    .line 183
    invoke-direct/range {v18 .. v25}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 184
    .line 185
    .line 186
    move-object/from16 v9, v18

    .line 187
    .line 188
    invoke-virtual {v11, v9}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 189
    .line 190
    .line 191
    iget v3, v0, Lcom/auris/milk/MilkLoader;->Н:I

    .line 192
    .line 193
    iput v3, v0, Lcom/auris/milk/MilkLoader;->O:I

    .line 194
    .line 195
    :goto_1
    iget-object v3, v0, Lcom/auris/milk/MilkLoader;->о:Landroid/graphics/Matrix;

    .line 196
    .line 197
    invoke-virtual {v3}, Landroid/graphics/Matrix;->reset()V

    .line 198
    .line 199
    .line 200
    iget-object v4, v0, Lcom/auris/milk/MilkLoader;->o:Landroid/graphics/RectF;

    .line 201
    .line 202
    const/high16 v8, 0x44800000    # 1024.0f

    .line 203
    .line 204
    invoke-virtual {v4, v13, v13, v8, v8}, Landroid/graphics/RectF;->set(FFFF)V

    .line 205
    .line 206
    .line 207
    int-to-float v2, v2

    .line 208
    int-to-float v7, v7

    .line 209
    iget-object v8, v0, Lcom/auris/milk/MilkLoader;->C:Landroid/graphics/RectF;

    .line 210
    .line 211
    invoke-virtual {v8, v13, v13, v2, v7}, Landroid/graphics/RectF;->set(FFFF)V

    .line 212
    .line 213
    .line 214
    sget-object v2, Landroid/graphics/Matrix$ScaleToFit;->FILL:Landroid/graphics/Matrix$ScaleToFit;

    .line 215
    .line 216
    invoke-virtual {v3, v4, v8, v2}, Landroid/graphics/Matrix;->setRectToRect(Landroid/graphics/RectF;Landroid/graphics/RectF;Landroid/graphics/Matrix$ScaleToFit;)Z

    .line 217
    .line 218
    .line 219
    invoke-virtual {v9, v3}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 220
    .line 221
    .line 222
    :cond_4
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 223
    .line 224
    .line 225
    move-result v2

    .line 226
    int-to-float v9, v2

    .line 227
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 228
    .line 229
    .line 230
    move-result v2

    .line 231
    int-to-float v10, v2

    .line 232
    const/4 v7, 0x0

    .line 233
    const/4 v8, 0x0

    .line 234
    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v6, v5}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 238
    .line 239
    .line 240
    :cond_5
    return-object v1
.end method

.method public final Х()V
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/auris/milk/MilkLoader;->В:J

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
    invoke-static {v0, v1}, Lcom/auris/milk/MilkLoader;->native_release(J)V

    .line 10
    .line 11
    .line 12
    iput-wide v2, p0, Lcom/auris/milk/MilkLoader;->В:J

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final х(Ljava/lang/String;Ljava/lang/String;IIZ)Lcom/auris/milk/MilkPresetRef;
    .locals 10

    .line 1
    iget-wide v1, p0, Lcom/auris/milk/MilkLoader;->В:J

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
    invoke-direct/range {v0 .. v7}, Lcom/auris/milk/MilkLoader;->native_load_preset_by_uri(JLjava/lang/String;Ljava/lang/String;IIZ)J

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
    new-instance p3, Lcom/auris/milk/MilkPresetRef;

    .line 24
    .line 25
    invoke-direct {p3, p1, p2}, Lcom/auris/milk/MilkPresetRef;-><init>(J)V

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
