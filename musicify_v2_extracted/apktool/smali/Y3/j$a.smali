.class public final LY3/j$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/opengl/GLSurfaceView$Renderer;
.implements LY3/d$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LY3/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:LY3/i;

.field public final b:[F

.field public final c:[F

.field public final d:[F

.field public final e:[F

.field public final f:[F

.field public g:F

.field public h:F

.field public final j:[F

.field public final k:[F

.field public final synthetic l:LY3/j;


# direct methods
.method public constructor <init>(LY3/j;LY3/i;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY3/j$a;->l:LY3/j;

    .line 5
    .line 6
    const/16 p1, 0x10

    .line 7
    .line 8
    new-array v0, p1, [F

    .line 9
    .line 10
    iput-object v0, p0, LY3/j$a;->b:[F

    .line 11
    .line 12
    new-array v0, p1, [F

    .line 13
    .line 14
    iput-object v0, p0, LY3/j$a;->c:[F

    .line 15
    .line 16
    new-array v0, p1, [F

    .line 17
    .line 18
    iput-object v0, p0, LY3/j$a;->d:[F

    .line 19
    .line 20
    new-array v1, p1, [F

    .line 21
    .line 22
    iput-object v1, p0, LY3/j$a;->e:[F

    .line 23
    .line 24
    new-array v2, p1, [F

    .line 25
    .line 26
    iput-object v2, p0, LY3/j$a;->f:[F

    .line 27
    .line 28
    new-array v3, p1, [F

    .line 29
    .line 30
    iput-object v3, p0, LY3/j$a;->j:[F

    .line 31
    .line 32
    new-array p1, p1, [F

    .line 33
    .line 34
    iput-object p1, p0, LY3/j$a;->k:[F

    .line 35
    .line 36
    iput-object p2, p0, LY3/j$a;->a:LY3/i;

    .line 37
    .line 38
    const/4 p1, 0x0

    .line 39
    invoke-static {v0, p1}, Landroid/opengl/Matrix;->setIdentityM([FI)V

    .line 40
    .line 41
    .line 42
    invoke-static {v1, p1}, Landroid/opengl/Matrix;->setIdentityM([FI)V

    .line 43
    .line 44
    .line 45
    invoke-static {v2, p1}, Landroid/opengl/Matrix;->setIdentityM([FI)V

    .line 46
    .line 47
    .line 48
    const p1, 0x40490fdb    # (float)Math.PI

    .line 49
    .line 50
    .line 51
    iput p1, p0, LY3/j$a;->h:F

    .line 52
    .line 53
    return-void
.end method


# virtual methods
.method public final declared-synchronized a(F[F)V
    .locals 6

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LY3/j$a;->d:[F

    .line 3
    .line 4
    array-length v1, v0

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {p2, v2, v0, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 7
    .line 8
    .line 9
    neg-float p1, p1

    .line 10
    iput p1, p0, LY3/j$a;->h:F

    .line 11
    .line 12
    iget p2, p0, LY3/j$a;->g:F

    .line 13
    .line 14
    neg-float v2, p2

    .line 15
    float-to-double p1, p1

    .line 16
    invoke-static {p1, p2}, Ljava/lang/Math;->cos(D)D

    .line 17
    .line 18
    .line 19
    move-result-wide p1

    .line 20
    double-to-float v3, p1

    .line 21
    iget p1, p0, LY3/j$a;->h:F

    .line 22
    .line 23
    float-to-double p1, p1

    .line 24
    invoke-static {p1, p2}, Ljava/lang/Math;->sin(D)D

    .line 25
    .line 26
    .line 27
    move-result-wide p1

    .line 28
    double-to-float v4, p1

    .line 29
    iget-object v0, p0, LY3/j$a;->e:[F

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    const/4 v5, 0x0

    .line 33
    invoke-static/range {v0 .. v5}, Landroid/opengl/Matrix;->setRotateM([FIFFFF)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    .line 36
    monitor-exit p0

    .line 37
    return-void

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    move-object p1, v0

    .line 40
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    throw p1
.end method

.method public final onDrawFrame(Ljavax/microedition/khronos/opengles/GL10;)V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-object v2, v1, LY3/j$a;->k:[F

    .line 5
    .line 6
    iget-object v4, v1, LY3/j$a;->d:[F

    .line 7
    .line 8
    iget-object v6, v1, LY3/j$a;->f:[F

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v7, 0x0

    .line 13
    invoke-static/range {v2 .. v7}, Landroid/opengl/Matrix;->multiplyMM([FI[FI[FI)V

    .line 14
    .line 15
    .line 16
    iget-object v8, v1, LY3/j$a;->j:[F

    .line 17
    .line 18
    iget-object v10, v1, LY3/j$a;->e:[F

    .line 19
    .line 20
    iget-object v12, v1, LY3/j$a;->k:[F

    .line 21
    .line 22
    const/4 v9, 0x0

    .line 23
    const/4 v11, 0x0

    .line 24
    const/4 v13, 0x0

    .line 25
    invoke-static/range {v8 .. v13}, Landroid/opengl/Matrix;->multiplyMM([FI[FI[FI)V

    .line 26
    .line 27
    .line 28
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 29
    iget-object v2, v1, LY3/j$a;->c:[F

    .line 30
    .line 31
    iget-object v4, v1, LY3/j$a;->b:[F

    .line 32
    .line 33
    iget-object v6, v1, LY3/j$a;->j:[F

    .line 34
    .line 35
    const/4 v3, 0x0

    .line 36
    const/4 v5, 0x0

    .line 37
    const/4 v7, 0x0

    .line 38
    invoke-static/range {v2 .. v7}, Landroid/opengl/Matrix;->multiplyMM([FI[FI[FI)V

    .line 39
    .line 40
    .line 41
    iget-object v2, v1, LY3/j$a;->a:LY3/i;

    .line 42
    .line 43
    iget-object v5, v1, LY3/j$a;->c:[F

    .line 44
    .line 45
    const/16 v0, 0x4000

    .line 46
    .line 47
    invoke-static {v0}, Landroid/opengl/GLES20;->glClear(I)V

    .line 48
    .line 49
    .line 50
    :try_start_1
    invoke-static {}, LC3/s;->a()V
    :try_end_1
    .catch LC3/s$a; {:try_start_1 .. :try_end_1} :catch_0

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catch_0
    move-exception v0

    .line 55
    const-string v1, "Failed to draw a frame"

    .line 56
    .line 57
    invoke-static {v1, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    :goto_0
    iget-object v0, v2, LY3/i;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 61
    .line 62
    const/4 v1, 0x1

    .line 63
    const/4 v9, 0x0

    .line 64
    invoke-virtual {v0, v1, v9}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    const/4 v10, 0x2

    .line 69
    if-eqz v0, :cond_7

    .line 70
    .line 71
    iget-object v0, v2, LY3/i;->k:Landroid/graphics/SurfaceTexture;

    .line 72
    .line 73
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Landroid/graphics/SurfaceTexture;->updateTexImage()V

    .line 77
    .line 78
    .line 79
    :try_start_2
    invoke-static {}, LC3/s;->a()V
    :try_end_2
    .catch LC3/s$a; {:try_start_2 .. :try_end_2} :catch_1

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :catch_1
    move-exception v0

    .line 84
    const-string v3, "Failed to draw a frame"

    .line 85
    .line 86
    invoke-static {v3, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    :goto_1
    iget-object v0, v2, LY3/i;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 90
    .line 91
    invoke-virtual {v0, v1, v9}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_0

    .line 96
    .line 97
    iget-object v0, v2, LY3/i;->g:[F

    .line 98
    .line 99
    invoke-static {v0, v9}, Landroid/opengl/Matrix;->setIdentityM([FI)V

    .line 100
    .line 101
    .line 102
    :cond_0
    iget-object v0, v2, LY3/i;->k:Landroid/graphics/SurfaceTexture;

    .line 103
    .line 104
    invoke-virtual {v0}, Landroid/graphics/SurfaceTexture;->getTimestamp()J

    .line 105
    .line 106
    .line 107
    move-result-wide v3

    .line 108
    iget-object v6, v2, LY3/i;->e:LC3/T;

    .line 109
    .line 110
    monitor-enter v6

    .line 111
    :try_start_3
    invoke-virtual {v6, v3, v4, v9}, LC3/T;->d(JZ)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 115
    monitor-exit v6

    .line 116
    check-cast v0, Ljava/lang/Long;

    .line 117
    .line 118
    if-eqz v0, :cond_4

    .line 119
    .line 120
    iget-object v6, v2, LY3/i;->d:LY3/c;

    .line 121
    .line 122
    iget-object v11, v2, LY3/i;->g:[F

    .line 123
    .line 124
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 125
    .line 126
    .line 127
    move-result-wide v7

    .line 128
    iget-object v0, v6, LY3/c;->c:LC3/T;

    .line 129
    .line 130
    invoke-virtual {v0, v7, v8}, LC3/T;->f(J)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    check-cast v0, [F

    .line 135
    .line 136
    if-nez v0, :cond_1

    .line 137
    .line 138
    goto :goto_3

    .line 139
    :cond_1
    aget v7, v0, v9

    .line 140
    .line 141
    aget v8, v0, v1

    .line 142
    .line 143
    neg-float v8, v8

    .line 144
    aget v0, v0, v10

    .line 145
    .line 146
    neg-float v0, v0

    .line 147
    invoke-static {v7, v8, v0}, Landroid/opengl/Matrix;->length(FFF)F

    .line 148
    .line 149
    .line 150
    move-result v12

    .line 151
    const/4 v13, 0x0

    .line 152
    cmpl-float v13, v12, v13

    .line 153
    .line 154
    iget-object v14, v6, LY3/c;->b:[F

    .line 155
    .line 156
    if-eqz v13, :cond_2

    .line 157
    .line 158
    move-object v13, v11

    .line 159
    float-to-double v10, v12

    .line 160
    invoke-static {v10, v11}, Ljava/lang/Math;->toDegrees(D)D

    .line 161
    .line 162
    .line 163
    move-result-wide v10

    .line 164
    double-to-float v10, v10

    .line 165
    div-float v17, v7, v12

    .line 166
    .line 167
    div-float v18, v8, v12

    .line 168
    .line 169
    div-float v19, v0, v12

    .line 170
    .line 171
    const/4 v15, 0x0

    .line 172
    move/from16 v16, v10

    .line 173
    .line 174
    invoke-static/range {v14 .. v19}, Landroid/opengl/Matrix;->setRotateM([FIFFFF)V

    .line 175
    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_2
    move-object v13, v11

    .line 179
    invoke-static {v14, v9}, Landroid/opengl/Matrix;->setIdentityM([FI)V

    .line 180
    .line 181
    .line 182
    :goto_2
    iget-boolean v0, v6, LY3/c;->d:Z

    .line 183
    .line 184
    if-nez v0, :cond_3

    .line 185
    .line 186
    iget-object v0, v6, LY3/c;->a:[F

    .line 187
    .line 188
    iget-object v7, v6, LY3/c;->b:[F

    .line 189
    .line 190
    invoke-static {v0, v7}, LY3/c;->a([F[F)V

    .line 191
    .line 192
    .line 193
    iput-boolean v1, v6, LY3/c;->d:Z

    .line 194
    .line 195
    :cond_3
    iget-object v15, v6, LY3/c;->b:[F

    .line 196
    .line 197
    iget-object v0, v6, LY3/c;->a:[F

    .line 198
    .line 199
    const/16 v16, 0x0

    .line 200
    .line 201
    const/4 v14, 0x0

    .line 202
    const/4 v12, 0x0

    .line 203
    move-object v11, v13

    .line 204
    move-object v13, v0

    .line 205
    invoke-static/range {v11 .. v16}, Landroid/opengl/Matrix;->multiplyMM([FI[FI[FI)V

    .line 206
    .line 207
    .line 208
    :cond_4
    :goto_3
    iget-object v0, v2, LY3/i;->f:LC3/T;

    .line 209
    .line 210
    invoke-virtual {v0, v3, v4}, LC3/T;->f(J)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    check-cast v0, LY3/e;

    .line 215
    .line 216
    if-eqz v0, :cond_7

    .line 217
    .line 218
    iget-object v3, v2, LY3/i;->c:LY3/g;

    .line 219
    .line 220
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 221
    .line 222
    .line 223
    invoke-static {v0}, LY3/g;->b(LY3/e;)Z

    .line 224
    .line 225
    .line 226
    move-result v4

    .line 227
    if-nez v4, :cond_5

    .line 228
    .line 229
    goto :goto_4

    .line 230
    :cond_5
    iget v4, v0, LY3/e;->c:I

    .line 231
    .line 232
    iput v4, v3, LY3/g;->a:I

    .line 233
    .line 234
    new-instance v4, LY3/g$a;

    .line 235
    .line 236
    iget-object v6, v0, LY3/e;->a:LY3/e$a;

    .line 237
    .line 238
    iget-object v6, v6, LY3/e$a;->a:[LY3/e$b;

    .line 239
    .line 240
    aget-object v6, v6, v9

    .line 241
    .line 242
    invoke-direct {v4, v6}, LY3/g$a;-><init>(LY3/e$b;)V

    .line 243
    .line 244
    .line 245
    iput-object v4, v3, LY3/g;->b:LY3/g$a;

    .line 246
    .line 247
    iget-boolean v3, v0, LY3/e;->d:Z

    .line 248
    .line 249
    if-eqz v3, :cond_6

    .line 250
    .line 251
    goto :goto_4

    .line 252
    :cond_6
    iget-object v0, v0, LY3/e;->b:LY3/e$a;

    .line 253
    .line 254
    iget-object v0, v0, LY3/e$a;->a:[LY3/e$b;

    .line 255
    .line 256
    aget-object v0, v0, v9

    .line 257
    .line 258
    iget-object v3, v0, LY3/e$b;->c:[F

    .line 259
    .line 260
    array-length v4, v3

    .line 261
    array-length v4, v3

    .line 262
    mul-int/lit8 v4, v4, 0x4

    .line 263
    .line 264
    invoke-static {v4}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 265
    .line 266
    .line 267
    move-result-object v4

    .line 268
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 269
    .line 270
    .line 271
    move-result-object v6

    .line 272
    invoke-virtual {v4, v6}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 273
    .line 274
    .line 275
    move-result-object v4

    .line 276
    invoke-virtual {v4}, Ljava/nio/ByteBuffer;->asFloatBuffer()Ljava/nio/FloatBuffer;

    .line 277
    .line 278
    .line 279
    move-result-object v4

    .line 280
    invoke-virtual {v4, v3}, Ljava/nio/FloatBuffer;->put([F)Ljava/nio/FloatBuffer;

    .line 281
    .line 282
    .line 283
    move-result-object v3

    .line 284
    invoke-virtual {v3}, Ljava/nio/FloatBuffer;->flip()Ljava/nio/Buffer;

    .line 285
    .line 286
    .line 287
    move-result-object v3

    .line 288
    check-cast v3, Ljava/nio/FloatBuffer;

    .line 289
    .line 290
    iget-object v0, v0, LY3/e$b;->d:[F

    .line 291
    .line 292
    array-length v3, v0

    .line 293
    mul-int/lit8 v3, v3, 0x4

    .line 294
    .line 295
    invoke-static {v3}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 296
    .line 297
    .line 298
    move-result-object v3

    .line 299
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 300
    .line 301
    .line 302
    move-result-object v4

    .line 303
    invoke-virtual {v3, v4}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 304
    .line 305
    .line 306
    move-result-object v3

    .line 307
    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->asFloatBuffer()Ljava/nio/FloatBuffer;

    .line 308
    .line 309
    .line 310
    move-result-object v3

    .line 311
    invoke-virtual {v3, v0}, Ljava/nio/FloatBuffer;->put([F)Ljava/nio/FloatBuffer;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    invoke-virtual {v0}, Ljava/nio/FloatBuffer;->flip()Ljava/nio/Buffer;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    check-cast v0, Ljava/nio/FloatBuffer;

    .line 320
    .line 321
    goto :goto_4

    .line 322
    :catchall_0
    move-exception v0

    .line 323
    :try_start_4
    monitor-exit v6
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 324
    throw v0

    .line 325
    :cond_7
    :goto_4
    iget-object v3, v2, LY3/i;->h:[F

    .line 326
    .line 327
    iget-object v7, v2, LY3/i;->g:[F

    .line 328
    .line 329
    const/4 v6, 0x0

    .line 330
    const/4 v8, 0x0

    .line 331
    const/4 v4, 0x0

    .line 332
    invoke-static/range {v3 .. v8}, Landroid/opengl/Matrix;->multiplyMM([FI[FI[FI)V

    .line 333
    .line 334
    .line 335
    iget-object v3, v2, LY3/i;->c:LY3/g;

    .line 336
    .line 337
    iget v0, v2, LY3/i;->j:I

    .line 338
    .line 339
    iget-object v2, v2, LY3/i;->h:[F

    .line 340
    .line 341
    iget-object v4, v3, LY3/g;->b:LY3/g$a;

    .line 342
    .line 343
    if-nez v4, :cond_8

    .line 344
    .line 345
    goto/16 :goto_9

    .line 346
    .line 347
    :cond_8
    iget v5, v3, LY3/g;->a:I

    .line 348
    .line 349
    if-ne v5, v1, :cond_9

    .line 350
    .line 351
    sget-object v5, LY3/g;->j:[F

    .line 352
    .line 353
    goto :goto_5

    .line 354
    :cond_9
    const/4 v6, 0x2

    .line 355
    if-ne v5, v6, :cond_a

    .line 356
    .line 357
    sget-object v5, LY3/g;->k:[F

    .line 358
    .line 359
    goto :goto_5

    .line 360
    :cond_a
    sget-object v5, LY3/g;->i:[F

    .line 361
    .line 362
    :goto_5
    iget v6, v3, LY3/g;->e:I

    .line 363
    .line 364
    invoke-static {v6, v1, v9, v5, v9}, Landroid/opengl/GLES20;->glUniformMatrix3fv(IIZ[FI)V

    .line 365
    .line 366
    .line 367
    iget v5, v3, LY3/g;->d:I

    .line 368
    .line 369
    invoke-static {v5, v1, v9, v2, v9}, Landroid/opengl/GLES20;->glUniformMatrix4fv(IIZ[FI)V

    .line 370
    .line 371
    .line 372
    const v1, 0x84c0

    .line 373
    .line 374
    .line 375
    invoke-static {v1}, Landroid/opengl/GLES20;->glActiveTexture(I)V

    .line 376
    .line 377
    .line 378
    const v1, 0x8d65

    .line 379
    .line 380
    .line 381
    invoke-static {v1, v0}, Landroid/opengl/GLES20;->glBindTexture(II)V

    .line 382
    .line 383
    .line 384
    iget v0, v3, LY3/g;->h:I

    .line 385
    .line 386
    invoke-static {v0, v9}, Landroid/opengl/GLES20;->glUniform1i(II)V

    .line 387
    .line 388
    .line 389
    :try_start_5
    invoke-static {}, LC3/s;->a()V
    :try_end_5
    .catch LC3/s$a; {:try_start_5 .. :try_end_5} :catch_2

    .line 390
    .line 391
    .line 392
    goto :goto_6

    .line 393
    :catch_2
    move-exception v0

    .line 394
    const-string v1, "Failed to bind uniforms"

    .line 395
    .line 396
    invoke-static {v1, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 397
    .line 398
    .line 399
    :goto_6
    iget v10, v3, LY3/g;->f:I

    .line 400
    .line 401
    iget-object v15, v4, LY3/g$a;->b:Ljava/nio/FloatBuffer;

    .line 402
    .line 403
    const/4 v11, 0x3

    .line 404
    const/16 v14, 0xc

    .line 405
    .line 406
    const/16 v12, 0x1406

    .line 407
    .line 408
    const/4 v13, 0x0

    .line 409
    invoke-static/range {v10 .. v15}, Landroid/opengl/GLES20;->glVertexAttribPointer(IIIZILjava/nio/Buffer;)V

    .line 410
    .line 411
    .line 412
    :try_start_6
    invoke-static {}, LC3/s;->a()V
    :try_end_6
    .catch LC3/s$a; {:try_start_6 .. :try_end_6} :catch_3

    .line 413
    .line 414
    .line 415
    goto :goto_7

    .line 416
    :catch_3
    move-exception v0

    .line 417
    const-string v1, "Failed to load position data"

    .line 418
    .line 419
    invoke-static {v1, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 420
    .line 421
    .line 422
    :goto_7
    iget v10, v3, LY3/g;->g:I

    .line 423
    .line 424
    iget-object v15, v4, LY3/g$a;->c:Ljava/nio/FloatBuffer;

    .line 425
    .line 426
    const/4 v11, 0x2

    .line 427
    const/16 v14, 0x8

    .line 428
    .line 429
    const/16 v12, 0x1406

    .line 430
    .line 431
    const/4 v13, 0x0

    .line 432
    invoke-static/range {v10 .. v15}, Landroid/opengl/GLES20;->glVertexAttribPointer(IIIZILjava/nio/Buffer;)V

    .line 433
    .line 434
    .line 435
    :try_start_7
    invoke-static {}, LC3/s;->a()V
    :try_end_7
    .catch LC3/s$a; {:try_start_7 .. :try_end_7} :catch_4

    .line 436
    .line 437
    .line 438
    goto :goto_8

    .line 439
    :catch_4
    move-exception v0

    .line 440
    const-string v1, "Failed to load texture data"

    .line 441
    .line 442
    invoke-static {v1, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 443
    .line 444
    .line 445
    :goto_8
    iget v0, v4, LY3/g$a;->d:I

    .line 446
    .line 447
    iget v1, v4, LY3/g$a;->a:I

    .line 448
    .line 449
    invoke-static {v0, v9, v1}, Landroid/opengl/GLES20;->glDrawArrays(III)V

    .line 450
    .line 451
    .line 452
    :try_start_8
    invoke-static {}, LC3/s;->a()V
    :try_end_8
    .catch LC3/s$a; {:try_start_8 .. :try_end_8} :catch_5

    .line 453
    .line 454
    .line 455
    goto :goto_9

    .line 456
    :catch_5
    move-exception v0

    .line 457
    const-string v1, "Failed to render"

    .line 458
    .line 459
    invoke-static {v1, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 460
    .line 461
    .line 462
    :goto_9
    return-void

    .line 463
    :catchall_1
    move-exception v0

    .line 464
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 465
    throw v0
.end method

.method public final onSurfaceChanged(Ljavax/microedition/khronos/opengles/GL10;II)V
    .locals 6

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-static {p1, p1, p2, p3}, Landroid/opengl/GLES20;->glViewport(IIII)V

    .line 3
    .line 4
    .line 5
    int-to-float p1, p2

    .line 6
    int-to-float p2, p3

    .line 7
    div-float v3, p1, p2

    .line 8
    .line 9
    const/high16 p1, 0x3f800000    # 1.0f

    .line 10
    .line 11
    cmpl-float p1, v3, p1

    .line 12
    .line 13
    if-lez p1, :cond_0

    .line 14
    .line 15
    const-wide p1, 0x4046800000000000L    # 45.0

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    invoke-static {p1, p2}, Ljava/lang/Math;->toRadians(D)D

    .line 21
    .line 22
    .line 23
    move-result-wide p1

    .line 24
    invoke-static {p1, p2}, Ljava/lang/Math;->tan(D)D

    .line 25
    .line 26
    .line 27
    move-result-wide p1

    .line 28
    float-to-double v0, v3

    .line 29
    div-double/2addr p1, v0

    .line 30
    invoke-static {p1, p2}, Ljava/lang/Math;->atan(D)D

    .line 31
    .line 32
    .line 33
    move-result-wide p1

    .line 34
    invoke-static {p1, p2}, Ljava/lang/Math;->toDegrees(D)D

    .line 35
    .line 36
    .line 37
    move-result-wide p1

    .line 38
    const-wide/high16 v0, 0x4000000000000000L    # 2.0

    .line 39
    .line 40
    mul-double/2addr p1, v0

    .line 41
    double-to-float p1, p1

    .line 42
    :goto_0
    move v2, p1

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    const/high16 p1, 0x42b40000    # 90.0f

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :goto_1
    const v4, 0x3dcccccd    # 0.1f

    .line 48
    .line 49
    .line 50
    const/high16 v5, 0x42c80000    # 100.0f

    .line 51
    .line 52
    iget-object v0, p0, LY3/j$a;->b:[F

    .line 53
    .line 54
    const/4 v1, 0x0

    .line 55
    invoke-static/range {v0 .. v5}, Landroid/opengl/Matrix;->perspectiveM([FIFFFF)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final declared-synchronized onSurfaceCreated(Ljavax/microedition/khronos/opengles/GL10;Ljavax/microedition/khronos/egl/EGLConfig;)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object p1, p0, LY3/j$a;->l:LY3/j;

    .line 3
    .line 4
    iget-object p2, p0, LY3/j$a;->a:LY3/i;

    .line 5
    .line 6
    invoke-virtual {p2}, LY3/i;->b()Landroid/graphics/SurfaceTexture;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    iget-object v0, p1, LY3/j;->e:Landroid/os/Handler;

    .line 11
    .line 12
    new-instance v1, LX3/H;

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    invoke-direct {v1, p1, v2, p2}, LX3/H;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    monitor-exit p0

    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    throw p1
.end method
