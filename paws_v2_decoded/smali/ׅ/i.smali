.class public abstract Lׅ/i;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/o3;


# static fields
.field public static final j:Z

.field public static final k:Lׅ/zg;

.field public static final l:Lׅ/lu0;


# instance fields
.field public final A:Lׅ/zg;

.field public final B:I

.field public final C:Landroid/content/Context;

.field public final H:Lׅ/vg;

.field public final K:Ljava/lang/Object;

.field public final O:I

.field public final P:Landroid/graphics/Bitmap$Config;

.field public X:Lׅ/g;

.field public final a:[Lׅ/en0;

.field public final b:Lׅ/y3;

.field public final c:I

.field public final d:Lׅ/y3;

.field public e:I

.field public f:I

.field public g:I

.field public h:J

.field public i:Z

.field public o:I

.field public final p:I

.field public x:Lׅ/g;

.field public final y:Lׅ/g;

.field public final О:I

.field public final Р:Z

.field public С:I

.field public о:I

.field public final р:Landroid/graphics/Bitmap$Config;

.field public final с:Ljava/util/HashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1c

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    sget-boolean v0, Lׅ/p31;->х:Z

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    sput-boolean v0, Lׅ/i;->j:Z

    .line 15
    .line 16
    new-instance v0, Lׅ/zg;

    .line 17
    .line 18
    const-string v1, "__://AA_NOT_FOUND"

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lׅ/xg;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lׅ/i;->k:Lׅ/zg;

    .line 24
    .line 25
    new-instance v1, Lׅ/lu0;

    .line 26
    .line 27
    invoke-direct {v1, v0}, Lׅ/lu0;-><init>(Lׅ/xg;)V

    .line 28
    .line 29
    .line 30
    sput-object v1, Lׅ/i;->l:Lׅ/lu0;

    .line 31
    .line 32
    return-void
.end method

.method public constructor <init>(Lcom/maxmpz/audioplayer/Application;II)V
    .locals 11

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/i;->K:Ljava/lang/Object;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lׅ/i;->с:Ljava/util/HashMap;

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    iput v0, p0, Lׅ/i;->f:I

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iput-object v1, p0, Lׅ/i;->C:Landroid/content/Context;

    .line 26
    .line 27
    const/16 v1, 0xd

    .line 28
    .line 29
    new-array v1, v1, [Lׅ/en0;

    .line 30
    .line 31
    iput-object v1, p0, Lׅ/i;->a:[Lׅ/en0;

    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget v1, p1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 42
    .line 43
    iget p1, p1, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 44
    .line 45
    const/16 v2, 0x3e8

    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    if-ge v1, p1, :cond_0

    .line 49
    .line 50
    if-ge v1, v2, :cond_1

    .line 51
    .line 52
    :cond_0
    if-ge p1, v1, :cond_2

    .line 53
    .line 54
    if-lt p1, v2, :cond_2

    .line 55
    .line 56
    :cond_1
    const/4 p1, 0x1

    .line 57
    goto :goto_0

    .line 58
    :cond_2
    const/4 p1, 0x0

    .line 59
    :goto_0
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v1}, Ljava/lang/Runtime;->maxMemory()J

    .line 64
    .line 65
    .line 66
    move-result-wide v1

    .line 67
    const-wide/16 v4, 0x400

    .line 68
    .line 69
    div-long/2addr v1, v4

    .line 70
    long-to-int v2, v1

    .line 71
    const/16 v1, 0x400

    .line 72
    .line 73
    div-int/2addr v2, v1

    .line 74
    const/16 v4, 0x80

    .line 75
    .line 76
    const/16 v5, 0x100

    .line 77
    .line 78
    const/16 v6, 0x200

    .line 79
    .line 80
    if-eqz p1, :cond_4

    .line 81
    .line 82
    if-ge v2, v4, :cond_3

    .line 83
    .line 84
    const/4 v7, 0x0

    .line 85
    goto :goto_1

    .line 86
    :cond_3
    sget-object v7, Lׅ/p20;->L:Lׅ/mt1;

    .line 87
    .line 88
    iget-boolean v7, v7, Lׅ/hh;->А:Z

    .line 89
    .line 90
    :goto_1
    if-eqz v7, :cond_7

    .line 91
    .line 92
    const/16 v1, 0x600

    .line 93
    .line 94
    goto :goto_4

    .line 95
    :cond_4
    if-ge v2, v4, :cond_5

    .line 96
    .line 97
    const/4 v7, 0x0

    .line 98
    goto :goto_2

    .line 99
    :cond_5
    sget-object v7, Lׅ/p20;->L:Lׅ/mt1;

    .line 100
    .line 101
    iget-boolean v7, v7, Lׅ/hh;->А:Z

    .line 102
    .line 103
    :goto_2
    if-eqz v7, :cond_6

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_6
    const/16 v1, 0x200

    .line 107
    .line 108
    :goto_3
    const/16 v6, 0x100

    .line 109
    .line 110
    :cond_7
    :goto_4
    iput-boolean p1, p0, Lׅ/i;->Р:Z

    .line 111
    .line 112
    iput v1, p0, Lׅ/i;->p:I

    .line 113
    .line 114
    iput v6, p0, Lׅ/i;->О:I

    .line 115
    .line 116
    int-to-float p1, v6

    .line 117
    const v7, 0x3f866666    # 1.05f

    .line 118
    .line 119
    .line 120
    mul-float p1, p1, v7

    .line 121
    .line 122
    float-to-int p1, p1

    .line 123
    mul-int p1, p1, p1

    .line 124
    .line 125
    iput p1, p0, Lׅ/i;->O:I

    .line 126
    .line 127
    new-instance p1, Lׅ/vg;

    .line 128
    .line 129
    invoke-direct {p1}, Lׅ/vg;-><init>()V

    .line 130
    .line 131
    .line 132
    iput-object p1, p0, Lׅ/i;->H:Lׅ/vg;

    .line 133
    .line 134
    const/4 v7, 0x4

    .line 135
    iput v7, p1, Lׅ/vg;->A:I

    .line 136
    .line 137
    move-object v7, p0

    .line 138
    check-cast v7, Lׅ/z5;

    .line 139
    .line 140
    iput-object v7, p1, Lׅ/vg;->y:Lׅ/z5;

    .line 141
    .line 142
    iput p2, p0, Lׅ/i;->о:I

    .line 143
    .line 144
    iput p3, p0, Lׅ/i;->o:I

    .line 145
    .line 146
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 147
    .line 148
    const/16 p3, 0x1a

    .line 149
    .line 150
    if-lt p2, p3, :cond_9

    .line 151
    .line 152
    sget-boolean v8, Lׅ/i;->j:Z

    .line 153
    .line 154
    if-eqz v8, :cond_9

    .line 155
    .line 156
    if-ge v2, v4, :cond_8

    .line 157
    .line 158
    const/4 v8, 0x0

    .line 159
    goto :goto_5

    .line 160
    :cond_8
    sget-object v8, Lׅ/p20;->I:Lׅ/mt1;

    .line 161
    .line 162
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 163
    .line 164
    :goto_5
    if-eqz v8, :cond_9

    .line 165
    .line 166
    sget-object v4, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    .line 167
    .line 168
    iput-object v4, p0, Lׅ/i;->р:Landroid/graphics/Bitmap$Config;

    .line 169
    .line 170
    iput-object v4, p0, Lׅ/i;->P:Landroid/graphics/Bitmap$Config;

    .line 171
    .line 172
    goto :goto_a

    .line 173
    :cond_9
    if-ge v2, v4, :cond_a

    .line 174
    .line 175
    const/4 v8, 0x0

    .line 176
    goto :goto_6

    .line 177
    :cond_a
    sget-object v8, Lׅ/p20;->I:Lׅ/mt1;

    .line 178
    .line 179
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 180
    .line 181
    :goto_6
    if-eqz v8, :cond_b

    .line 182
    .line 183
    sget-object v8, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 184
    .line 185
    goto :goto_7

    .line 186
    :cond_b
    sget-object v8, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 187
    .line 188
    :goto_7
    iput-object v8, p0, Lׅ/i;->р:Landroid/graphics/Bitmap$Config;

    .line 189
    .line 190
    if-ge v2, v4, :cond_c

    .line 191
    .line 192
    const/4 v4, 0x0

    .line 193
    goto :goto_8

    .line 194
    :cond_c
    sget-object v4, Lׅ/p20;->I:Lׅ/mt1;

    .line 195
    .line 196
    iget-boolean v4, v4, Lׅ/hh;->А:Z

    .line 197
    .line 198
    :goto_8
    if-eqz v4, :cond_d

    .line 199
    .line 200
    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 201
    .line 202
    goto :goto_9

    .line 203
    :cond_d
    sget-object v4, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 204
    .line 205
    :goto_9
    iput-object v4, p0, Lׅ/i;->P:Landroid/graphics/Bitmap$Config;

    .line 206
    .line 207
    :goto_a
    mul-int v4, v6, v6

    .line 208
    .line 209
    iget-object v8, p0, Lׅ/i;->р:Landroid/graphics/Bitmap$Config;

    .line 210
    .line 211
    invoke-static {v8}, Lׅ/wg;->х(Landroid/graphics/Bitmap$Config;)I

    .line 212
    .line 213
    .line 214
    move-result v8

    .line 215
    mul-int v8, v8, v4

    .line 216
    .line 217
    mul-int v9, v1, v1

    .line 218
    .line 219
    iget-object v10, p0, Lׅ/i;->P:Landroid/graphics/Bitmap$Config;

    .line 220
    .line 221
    invoke-static {v10}, Lׅ/wg;->х(Landroid/graphics/Bitmap$Config;)I

    .line 222
    .line 223
    .line 224
    move-result v10

    .line 225
    mul-int v10, v10, v9

    .line 226
    .line 227
    div-int/2addr v10, v8

    .line 228
    if-ge v10, v0, :cond_e

    .line 229
    .line 230
    const/4 v10, 0x1

    .line 231
    :cond_e
    iput v10, p0, Lׅ/i;->B:I

    .line 232
    .line 233
    iget-object v8, p0, Lׅ/i;->р:Landroid/graphics/Bitmap$Config;

    .line 234
    .line 235
    invoke-static {v8}, Lׅ/wg;->х(Landroid/graphics/Bitmap$Config;)I

    .line 236
    .line 237
    .line 238
    move-result v8

    .line 239
    mul-int v8, v8, v4

    .line 240
    .line 241
    int-to-float v4, v8

    .line 242
    const/high16 v8, 0x49800000    # 1048576.0f

    .line 243
    .line 244
    div-float/2addr v4, v8

    .line 245
    const/16 v8, 0x40

    .line 246
    .line 247
    if-ge v2, v8, :cond_f

    .line 248
    .line 249
    int-to-float p2, v2

    .line 250
    const/high16 p3, 0x3e800000    # 0.25f

    .line 251
    .line 252
    :goto_b
    mul-float p2, p2, p3

    .line 253
    .line 254
    goto :goto_c

    .line 255
    :cond_f
    const/16 v8, 0xc0

    .line 256
    .line 257
    if-ge v2, v8, :cond_10

    .line 258
    .line 259
    int-to-float p2, v2

    .line 260
    const p3, 0x3e99999a    # 0.3f

    .line 261
    .line 262
    .line 263
    goto :goto_b

    .line 264
    :cond_10
    if-ge v2, v5, :cond_12

    .line 265
    .line 266
    if-lt p2, p3, :cond_11

    .line 267
    .line 268
    int-to-float p2, v2

    .line 269
    const p3, 0x3f4ccccd    # 0.8f

    .line 270
    .line 271
    .line 272
    goto :goto_b

    .line 273
    :cond_11
    int-to-float p2, v2

    .line 274
    const p3, 0x3eb33333    # 0.35f

    .line 275
    .line 276
    .line 277
    goto :goto_b

    .line 278
    :cond_12
    if-lt p2, p3, :cond_13

    .line 279
    .line 280
    int-to-float p2, v2

    .line 281
    goto :goto_c

    .line 282
    :cond_13
    int-to-float p2, v2

    .line 283
    const p3, 0x3f19999a    # 0.6f

    .line 284
    .line 285
    .line 286
    goto :goto_b

    .line 287
    :goto_c
    div-float/2addr p2, v4

    .line 288
    const/high16 p3, 0x3f000000    # 0.5f

    .line 289
    .line 290
    add-float/2addr p2, p3

    .line 291
    float-to-int p2, p2

    .line 292
    iput p2, p0, Lׅ/i;->c:I

    .line 293
    .line 294
    new-instance p2, Lׅ/zg;

    .line 295
    .line 296
    const-string p3, "__://DEFAULT"

    .line 297
    .line 298
    invoke-direct {p2, p3}, Lׅ/xg;-><init>(Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    iput-object p2, p0, Lׅ/i;->A:Lׅ/zg;

    .line 302
    .line 303
    iput-boolean v0, p1, Lׅ/vg;->х:Z

    .line 304
    .line 305
    filled-new-array {v6, v6, v1, v1}, [I

    .line 306
    .line 307
    .line 308
    move-result-object p2

    .line 309
    iput-object p2, p1, Lׅ/vg;->у:[I

    .line 310
    .line 311
    new-instance p1, Lׅ/y3;

    .line 312
    .line 313
    new-instance p2, Lׅ/ah;

    .line 314
    .line 315
    const/4 p3, 0x0

    .line 316
    const-string v1, "__sentinel__"

    .line 317
    .line 318
    invoke-direct {p2, p3, v0, v1}, Lׅ/ah;-><init>(Lׅ/i;ZLjava/lang/String;)V

    .line 319
    .line 320
    .line 321
    invoke-direct {p1, p2}, Lׅ/y3;-><init>(Lׅ/ah;)V

    .line 322
    .line 323
    .line 324
    iput-object p1, p0, Lׅ/i;->b:Lׅ/y3;

    .line 325
    .line 326
    new-instance p1, Lׅ/y3;

    .line 327
    .line 328
    new-instance p2, Lׅ/ah;

    .line 329
    .line 330
    invoke-direct {p2, p3, v3, v1}, Lׅ/ah;-><init>(Lׅ/i;ZLjava/lang/String;)V

    .line 331
    .line 332
    .line 333
    invoke-direct {p1, p2}, Lׅ/y3;-><init>(Lׅ/ah;)V

    .line 334
    .line 335
    .line 336
    iput-object p1, p0, Lׅ/i;->d:Lׅ/y3;

    .line 337
    .line 338
    new-instance p1, Lׅ/g;

    .line 339
    .line 340
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 341
    .line 342
    .line 343
    move-result-object p2

    .line 344
    const/4 p3, 0x0

    .line 345
    invoke-direct {p1, v7, p2, p3}, Lׅ/g;-><init>(Lׅ/z5;Landroid/os/Looper;I)V

    .line 346
    .line 347
    .line 348
    iput-object p1, p0, Lׅ/i;->y:Lׅ/g;

    .line 349
    .line 350
    return-void
.end method

.method public static B(Lׅ/z5;Lׅ/q;I)V
    .locals 13

    .line 1
    iget-object v2, p0, Lׅ/i;->K:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v2

    .line 4
    :try_start_0
    iget v0, p1, Lׅ/q;->X:I

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget v3, p0, Lׅ/i;->f:I

    .line 9
    .line 10
    sub-int/2addr v3, v0

    .line 11
    const/16 v0, 0x20

    .line 12
    .line 13
    if-lt v3, v0, :cond_0

    .line 14
    .line 15
    monitor-exit v2

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    goto/16 :goto_6

    .line 19
    .line 20
    :cond_0
    iget v0, p1, Lׅ/q;->В:I

    .line 21
    .line 22
    and-int/lit16 v0, v0, 0x80

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    :cond_1
    move-object v0, v3

    .line 28
    goto :goto_0

    .line 29
    :cond_2
    iget-object v0, p1, Lׅ/q;->x:Lׅ/lu0;

    .line 30
    .line 31
    if-nez v0, :cond_3

    .line 32
    .line 33
    iget v0, p1, Lׅ/q;->А:I

    .line 34
    .line 35
    iget-wide v6, p1, Lׅ/q;->B:J

    .line 36
    .line 37
    iget-object v4, p0, Lׅ/i;->a:[Lׅ/en0;

    .line 38
    .line 39
    aget-object v0, v4, v0

    .line 40
    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    invoke-virtual {v0, v6, v7}, Lׅ/en0;->B(J)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Lׅ/lu0;

    .line 48
    .line 49
    :cond_3
    :goto_0
    iput-object v3, p1, Lׅ/q;->x:Lׅ/lu0;

    .line 50
    .line 51
    invoke-virtual {p1}, Lׅ/q;->В()Z

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    invoke-static {v0, v4}, Lׅ/lu0;->В(Lׅ/lu0;Z)I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    packed-switch v4, :pswitch_data_0

    .line 60
    .line 61
    .line 62
    iput-object v3, p1, Lׅ/q;->x:Lׅ/lu0;

    .line 63
    .line 64
    move-object v4, v3

    .line 65
    move-object v6, v4

    .line 66
    goto :goto_2

    .line 67
    :pswitch_0
    iput-object v0, p1, Lׅ/q;->x:Lׅ/lu0;

    .line 68
    .line 69
    invoke-virtual {v0}, Lׅ/lu0;->А()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    iget-object v4, p0, Lׅ/i;->с:Ljava/util/HashMap;

    .line 74
    .line 75
    invoke-virtual {v4, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    check-cast v4, Lׅ/lu0;

    .line 80
    .line 81
    if-eqz v4, :cond_5

    .line 82
    .line 83
    iget-object v4, v4, Lׅ/lu0;->х:Lׅ/ah;

    .line 84
    .line 85
    if-eqz v4, :cond_4

    .line 86
    .line 87
    invoke-virtual {v4}, Lׅ/ah;->х()V

    .line 88
    .line 89
    .line 90
    :cond_4
    move-object v6, v0

    .line 91
    goto :goto_2

    .line 92
    :cond_5
    :goto_1
    move-object v6, v0

    .line 93
    move-object v4, v3

    .line 94
    goto :goto_2

    .line 95
    :pswitch_1
    iput-object v0, p1, Lׅ/q;->x:Lׅ/lu0;

    .line 96
    .line 97
    invoke-virtual {v0}, Lׅ/lu0;->А()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    goto :goto_1

    .line 102
    :goto_2
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 103
    if-eqz v6, :cond_e

    .line 104
    .line 105
    if-eqz v4, :cond_a

    .line 106
    .line 107
    iget-object v0, v4, Lׅ/ah;->В:Landroid/graphics/Bitmap;

    .line 108
    .line 109
    if-eqz v0, :cond_8

    .line 110
    .line 111
    iget-object v2, p0, Lׅ/i;->H:Lׅ/vg;

    .line 112
    .line 113
    invoke-virtual {p1}, Lׅ/q;->В()Z

    .line 114
    .line 115
    .line 116
    move-result v7

    .line 117
    invoke-virtual {p0, v2, v7}, Lׅ/i;->P(Lׅ/vg;Z)V

    .line 118
    .line 119
    .line 120
    iget-object v2, p0, Lׅ/i;->H:Lׅ/vg;

    .line 121
    .line 122
    iget-object v2, v2, Lׅ/vg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 123
    .line 124
    iget-object v2, v2, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 125
    .line 126
    sget-object v7, Lׅ/wg;->В:Landroid/graphics/Bitmap;

    .line 127
    .line 128
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    invoke-static {v7}, Lׅ/wg;->Х(Landroid/graphics/Bitmap$Config;)Z

    .line 133
    .line 134
    .line 135
    move-result v7

    .line 136
    if-eqz v7, :cond_6

    .line 137
    .line 138
    iget-object v0, p0, Lׅ/i;->H:Lׅ/vg;

    .line 139
    .line 140
    iget-object v0, v0, Lׅ/vg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 141
    .line 142
    sget-object v7, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 143
    .line 144
    iput-object v7, v0, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 145
    .line 146
    invoke-virtual {v4}, Lׅ/ah;->A()Landroid/graphics/Bitmap;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    :cond_6
    move-object v7, v0

    .line 151
    if-eqz v7, :cond_7

    .line 152
    .line 153
    :try_start_1
    iget-object v10, p0, Lׅ/i;->H:Lׅ/vg;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 154
    .line 155
    :try_start_2
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getWidth()I

    .line 156
    .line 157
    .line 158
    move-result v8

    .line 159
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getHeight()I

    .line 160
    .line 161
    .line 162
    move-result v9

    .line 163
    iget-object v0, v10, Lׅ/vg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 164
    .line 165
    iget-object v11, v0, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 166
    .line 167
    const/4 v12, 0x0

    .line 168
    invoke-static/range {v7 .. v12}, Lׅ/wg;->К(Landroid/graphics/Bitmap;IILׅ/vg;Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    .line 169
    .line 170
    .line 171
    move-result-object v3
    :try_end_2
    .catch Ljava/lang/OutOfMemoryError; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 172
    goto :goto_3

    .line 173
    :catch_0
    move-exception v0

    .line 174
    :try_start_3
    invoke-static {}, Ljava/lang/System;->gc()V

    .line 175
    .line 176
    .line 177
    invoke-static {}, Ljava/lang/System;->runFinalization()V

    .line 178
    .line 179
    .line 180
    const-string v7, "BitmapUtils"

    .line 181
    .line 182
    const-string v8, ""

    .line 183
    .line 184
    invoke-static {v7, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 185
    .line 186
    .line 187
    goto :goto_3

    .line 188
    :catchall_1
    move-exception v0

    .line 189
    iget-object v1, p0, Lׅ/i;->H:Lׅ/vg;

    .line 190
    .line 191
    iget-object v1, v1, Lׅ/vg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 192
    .line 193
    iput-object v2, v1, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 194
    .line 195
    throw v0

    .line 196
    :cond_7
    :goto_3
    iget-object v0, p0, Lׅ/i;->H:Lׅ/vg;

    .line 197
    .line 198
    iget-object v0, v0, Lׅ/vg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 199
    .line 200
    iput-object v2, v0, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 201
    .line 202
    :cond_8
    invoke-virtual {p0, v4}, Lׅ/i;->О(Lׅ/ah;)V

    .line 203
    .line 204
    .line 205
    :cond_9
    :goto_4
    move-object v2, v3

    .line 206
    goto :goto_5

    .line 207
    :cond_a
    iget-object v0, p0, Lׅ/i;->H:Lׅ/vg;

    .line 208
    .line 209
    invoke-virtual {p1}, Lׅ/q;->В()Z

    .line 210
    .line 211
    .line 212
    move-result v2

    .line 213
    invoke-virtual {p0, v0, v2}, Lׅ/i;->P(Lׅ/vg;Z)V

    .line 214
    .line 215
    .line 216
    iget-object v2, p0, Lׅ/z5;->m:Lׅ/s;

    .line 217
    .line 218
    if-nez v2, :cond_b

    .line 219
    .line 220
    new-instance v2, Lׅ/s;

    .line 221
    .line 222
    iget-object v4, p0, Lׅ/i;->C:Landroid/content/Context;

    .line 223
    .line 224
    iget-object v7, p0, Lׅ/z5;->E:Lׅ/bf1;

    .line 225
    .line 226
    invoke-direct {v2, v4, v7, p0}, Lׅ/s;-><init>(Landroid/content/Context;Lׅ/bf1;Lׅ/n;)V

    .line 227
    .line 228
    .line 229
    iput-object v2, p0, Lׅ/z5;->m:Lׅ/s;

    .line 230
    .line 231
    :cond_b
    invoke-static {v6}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 232
    .line 233
    .line 234
    move-result v4

    .line 235
    if-eqz v4, :cond_c

    .line 236
    .line 237
    goto :goto_4

    .line 238
    :cond_c
    invoke-static {v6}, Lׅ/ww0;->O(Ljava/lang/String;)I

    .line 239
    .line 240
    .line 241
    move-result v4

    .line 242
    const/4 v7, -0x1

    .line 243
    if-eq v4, v7, :cond_d

    .line 244
    .line 245
    invoke-virtual {v2, v6, v4, v0}, Lׅ/s;->о(Ljava/lang/String;ILׅ/vg;)Landroid/graphics/Bitmap;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    goto :goto_4

    .line 250
    :cond_d
    iget-object v4, v2, Lׅ/s;->B:Ljava/lang/Object;

    .line 251
    .line 252
    check-cast v4, Landroid/content/Context;

    .line 253
    .line 254
    iget-object v2, v2, Lׅ/s;->Р:Ljava/lang/Object;

    .line 255
    .line 256
    check-cast v2, Lׅ/gk1;

    .line 257
    .line 258
    invoke-static {v4, v6, v0, v2}, Lׅ/s21;->r(Landroid/content/Context;Ljava/lang/String;Lׅ/vg;Lׅ/gk1;)Landroid/graphics/Bitmap;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    sget-object v2, Lׅ/wg;->В:Landroid/graphics/Bitmap;

    .line 263
    .line 264
    if-eq v0, v2, :cond_9

    .line 265
    .line 266
    move-object v3, v0

    .line 267
    goto :goto_4

    .line 268
    :goto_5
    iget-object v0, p0, Lׅ/i;->H:Lׅ/vg;

    .line 269
    .line 270
    iget v3, v0, Lׅ/vg;->X:I

    .line 271
    .line 272
    iget v4, v0, Lׅ/vg;->x:I

    .line 273
    .line 274
    move-object v1, p0

    .line 275
    move-object v5, p1

    .line 276
    invoke-virtual/range {v1 .. v6}, Lׅ/i;->р(Landroid/graphics/Bitmap;IILׅ/q;Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    return-void

    .line 280
    :cond_e
    invoke-virtual/range {p0 .. p2}, Lׅ/z5;->a(Lׅ/q;I)V

    .line 281
    .line 282
    .line 283
    return-void

    .line 284
    :pswitch_2
    :try_start_4
    iget-object v0, v0, Lׅ/lu0;->х:Lׅ/ah;

    .line 285
    .line 286
    invoke-virtual {p0, v0, p1}, Lׅ/i;->H(Lׅ/ah;Lׅ/q;)V

    .line 287
    .line 288
    .line 289
    monitor-exit v2

    .line 290
    return-void

    .line 291
    :pswitch_3
    iget-object v0, v0, Lׅ/lu0;->A:Lׅ/ah;

    .line 292
    .line 293
    invoke-virtual {p0, v0, p1}, Lׅ/i;->H(Lׅ/ah;Lׅ/q;)V

    .line 294
    .line 295
    .line 296
    monitor-exit v2

    .line 297
    return-void

    .line 298
    :goto_6
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 299
    throw v0

    .line 300
    nop

    .line 301
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_3
        :pswitch_0
        :pswitch_3
    .end packed-switch
.end method


# virtual methods
.method public abstract A()V
.end method

.method public final C(IJ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/i;->K:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iput p1, p0, Lׅ/i;->g:I

    .line 5
    .line 6
    iput-wide p2, p0, Lׅ/i;->h:J

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    throw p1
.end method

.method public final H(Lׅ/ah;Lׅ/q;)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lׅ/t;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    instance-of v0, p1, Lׅ/zg;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-boolean v0, p2, Lׅ/q;->у:Z

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    iget-boolean v0, p1, Lׅ/ah;->y:Z

    .line 20
    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    iget-boolean v0, p2, Lׅ/q;->y:Z

    .line 24
    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    iput-object p1, p2, Lׅ/q;->Х:Lׅ/ah;

    .line 29
    .line 30
    invoke-virtual {p1}, Lׅ/ah;->х()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Lׅ/t;

    .line 38
    .line 39
    instance-of v0, p1, Lׅ/e;

    .line 40
    .line 41
    const/4 v1, 0x1

    .line 42
    if-eqz v0, :cond_6

    .line 43
    .line 44
    check-cast p1, Lׅ/e;

    .line 45
    .line 46
    new-instance v0, Lׅ/f;

    .line 47
    .line 48
    iget-object v2, p1, Lׅ/e;->X:Lׅ/i;

    .line 49
    .line 50
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object v2, v0, Lׅ/f;->B:Lׅ/i;

    .line 54
    .line 55
    iput-object p2, v0, Lׅ/f;->В:Lׅ/q;

    .line 56
    .line 57
    iget-object p2, p1, Lׅ/e;->B:Landroid/os/Handler;

    .line 58
    .line 59
    iget p1, p1, Lׅ/e;->A:I

    .line 60
    .line 61
    invoke-virtual {p2, p1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1, v1}, Landroid/os/Message;->setAsynchronous(Z)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p2, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-nez p1, :cond_5

    .line 73
    .line 74
    iget-object p1, v0, Lׅ/f;->В:Lׅ/q;

    .line 75
    .line 76
    iget-object p2, v0, Lׅ/f;->B:Lׅ/i;

    .line 77
    .line 78
    const/4 v1, 0x0

    .line 79
    if-eqz p2, :cond_4

    .line 80
    .line 81
    if-eqz p1, :cond_4

    .line 82
    .line 83
    iget-object p1, p1, Lׅ/q;->Х:Lׅ/ah;

    .line 84
    .line 85
    if-eqz p1, :cond_3

    .line 86
    .line 87
    invoke-virtual {p2, p1}, Lׅ/i;->О(Lׅ/ah;)V

    .line 88
    .line 89
    .line 90
    :cond_3
    iput-object v1, v0, Lׅ/f;->В:Lׅ/q;

    .line 91
    .line 92
    :cond_4
    iput-object v1, v0, Lׅ/f;->B:Lׅ/i;

    .line 93
    .line 94
    :cond_5
    :goto_0
    return-void

    .line 95
    :cond_6
    iget-object p1, p0, Lׅ/i;->y:Lׅ/g;

    .line 96
    .line 97
    invoke-virtual {p1, v1, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    invoke-virtual {p2, v1}, Landroid/os/Message;->setAsynchronous(Z)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1, p2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 105
    .line 106
    .line 107
    return-void
.end method

.method public K()V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/i;->X:Lׅ/g;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v0, v2}, Landroid/os/Handler;->sendMessageAtFrontOfQueue(Landroid/os/Message;)Z

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lׅ/i;->x:Lׅ/g;

    .line 18
    .line 19
    iput-object v1, p0, Lׅ/i;->X:Lׅ/g;

    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lׅ/i;->y:Lׅ/g;

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 25
    .line 26
    .line 27
    iget v0, p0, Lׅ/i;->g:I

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    iget-wide v2, p0, Lׅ/i;->h:J

    .line 32
    .line 33
    iget-object v4, p0, Lׅ/i;->K:Ljava/lang/Object;

    .line 34
    .line 35
    monitor-enter v4

    .line 36
    :try_start_0
    iget-object v5, p0, Lׅ/i;->a:[Lׅ/en0;

    .line 37
    .line 38
    aget-object v0, v5, v0

    .line 39
    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    invoke-virtual {v0, v2, v3}, Lׅ/en0;->B(J)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    move-object v1, v0

    .line 47
    check-cast v1, Lׅ/lu0;

    .line 48
    .line 49
    :cond_1
    monitor-exit v4

    .line 50
    goto :goto_0

    .line 51
    :catchall_0
    move-exception v0

    .line 52
    monitor-exit v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    throw v0

    .line 54
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lׅ/i;->у()I

    .line 55
    .line 56
    .line 57
    if-eqz v1, :cond_3

    .line 58
    .line 59
    invoke-virtual {v1}, Lׅ/lu0;->A()Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_3

    .line 64
    .line 65
    iget-object v0, p0, Lׅ/i;->с:Ljava/util/HashMap;

    .line 66
    .line 67
    invoke-virtual {v1}, Lׅ/lu0;->А()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Lׅ/lu0;

    .line 76
    .line 77
    iget v0, p0, Lׅ/i;->g:I

    .line 78
    .line 79
    iget-wide v2, p0, Lׅ/i;->h:J

    .line 80
    .line 81
    invoke-virtual {p0, v1, v0, v2, v3}, Lׅ/i;->p(Lׅ/lu0;IJ)V

    .line 82
    .line 83
    .line 84
    :cond_3
    return-void
.end method

.method public final O(Lׅ/y3;)Lׅ/ah;
    .locals 9

    .line 1
    iget v0, p1, Lׅ/y3;->A:I

    .line 2
    .line 3
    iget-object v1, p1, Lׅ/y3;->X:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Lׅ/ah;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    :goto_0
    move-object v0, v3

    .line 12
    goto :goto_1

    .line 13
    :cond_0
    iget-object v0, v1, Lׅ/ah;->Х:Lׅ/ah;

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    iget v4, v0, Lׅ/ah;->x:I

    .line 19
    .line 20
    if-lez v4, :cond_2

    .line 21
    .line 22
    if-eq v0, v1, :cond_2

    .line 23
    .line 24
    iget-object v0, v0, Lׅ/ah;->Х:Lׅ/ah;

    .line 25
    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    if-ne v0, v1, :cond_3

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_3
    if-eq v0, v1, :cond_c

    .line 33
    .line 34
    iget-object v1, v0, Lׅ/ah;->Х:Lׅ/ah;

    .line 35
    .line 36
    if-eqz v1, :cond_c

    .line 37
    .line 38
    iget-object v4, v0, Lׅ/ah;->х:Lׅ/ah;

    .line 39
    .line 40
    if-eqz v4, :cond_c

    .line 41
    .line 42
    iget v5, p1, Lׅ/y3;->A:I

    .line 43
    .line 44
    if-lez v5, :cond_b

    .line 45
    .line 46
    sub-int/2addr v5, v2

    .line 47
    iput v5, p1, Lׅ/y3;->A:I

    .line 48
    .line 49
    iput-object v1, v4, Lׅ/ah;->Х:Lׅ/ah;

    .line 50
    .line 51
    iput-object v4, v1, Lׅ/ah;->х:Lׅ/ah;

    .line 52
    .line 53
    iput-object v3, v0, Lׅ/ah;->Х:Lׅ/ah;

    .line 54
    .line 55
    iput-object v3, v0, Lׅ/ah;->х:Lׅ/ah;

    .line 56
    .line 57
    :goto_1
    if-eqz v0, :cond_a

    .line 58
    .line 59
    iget-object p1, v0, Lׅ/ah;->X:Lׅ/lu0;

    .line 60
    .line 61
    const/4 v1, 0x0

    .line 62
    if-eqz p1, :cond_8

    .line 63
    .line 64
    iget-object v4, p1, Lׅ/lu0;->A:Lׅ/ah;

    .line 65
    .line 66
    if-ne v0, v4, :cond_5

    .line 67
    .line 68
    invoke-virtual {v0}, Lׅ/ah;->Х()Z

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    if-nez v4, :cond_4

    .line 73
    .line 74
    iput-object v3, v0, Lׅ/ah;->X:Lׅ/lu0;

    .line 75
    .line 76
    :cond_4
    iput-object v3, p1, Lׅ/lu0;->A:Lׅ/ah;

    .line 77
    .line 78
    iget-object v3, p1, Lׅ/lu0;->х:Lׅ/ah;

    .line 79
    .line 80
    if-nez v3, :cond_8

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_5
    iget-object v4, p1, Lׅ/lu0;->х:Lׅ/ah;

    .line 84
    .line 85
    if-ne v0, v4, :cond_8

    .line 86
    .line 87
    invoke-virtual {v0}, Lׅ/ah;->Х()Z

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    if-nez v4, :cond_6

    .line 92
    .line 93
    iput-object v3, v0, Lׅ/ah;->X:Lׅ/lu0;

    .line 94
    .line 95
    :cond_6
    iput-object v3, p1, Lׅ/lu0;->х:Lׅ/ah;

    .line 96
    .line 97
    iget-object v3, p1, Lׅ/lu0;->A:Lׅ/ah;

    .line 98
    .line 99
    if-nez v3, :cond_8

    .line 100
    .line 101
    :goto_2
    iget v3, p1, Lׅ/lu0;->А:I

    .line 102
    .line 103
    const/4 v4, 0x0

    .line 104
    :goto_3
    if-ge v4, v3, :cond_7

    .line 105
    .line 106
    iget-object v5, p1, Lׅ/lu0;->B:[I

    .line 107
    .line 108
    aget v5, v5, v4

    .line 109
    .line 110
    iget-object v6, p1, Lׅ/lu0;->В:[J

    .line 111
    .line 112
    aget-wide v7, v6, v4

    .line 113
    .line 114
    iget-object v6, p0, Lׅ/i;->a:[Lׅ/en0;

    .line 115
    .line 116
    aget-object v5, v6, v5

    .line 117
    .line 118
    invoke-virtual {v5, v7, v8}, Lׅ/en0;->X(J)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    add-int/lit8 v4, v4, 0x1

    .line 122
    .line 123
    goto :goto_3

    .line 124
    :cond_7
    iput v1, p1, Lׅ/lu0;->А:I

    .line 125
    .line 126
    iget-object p1, p0, Lׅ/i;->с:Ljava/util/HashMap;

    .line 127
    .line 128
    iget-object v3, v0, Lׅ/ah;->B:Ljava/lang/String;

    .line 129
    .line 130
    invoke-virtual {p1, v3}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    check-cast p1, Lׅ/lu0;

    .line 135
    .line 136
    :cond_8
    iget-boolean p1, v0, Lׅ/ah;->y:Z

    .line 137
    .line 138
    if-eqz p1, :cond_9

    .line 139
    .line 140
    iget v2, p0, Lׅ/i;->B:I

    .line 141
    .line 142
    :cond_9
    iget p1, p0, Lׅ/i;->С:I

    .line 143
    .line 144
    sub-int/2addr p1, v2

    .line 145
    iput p1, p0, Lׅ/i;->С:I

    .line 146
    .line 147
    if-gez p1, :cond_a

    .line 148
    .line 149
    iput v1, p0, Lׅ/i;->С:I

    .line 150
    .line 151
    :cond_a
    return-object v0

    .line 152
    :cond_b
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 153
    .line 154
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 155
    .line 156
    .line 157
    throw p1

    .line 158
    :cond_c
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 159
    .line 160
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 161
    .line 162
    .line 163
    throw p1
.end method

.method public final P(Lׅ/vg;Z)V
    .locals 1

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget v0, p0, Lׅ/i;->p:I

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget v0, p0, Lׅ/i;->О:I

    .line 7
    .line 8
    :goto_0
    invoke-virtual {p1, v0}, Lׅ/vg;->В(I)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p1, Lׅ/vg;->В:Landroid/graphics/BitmapFactory$Options;

    .line 12
    .line 13
    if-eqz p2, :cond_1

    .line 14
    .line 15
    iget-object p2, p0, Lׅ/i;->P:Landroid/graphics/Bitmap$Config;

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_1
    iget-object p2, p0, Lׅ/i;->р:Landroid/graphics/Bitmap$Config;

    .line 19
    .line 20
    :goto_1
    iput-object p2, p1, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 21
    .line 22
    return-void
.end method

.method public final X()I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/i;->K:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lׅ/i;->у()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    monitor-exit v0

    .line 9
    return v1

    .line 10
    :catchall_0
    move-exception v1

    .line 11
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    throw v1
.end method

.method public final o(IIJIILׅ/t;Ljava/lang/Object;)Z
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p1

    .line 4
    .line 5
    move/from16 v10, p2

    .line 6
    .line 7
    and-int/lit8 v2, v10, 0x1

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v11, 0x1

    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v2, 0x0

    .line 16
    :goto_0
    and-int/lit8 v4, v10, 0x8

    .line 17
    .line 18
    if-eqz v4, :cond_1

    .line 19
    .line 20
    const/4 v4, 0x1

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    const/4 v4, 0x0

    .line 23
    :goto_1
    const/4 v5, -0x1

    .line 24
    if-eq v0, v5, :cond_13

    .line 25
    .line 26
    if-eqz v0, :cond_13

    .line 27
    .line 28
    if-gtz p5, :cond_2

    .line 29
    .line 30
    if-eqz p7, :cond_3

    .line 31
    .line 32
    iget-object v8, v1, Lׅ/i;->A:Lׅ/zg;

    .line 33
    .line 34
    iget-object v0, v8, Lׅ/ah;->B:Ljava/lang/String;

    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    move-wide/from16 v4, p3

    .line 38
    .line 39
    move/from16 v6, p5

    .line 40
    .line 41
    move/from16 v7, p6

    .line 42
    .line 43
    move-object/from16 v3, p7

    .line 44
    .line 45
    move-object/from16 v9, p8

    .line 46
    .line 47
    invoke-virtual/range {v1 .. v9}, Lׅ/i;->х(ZLׅ/t;JIILׅ/ah;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    return v11

    .line 51
    :cond_2
    iget-boolean v5, v1, Lׅ/i;->i:Z

    .line 52
    .line 53
    if-eqz v5, :cond_4

    .line 54
    .line 55
    if-eqz p7, :cond_3

    .line 56
    .line 57
    iget-object v8, v1, Lׅ/i;->A:Lׅ/zg;

    .line 58
    .line 59
    iget-object v0, v8, Lׅ/ah;->B:Ljava/lang/String;

    .line 60
    .line 61
    const/4 v2, 0x1

    .line 62
    move-wide/from16 v4, p3

    .line 63
    .line 64
    move/from16 v6, p5

    .line 65
    .line 66
    move/from16 v7, p6

    .line 67
    .line 68
    move-object/from16 v3, p7

    .line 69
    .line 70
    move-object/from16 v9, p8

    .line 71
    .line 72
    invoke-virtual/range {v1 .. v9}, Lׅ/i;->х(ZLׅ/t;JIILׅ/ah;Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :cond_3
    return v11

    .line 76
    :cond_4
    move/from16 v6, p5

    .line 77
    .line 78
    move v7, v4

    .line 79
    move-wide/from16 v4, p3

    .line 80
    .line 81
    iget-object v8, v1, Lׅ/i;->A:Lׅ/zg;

    .line 82
    .line 83
    iget-object v9, v1, Lׅ/i;->K:Ljava/lang/Object;

    .line 84
    .line 85
    monitor-enter v9

    .line 86
    and-int/lit16 v12, v10, 0x200

    .line 87
    .line 88
    if-eqz v12, :cond_5

    .line 89
    .line 90
    :try_start_0
    iget-object v12, v1, Lׅ/i;->a:[Lׅ/en0;

    .line 91
    .line 92
    aget-object v12, v12, v6

    .line 93
    .line 94
    if-eqz v12, :cond_5

    .line 95
    .line 96
    invoke-virtual {v12, v4, v5}, Lׅ/en0;->X(J)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v12

    .line 100
    check-cast v12, Lׅ/lu0;

    .line 101
    .line 102
    if-eqz v12, :cond_5

    .line 103
    .line 104
    invoke-virtual {v12, v6, v4, v5}, Lׅ/lu0;->х(IJ)V

    .line 105
    .line 106
    .line 107
    :cond_5
    and-int/lit16 v12, v10, 0x80

    .line 108
    .line 109
    const/4 v13, 0x0

    .line 110
    if-eqz v12, :cond_7

    .line 111
    .line 112
    :cond_6
    move-object v12, v13

    .line 113
    goto :goto_2

    .line 114
    :cond_7
    iget-object v12, v1, Lׅ/i;->a:[Lׅ/en0;

    .line 115
    .line 116
    aget-object v12, v12, v6

    .line 117
    .line 118
    if-eqz v12, :cond_6

    .line 119
    .line 120
    invoke-virtual {v12, v4, v5}, Lׅ/en0;->B(J)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v12

    .line 124
    check-cast v12, Lׅ/lu0;

    .line 125
    .line 126
    :goto_2
    invoke-static {v12, v2}, Lׅ/lu0;->В(Lׅ/lu0;Z)I

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    packed-switch v2, :pswitch_data_0

    .line 131
    .line 132
    .line 133
    and-int/lit8 v2, v10, 0x20

    .line 134
    .line 135
    if-nez v2, :cond_8

    .line 136
    .line 137
    const/4 v2, 0x1

    .line 138
    goto :goto_3

    .line 139
    :cond_8
    const/4 v2, 0x0

    .line 140
    :goto_3
    move v12, v2

    .line 141
    move-object v14, v13

    .line 142
    :goto_4
    const/4 v13, 0x0

    .line 143
    goto :goto_9

    .line 144
    :pswitch_0
    and-int/lit8 v2, v10, 0x20

    .line 145
    .line 146
    if-nez v2, :cond_9

    .line 147
    .line 148
    const/4 v2, 0x1

    .line 149
    goto :goto_5

    .line 150
    :cond_9
    const/4 v2, 0x0

    .line 151
    :goto_5
    move-object v14, v12

    .line 152
    const/4 v13, 0x0

    .line 153
    move v12, v2

    .line 154
    goto :goto_9

    .line 155
    :pswitch_1
    if-eqz v12, :cond_a

    .line 156
    .line 157
    iget-object v8, v12, Lׅ/lu0;->A:Lׅ/ah;

    .line 158
    .line 159
    :cond_a
    :goto_6
    move-object v14, v12

    .line 160
    :goto_7
    const/4 v11, 0x0

    .line 161
    :goto_8
    const/4 v12, 0x1

    .line 162
    goto :goto_4

    .line 163
    :catchall_0
    move-exception v0

    .line 164
    goto/16 :goto_c

    .line 165
    .line 166
    :pswitch_2
    if-eqz v12, :cond_c

    .line 167
    .line 168
    iget-object v8, v12, Lׅ/lu0;->A:Lׅ/ah;

    .line 169
    .line 170
    and-int/lit8 v2, v10, 0x40

    .line 171
    .line 172
    if-nez v2, :cond_b

    .line 173
    .line 174
    move-object v14, v12

    .line 175
    const/4 v12, 0x1

    .line 176
    const/4 v13, 0x1

    .line 177
    goto :goto_9

    .line 178
    :cond_b
    move-object v14, v12

    .line 179
    const/4 v12, 0x0

    .line 180
    goto :goto_4

    .line 181
    :cond_c
    move-object v14, v12

    .line 182
    goto :goto_8

    .line 183
    :pswitch_3
    if-eqz v12, :cond_a

    .line 184
    .line 185
    iget-object v8, v12, Lׅ/lu0;->х:Lׅ/ah;

    .line 186
    .line 187
    goto :goto_6

    .line 188
    :pswitch_4
    move-object v14, v13

    .line 189
    goto :goto_7

    .line 190
    :goto_9
    iget-object v15, v1, Lׅ/i;->X:Lׅ/g;

    .line 191
    .line 192
    if-eqz v11, :cond_d

    .line 193
    .line 194
    if-nez v15, :cond_d

    .line 195
    .line 196
    monitor-exit v9

    .line 197
    return v3

    .line 198
    :cond_d
    if-eqz v12, :cond_e

    .line 199
    .line 200
    if-eqz p7, :cond_e

    .line 201
    .line 202
    if-eqz v8, :cond_e

    .line 203
    .line 204
    instance-of v2, v8, Lׅ/zg;

    .line 205
    .line 206
    if-nez v2, :cond_e

    .line 207
    .line 208
    invoke-virtual {v8}, Lׅ/ah;->х()V

    .line 209
    .line 210
    .line 211
    :cond_e
    if-nez v7, :cond_f

    .line 212
    .line 213
    iget v2, v1, Lׅ/i;->f:I

    .line 214
    .line 215
    add-int/lit8 v7, v2, 0x1

    .line 216
    .line 217
    iput v7, v1, Lׅ/i;->f:I

    .line 218
    .line 219
    goto :goto_a

    .line 220
    :cond_f
    const/4 v2, 0x0

    .line 221
    :goto_a
    monitor-exit v9
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 222
    if-eqz v12, :cond_10

    .line 223
    .line 224
    if-eqz p7, :cond_10

    .line 225
    .line 226
    if-eqz v8, :cond_10

    .line 227
    .line 228
    move v7, v2

    .line 229
    const/4 v2, 0x1

    .line 230
    move-object/from16 v3, p7

    .line 231
    .line 232
    move-object/from16 v9, p8

    .line 233
    .line 234
    move/from16 v16, v11

    .line 235
    .line 236
    move v11, v7

    .line 237
    move/from16 v7, p6

    .line 238
    .line 239
    invoke-virtual/range {v1 .. v9}, Lׅ/i;->х(ZLׅ/t;JIILׅ/ah;Ljava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    move-object v1, v3

    .line 243
    move v3, v12

    .line 244
    goto :goto_b

    .line 245
    :cond_10
    move-object/from16 v1, p7

    .line 246
    .line 247
    move/from16 v16, v11

    .line 248
    .line 249
    move v11, v2

    .line 250
    :goto_b
    if-eqz v16, :cond_12

    .line 251
    .line 252
    new-instance v2, Lׅ/q;

    .line 253
    .line 254
    invoke-direct {v2, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 255
    .line 256
    .line 257
    iput-wide v4, v2, Lׅ/q;->B:J

    .line 258
    .line 259
    iput v6, v2, Lׅ/q;->А:I

    .line 260
    .line 261
    iput v10, v2, Lׅ/q;->В:I

    .line 262
    .line 263
    move/from16 v7, p6

    .line 264
    .line 265
    iput v7, v2, Lׅ/q;->A:I

    .line 266
    .line 267
    iput-boolean v13, v2, Lׅ/q;->y:Z

    .line 268
    .line 269
    iput-boolean v3, v2, Lׅ/q;->у:Z

    .line 270
    .line 271
    move-object/from16 v9, p8

    .line 272
    .line 273
    iput-object v9, v2, Lׅ/q;->х:Ljava/lang/Object;

    .line 274
    .line 275
    iput v11, v2, Lׅ/q;->X:I

    .line 276
    .line 277
    iput-object v14, v2, Lׅ/q;->x:Lׅ/lu0;

    .line 278
    .line 279
    invoke-virtual {v15, v0, v2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    and-int/lit8 v1, v10, 0x10

    .line 284
    .line 285
    if-eqz v1, :cond_11

    .line 286
    .line 287
    invoke-virtual {v15, v0}, Landroid/os/Handler;->sendMessageAtFrontOfQueue(Landroid/os/Message;)Z

    .line 288
    .line 289
    .line 290
    return v3

    .line 291
    :cond_11
    invoke-virtual {v15, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 292
    .line 293
    .line 294
    :cond_12
    return v3

    .line 295
    :goto_c
    :try_start_1
    monitor-exit v9
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 296
    throw v0

    .line 297
    :cond_13
    return v3

    .line 298
    nop

    .line 299
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public final p(Lׅ/lu0;IJ)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/i;->a:[Lׅ/en0;

    .line 2
    .line 3
    aget-object v1, v0, p2

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    new-instance v1, Lׅ/en0;

    .line 9
    .line 10
    const/16 v3, 0x33

    .line 11
    .line 12
    invoke-direct {v1, v3, v2}, Lׅ/en0;-><init>(II)V

    .line 13
    .line 14
    .line 15
    aput-object v1, v0, p2

    .line 16
    .line 17
    :cond_0
    invoke-virtual {v1, p3, p4, p1}, Lׅ/en0;->Х(JLjava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lׅ/lu0;

    .line 22
    .line 23
    iget v1, p1, Lׅ/lu0;->А:I

    .line 24
    .line 25
    add-int/lit8 v3, v1, 0x1

    .line 26
    .line 27
    iput v3, p1, Lׅ/lu0;->А:I

    .line 28
    .line 29
    iget-object v4, p1, Lׅ/lu0;->B:[I

    .line 30
    .line 31
    array-length v5, v4

    .line 32
    if-le v3, v5, :cond_1

    .line 33
    .line 34
    array-length v3, v4

    .line 35
    mul-int/lit8 v3, v3, 0x2

    .line 36
    .line 37
    new-array v5, v3, [I

    .line 38
    .line 39
    new-array v3, v3, [J

    .line 40
    .line 41
    array-length v6, v4

    .line 42
    invoke-static {v4, v2, v5, v2, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 43
    .line 44
    .line 45
    iget-object v4, p1, Lׅ/lu0;->В:[J

    .line 46
    .line 47
    array-length v6, v4

    .line 48
    invoke-static {v4, v2, v3, v2, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 49
    .line 50
    .line 51
    iput-object v5, p1, Lׅ/lu0;->B:[I

    .line 52
    .line 53
    iput-object v3, p1, Lׅ/lu0;->В:[J

    .line 54
    .line 55
    :cond_1
    iget-object v2, p1, Lׅ/lu0;->B:[I

    .line 56
    .line 57
    aput p2, v2, v1

    .line 58
    .line 59
    iget-object v2, p1, Lׅ/lu0;->В:[J

    .line 60
    .line 61
    aput-wide p3, v2, v1

    .line 62
    .line 63
    if-eqz v0, :cond_2

    .line 64
    .line 65
    if-eq v0, p1, :cond_2

    .line 66
    .line 67
    invoke-virtual {v0, p2, p3, p4}, Lׅ/lu0;->х(IJ)V

    .line 68
    .line 69
    .line 70
    :cond_2
    return-void
.end method

.method public final x([JII)Z
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/i;->K:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x0

    .line 5
    if-ltz p3, :cond_4

    .line 6
    .line 7
    :try_start_0
    iget-object v2, p0, Lׅ/i;->a:[Lׅ/en0;

    .line 8
    .line 9
    array-length v3, v2

    .line 10
    if-lt p3, v3, :cond_0

    .line 11
    .line 12
    goto :goto_2

    .line 13
    :cond_0
    aget-object v2, v2, p3

    .line 14
    .line 15
    if-eqz v2, :cond_3

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    :goto_0
    if-ge v1, p2, :cond_2

    .line 19
    .line 20
    aget-wide v4, p1, v1

    .line 21
    .line 22
    invoke-virtual {v2, v4, v5}, Lׅ/en0;->X(J)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v6

    .line 26
    check-cast v6, Lׅ/lu0;

    .line 27
    .line 28
    if-eqz v6, :cond_1

    .line 29
    .line 30
    invoke-virtual {v6, p3, v4, v5}, Lׅ/lu0;->х(IJ)V

    .line 31
    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    goto :goto_1

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    goto :goto_3

    .line 37
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    move v1, v3

    .line 41
    :cond_3
    monitor-exit v0

    .line 42
    return v1

    .line 43
    :cond_4
    :goto_2
    monitor-exit v0

    .line 44
    return v1

    .line 45
    :goto_3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    throw p1
.end method

.method public final y(IZ)V
    .locals 7

    .line 1
    const/4 v0, -0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/i;->X()I

    .line 5
    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    if-ltz p1, :cond_6

    .line 9
    .line 10
    iget-object v0, p0, Lׅ/i;->a:[Lׅ/en0;

    .line 11
    .line 12
    array-length v0, v0

    .line 13
    if-lt p1, v0, :cond_1

    .line 14
    .line 15
    goto :goto_2

    .line 16
    :cond_1
    iget-object v0, p0, Lׅ/i;->K:Ljava/lang/Object;

    .line 17
    .line 18
    monitor-enter v0

    .line 19
    :try_start_0
    iget-object v1, p0, Lׅ/i;->a:[Lׅ/en0;

    .line 20
    .line 21
    aget-object v1, v1, p1

    .line 22
    .line 23
    if-eqz v1, :cond_5

    .line 24
    .line 25
    invoke-virtual {v1}, Lׅ/en0;->А()Lׅ/dn0;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    :cond_2
    :goto_0
    iget-boolean v3, v2, Lׅ/vf0;->A:Z

    .line 30
    .line 31
    if-eqz v3, :cond_5

    .line 32
    .line 33
    invoke-virtual {v2}, Lׅ/dn0;->A()J

    .line 34
    .line 35
    .line 36
    move-result-wide v3

    .line 37
    invoke-virtual {v1, v3, v4}, Lׅ/en0;->B(J)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    check-cast v5, Lׅ/lu0;

    .line 42
    .line 43
    if-nez v5, :cond_3

    .line 44
    .line 45
    invoke-virtual {v2}, Lׅ/vf0;->remove()V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catchall_0
    move-exception p1

    .line 50
    goto :goto_1

    .line 51
    :cond_3
    if-eqz p2, :cond_4

    .line 52
    .line 53
    iget-object v6, v5, Lׅ/lu0;->A:Lׅ/ah;

    .line 54
    .line 55
    instance-of v6, v6, Lׅ/xg;

    .line 56
    .line 57
    if-eqz v6, :cond_2

    .line 58
    .line 59
    :cond_4
    invoke-virtual {v2}, Lׅ/vf0;->remove()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v5, p1, v3, v4}, Lׅ/lu0;->х(IJ)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_5
    monitor-exit v0

    .line 67
    return-void

    .line 68
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 69
    throw p1

    .line 70
    :cond_6
    :goto_2
    return-void
.end method

.method public final А()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/i;->K:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lׅ/i;->e:I

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    add-int/2addr v1, v2

    .line 8
    iput v1, p0, Lׅ/i;->e:I

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lׅ/i;->A()V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    monitor-exit v0

    .line 19
    return-void

    .line 20
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw v1
.end method

.method public final К()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/i;->K:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lׅ/i;->e:I

    .line 5
    .line 6
    add-int/lit8 v1, v1, -0x1

    .line 7
    .line 8
    iput v1, p0, Lׅ/i;->e:I

    .line 9
    .line 10
    if-gtz v1, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    iput v1, p0, Lׅ/i;->e:I

    .line 14
    .line 15
    invoke-virtual {p0}, Lׅ/i;->K()V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception v1

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    :goto_0
    monitor-exit v0

    .line 22
    return-void

    .line 23
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    throw v1
.end method

.method public final Н(II)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/i;->Р:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move p1, p2

    .line 6
    :cond_0
    if-eqz p1, :cond_3

    .line 7
    .line 8
    move-object p2, p0

    .line 9
    check-cast p2, Lׅ/z5;

    .line 10
    .line 11
    iget-object p2, p2, Lׅ/i;->C:Landroid/content/Context;

    .line 12
    .line 13
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    check-cast p2, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;

    .line 18
    .line 19
    invoke-virtual {p2}, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->y()Landroid/content/res/Resources;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p2}, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->у()Landroid/content/res/Resources;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-ne v0, v1, :cond_1

    .line 28
    .line 29
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    :cond_1
    iget-object p2, p0, Lׅ/i;->C:Landroid/content/Context;

    .line 34
    .line 35
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    iget p2, p2, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 44
    .line 45
    new-instance v1, Landroid/graphics/BitmapFactory$Options;

    .line 46
    .line 47
    invoke-direct {v1}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 48
    .line 49
    .line 50
    iput p2, v1, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 51
    .line 52
    invoke-static {v0, p1, v1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;ILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    const/4 p2, 0x1

    .line 59
    invoke-virtual {p1, p2}, Landroid/graphics/Bitmap;->setHasMipMap(Z)V

    .line 60
    .line 61
    .line 62
    :cond_2
    if-eqz p1, :cond_4

    .line 63
    .line 64
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 65
    .line 66
    .line 67
    move-result p2

    .line 68
    iget v0, p0, Lׅ/i;->p:I

    .line 69
    .line 70
    if-ne p2, v0, :cond_4

    .line 71
    .line 72
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_3
    const/4 p1, 0x0

    .line 77
    :cond_4
    :goto_0
    if-eqz p1, :cond_5

    .line 78
    .line 79
    iget-object p2, p0, Lׅ/i;->A:Lׅ/zg;

    .line 80
    .line 81
    iput-object p1, p2, Lׅ/ah;->В:Landroid/graphics/Bitmap;

    .line 82
    .line 83
    sget-object p2, Lׅ/i;->k:Lׅ/zg;

    .line 84
    .line 85
    iput-object p1, p2, Lׅ/ah;->В:Landroid/graphics/Bitmap;

    .line 86
    .line 87
    :cond_5
    return-void
.end method

.method public final О(Lׅ/ah;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lׅ/zg;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lׅ/i;->K:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    invoke-virtual {p1}, Lׅ/ah;->А()V

    .line 10
    .line 11
    .line 12
    monitor-exit v0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    throw p1
.end method

.method public final Р(I)V
    .locals 1

    .line 1
    const/16 v0, 0x3c

    .line 2
    .line 3
    if-lt p1, v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lׅ/i;->X()I

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lׅ/i;->K:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter p1

    .line 11
    :try_start_0
    iget-object v0, p0, Lׅ/i;->с:Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    .line 14
    .line 15
    .line 16
    monitor-exit p1

    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    throw v0

    .line 21
    :cond_0
    return-void
.end method

.method public final С(Lׅ/q;)V
    .locals 2

    .line 1
    iget v0, p1, Lׅ/q;->В:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0x100

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/i;->K:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v0

    .line 10
    :try_start_0
    sget-object v1, Lׅ/i;->k:Lׅ/zg;

    .line 11
    .line 12
    invoke-virtual {p0, v1, p1}, Lׅ/i;->H(Lׅ/ah;Lׅ/q;)V

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    iput-boolean v1, p1, Lׅ/q;->у:Z

    .line 17
    .line 18
    monitor-exit v0

    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw p1

    .line 23
    :cond_0
    return-void
.end method

.method public abstract Х(I)V
.end method

.method public final о(II)Landroid/graphics/Bitmap;
    .locals 3

    .line 1
    mul-int p1, p1, p2

    .line 2
    .line 3
    iget p2, p0, Lׅ/i;->O:I

    .line 4
    .line 5
    if-le p1, p2, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    :goto_0
    iget-object p2, p0, Lׅ/i;->K:Ljava/lang/Object;

    .line 11
    .line 12
    monitor-enter p2

    .line 13
    :try_start_0
    iget v0, p0, Lׅ/i;->С:I

    .line 14
    .line 15
    iget v1, p0, Lׅ/i;->c:I

    .line 16
    .line 17
    iget v2, p0, Lׅ/i;->B:I

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    const/4 v2, 0x0

    .line 21
    if-ge v0, v1, :cond_1

    .line 22
    .line 23
    monitor-exit p2

    .line 24
    return-object v2

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    goto :goto_3

    .line 27
    :cond_1
    sget-boolean v0, Lׅ/i;->j:Z

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    monitor-exit p2

    .line 32
    return-object v2

    .line 33
    :cond_2
    if-eqz p1, :cond_3

    .line 34
    .line 35
    iget-object p1, p0, Lׅ/i;->b:Lׅ/y3;

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_3
    iget-object p1, p0, Lׅ/i;->d:Lׅ/y3;

    .line 39
    .line 40
    :goto_1
    invoke-virtual {p0, p1}, Lׅ/i;->O(Lׅ/y3;)Lׅ/ah;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-eqz p1, :cond_5

    .line 45
    .line 46
    iget-object v0, p1, Lׅ/ah;->В:Landroid/graphics/Bitmap;

    .line 47
    .line 48
    iput-object v2, p1, Lׅ/ah;->В:Landroid/graphics/Bitmap;

    .line 49
    .line 50
    if-eqz v0, :cond_4

    .line 51
    .line 52
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_4

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_4
    move-object v2, v0

    .line 60
    :cond_5
    :goto_2
    monitor-exit p2

    .line 61
    return-object v2

    .line 62
    :goto_3
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    throw p1
.end method

.method public final р(Landroid/graphics/Bitmap;IILׅ/q;Ljava/lang/String;)V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x3

    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v4, 0x1

    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const-string p5, "__://AA_NOT_FOUND"

    .line 9
    .line 10
    :goto_0
    move-object p1, v0

    .line 11
    const/4 p2, 0x0

    .line 12
    goto/16 :goto_6

    .line 13
    .line 14
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 15
    .line 16
    .line 17
    move-result v5

    .line 18
    if-nez v5, :cond_8

    .line 19
    .line 20
    sget-object v5, Lׅ/wg;->В:Landroid/graphics/Bitmap;

    .line 21
    .line 22
    if-eq p1, v5, :cond_8

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    if-gtz v5, :cond_1

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    if-gtz v5, :cond_1

    .line 35
    .line 36
    goto :goto_5

    .line 37
    :cond_1
    sget-object v5, Lׅ/wg;->B:Landroid/graphics/Bitmap;

    .line 38
    .line 39
    if-ne p1, v5, :cond_2

    .line 40
    .line 41
    new-instance p1, Lׅ/yg;

    .line 42
    .line 43
    invoke-direct {p1, p5}, Lׅ/xg;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget-object p2, p0, Lׅ/i;->A:Lׅ/zg;

    .line 47
    .line 48
    iget-object p2, p2, Lׅ/ah;->В:Landroid/graphics/Bitmap;

    .line 49
    .line 50
    iput-object p2, p1, Lׅ/ah;->В:Landroid/graphics/Bitmap;

    .line 51
    .line 52
    const/4 p2, 0x1

    .line 53
    goto :goto_6

    .line 54
    :cond_2
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    mul-int v6, v6, v5

    .line 63
    .line 64
    iget v5, p0, Lׅ/i;->O:I

    .line 65
    .line 66
    if-le v6, v5, :cond_3

    .line 67
    .line 68
    const/4 v6, 0x1

    .line 69
    goto :goto_1

    .line 70
    :cond_3
    const/4 v6, 0x0

    .line 71
    :goto_1
    new-instance v7, Lׅ/ah;

    .line 72
    .line 73
    invoke-direct {v7, p0, v6, p5}, Lׅ/ah;-><init>(Lׅ/i;ZLjava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iput-object p1, v7, Lׅ/ah;->В:Landroid/graphics/Bitmap;

    .line 77
    .line 78
    if-eqz v6, :cond_4

    .line 79
    .line 80
    move-object p1, v7

    .line 81
    const/4 p2, 0x3

    .line 82
    goto :goto_6

    .line 83
    :cond_4
    mul-int p2, p2, p3

    .line 84
    .line 85
    if-le p2, v5, :cond_5

    .line 86
    .line 87
    const/4 p1, 0x1

    .line 88
    goto :goto_2

    .line 89
    :cond_5
    const/4 p1, 0x0

    .line 90
    :goto_2
    invoke-virtual {p4}, Lׅ/q;->В()Z

    .line 91
    .line 92
    .line 93
    move-result p2

    .line 94
    if-nez p2, :cond_7

    .line 95
    .line 96
    if-nez p1, :cond_6

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_6
    const/4 p1, 0x0

    .line 100
    goto :goto_4

    .line 101
    :cond_7
    :goto_3
    const/4 p1, 0x1

    .line 102
    :goto_4
    iput-boolean p1, v7, Lׅ/ah;->у:Z

    .line 103
    .line 104
    move-object p1, v7

    .line 105
    const/4 p2, 0x2

    .line 106
    goto :goto_6

    .line 107
    :cond_8
    :goto_5
    const-string p5, "__://AA_NOT_FOUND"

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :goto_6
    iget-object p3, p0, Lׅ/i;->K:Ljava/lang/Object;

    .line 111
    .line 112
    monitor-enter p3

    .line 113
    :try_start_0
    iget-object v5, p4, Lׅ/q;->x:Lׅ/lu0;

    .line 114
    .line 115
    if-nez v5, :cond_9

    .line 116
    .line 117
    invoke-virtual {p5}, Ljava/lang/String;->length()I

    .line 118
    .line 119
    .line 120
    move-result v6

    .line 121
    if-lez v6, :cond_9

    .line 122
    .line 123
    const-string v6, "__://"

    .line 124
    .line 125
    invoke-virtual {p5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 126
    .line 127
    .line 128
    move-result v6

    .line 129
    if-nez v6, :cond_9

    .line 130
    .line 131
    iget-object v6, p0, Lׅ/i;->с:Ljava/util/HashMap;

    .line 132
    .line 133
    invoke-virtual {v6, p5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object p5

    .line 137
    check-cast p5, Lׅ/lu0;

    .line 138
    .line 139
    goto :goto_7

    .line 140
    :catchall_0
    move-exception p1

    .line 141
    goto/16 :goto_18

    .line 142
    .line 143
    :cond_9
    move-object p5, v5

    .line 144
    :goto_7
    if-eqz p5, :cond_10

    .line 145
    .line 146
    if-eqz p2, :cond_f

    .line 147
    .line 148
    if-eq p2, v4, :cond_e

    .line 149
    .line 150
    if-eq p2, v1, :cond_a

    .line 151
    .line 152
    if-eq p2, v2, :cond_a

    .line 153
    .line 154
    :goto_8
    const/4 p2, 0x0

    .line 155
    goto :goto_b

    .line 156
    :cond_a
    invoke-virtual {p5}, Lׅ/lu0;->A()Z

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    if-nez v0, :cond_b

    .line 161
    .line 162
    invoke-virtual {p4}, Lׅ/q;->В()Z

    .line 163
    .line 164
    .line 165
    move-result p2

    .line 166
    invoke-virtual {p5, p2, v3}, Lׅ/lu0;->B(ZZ)Lׅ/ah;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    :goto_9
    const/4 p2, 0x1

    .line 171
    goto :goto_b

    .line 172
    :cond_b
    if-ne p2, v2, :cond_c

    .line 173
    .line 174
    const/4 p2, 0x1

    .line 175
    goto :goto_a

    .line 176
    :cond_c
    const/4 p2, 0x0

    .line 177
    :goto_a
    invoke-virtual {p5, p1, p2}, Lׅ/lu0;->Х(Lׅ/ah;Z)Z

    .line 178
    .line 179
    .line 180
    move-result p2

    .line 181
    if-eqz p2, :cond_d

    .line 182
    .line 183
    move-object v0, p1

    .line 184
    goto :goto_8

    .line 185
    :cond_d
    invoke-virtual {p4}, Lׅ/q;->В()Z

    .line 186
    .line 187
    .line 188
    move-result p2

    .line 189
    invoke-virtual {p5, p2, v3}, Lׅ/lu0;->B(ZZ)Lׅ/ah;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    goto :goto_9

    .line 194
    :cond_e
    invoke-virtual {p4}, Lׅ/q;->В()Z

    .line 195
    .line 196
    .line 197
    move-result p2

    .line 198
    invoke-virtual {p5, p2, v3}, Lׅ/lu0;->B(ZZ)Lׅ/ah;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    goto :goto_8

    .line 203
    :cond_f
    invoke-virtual {p4}, Lׅ/q;->В()Z

    .line 204
    .line 205
    .line 206
    move-result p2

    .line 207
    invoke-virtual {p5, p2, v3}, Lׅ/lu0;->B(ZZ)Lׅ/ah;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    goto :goto_8

    .line 212
    :goto_b
    if-nez v5, :cond_18

    .line 213
    .line 214
    iget v1, p4, Lׅ/q;->А:I

    .line 215
    .line 216
    iget-wide v5, p4, Lׅ/q;->B:J

    .line 217
    .line 218
    invoke-virtual {p0, p5, v1, v5, v6}, Lׅ/i;->p(Lׅ/lu0;IJ)V

    .line 219
    .line 220
    .line 221
    goto/16 :goto_10

    .line 222
    .line 223
    :cond_10
    if-eqz p2, :cond_17

    .line 224
    .line 225
    if-eq p2, v4, :cond_16

    .line 226
    .line 227
    if-eq p2, v1, :cond_12

    .line 228
    .line 229
    if-ne p2, v2, :cond_11

    .line 230
    .line 231
    goto :goto_c

    .line 232
    :cond_11
    new-instance p1, Ljava/lang/AssertionError;

    .line 233
    .line 234
    invoke-direct {p1, p2}, Ljava/lang/AssertionError;-><init>(I)V

    .line 235
    .line 236
    .line 237
    throw p1

    .line 238
    :cond_12
    :goto_c
    new-instance p5, Lׅ/lu0;

    .line 239
    .line 240
    invoke-direct {p5}, Ljava/lang/Object;-><init>()V

    .line 241
    .line 242
    .line 243
    new-array v0, v1, [J

    .line 244
    .line 245
    iput-object v0, p5, Lׅ/lu0;->В:[J

    .line 246
    .line 247
    new-array v0, v1, [I

    .line 248
    .line 249
    iput-object v0, p5, Lׅ/lu0;->B:[I

    .line 250
    .line 251
    if-ne p2, v2, :cond_13

    .line 252
    .line 253
    const/4 p2, 0x1

    .line 254
    goto :goto_d

    .line 255
    :cond_13
    const/4 p2, 0x0

    .line 256
    :goto_d
    invoke-virtual {p5, p1, p2}, Lׅ/lu0;->Х(Lׅ/ah;Z)Z

    .line 257
    .line 258
    .line 259
    iget p2, p4, Lׅ/q;->А:I

    .line 260
    .line 261
    iget-wide v0, p4, Lׅ/q;->B:J

    .line 262
    .line 263
    invoke-virtual {p0, p5, p2, v0, v1}, Lׅ/i;->p(Lׅ/lu0;IJ)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {p5}, Lׅ/lu0;->A()Z

    .line 267
    .line 268
    .line 269
    move-result p2

    .line 270
    if-nez p2, :cond_14

    .line 271
    .line 272
    iget-object p2, p5, Lׅ/lu0;->A:Lׅ/ah;

    .line 273
    .line 274
    instance-of p2, p2, Lׅ/yg;

    .line 275
    .line 276
    if-nez p2, :cond_14

    .line 277
    .line 278
    goto :goto_e

    .line 279
    :cond_14
    invoke-virtual {p5}, Lׅ/lu0;->А()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object p2

    .line 283
    if-nez p2, :cond_15

    .line 284
    .line 285
    goto :goto_e

    .line 286
    :cond_15
    iget-object v0, p0, Lׅ/i;->с:Ljava/util/HashMap;

    .line 287
    .line 288
    invoke-virtual {v0, p2, p5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object p2

    .line 292
    check-cast p2, Lׅ/lu0;

    .line 293
    .line 294
    goto :goto_e

    .line 295
    :cond_16
    new-instance p2, Lׅ/lu0;

    .line 296
    .line 297
    move-object p5, p1

    .line 298
    check-cast p5, Lׅ/yg;

    .line 299
    .line 300
    invoke-direct {p2, p5}, Lׅ/lu0;-><init>(Lׅ/xg;)V

    .line 301
    .line 302
    .line 303
    iget p5, p4, Lׅ/q;->А:I

    .line 304
    .line 305
    iget-wide v0, p4, Lׅ/q;->B:J

    .line 306
    .line 307
    invoke-virtual {p0, p2, p5, v0, v1}, Lׅ/i;->p(Lׅ/lu0;IJ)V

    .line 308
    .line 309
    .line 310
    :goto_e
    move-object v0, p1

    .line 311
    :goto_f
    const/4 p2, 0x0

    .line 312
    goto :goto_10

    .line 313
    :cond_17
    sget-object p2, Lׅ/i;->l:Lׅ/lu0;

    .line 314
    .line 315
    iget p5, p4, Lׅ/q;->А:I

    .line 316
    .line 317
    iget-wide v0, p4, Lׅ/q;->B:J

    .line 318
    .line 319
    invoke-virtual {p0, p2, p5, v0, v1}, Lׅ/i;->p(Lׅ/lu0;IJ)V

    .line 320
    .line 321
    .line 322
    sget-object v0, Lׅ/i;->k:Lׅ/zg;

    .line 323
    .line 324
    goto :goto_f

    .line 325
    :cond_18
    :goto_10
    if-eqz p1, :cond_22

    .line 326
    .line 327
    instance-of p5, p1, Lׅ/xg;

    .line 328
    .line 329
    if-nez p5, :cond_22

    .line 330
    .line 331
    iget-boolean p5, p1, Lׅ/ah;->y:Z

    .line 332
    .line 333
    if-eqz p5, :cond_19

    .line 334
    .line 335
    iget-object v1, p0, Lׅ/i;->b:Lׅ/y3;

    .line 336
    .line 337
    goto :goto_11

    .line 338
    :cond_19
    iget-object v1, p0, Lׅ/i;->d:Lׅ/y3;

    .line 339
    .line 340
    :goto_11
    if-eqz p5, :cond_1a

    .line 341
    .line 342
    iget p5, p0, Lׅ/i;->B:I

    .line 343
    .line 344
    goto :goto_12

    .line 345
    :cond_1a
    const/4 p5, 0x1

    .line 346
    :goto_12
    if-nez p2, :cond_21

    .line 347
    .line 348
    iget p2, p0, Lׅ/i;->С:I

    .line 349
    .line 350
    iget v2, p0, Lׅ/i;->c:I

    .line 351
    .line 352
    if-le p2, v2, :cond_20

    .line 353
    .line 354
    const/4 p2, 0x1

    .line 355
    :goto_13
    const/4 v2, 0x1

    .line 356
    :cond_1b
    :goto_14
    iget v5, p0, Lׅ/i;->С:I

    .line 357
    .line 358
    iget v6, p0, Lׅ/i;->c:I

    .line 359
    .line 360
    if-le v5, v6, :cond_20

    .line 361
    .line 362
    if-nez p2, :cond_1c

    .line 363
    .line 364
    if-eqz v2, :cond_20

    .line 365
    .line 366
    :cond_1c
    if-eqz p2, :cond_1e

    .line 367
    .line 368
    iget-object p2, p0, Lׅ/i;->b:Lׅ/y3;

    .line 369
    .line 370
    invoke-virtual {p0, p2}, Lׅ/i;->O(Lׅ/y3;)Lׅ/ah;

    .line 371
    .line 372
    .line 373
    move-result-object p2

    .line 374
    if-eqz p2, :cond_1d

    .line 375
    .line 376
    const/4 p2, 0x1

    .line 377
    goto :goto_15

    .line 378
    :cond_1d
    const/4 p2, 0x0

    .line 379
    :cond_1e
    :goto_15
    if-eqz v2, :cond_1b

    .line 380
    .line 381
    iget v5, p0, Lׅ/i;->С:I

    .line 382
    .line 383
    iget v6, p0, Lׅ/i;->c:I

    .line 384
    .line 385
    if-le v5, v6, :cond_1b

    .line 386
    .line 387
    iget-object v2, p0, Lׅ/i;->d:Lׅ/y3;

    .line 388
    .line 389
    invoke-virtual {p0, v2}, Lׅ/i;->O(Lׅ/y3;)Lׅ/ah;

    .line 390
    .line 391
    .line 392
    move-result-object v2

    .line 393
    if-eqz v2, :cond_1f

    .line 394
    .line 395
    goto :goto_13

    .line 396
    :cond_1f
    const/4 v2, 0x0

    .line 397
    goto :goto_14

    .line 398
    :cond_20
    iget-object p2, v1, Lׅ/y3;->X:Ljava/lang/Object;

    .line 399
    .line 400
    check-cast p2, Lׅ/ah;

    .line 401
    .line 402
    iget-object v2, p2, Lׅ/ah;->х:Lׅ/ah;

    .line 403
    .line 404
    iput-object v2, p1, Lׅ/ah;->х:Lׅ/ah;

    .line 405
    .line 406
    iput-object p2, p1, Lׅ/ah;->Х:Lׅ/ah;

    .line 407
    .line 408
    iget-object v2, p2, Lׅ/ah;->х:Lׅ/ah;

    .line 409
    .line 410
    iput-object p1, v2, Lׅ/ah;->Х:Lׅ/ah;

    .line 411
    .line 412
    iput-object p1, p2, Lׅ/ah;->х:Lׅ/ah;

    .line 413
    .line 414
    iget p1, v1, Lׅ/y3;->A:I

    .line 415
    .line 416
    add-int/2addr p1, v4

    .line 417
    iput p1, v1, Lׅ/y3;->A:I

    .line 418
    .line 419
    iget p1, p0, Lׅ/i;->С:I

    .line 420
    .line 421
    add-int/2addr p1, p5

    .line 422
    iput p1, p0, Lׅ/i;->С:I

    .line 423
    .line 424
    goto :goto_16

    .line 425
    :cond_21
    iget p2, p0, Lׅ/i;->С:I

    .line 426
    .line 427
    add-int/2addr p2, p5

    .line 428
    iget p5, p0, Lׅ/i;->c:I

    .line 429
    .line 430
    if-gt p2, p5, :cond_22

    .line 431
    .line 432
    iget-object p5, v1, Lׅ/y3;->X:Ljava/lang/Object;

    .line 433
    .line 434
    check-cast p5, Lׅ/ah;

    .line 435
    .line 436
    iput-object p5, p1, Lׅ/ah;->х:Lׅ/ah;

    .line 437
    .line 438
    iget-object v2, p5, Lׅ/ah;->Х:Lׅ/ah;

    .line 439
    .line 440
    iput-object v2, p1, Lׅ/ah;->Х:Lׅ/ah;

    .line 441
    .line 442
    iget-object v2, p5, Lׅ/ah;->Х:Lׅ/ah;

    .line 443
    .line 444
    iput-object p1, v2, Lׅ/ah;->х:Lׅ/ah;

    .line 445
    .line 446
    iput-object p1, p5, Lׅ/ah;->Х:Lׅ/ah;

    .line 447
    .line 448
    iget p1, v1, Lׅ/y3;->A:I

    .line 449
    .line 450
    add-int/2addr p1, v4

    .line 451
    iput p1, v1, Lׅ/y3;->A:I

    .line 452
    .line 453
    iput p2, p0, Lׅ/i;->С:I

    .line 454
    .line 455
    :cond_22
    :goto_16
    if-eqz v0, :cond_23

    .line 456
    .line 457
    invoke-virtual {p0, v0, p4}, Lׅ/i;->H(Lׅ/ah;Lׅ/q;)V

    .line 458
    .line 459
    .line 460
    goto :goto_17

    .line 461
    :cond_23
    sget-object p1, Lׅ/i;->k:Lׅ/zg;

    .line 462
    .line 463
    invoke-virtual {p0, p1, p4}, Lׅ/i;->H(Lׅ/ah;Lׅ/q;)V

    .line 464
    .line 465
    .line 466
    :goto_17
    monitor-exit p3

    .line 467
    return-void

    .line 468
    :goto_18
    monitor-exit p3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 469
    throw p1
.end method

.method public abstract у()I
.end method

.method public final х(ZLׅ/t;JIILׅ/ah;Ljava/lang/Object;)V
    .locals 2

    .line 1
    move-object v1, p2

    .line 2
    move p2, p1

    .line 3
    move-object p1, v1

    .line 4
    invoke-interface/range {p1 .. p8}, Lׅ/t;->X(ZJIILׅ/ah;Ljava/lang/Object;)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    instance-of p1, p7, Lׅ/zg;

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Lׅ/i;->K:Ljava/lang/Object;

    .line 15
    .line 16
    monitor-enter p1

    .line 17
    :try_start_0
    invoke-virtual {p7}, Lׅ/ah;->А()V

    .line 18
    .line 19
    .line 20
    monitor-exit p1

    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    move-object p2, v0

    .line 24
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw p2

    .line 26
    :cond_0
    return-void
.end method
