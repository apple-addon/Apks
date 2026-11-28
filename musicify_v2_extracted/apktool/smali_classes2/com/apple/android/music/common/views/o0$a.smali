.class public final Lcom/apple/android/music/common/views/o0$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/g<",
        "Ljava/lang/Boolean;",
        "Lcom/apple/android/mediaservices/utils/b<",
        "Ljava/io/File;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lcom/apple/android/music/common/views/o0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/o0;Landroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/o0$a;->b:Lcom/apple/android/music/common/views/o0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/views/o0$a;->a:Landroid/content/Context;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Ljava/lang/Boolean;

    .line 6
    .line 7
    sget v2, Lcom/apple/android/music/common/views/o0;->h:I

    .line 8
    .line 9
    iget-object v2, v0, Lcom/apple/android/music/common/views/o0$a;->b:Lcom/apple/android/music/common/views/o0;

    .line 10
    .line 11
    iget-boolean v3, v2, Lcom/apple/android/music/common/views/o0;->e:Z

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v3, 0x0

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    new-instance v0, Lcom/apple/android/mediaservices/utils/b;

    .line 21
    .line 22
    invoke-direct {v0, v3}, Lcom/apple/android/mediaservices/utils/b;-><init>(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-object v0

    .line 26
    :cond_0
    iget-object v9, v0, Lcom/apple/android/music/common/views/o0$a;->a:Landroid/content/Context;

    .line 27
    .line 28
    sget v0, Lcom/apple/android/music/utils/f1;->a:I

    .line 29
    .line 30
    invoke-virtual {v9}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget v0, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 39
    .line 40
    iget-object v1, v2, Lcom/apple/android/music/common/views/o0;->g:Lcom/apple/android/music/model/CollectionItemView;

    .line 41
    .line 42
    if-eqz v1, :cond_3

    .line 43
    .line 44
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const-string v4, "instagram"

    .line 49
    .line 50
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_3

    .line 55
    .line 56
    const/16 v1, 0x2d0

    .line 57
    .line 58
    if-le v0, v1, :cond_1

    .line 59
    .line 60
    mul-int/lit8 v1, v0, 0x12

    .line 61
    .line 62
    int-to-float v1, v1

    .line 63
    const/high16 v4, 0x41100000    # 9.0f

    .line 64
    .line 65
    div-float/2addr v1, v4

    .line 66
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    invoke-virtual {v9}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-virtual {v5}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    iget v5, v5, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 79
    .line 80
    if-le v1, v5, :cond_2

    .line 81
    .line 82
    mul-int/lit8 v1, v0, 0x10

    .line 83
    .line 84
    int-to-float v1, v1

    .line 85
    div-float/2addr v1, v4

    .line 86
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    invoke-static {v5, v1}, Ljava/lang/Math;->min(II)I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    goto :goto_0

    .line 95
    :cond_1
    const/16 v0, 0x500

    .line 96
    .line 97
    move/from16 v17, v1

    .line 98
    .line 99
    move v1, v0

    .line 100
    move/from16 v0, v17

    .line 101
    .line 102
    :cond_2
    :goto_0
    move v5, v0

    .line 103
    move v6, v1

    .line 104
    goto :goto_1

    .line 105
    :cond_3
    invoke-virtual {v9}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    iget v1, v1, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :goto_1
    iget-boolean v0, v2, Lcom/apple/android/music/common/views/o0;->e:Z

    .line 117
    .line 118
    if-eqz v0, :cond_4

    .line 119
    .line 120
    new-instance v0, Lcom/apple/android/mediaservices/utils/b;

    .line 121
    .line 122
    invoke-direct {v0, v3}, Lcom/apple/android/mediaservices/utils/b;-><init>(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    return-object v0

    .line 126
    :cond_4
    iget-object v0, v2, Lcom/apple/android/music/common/views/o0;->f:Landroid/graphics/Bitmap;

    .line 127
    .line 128
    sget v1, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->b0:F

    .line 129
    .line 130
    new-instance v1, Ljava/util/ArrayList;

    .line 131
    .line 132
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 133
    .line 134
    .line 135
    const/16 v4, 0x18

    .line 136
    .line 137
    int-to-float v4, v4

    .line 138
    const/high16 v7, 0x447a0000    # 1000.0f

    .line 139
    .line 140
    div-float v10, v7, v4

    .line 141
    .line 142
    invoke-virtual {v9}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    const v7, 0x7f07051e

    .line 147
    .line 148
    .line 149
    invoke-virtual {v4, v7}, Landroid/content/res/Resources;->getDimension(I)F

    .line 150
    .line 151
    .line 152
    move-result v4

    .line 153
    const/high16 v7, 0x40000000    # 2.0f

    .line 154
    .line 155
    div-float/2addr v4, v7

    .line 156
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 157
    .line 158
    .line 159
    move-result v4

    .line 160
    sget-object v7, Lcom/google/android/renderscript/Toolkit;->a:Lcom/google/android/renderscript/Toolkit;

    .line 161
    .line 162
    const-string v7, "inputBitmap"

    .line 163
    .line 164
    invoke-static {v0, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    invoke-static {v0, v4, v4}, Lcom/google/android/renderscript/Toolkit;->b(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getWidth()I

    .line 172
    .line 173
    .line 174
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getHeight()I

    .line 175
    .line 176
    .line 177
    const-wide/16 v7, 0x0

    .line 178
    .line 179
    :cond_5
    const-wide/16 v11, 0x1

    .line 180
    .line 181
    cmp-long v0, v7, v11

    .line 182
    .line 183
    if-gez v0, :cond_6

    .line 184
    .line 185
    invoke-static/range {v4 .. v9}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->b(Landroid/graphics/Bitmap;IIJLandroid/content/Context;)Landroid/graphics/Bitmap;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    invoke-static {v10}, Ljava/lang/Math;->round(F)I

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    int-to-long v11, v0

    .line 197
    add-long/2addr v7, v11

    .line 198
    invoke-static {}, Landroid/os/Debug;->getNativeHeapSize()J

    .line 199
    .line 200
    .line 201
    move-result-wide v11

    .line 202
    invoke-static {}, Landroid/os/Debug;->getNativeHeapFreeSize()J

    .line 203
    .line 204
    .line 205
    move-result-wide v13

    .line 206
    sub-long v13, v11, v13

    .line 207
    .line 208
    const-wide/16 v15, 0x64

    .line 209
    .line 210
    mul-long/2addr v13, v15

    .line 211
    long-to-float v0, v13

    .line 212
    long-to-float v11, v11

    .line 213
    div-float/2addr v0, v11

    .line 214
    const/high16 v11, 0x42c60000    # 99.0f

    .line 215
    .line 216
    cmpl-float v0, v0, v11

    .line 217
    .line 218
    if-lez v0, :cond_5

    .line 219
    .line 220
    :cond_6
    sget v0, Lcom/apple/android/music/common/views/o0;->h:I

    .line 221
    .line 222
    invoke-static {}, Lcom/apple/android/music/utils/f1;->g()Landroid/util/DisplayMetrics;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    iget v0, v0, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 227
    .line 228
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    if-eqz v0, :cond_7

    .line 233
    .line 234
    new-instance v0, Lcom/apple/android/mediaservices/utils/b;

    .line 235
    .line 236
    invoke-direct {v0, v3}, Lcom/apple/android/mediaservices/utils/b;-><init>(Ljava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    return-object v0

    .line 240
    :cond_7
    invoke-virtual {v9, v3}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    new-instance v4, Ljava/io/File;

    .line 245
    .line 246
    new-instance v5, Ljava/lang/StringBuilder;

    .line 247
    .line 248
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    const-string v0, "/"

    .line 259
    .line 260
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    invoke-virtual {v2}, Lcom/apple/android/music/common/views/o0;->getBitmapName()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 268
    .line 269
    .line 270
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    invoke-direct {v4, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    iget-boolean v0, v2, Lcom/apple/android/music/common/views/o0;->e:Z

    .line 281
    .line 282
    if-eqz v0, :cond_8

    .line 283
    .line 284
    new-instance v0, Lcom/apple/android/mediaservices/utils/b;

    .line 285
    .line 286
    invoke-direct {v0, v3}, Lcom/apple/android/mediaservices/utils/b;-><init>(Ljava/lang/Object;)V

    .line 287
    .line 288
    .line 289
    return-object v0

    .line 290
    :cond_8
    :try_start_0
    new-instance v2, Ljava/io/FileOutputStream;

    .line 291
    .line 292
    invoke-direct {v2, v4}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 293
    .line 294
    .line 295
    const/4 v0, 0x0

    .line 296
    :try_start_1
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    check-cast v0, Landroid/graphics/Bitmap;

    .line 301
    .line 302
    sget-object v1, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    .line 303
    .line 304
    const/16 v5, 0x64

    .line 305
    .line 306
    invoke-virtual {v0, v1, v5, v2}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 307
    .line 308
    .line 309
    invoke-virtual {v2}, Ljava/io/OutputStream;->flush()V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v2}, Ljava/io/FileOutputStream;->close()V

    .line 313
    .line 314
    .line 315
    new-instance v0, Lcom/apple/android/mediaservices/utils/b;

    .line 316
    .line 317
    invoke-direct {v0, v4}, Lcom/apple/android/mediaservices/utils/b;-><init>(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 318
    .line 319
    .line 320
    invoke-virtual {v2}, Ljava/io/FileOutputStream;->close()V

    .line 321
    .line 322
    .line 323
    return-object v0

    .line 324
    :catchall_0
    move-exception v0

    .line 325
    move-object v3, v2

    .line 326
    goto :goto_2

    .line 327
    :catchall_1
    move-exception v0

    .line 328
    goto :goto_2

    .line 329
    :catch_0
    move-object v2, v3

    .line 330
    :catch_1
    :try_start_2
    new-instance v0, Lcom/apple/android/mediaservices/utils/b;

    .line 331
    .line 332
    invoke-direct {v0, v3}, Lcom/apple/android/mediaservices/utils/b;-><init>(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 333
    .line 334
    .line 335
    if-eqz v2, :cond_9

    .line 336
    .line 337
    invoke-virtual {v2}, Ljava/io/FileOutputStream;->close()V

    .line 338
    .line 339
    .line 340
    :cond_9
    return-object v0

    .line 341
    :goto_2
    if-eqz v3, :cond_a

    .line 342
    .line 343
    invoke-virtual {v3}, Ljava/io/FileOutputStream;->close()V

    .line 344
    .line 345
    .line 346
    :cond_a
    throw v0
.end method
