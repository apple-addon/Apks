.class public final Lׅ/z5;
.super Lׅ/i;
.source "_"

# interfaces
.implements Lׅ/n;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public final D:Lcom/maxmpz/widget/MsgBus;

.field public final E:Lׅ/bf1;

.field public m:Lׅ/s;

.field public n:Lׅ/fv;

.field public q:Lׅ/g;

.field public r:Lׅ/g;

.field public final s:Lׅ/vg;

.field public final t:Lׅ/vg;

.field public final u:I

.field public final v:Ljava/lang/Object;

.field public w:I

.field public final z:Lcom/maxmpz/widget/MsgBus;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/Application;Landroid/content/res/Resources$Theme;Lׅ/bf1;)V
    .locals 4

    .line 1
    sget-object v0, Lׅ/kx1;->А:Landroid/util/TypedValue;

    .line 2
    .line 3
    const v1, 0x7f01046f

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-virtual {p2, v1, v0, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 8
    .line 9
    .line 10
    iget v1, v0, Landroid/util/TypedValue;->resourceId:I

    .line 11
    .line 12
    const v3, 0x7f010470

    .line 13
    .line 14
    .line 15
    invoke-virtual {p2, v3, v0, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 16
    .line 17
    .line 18
    iget p2, v0, Landroid/util/TypedValue;->resourceId:I

    .line 19
    .line 20
    invoke-direct {p0, p1, v1, p2}, Lׅ/i;-><init>(Lcom/maxmpz/audioplayer/Application;II)V

    .line 21
    .line 22
    .line 23
    new-instance p2, Ljava/lang/Object;

    .line 24
    .line 25
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object p2, p0, Lׅ/z5;->v:Ljava/lang/Object;

    .line 29
    .line 30
    iput v2, p0, Lׅ/z5;->w:I

    .line 31
    .line 32
    iput-object p3, p0, Lׅ/z5;->E:Lׅ/bf1;

    .line 33
    .line 34
    new-instance p2, Lׅ/vg;

    .line 35
    .line 36
    iget-object p3, p0, Lׅ/i;->H:Lׅ/vg;

    .line 37
    .line 38
    invoke-direct {p2, p3}, Lׅ/vg;-><init>(Lׅ/vg;)V

    .line 39
    .line 40
    .line 41
    iput-object p2, p0, Lׅ/z5;->s:Lׅ/vg;

    .line 42
    .line 43
    iget-object p3, p0, Lׅ/i;->H:Lׅ/vg;

    .line 44
    .line 45
    iget p3, p3, Lׅ/vg;->A:I

    .line 46
    .line 47
    iput p3, p0, Lׅ/z5;->u:I

    .line 48
    .line 49
    new-instance p3, Lׅ/vg;

    .line 50
    .line 51
    invoke-direct {p3}, Lׅ/vg;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object p3, p0, Lׅ/z5;->t:Lׅ/vg;

    .line 55
    .line 56
    iget-object v0, p3, Lׅ/vg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 57
    .line 58
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 59
    .line 60
    iput-object v1, v0, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 61
    .line 62
    const/4 v0, 0x0

    .line 63
    iput v0, p3, Lׅ/vg;->A:I

    .line 64
    .line 65
    iget v0, p0, Lׅ/i;->p:I

    .line 66
    .line 67
    iput v0, p2, Lׅ/vg;->А:I

    .line 68
    .line 69
    iput v0, p3, Lׅ/vg;->B:I

    .line 70
    .line 71
    const p2, 0x7f0d015b

    .line 72
    .line 73
    .line 74
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    iput-object p2, p0, Lׅ/z5;->z:Lcom/maxmpz/widget/MsgBus;

    .line 79
    .line 80
    const p3, 0x7f0d015c

    .line 81
    .line 82
    .line 83
    invoke-static {p1, p3}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    iput-object p1, p0, Lׅ/z5;->D:Lcom/maxmpz/widget/MsgBus;

    .line 88
    .line 89
    invoke-interface {p2, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 90
    .line 91
    .line 92
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 93
    .line 94
    .line 95
    sget-object p1, Lׅ/p20;->w:Lׅ/mt1;

    .line 96
    .line 97
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 98
    .line 99
    iput-boolean p1, p0, Lׅ/i;->i:Z

    .line 100
    .line 101
    return-void
.end method

.method public static c(Lׅ/z5;Lׅ/fv;Lׅ/q;)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v5, p2

    .line 6
    .line 7
    iget-object v3, v1, Lׅ/z5;->v:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v3

    .line 10
    :try_start_0
    iget v0, v5, Lׅ/q;->O:I

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget v4, v1, Lׅ/z5;->w:I

    .line 15
    .line 16
    sub-int/2addr v4, v0

    .line 17
    const/16 v0, 0x20

    .line 18
    .line 19
    if-lt v4, v0, :cond_0

    .line 20
    .line 21
    monitor-exit v3

    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    goto/16 :goto_f

    .line 25
    .line 26
    :cond_0
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    iget-object v4, v1, Lׅ/z5;->s:Lׅ/vg;

    .line 28
    .line 29
    invoke-virtual {v5}, Lׅ/q;->В()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-virtual {v1, v4, v0}, Lׅ/i;->P(Lׅ/vg;Z)V

    .line 34
    .line 35
    .line 36
    iget-object v0, v5, Lׅ/q;->H:Lׅ/ff1;

    .line 37
    .line 38
    instance-of v3, v0, Lׅ/vf1;

    .line 39
    .line 40
    const/4 v10, 0x0

    .line 41
    const/16 v6, 0x600

    .line 42
    .line 43
    const/16 v11, 0x400

    .line 44
    .line 45
    if-eqz v3, :cond_2

    .line 46
    .line 47
    iget-object v3, v1, Lׅ/z5;->t:Lׅ/vg;

    .line 48
    .line 49
    const/4 v7, 0x5

    .line 50
    iput v7, v3, Lׅ/vg;->A:I

    .line 51
    .line 52
    sget-object v8, Lׅ/p20;->L:Lׅ/mt1;

    .line 53
    .line 54
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 55
    .line 56
    if-eqz v8, :cond_1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    const/16 v6, 0x400

    .line 60
    .line 61
    :goto_0
    iput v6, v3, Lׅ/vg;->А:I

    .line 62
    .line 63
    iput v6, v3, Lׅ/vg;->B:I

    .line 64
    .line 65
    iput v7, v4, Lׅ/vg;->A:I

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_2
    iget-object v3, v1, Lׅ/z5;->t:Lׅ/vg;

    .line 69
    .line 70
    iput v10, v3, Lׅ/vg;->A:I

    .line 71
    .line 72
    sget-object v7, Lׅ/p20;->G:Lׅ/mt1;

    .line 73
    .line 74
    iget-boolean v7, v7, Lׅ/hh;->А:Z

    .line 75
    .line 76
    if-eqz v7, :cond_4

    .line 77
    .line 78
    sget-object v7, Lׅ/p20;->L:Lׅ/mt1;

    .line 79
    .line 80
    iget-boolean v7, v7, Lׅ/hh;->А:Z

    .line 81
    .line 82
    if-eqz v7, :cond_3

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_3
    const/16 v6, 0x400

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_4
    const/16 v6, 0x200

    .line 89
    .line 90
    :goto_1
    iput v6, v3, Lׅ/vg;->А:I

    .line 91
    .line 92
    iput v6, v3, Lׅ/vg;->B:I

    .line 93
    .line 94
    iget v3, v1, Lׅ/z5;->u:I

    .line 95
    .line 96
    iput v3, v4, Lׅ/vg;->A:I

    .line 97
    .line 98
    :goto_2
    iget-object v12, v1, Lׅ/z5;->t:Lׅ/vg;

    .line 99
    .line 100
    iget-object v13, v2, Lׅ/fv;->B:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 101
    .line 102
    instance-of v3, v0, Lׅ/mf1;

    .line 103
    .line 104
    if-nez v3, :cond_5

    .line 105
    .line 106
    const/4 v0, 0x1

    .line 107
    :goto_3
    const/16 v16, 0x1

    .line 108
    .line 109
    goto/16 :goto_d

    .line 110
    .line 111
    :cond_5
    check-cast v0, Lׅ/mf1;

    .line 112
    .line 113
    iget-object v3, v2, Lׅ/fv;->х:Landroid/database/CharArrayBuffer;

    .line 114
    .line 115
    move-object v6, v3

    .line 116
    iget-object v3, v2, Lׅ/fv;->А:Landroid/content/Context;

    .line 117
    .line 118
    iget-object v8, v2, Lׅ/fv;->В:Lׅ/n;

    .line 119
    .line 120
    iget-object v9, v5, Lׅ/q;->p:Ljava/lang/String;

    .line 121
    .line 122
    move-object v7, v6

    .line 123
    move-object v6, v5

    .line 124
    move-object v5, v7

    .line 125
    move-object v7, v4

    .line 126
    move-object v4, v0

    .line 127
    invoke-static/range {v3 .. v9}, Lׅ/s;->q(Landroid/content/Context;Lׅ/tf1;Landroid/database/CharArrayBuffer;Lׅ/q;Lׅ/vg;Lׅ/n;Ljava/lang/CharSequence;)I

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    move-object v4, v6

    .line 132
    move-object v6, v5

    .line 133
    move-object v5, v4

    .line 134
    move-object v4, v7

    .line 135
    if-eqz v0, :cond_6

    .line 136
    .line 137
    goto :goto_3

    .line 138
    :cond_6
    iget-object v0, v2, Lׅ/fv;->X:Lׅ/e90;

    .line 139
    .line 140
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    .line 142
    .line 143
    invoke-static {v6}, Lׅ/mr;->x(Landroid/database/CharArrayBuffer;)Z

    .line 144
    .line 145
    .line 146
    move-result v3

    .line 147
    if-eqz v3, :cond_7

    .line 148
    .line 149
    :goto_4
    const/16 v16, 0x1

    .line 150
    .line 151
    goto/16 :goto_b

    .line 152
    .line 153
    :cond_7
    iget-object v3, v0, Lׅ/e90;->у:Lׅ/cy0;

    .line 154
    .line 155
    iget-object v7, v5, Lׅ/q;->H:Lׅ/ff1;

    .line 156
    .line 157
    instance-of v8, v7, Lׅ/tf1;

    .line 158
    .line 159
    if-nez v8, :cond_8

    .line 160
    .line 161
    goto :goto_4

    .line 162
    :cond_8
    check-cast v7, Lׅ/tf1;

    .line 163
    .line 164
    invoke-virtual {v0, v5, v7}, Lׅ/e90;->В(Lׅ/q;Lׅ/tf1;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v7

    .line 168
    invoke-static {v7}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 169
    .line 170
    .line 171
    move-result v8

    .line 172
    if-eqz v8, :cond_9

    .line 173
    .line 174
    goto :goto_4

    .line 175
    :cond_9
    invoke-virtual {v3, v7}, Lׅ/cy0;->А(Ljava/lang/Object;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v8

    .line 179
    check-cast v8, Ljava/lang/Integer;

    .line 180
    .line 181
    if-eqz v8, :cond_a

    .line 182
    .line 183
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 184
    .line 185
    .line 186
    move-result v8

    .line 187
    goto :goto_5

    .line 188
    :cond_a
    const/4 v8, 0x0

    .line 189
    :goto_5
    const/4 v9, 0x2

    .line 190
    if-lt v8, v9, :cond_b

    .line 191
    .line 192
    goto :goto_4

    .line 193
    :cond_b
    :try_start_1
    iget v9, v12, Lׅ/vg;->B:I

    .line 194
    .line 195
    if-lt v9, v11, :cond_c

    .line 196
    .line 197
    const/4 v9, 0x1

    .line 198
    goto :goto_6

    .line 199
    :cond_c
    const/4 v9, 0x0

    .line 200
    :goto_6
    invoke-virtual {v0, v5, v7, v9}, Lׅ/e90;->А(Lׅ/q;Ljava/lang/String;Z)[Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v9

    .line 204
    if-eqz v9, :cond_11

    .line 205
    .line 206
    array-length v11, v9
    :try_end_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_1 .. :try_end_1} :catch_1

    .line 207
    const/4 v15, 0x0

    .line 208
    const/16 v16, 0x1

    .line 209
    .line 210
    :goto_7
    if-ge v15, v11, :cond_13

    .line 211
    .line 212
    :try_start_2
    aget-object v10, v9, v15

    .line 213
    .line 214
    if-nez v10, :cond_d

    .line 215
    .line 216
    goto :goto_a

    .line 217
    :cond_d
    invoke-static {v10}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 218
    .line 219
    .line 220
    move-result v17

    .line 221
    if-eqz v17, :cond_e

    .line 222
    .line 223
    goto :goto_8

    .line 224
    :cond_e
    invoke-virtual {v0, v10, v6, v12, v4}, Lׅ/e90;->х(Ljava/lang/String;Landroid/database/CharArrayBuffer;Lׅ/vg;Lׅ/vg;)Landroid/graphics/Bitmap;

    .line 225
    .line 226
    .line 227
    move-result-object v10

    .line 228
    sget-object v14, Lׅ/wg;->В:Landroid/graphics/Bitmap;

    .line 229
    .line 230
    if-ne v10, v14, :cond_f

    .line 231
    .line 232
    goto/16 :goto_c

    .line 233
    .line 234
    :cond_f
    if-eqz v10, :cond_10

    .line 235
    .line 236
    invoke-virtual {v10}, Landroid/graphics/Bitmap;->getWidth()I

    .line 237
    .line 238
    .line 239
    move-result v14

    .line 240
    if-lez v14, :cond_10

    .line 241
    .line 242
    invoke-virtual {v10}, Landroid/graphics/Bitmap;->getHeight()I

    .line 243
    .line 244
    .line 245
    move-result v14

    .line 246
    if-lez v14, :cond_10

    .line 247
    .line 248
    iput-object v10, v5, Lׅ/q;->o:Landroid/graphics/Bitmap;

    .line 249
    .line 250
    invoke-static {v6}, Lׅ/mr;->y(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    iput-object v0, v5, Lׅ/q;->о:Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/OutOfMemoryError; {:try_start_2 .. :try_end_2} :catch_0

    .line 255
    .line 256
    const/4 v0, 0x1

    .line 257
    goto/16 :goto_d

    .line 258
    .line 259
    :catch_0
    move-exception v0

    .line 260
    goto :goto_9

    .line 261
    :cond_10
    :goto_8
    add-int/lit8 v15, v15, 0x1

    .line 262
    .line 263
    const/4 v10, 0x0

    .line 264
    goto :goto_7

    .line 265
    :catch_1
    move-exception v0

    .line 266
    const/16 v16, 0x1

    .line 267
    .line 268
    goto :goto_9

    .line 269
    :cond_11
    const/16 v16, 0x1

    .line 270
    .line 271
    goto :goto_a

    .line 272
    :goto_9
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 273
    .line 274
    const/16 v9, 0x19

    .line 275
    .line 276
    if-gt v6, v9, :cond_12

    .line 277
    .line 278
    invoke-static {}, Ljava/lang/System;->gc()V

    .line 279
    .line 280
    .line 281
    invoke-static {}, Ljava/lang/System;->runFinalization()V

    .line 282
    .line 283
    .line 284
    :cond_12
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    const-string v6, "GoogleArtDownloader"

    .line 289
    .line 290
    const/4 v9, 0x0

    .line 291
    invoke-static {v6, v0, v9}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 292
    .line 293
    .line 294
    :cond_13
    :goto_a
    add-int/lit8 v8, v8, 0x1

    .line 295
    .line 296
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    invoke-virtual {v3, v7, v0}, Lׅ/cy0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    iget v0, v3, Lׅ/cy0;->B:I

    .line 304
    .line 305
    const/16 v6, 0x2ee

    .line 306
    .line 307
    if-le v0, v6, :cond_15

    .line 308
    .line 309
    const v0, 0x3f4ccccd    # 0.8f

    .line 310
    .line 311
    .line 312
    invoke-static {v6, v0}, Lׅ/dy0;->B(IF)I

    .line 313
    .line 314
    .line 315
    move-result v0

    .line 316
    iget-object v6, v3, Lׅ/cy0;->A:[Ljava/lang/Object;

    .line 317
    .line 318
    array-length v6, v6

    .line 319
    if-gt v6, v0, :cond_14

    .line 320
    .line 321
    invoke-virtual {v3}, Lׅ/cy0;->B()V

    .line 322
    .line 323
    .line 324
    goto :goto_b

    .line 325
    :cond_14
    const/4 v6, 0x0

    .line 326
    iput v6, v3, Lׅ/cy0;->B:I

    .line 327
    .line 328
    invoke-virtual {v3, v0}, Lׅ/cy0;->Х(I)V

    .line 329
    .line 330
    .line 331
    :cond_15
    :goto_b
    iget-object v0, v5, Lׅ/q;->H:Lׅ/ff1;

    .line 332
    .line 333
    if-eqz v0, :cond_16

    .line 334
    .line 335
    invoke-virtual {v13}, Lcom/maxmpz/audioplayer/rest/RestProvider;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 336
    .line 337
    .line 338
    move-result-object v3

    .line 339
    iget-wide v6, v5, Lׅ/q;->B:J

    .line 340
    .line 341
    check-cast v0, Lׅ/ie;

    .line 342
    .line 343
    invoke-virtual {v0}, Lׅ/ie;->l()Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v0

    .line 347
    new-instance v8, Ljava/lang/StringBuilder;

    .line 348
    .line 349
    const-string v9, "UPDATE "

    .line 350
    .line 351
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 352
    .line 353
    .line 354
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 355
    .line 356
    .line 357
    const-string v0, " SET aa_status=(aa_status&~2)|2 WHERE _id="

    .line 358
    .line 359
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 360
    .line 361
    .line 362
    invoke-virtual {v8, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 363
    .line 364
    .line 365
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v0

    .line 369
    :try_start_3
    invoke-virtual {v3, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 370
    .line 371
    .line 372
    move-result-object v0

    .line 373
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    .line 374
    .line 375
    .line 376
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    .line 377
    .line 378
    .line 379
    goto :goto_c

    .line 380
    :catch_2
    move-exception v0

    .line 381
    const-string v3, "BaseRestLibraryEntity"

    .line 382
    .line 383
    const-string v6, ""

    .line 384
    .line 385
    invoke-static {v3, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 386
    .line 387
    .line 388
    :cond_16
    :goto_c
    invoke-virtual {v13}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 389
    .line 390
    .line 391
    move-result-object v0

    .line 392
    iget-object v5, v2, Lׅ/fv;->x:Lׅ/gk1;

    .line 393
    .line 394
    iget-object v6, v2, Lׅ/fv;->Х:Lׅ/d12;

    .line 395
    .line 396
    iget-object v7, v2, Lׅ/fv;->A:Ljava/lang/StringBuilder;

    .line 397
    .line 398
    iget-object v8, v2, Lׅ/fv;->В:Lׅ/n;

    .line 399
    .line 400
    move-object/from16 v3, p2

    .line 401
    .line 402
    move-object v2, v0

    .line 403
    invoke-static/range {v2 .. v8}, Lׅ/s;->y(Landroid/content/Context;Lׅ/q;Lׅ/vg;Lׅ/gk1;Lׅ/d12;Ljava/lang/StringBuilder;Lׅ/n;)I

    .line 404
    .line 405
    .line 406
    move-result v0

    .line 407
    move-object v5, v3

    .line 408
    :goto_d
    if-eqz v0, :cond_19

    .line 409
    .line 410
    const/4 v2, 0x1

    .line 411
    if-eq v0, v2, :cond_18

    .line 412
    .line 413
    const/4 v2, 0x3

    .line 414
    if-eq v0, v2, :cond_19

    .line 415
    .line 416
    const/4 v1, 0x4

    .line 417
    if-ne v0, v1, :cond_17

    .line 418
    .line 419
    goto :goto_e

    .line 420
    :cond_17
    new-instance v1, Ljava/lang/RuntimeException;

    .line 421
    .line 422
    const-string v2, "bad res="

    .line 423
    .line 424
    invoke-static {v0, v2}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v0

    .line 428
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 429
    .line 430
    .line 431
    throw v1

    .line 432
    :cond_18
    iget-object v2, v5, Lׅ/q;->o:Landroid/graphics/Bitmap;

    .line 433
    .line 434
    const/4 v9, 0x0

    .line 435
    iput-object v9, v5, Lׅ/q;->o:Landroid/graphics/Bitmap;

    .line 436
    .line 437
    iget v3, v4, Lׅ/vg;->X:I

    .line 438
    .line 439
    iget v4, v4, Lׅ/vg;->x:I

    .line 440
    .line 441
    iget-object v6, v5, Lׅ/q;->о:Ljava/lang/String;

    .line 442
    .line 443
    invoke-virtual/range {v1 .. v6}, Lׅ/i;->р(Landroid/graphics/Bitmap;IILׅ/q;Ljava/lang/String;)V

    .line 444
    .line 445
    .line 446
    goto :goto_e

    .line 447
    :cond_19
    const/4 v4, 0x0

    .line 448
    const-string v6, "__://AA_NOT_FOUND"

    .line 449
    .line 450
    const/4 v2, 0x0

    .line 451
    const/4 v3, 0x0

    .line 452
    move-object/from16 v1, p0

    .line 453
    .line 454
    move-object/from16 v5, p2

    .line 455
    .line 456
    invoke-virtual/range {v1 .. v6}, Lׅ/i;->р(Landroid/graphics/Bitmap;IILׅ/q;Ljava/lang/String;)V

    .line 457
    .line 458
    .line 459
    :goto_e
    return-void

    .line 460
    :goto_f
    :try_start_4
    monitor-exit v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 461
    throw v0
.end method


# virtual methods
.method public final A()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/i;->x:Lׅ/g;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput-object v1, p0, Lׅ/i;->x:Lׅ/g;

    .line 8
    .line 9
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance v0, Landroid/os/HandlerThread;

    .line 14
    .line 15
    const-string v3, "img load handler"

    .line 16
    .line 17
    invoke-direct {v0, v3, v2}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 21
    .line 22
    .line 23
    new-instance v3, Lׅ/g;

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/4 v4, 0x1

    .line 30
    invoke-direct {v3, p0, v0, v4}, Lׅ/g;-><init>(Lׅ/z5;Landroid/os/Looper;I)V

    .line 31
    .line 32
    .line 33
    move-object v0, v3

    .line 34
    :goto_0
    iput-object v0, p0, Lׅ/i;->X:Lׅ/g;

    .line 35
    .line 36
    const/4 v3, -0x1

    .line 37
    invoke-virtual {v0, v3}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v0, v3}, Landroid/os/Handler;->sendMessageAtFrontOfQueue(Landroid/os/Message;)Z

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lׅ/z5;->v:Ljava/lang/Object;

    .line 45
    .line 46
    monitor-enter v0

    .line 47
    :try_start_0
    iget-object v3, p0, Lׅ/z5;->r:Lׅ/g;

    .line 48
    .line 49
    if-eqz v3, :cond_1

    .line 50
    .line 51
    iput-object v1, p0, Lׅ/z5;->r:Lׅ/g;

    .line 52
    .line 53
    invoke-virtual {v3, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :catchall_0
    move-exception v1

    .line 58
    goto :goto_2

    .line 59
    :cond_1
    new-instance v1, Landroid/os/HandlerThread;

    .line 60
    .line 61
    const-string v2, "album art downloader"

    .line 62
    .line 63
    const/4 v3, 0x1

    .line 64
    invoke-direct {v1, v2, v3}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 68
    .line 69
    .line 70
    new-instance v3, Lׅ/g;

    .line 71
    .line 72
    invoke-virtual {v1}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    const/4 v2, 0x2

    .line 77
    invoke-direct {v3, p0, v1, v2}, Lׅ/g;-><init>(Lׅ/z5;Landroid/os/Looper;I)V

    .line 78
    .line 79
    .line 80
    :goto_1
    iput-object v3, p0, Lׅ/z5;->q:Lׅ/g;

    .line 81
    .line 82
    monitor-exit v0

    .line 83
    return-void

    .line 84
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 85
    throw v1
.end method

.method public final K()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/z5;->v:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/z5;->q:Lׅ/g;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lׅ/z5;->с()V

    .line 13
    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-virtual {v1, v3}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, Lׅ/z5;->r:Lׅ/g;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception v1

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    :goto_0
    iput-object v2, p0, Lׅ/z5;->q:Lׅ/g;

    .line 25
    .line 26
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    invoke-super {p0}, Lׅ/i;->K()V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    throw v1
.end method

.method public final a(Lׅ/q;I)V
    .locals 12

    .line 1
    iget-object v5, p0, Lׅ/i;->H:Lׅ/vg;

    .line 2
    .line 3
    invoke-virtual {p1}, Lׅ/q;->В()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0, v5, v0}, Lׅ/i;->P(Lׅ/vg;Z)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lׅ/z5;->m:Lׅ/s;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    new-instance v0, Lׅ/s;

    .line 15
    .line 16
    iget-object v1, p0, Lׅ/i;->C:Landroid/content/Context;

    .line 17
    .line 18
    iget-object v2, p0, Lׅ/z5;->E:Lׅ/bf1;

    .line 19
    .line 20
    invoke-direct {v0, v1, v2, p0}, Lׅ/s;-><init>(Landroid/content/Context;Lׅ/bf1;Lׅ/n;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lׅ/z5;->m:Lׅ/s;

    .line 24
    .line 25
    :cond_0
    iget v1, p1, Lׅ/q;->А:I

    .line 26
    .line 27
    iget-wide v2, p1, Lׅ/q;->B:J

    .line 28
    .line 29
    move-object v4, p1

    .line 30
    invoke-virtual/range {v0 .. v5}, Lׅ/s;->g(IJLׅ/q;Lׅ/vg;)I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    move-object v10, v4

    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    const/4 p2, 0x1

    .line 38
    if-eq p1, p2, :cond_1

    .line 39
    .line 40
    const/4 p2, 0x2

    .line 41
    if-eq p1, p2, :cond_1

    .line 42
    .line 43
    const/4 p2, 0x3

    .line 44
    move-object v6, p0

    .line 45
    if-eq p1, p2, :cond_6

    .line 46
    .line 47
    goto :goto_4

    .line 48
    :cond_1
    iget-object v7, v10, Lׅ/q;->o:Landroid/graphics/Bitmap;

    .line 49
    .line 50
    const/4 p1, 0x0

    .line 51
    iput-object p1, v10, Lׅ/q;->o:Landroid/graphics/Bitmap;

    .line 52
    .line 53
    iget v8, v5, Lׅ/vg;->X:I

    .line 54
    .line 55
    iget v9, v5, Lׅ/vg;->x:I

    .line 56
    .line 57
    iget-object v11, v10, Lׅ/q;->о:Ljava/lang/String;

    .line 58
    .line 59
    move-object v6, p0

    .line 60
    invoke-virtual/range {v6 .. v11}, Lׅ/i;->р(Landroid/graphics/Bitmap;IILׅ/q;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_2
    move-object v6, p0

    .line 65
    iget p1, v10, Lׅ/q;->В:I

    .line 66
    .line 67
    and-int/lit8 p1, p1, 0x4

    .line 68
    .line 69
    if-nez p1, :cond_5

    .line 70
    .line 71
    iget-object p1, v10, Lׅ/q;->H:Lׅ/ff1;

    .line 72
    .line 73
    instance-of v0, p1, Lׅ/mf1;

    .line 74
    .line 75
    if-eqz v0, :cond_5

    .line 76
    .line 77
    check-cast p1, Lׅ/mf1;

    .line 78
    .line 79
    invoke-interface {p1}, Lׅ/mf1;->t0()Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-eqz p1, :cond_5

    .line 84
    .line 85
    iget-object p1, v6, Lׅ/i;->C:Landroid/content/Context;

    .line 86
    .line 87
    invoke-static {p1}, Lׅ/i2;->C(Landroid/content/Context;)Z

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    if-eqz p1, :cond_5

    .line 92
    .line 93
    sget-boolean p1, Lׅ/i2;->B:Z

    .line 94
    .line 95
    if-nez p1, :cond_3

    .line 96
    .line 97
    sget-object p1, Lׅ/p20;->E:Lׅ/mt1;

    .line 98
    .line 99
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 100
    .line 101
    if-eqz p1, :cond_3

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_3
    iget-object p1, v6, Lׅ/z5;->v:Ljava/lang/Object;

    .line 105
    .line 106
    monitor-enter p1

    .line 107
    :try_start_0
    iget-object v0, v6, Lׅ/z5;->q:Lׅ/g;

    .line 108
    .line 109
    iget v1, v10, Lׅ/q;->X:I

    .line 110
    .line 111
    if-eqz v1, :cond_4

    .line 112
    .line 113
    iget v1, v6, Lׅ/z5;->w:I

    .line 114
    .line 115
    add-int/lit8 v2, v1, 0x1

    .line 116
    .line 117
    iput v2, v6, Lׅ/z5;->w:I

    .line 118
    .line 119
    iput v1, v10, Lׅ/q;->O:I

    .line 120
    .line 121
    goto :goto_0

    .line 122
    :catchall_0
    move-exception v0

    .line 123
    move-object p2, v0

    .line 124
    goto :goto_1

    .line 125
    :cond_4
    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 126
    if-eqz v0, :cond_5

    .line 127
    .line 128
    invoke-virtual {v0, p2, v10}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-virtual {p0, v10}, Lׅ/i;->С(Lׅ/q;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v0, p1}, Landroid/os/Handler;->sendMessageAtFrontOfQueue(Landroid/os/Message;)Z

    .line 136
    .line 137
    .line 138
    move-result p1

    .line 139
    goto :goto_3

    .line 140
    :goto_1
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 141
    throw p2

    .line 142
    :cond_5
    :goto_2
    const/4 p1, 0x0

    .line 143
    :goto_3
    if-eqz p1, :cond_6

    .line 144
    .line 145
    :goto_4
    return-void

    .line 146
    :cond_6
    const/4 v9, 0x0

    .line 147
    const-string v11, "__://AA_NOT_FOUND"

    .line 148
    .line 149
    const/4 v7, 0x0

    .line 150
    const/4 v8, 0x0

    .line 151
    invoke-virtual/range {v6 .. v11}, Lׅ/i;->р(Landroid/graphics/Bitmap;IILׅ/q;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 5

    .line 1
    const p1, 0x7f0d003c

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    const v1, 0x7f0d0044

    .line 6
    .line 7
    .line 8
    iget-object v2, p0, Lׅ/z5;->z:Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    if-ne p2, p1, :cond_0

    .line 12
    .line 13
    sget-object p1, Lׅ/p20;->w:Lׅ/mt1;

    .line 14
    .line 15
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 16
    .line 17
    iput-boolean p1, p0, Lׅ/i;->i:Z

    .line 18
    .line 19
    invoke-virtual {p0}, Lׅ/z5;->с()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lׅ/i;->X()I

    .line 23
    .line 24
    .line 25
    invoke-interface {v2, v1, v3, v3, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    const p1, 0x7f0d003d

    .line 30
    .line 31
    .line 32
    const/4 v4, 0x1

    .line 33
    if-ne p2, p1, :cond_4

    .line 34
    .line 35
    if-eqz p3, :cond_3

    .line 36
    .line 37
    instance-of p1, p5, Lׅ/dx;

    .line 38
    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    check-cast p5, Lׅ/dx;

    .line 42
    .line 43
    iget-object p1, p5, Lׅ/dx;->B:[J

    .line 44
    .line 45
    iget p2, p5, Lׅ/dx;->A:I

    .line 46
    .line 47
    invoke-virtual {p0, p1, p2, p3}, Lׅ/i;->x([JII)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    instance-of p1, p5, [J

    .line 53
    .line 54
    if-eqz p1, :cond_2

    .line 55
    .line 56
    check-cast p5, [J

    .line 57
    .line 58
    array-length p1, p5

    .line 59
    invoke-virtual {p0, p5, p1, p3}, Lׅ/i;->x([JII)Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    goto :goto_0

    .line 64
    :cond_2
    instance-of p1, p5, Ljava/lang/Long;

    .line 65
    .line 66
    if-eqz p1, :cond_3

    .line 67
    .line 68
    check-cast p5, Ljava/lang/Long;

    .line 69
    .line 70
    invoke-virtual {p5}, Ljava/lang/Long;->longValue()J

    .line 71
    .line 72
    .line 73
    move-result-wide p1

    .line 74
    new-array p5, v4, [J

    .line 75
    .line 76
    aput-wide p1, p5, v3

    .line 77
    .line 78
    invoke-virtual {p0, p5, v4, p3}, Lׅ/i;->x([JII)Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    goto :goto_0

    .line 83
    :cond_3
    const/4 p1, 0x0

    .line 84
    :goto_0
    if-eqz p1, :cond_7

    .line 85
    .line 86
    if-ne p4, v4, :cond_7

    .line 87
    .line 88
    invoke-interface {v2, v1, v3, v3, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_4
    const p1, 0x7f0d0048

    .line 93
    .line 94
    .line 95
    if-ne p2, p1, :cond_6

    .line 96
    .line 97
    if-ne p3, v4, :cond_5

    .line 98
    .line 99
    const/4 v3, 0x1

    .line 100
    :cond_5
    if-eqz v3, :cond_7

    .line 101
    .line 102
    invoke-virtual {p0}, Lׅ/i;->X()I

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :cond_6
    const p1, 0x7f0d0049

    .line 107
    .line 108
    .line 109
    if-ne p2, p1, :cond_7

    .line 110
    .line 111
    instance-of p1, p5, Lׅ/hh1;

    .line 112
    .line 113
    if-eqz p1, :cond_7

    .line 114
    .line 115
    const/16 p1, 0x9

    .line 116
    .line 117
    invoke-virtual {p0, p1, v4}, Lׅ/i;->y(IZ)V

    .line 118
    .line 119
    .line 120
    :cond_7
    return-void
.end method

.method public final В(Lׅ/q;Ljava/lang/String;)Z
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/i;->K:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/i;->с:Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-virtual {v1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    check-cast p2, Lׅ/lu0;

    .line 11
    .line 12
    if-eqz p2, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1}, Lׅ/q;->В()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-virtual {p2, v1, v2}, Lׅ/lu0;->B(ZZ)Lׅ/ah;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    instance-of v3, v1, Lׅ/zg;

    .line 26
    .line 27
    if-nez v3, :cond_1

    .line 28
    .line 29
    iget-object v3, p1, Lׅ/q;->x:Lׅ/lu0;

    .line 30
    .line 31
    if-nez v3, :cond_0

    .line 32
    .line 33
    iget v3, p1, Lׅ/q;->А:I

    .line 34
    .line 35
    iget-wide v4, p1, Lׅ/q;->B:J

    .line 36
    .line 37
    invoke-virtual {p0, p2, v3, v4, v5}, Lׅ/i;->p(Lׅ/lu0;IJ)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    :goto_0
    invoke-virtual {p0, v1, p1}, Lׅ/i;->H(Lׅ/ah;Lׅ/q;)V

    .line 44
    .line 45
    .line 46
    monitor-exit v0

    .line 47
    return v2

    .line 48
    :cond_1
    const/4 p1, 0x0

    .line 49
    monitor-exit v0

    .line 50
    return p1

    .line 51
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    throw p1
.end method

.method public final Х(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/i;->X:Lׅ/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/os/Handler;->removeMessages(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lׅ/z5;->v:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter v0

    .line 11
    :try_start_0
    iget-object v1, p0, Lׅ/z5;->q:Lׅ/g;

    .line 12
    .line 13
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {v1, p1}, Landroid/os/Handler;->removeMessages(I)V

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    throw p1
.end method

.method public final с()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/z5;->v:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/z5;->q:Lׅ/g;

    .line 5
    .line 6
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const/4 v0, -0x1

    .line 10
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void

    .line 14
    :catchall_0
    move-exception v1

    .line 15
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 16
    throw v1
.end method

.method public final у()I
    .locals 6

    .line 1
    invoke-virtual {p0}, Lׅ/z5;->с()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    iget-object v2, p0, Lׅ/i;->a:[Lׅ/en0;

    .line 7
    .line 8
    array-length v3, v2

    .line 9
    if-ge v1, v3, :cond_1

    .line 10
    .line 11
    aget-object v2, v2, v1

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {v2}, Lׅ/en0;->clear()V

    .line 16
    .line 17
    .line 18
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    iput v0, p0, Lׅ/i;->С:I

    .line 22
    .line 23
    iget-object v1, p0, Lׅ/i;->с:Ljava/util/HashMap;

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/util/HashMap;->size()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    invoke-virtual {v1}, Ljava/util/HashMap;->clear()V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lׅ/i;->b:Lׅ/y3;

    .line 33
    .line 34
    iput v0, v1, Lׅ/y3;->A:I

    .line 35
    .line 36
    iget-object v1, v1, Lׅ/y3;->X:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v1, Lׅ/ah;

    .line 39
    .line 40
    iget-object v3, v1, Lׅ/ah;->Х:Lׅ/ah;

    .line 41
    .line 42
    :goto_1
    const/4 v4, 0x0

    .line 43
    if-eq v3, v1, :cond_2

    .line 44
    .line 45
    iget-object v5, v3, Lׅ/ah;->Х:Lׅ/ah;

    .line 46
    .line 47
    iput-object v4, v3, Lׅ/ah;->Х:Lׅ/ah;

    .line 48
    .line 49
    iput-object v4, v3, Lׅ/ah;->х:Lׅ/ah;

    .line 50
    .line 51
    move-object v3, v5

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    iput-object v1, v1, Lׅ/ah;->Х:Lׅ/ah;

    .line 54
    .line 55
    iput-object v1, v1, Lׅ/ah;->х:Lׅ/ah;

    .line 56
    .line 57
    iget-object v1, p0, Lׅ/i;->d:Lׅ/y3;

    .line 58
    .line 59
    iput v0, v1, Lׅ/y3;->A:I

    .line 60
    .line 61
    iget-object v0, v1, Lׅ/y3;->X:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v0, Lׅ/ah;

    .line 64
    .line 65
    iget-object v1, v0, Lׅ/ah;->Х:Lׅ/ah;

    .line 66
    .line 67
    :goto_2
    if-eq v1, v0, :cond_3

    .line 68
    .line 69
    iget-object v3, v1, Lׅ/ah;->Х:Lׅ/ah;

    .line 70
    .line 71
    iput-object v4, v1, Lׅ/ah;->Х:Lׅ/ah;

    .line 72
    .line 73
    iput-object v4, v1, Lׅ/ah;->х:Lׅ/ah;

    .line 74
    .line 75
    move-object v1, v3

    .line 76
    goto :goto_2

    .line 77
    :cond_3
    iput-object v0, v0, Lׅ/ah;->Х:Lׅ/ah;

    .line 78
    .line 79
    iput-object v0, v0, Lׅ/ah;->х:Lׅ/ah;

    .line 80
    .line 81
    return v2
.end method
