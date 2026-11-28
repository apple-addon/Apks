.class public final Landroidx/media3/exoplayer/c;
.super Lz3/h;
.source "MusicApp"

# interfaces
.implements Landroidx/media3/exoplayer/ExoPlayer;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/c$a;,
        Landroidx/media3/exoplayer/c$b;,
        Landroidx/media3/exoplayer/c$c;,
        Landroidx/media3/exoplayer/c$e;,
        Landroidx/media3/exoplayer/c$d;
    }
.end annotation


# instance fields
.field public final A:LC3/n0;

.field public final B:J

.field public final C:LC3/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC3/f<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final D:LC3/O;

.field public final E:Landroidx/media3/exoplayer/c$e;

.field public final F:Landroidx/media3/exoplayer/c$a;

.field public final G:Landroidx/media3/exoplayer/c$a;

.field public H:I

.field public I:Z

.field public J:I

.field public K:I

.field public L:Z

.field public M:Z

.field public N:LUf/L;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/L<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final O:LI3/z0;

.field public P:LR3/L;

.field public Q:Lz3/F$a;

.field public R:Lz3/y;

.field public S:Lz3/y;

.field public T:Landroid/view/Surface;

.field public U:Landroid/view/Surface;

.field public V:LJ4/i4$g;

.field public W:Z

.field public final X:I

.field public Y:LC3/L;

.field public Z:Lz3/f;

.field public a0:F

.field public final b:LU3/w;

.field public b0:F

.field public final c:Lz3/F$a;

.field public c0:Z

.field public final d:LC3/n;

.field public d0:LB3/c;

.field public final e:Landroid/content/Context;

.field public final e0:Z

.field public final f:Landroidx/media3/exoplayer/c;

.field public f0:Z

.field public final g:[Landroidx/media3/exoplayer/j;

.field public final g0:I

.field public final h:[Landroidx/media3/exoplayer/j;

.field public h0:Z

.field public final i:LU3/v;

.field public final i0:Lz3/o;

.field public final j:LC3/t;

.field public j0:Lz3/W;

.field public final k:LI3/v;

.field public final k0:J

.field public final l:Landroidx/media3/exoplayer/d;

.field public final l0:J

.field public final m:LC3/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC3/w<",
            "Lz3/F$c;",
            ">;"
        }
    .end annotation
.end field

.field public final m0:J

.field public final n:Ljava/util/concurrent/CopyOnWriteArraySet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArraySet<",
            "Landroidx/media3/exoplayer/ExoPlayer$a;",
            ">;"
        }
    .end annotation
.end field

.field public n0:Lz3/y;

.field public final o:Lz3/M$b;

.field public o0:LI3/s0;

.field public final p:Ljava/util/ArrayList;

.field public p0:I

.field public final q:Z

.field public q0:J

.field public final r:LR3/v$a;

.field public final s:LJ3/a;

.field public final t:Landroid/os/Looper;

.field public final u:LV3/d;

.field public final v:LC3/Q;

.field public final w:Landroidx/media3/exoplayer/c$b;

.field public final x:Landroidx/media3/exoplayer/c$c;

.field public final y:LA3/c;

.field public final z:LC3/i0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "media3.exoplayer"

    .line 2
    .line 3
    invoke-static {v0}, Lz3/x;->a(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>(Landroidx/media3/exoplayer/ExoPlayer$b;)V
    .locals 37
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "HandlerLeak"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const/16 v2, 0x14

    .line 6
    .line 7
    const/4 v12, 0x1

    .line 8
    const/4 v13, 0x0

    .line 9
    const-string v3, " [AndroidXMedia3/1.10.1] ["

    .line 10
    .line 11
    const-string v4, "Init "

    .line 12
    .line 13
    invoke-direct {v1}, Lz3/h;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v5, LC3/n;

    .line 17
    .line 18
    invoke-direct {v5}, LC3/n;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v5, v1, Landroidx/media3/exoplayer/c;->d:LC3/n;

    .line 22
    .line 23
    :try_start_0
    new-instance v5, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v5, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-static {v1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    invoke-static {v4}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    sget-object v3, LC3/d0;->e:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v3, "]"

    .line 48
    .line 49
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-static {v3}, LC3/x;->f(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget-object v3, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->a:Landroid/content/Context;

    .line 60
    .line 61
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    iput-object v4, v1, Landroidx/media3/exoplayer/c;->e:Landroid/content/Context;

    .line 66
    .line 67
    iget-object v4, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->h:LH4/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 68
    .line 69
    iget-object v5, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->b:LC3/Q;

    .line 70
    .line 71
    :try_start_1
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    new-instance v4, LJ3/K;

    .line 75
    .line 76
    invoke-direct {v4, v5}, LJ3/K;-><init>(LC3/j;)V

    .line 77
    .line 78
    .line 79
    iput-object v4, v1, Landroidx/media3/exoplayer/c;->s:LJ3/a;

    .line 80
    .line 81
    iget v4, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->j:I

    .line 82
    .line 83
    iput v4, v1, Landroidx/media3/exoplayer/c;->g0:I

    .line 84
    .line 85
    iget-object v4, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->k:Lz3/f;

    .line 86
    .line 87
    iput-object v4, v1, Landroidx/media3/exoplayer/c;->Z:Lz3/f;

    .line 88
    .line 89
    iget v4, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->l:I

    .line 90
    .line 91
    iput v4, v1, Landroidx/media3/exoplayer/c;->X:I

    .line 92
    .line 93
    iput-boolean v13, v1, Landroidx/media3/exoplayer/c;->c0:Z

    .line 94
    .line 95
    iget-wide v6, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->u:J

    .line 96
    .line 97
    iput-wide v6, v1, Landroidx/media3/exoplayer/c;->B:J

    .line 98
    .line 99
    new-instance v4, Landroidx/media3/exoplayer/c$b;

    .line 100
    .line 101
    invoke-direct {v4, v1}, Landroidx/media3/exoplayer/c$b;-><init>(Landroidx/media3/exoplayer/c;)V

    .line 102
    .line 103
    .line 104
    iput-object v4, v1, Landroidx/media3/exoplayer/c;->w:Landroidx/media3/exoplayer/c$b;

    .line 105
    .line 106
    new-instance v6, Landroidx/media3/exoplayer/c$c;

    .line 107
    .line 108
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 109
    .line 110
    .line 111
    iput-object v6, v1, Landroidx/media3/exoplayer/c;->x:Landroidx/media3/exoplayer/c$c;

    .line 112
    .line 113
    new-instance v15, Landroid/os/Handler;

    .line 114
    .line 115
    iget-object v6, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->i:Landroid/os/Looper;

    .line 116
    .line 117
    invoke-direct {v15, v6}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 118
    .line 119
    .line 120
    iget-object v6, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->c:LI3/m;

    .line 121
    .line 122
    invoke-virtual {v6}, LI3/m;->get()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v6

    .line 126
    move-object v14, v6

    .line 127
    check-cast v14, LI3/y0;

    .line 128
    .line 129
    move-object/from16 v17, v4

    .line 130
    .line 131
    move-object/from16 v18, v4

    .line 132
    .line 133
    move-object/from16 v19, v4

    .line 134
    .line 135
    move-object/from16 v16, v4

    .line 136
    .line 137
    invoke-interface/range {v14 .. v19}, LI3/y0;->a(Landroid/os/Handler;Landroidx/media3/exoplayer/c$b;Landroidx/media3/exoplayer/c$b;Landroidx/media3/exoplayer/c$b;Landroidx/media3/exoplayer/c$b;)[Landroidx/media3/exoplayer/j;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    iput-object v4, v1, Landroidx/media3/exoplayer/c;->g:[Landroidx/media3/exoplayer/j;

    .line 142
    .line 143
    array-length v6, v4

    .line 144
    if-lez v6, :cond_0

    .line 145
    .line 146
    move v6, v12

    .line 147
    goto :goto_0

    .line 148
    :cond_0
    move v6, v13

    .line 149
    :goto_0
    invoke-static {v6}, LF3/m;->y(Z)V

    .line 150
    .line 151
    .line 152
    array-length v4, v4

    .line 153
    new-array v4, v4, [Landroidx/media3/exoplayer/j;

    .line 154
    .line 155
    iput-object v4, v1, Landroidx/media3/exoplayer/c;->h:[Landroidx/media3/exoplayer/j;

    .line 156
    .line 157
    move v4, v13

    .line 158
    :goto_1
    iget-object v6, v1, Landroidx/media3/exoplayer/c;->h:[Landroidx/media3/exoplayer/j;

    .line 159
    .line 160
    array-length v7, v6

    .line 161
    const/4 v15, 0x0

    .line 162
    if-ge v4, v7, :cond_1

    .line 163
    .line 164
    iget-object v7, v1, Landroidx/media3/exoplayer/c;->g:[Landroidx/media3/exoplayer/j;

    .line 165
    .line 166
    aget-object v7, v7, v4

    .line 167
    .line 168
    invoke-interface {v14, v7}, LI3/y0;->b(Landroidx/media3/exoplayer/j;)V

    .line 169
    .line 170
    .line 171
    aput-object v15, v6, v4

    .line 172
    .line 173
    add-int/2addr v4, v12

    .line 174
    goto :goto_1

    .line 175
    :catchall_0
    move-exception v0

    .line 176
    goto/16 :goto_a

    .line 177
    .line 178
    :cond_1
    iget-object v4, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->e:LI3/o;

    .line 179
    .line 180
    invoke-virtual {v4}, LI3/o;->get()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v4

    .line 184
    check-cast v4, LU3/v;

    .line 185
    .line 186
    iput-object v4, v1, Landroidx/media3/exoplayer/c;->i:LU3/v;

    .line 187
    .line 188
    iget-object v6, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->d:LTf/r;

    .line 189
    .line 190
    invoke-interface {v6}, LTf/r;->get()Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v6

    .line 194
    check-cast v6, LR3/v$a;

    .line 195
    .line 196
    iput-object v6, v1, Landroidx/media3/exoplayer/c;->r:LR3/v$a;

    .line 197
    .line 198
    iget-object v6, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->g:LI3/q;

    .line 199
    .line 200
    invoke-virtual {v6}, LI3/q;->get()Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v6

    .line 204
    check-cast v6, LV3/d;

    .line 205
    .line 206
    iput-object v6, v1, Landroidx/media3/exoplayer/c;->u:LV3/d;

    .line 207
    .line 208
    iget-boolean v7, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->m:Z

    .line 209
    .line 210
    iput-boolean v7, v1, Landroidx/media3/exoplayer/c;->q:Z

    .line 211
    .line 212
    iget-object v7, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->n:LI3/A0;

    .line 213
    .line 214
    iget-wide v9, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->p:J

    .line 215
    .line 216
    iput-wide v9, v1, Landroidx/media3/exoplayer/c;->k0:J

    .line 217
    .line 218
    iget-wide v9, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->q:J

    .line 219
    .line 220
    iput-wide v9, v1, Landroidx/media3/exoplayer/c;->l0:J

    .line 221
    .line 222
    iget-wide v9, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->r:J

    .line 223
    .line 224
    iput-wide v9, v1, Landroidx/media3/exoplayer/c;->m0:J

    .line 225
    .line 226
    iget-object v9, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->o:LI3/z0;

    .line 227
    .line 228
    iput-object v9, v1, Landroidx/media3/exoplayer/c;->O:LI3/z0;

    .line 229
    .line 230
    iget-object v9, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->i:Landroid/os/Looper;

    .line 231
    .line 232
    iput-object v9, v1, Landroidx/media3/exoplayer/c;->t:Landroid/os/Looper;

    .line 233
    .line 234
    iput-object v5, v1, Landroidx/media3/exoplayer/c;->v:LC3/Q;

    .line 235
    .line 236
    iput-object v1, v1, Landroidx/media3/exoplayer/c;->f:Landroidx/media3/exoplayer/c;

    .line 237
    .line 238
    new-instance v10, LC3/w;

    .line 239
    .line 240
    new-instance v14, LI3/u;

    .line 241
    .line 242
    invoke-direct {v14, v1}, LI3/u;-><init>(Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    invoke-direct {v10, v9, v5, v14}, LC3/w;-><init>(Landroid/os/Looper;LC3/Q;LC3/w$b;)V

    .line 246
    .line 247
    .line 248
    iput-object v10, v1, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 249
    .line 250
    new-instance v10, Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 251
    .line 252
    invoke-direct {v10}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    .line 253
    .line 254
    .line 255
    iput-object v10, v1, Landroidx/media3/exoplayer/c;->n:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 256
    .line 257
    new-instance v14, Ljava/util/ArrayList;

    .line 258
    .line 259
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 260
    .line 261
    .line 262
    iput-object v14, v1, Landroidx/media3/exoplayer/c;->p:Ljava/util/ArrayList;

    .line 263
    .line 264
    new-instance v14, LR3/L$a;

    .line 265
    .line 266
    invoke-direct {v14}, LR3/L$a;-><init>()V

    .line 267
    .line 268
    .line 269
    iput-object v14, v1, Landroidx/media3/exoplayer/c;->P:LR3/L;

    .line 270
    .line 271
    new-instance v14, LU3/w;

    .line 272
    .line 273
    iget-object v11, v1, Landroidx/media3/exoplayer/c;->g:[Landroidx/media3/exoplayer/j;

    .line 274
    .line 275
    array-length v8, v11

    .line 276
    new-array v8, v8, [LI3/w0;

    .line 277
    .line 278
    array-length v11, v11

    .line 279
    new-array v11, v11, [LU3/q;

    .line 280
    .line 281
    move/from16 v35, v13

    .line 282
    .line 283
    sget-object v13, Lz3/Q;->b:Lz3/Q;

    .line 284
    .line 285
    invoke-direct {v14, v8, v11, v13, v15}, LU3/w;-><init>([LI3/w0;[LU3/q;Lz3/Q;LU3/t$a;)V

    .line 286
    .line 287
    .line 288
    iput-object v14, v1, Landroidx/media3/exoplayer/c;->b:LU3/w;

    .line 289
    .line 290
    new-instance v8, Lz3/M$b;

    .line 291
    .line 292
    invoke-direct {v8}, Lz3/M$b;-><init>()V

    .line 293
    .line 294
    .line 295
    iput-object v8, v1, Landroidx/media3/exoplayer/c;->o:Lz3/M$b;

    .line 296
    .line 297
    new-instance v8, Landroid/util/SparseBooleanArray;

    .line 298
    .line 299
    invoke-direct {v8}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 300
    .line 301
    .line 302
    new-array v2, v2, [I

    .line 303
    .line 304
    fill-array-data v2, :array_0

    .line 305
    .line 306
    .line 307
    array-length v11, v2

    .line 308
    move/from16 v13, v35

    .line 309
    .line 310
    :goto_2
    if-ge v13, v11, :cond_2

    .line 311
    .line 312
    aget v15, v2, v13

    .line 313
    .line 314
    xor-int/lit8 v17, v35, 0x1

    .line 315
    .line 316
    invoke-static/range {v17 .. v17}, LF3/m;->y(Z)V

    .line 317
    .line 318
    .line 319
    invoke-virtual {v8, v15, v12}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 320
    .line 321
    .line 322
    add-int/2addr v13, v12

    .line 323
    const/4 v15, 0x0

    .line 324
    goto :goto_2

    .line 325
    :cond_2
    instance-of v2, v4, LU3/n;

    .line 326
    .line 327
    if-eqz v2, :cond_3

    .line 328
    .line 329
    xor-int/lit8 v2, v35, 0x1

    .line 330
    .line 331
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 332
    .line 333
    .line 334
    const/16 v2, 0x1d

    .line 335
    .line 336
    invoke-virtual {v8, v2, v12}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 337
    .line 338
    .line 339
    :cond_3
    new-instance v2, Lz3/F$a;

    .line 340
    .line 341
    xor-int/lit8 v11, v35, 0x1

    .line 342
    .line 343
    invoke-static {v11}, LF3/m;->y(Z)V

    .line 344
    .line 345
    .line 346
    new-instance v11, Lz3/q;

    .line 347
    .line 348
    invoke-direct {v11, v8}, Lz3/q;-><init>(Landroid/util/SparseBooleanArray;)V

    .line 349
    .line 350
    .line 351
    invoke-direct {v2, v11}, Lz3/F$a;-><init>(Lz3/q;)V

    .line 352
    .line 353
    .line 354
    iput-object v2, v1, Landroidx/media3/exoplayer/c;->c:Lz3/F$a;

    .line 355
    .line 356
    new-instance v2, Landroid/util/SparseBooleanArray;

    .line 357
    .line 358
    invoke-direct {v2}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 359
    .line 360
    .line 361
    move/from16 v8, v35

    .line 362
    .line 363
    :goto_3
    iget-object v13, v11, Lz3/q;->a:Landroid/util/SparseBooleanArray;

    .line 364
    .line 365
    invoke-virtual {v13}, Landroid/util/SparseBooleanArray;->size()I

    .line 366
    .line 367
    .line 368
    move-result v13

    .line 369
    if-ge v8, v13, :cond_4

    .line 370
    .line 371
    invoke-virtual {v11, v8}, Lz3/q;->b(I)I

    .line 372
    .line 373
    .line 374
    move-result v13

    .line 375
    xor-int/lit8 v15, v35, 0x1

    .line 376
    .line 377
    invoke-static {v15}, LF3/m;->y(Z)V

    .line 378
    .line 379
    .line 380
    invoke-virtual {v2, v13, v12}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 381
    .line 382
    .line 383
    add-int/2addr v8, v12

    .line 384
    goto :goto_3

    .line 385
    :cond_4
    xor-int/lit8 v8, v35, 0x1

    .line 386
    .line 387
    invoke-static {v8}, LF3/m;->y(Z)V

    .line 388
    .line 389
    .line 390
    const/4 v8, 0x4

    .line 391
    invoke-virtual {v2, v8, v12}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 392
    .line 393
    .line 394
    xor-int/lit8 v11, v35, 0x1

    .line 395
    .line 396
    invoke-static {v11}, LF3/m;->y(Z)V

    .line 397
    .line 398
    .line 399
    const/16 v11, 0xa

    .line 400
    .line 401
    invoke-virtual {v2, v11, v12}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 402
    .line 403
    .line 404
    new-instance v11, Lz3/F$a;

    .line 405
    .line 406
    xor-int/lit8 v13, v35, 0x1

    .line 407
    .line 408
    invoke-static {v13}, LF3/m;->y(Z)V

    .line 409
    .line 410
    .line 411
    new-instance v13, Lz3/q;

    .line 412
    .line 413
    invoke-direct {v13, v2}, Lz3/q;-><init>(Landroid/util/SparseBooleanArray;)V

    .line 414
    .line 415
    .line 416
    invoke-direct {v11, v13}, Lz3/F$a;-><init>(Lz3/q;)V

    .line 417
    .line 418
    .line 419
    iput-object v11, v1, Landroidx/media3/exoplayer/c;->Q:Lz3/F$a;

    .line 420
    .line 421
    const/4 v2, 0x0

    .line 422
    invoke-virtual {v5, v9, v2}, LC3/Q;->createHandler(Landroid/os/Looper;Landroid/os/Handler$Callback;)LC3/S;

    .line 423
    .line 424
    .line 425
    move-result-object v11

    .line 426
    iput-object v11, v1, Landroidx/media3/exoplayer/c;->j:LC3/t;

    .line 427
    .line 428
    new-instance v11, LI3/v;

    .line 429
    .line 430
    move/from16 v13, v35

    .line 431
    .line 432
    invoke-direct {v11, v1, v13}, LI3/v;-><init>(Ljava/lang/Object;I)V

    .line 433
    .line 434
    .line 435
    iput-object v11, v1, Landroidx/media3/exoplayer/c;->k:LI3/v;

    .line 436
    .line 437
    invoke-static {v14}, LI3/s0;->k(LU3/w;)LI3/s0;

    .line 438
    .line 439
    .line 440
    move-result-object v13

    .line 441
    iput-object v13, v1, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 442
    .line 443
    iget-object v13, v1, Landroidx/media3/exoplayer/c;->s:LJ3/a;

    .line 444
    .line 445
    invoke-interface {v13, v1, v9}, LJ3/a;->c(Landroidx/media3/exoplayer/c;Landroid/os/Looper;)V

    .line 446
    .line 447
    .line 448
    new-instance v13, LJ3/R0;

    .line 449
    .line 450
    iget-object v15, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->B:Ljava/lang/String;

    .line 451
    .line 452
    invoke-direct {v13, v15}, LJ3/R0;-><init>(Ljava/lang/String;)V

    .line 453
    .line 454
    .line 455
    move-object/from16 v19, v14

    .line 456
    .line 457
    new-instance v14, Landroidx/media3/exoplayer/d;

    .line 458
    .line 459
    iget-object v15, v1, Landroidx/media3/exoplayer/c;->e:Landroid/content/Context;

    .line 460
    .line 461
    iget-object v2, v1, Landroidx/media3/exoplayer/c;->g:[Landroidx/media3/exoplayer/j;

    .line 462
    .line 463
    iget-object v8, v1, Landroidx/media3/exoplayer/c;->h:[Landroidx/media3/exoplayer/j;

    .line 464
    .line 465
    iget-object v12, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->f:LI3/p;

    .line 466
    .line 467
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 468
    .line 469
    .line 470
    new-instance v20, Landroidx/media3/exoplayer/b;

    .line 471
    .line 472
    invoke-direct/range {v20 .. v20}, Landroidx/media3/exoplayer/b;-><init>()V

    .line 473
    .line 474
    .line 475
    iget v12, v1, Landroidx/media3/exoplayer/c;->H:I

    .line 476
    .line 477
    move-object/from16 v17, v2

    .line 478
    .line 479
    iget-boolean v2, v1, Landroidx/media3/exoplayer/c;->I:Z

    .line 480
    .line 481
    move/from16 v23, v2

    .line 482
    .line 483
    iget-object v2, v1, Landroidx/media3/exoplayer/c;->s:LJ3/a;

    .line 484
    .line 485
    move-object/from16 v24, v2

    .line 486
    .line 487
    iget-object v2, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->s:LI3/g;

    .line 488
    .line 489
    move-object/from16 v18, v4

    .line 490
    .line 491
    move-object/from16 v30, v5

    .line 492
    .line 493
    iget-wide v4, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->t:J

    .line 494
    .line 495
    move-object/from16 v26, v2

    .line 496
    .line 497
    iget-object v2, v1, Landroidx/media3/exoplayer/c;->x:Landroidx/media3/exoplayer/c$c;

    .line 498
    .line 499
    move-object/from16 v33, v2

    .line 500
    .line 501
    iget-boolean v2, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->C:Z

    .line 502
    .line 503
    move/from16 v34, v2

    .line 504
    .line 505
    move-wide/from16 v27, v4

    .line 506
    .line 507
    move-object/from16 v21, v6

    .line 508
    .line 509
    move-object/from16 v25, v7

    .line 510
    .line 511
    move-object/from16 v29, v9

    .line 512
    .line 513
    move-object/from16 v31, v11

    .line 514
    .line 515
    move/from16 v22, v12

    .line 516
    .line 517
    move-object/from16 v32, v13

    .line 518
    .line 519
    move-object/from16 v16, v17

    .line 520
    .line 521
    const/4 v2, 0x0

    .line 522
    move-object/from16 v17, v8

    .line 523
    .line 524
    invoke-direct/range {v14 .. v34}, Landroidx/media3/exoplayer/d;-><init>(Landroid/content/Context;[Landroidx/media3/exoplayer/j;[Landroidx/media3/exoplayer/j;LU3/v;LU3/w;Landroidx/media3/exoplayer/e;LV3/d;IZLJ3/a;LI3/A0;LI3/g;JLandroid/os/Looper;LC3/Q;LI3/v;LJ3/R0;LX3/n;Z)V

    .line 525
    .line 526
    .line 527
    move-object/from16 v6, v21

    .line 528
    .line 529
    move-object/from16 v5, v29

    .line 530
    .line 531
    move-object/from16 v4, v30

    .line 532
    .line 533
    move-object/from16 v7, v32

    .line 534
    .line 535
    iget-object v8, v14, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 536
    .line 537
    iput-object v14, v1, Landroidx/media3/exoplayer/c;->l:Landroidx/media3/exoplayer/d;

    .line 538
    .line 539
    iget-object v9, v14, Landroidx/media3/exoplayer/d;->k:Landroid/os/Looper;

    .line 540
    .line 541
    const/high16 v11, 0x3f800000    # 1.0f

    .line 542
    .line 543
    iput v11, v1, Landroidx/media3/exoplayer/c;->a0:F

    .line 544
    .line 545
    const/4 v13, 0x0

    .line 546
    iput v13, v1, Landroidx/media3/exoplayer/c;->H:I

    .line 547
    .line 548
    sget-object v11, Lz3/y;->L:Lz3/y;

    .line 549
    .line 550
    iput-object v11, v1, Landroidx/media3/exoplayer/c;->R:Lz3/y;

    .line 551
    .line 552
    iput-object v11, v1, Landroidx/media3/exoplayer/c;->S:Lz3/y;

    .line 553
    .line 554
    iput-object v11, v1, Landroidx/media3/exoplayer/c;->n0:Lz3/y;

    .line 555
    .line 556
    const/4 v11, -0x1

    .line 557
    iput v11, v1, Landroidx/media3/exoplayer/c;->p0:I

    .line 558
    .line 559
    sget-object v12, LB3/c;->d:LB3/c;

    .line 560
    .line 561
    iput-object v12, v1, Landroidx/media3/exoplayer/c;->d0:LB3/c;

    .line 562
    .line 563
    const/4 v12, 0x1

    .line 564
    iput-boolean v12, v1, Landroidx/media3/exoplayer/c;->e0:Z

    .line 565
    .line 566
    iget-object v12, v1, Landroidx/media3/exoplayer/c;->s:LJ3/a;

    .line 567
    .line 568
    invoke-virtual {v1, v12}, Landroidx/media3/exoplayer/c;->Y(Lz3/F$c;)V

    .line 569
    .line 570
    .line 571
    new-instance v12, Landroid/os/Handler;

    .line 572
    .line 573
    invoke-direct {v12, v5}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 574
    .line 575
    .line 576
    iget-object v13, v1, Landroidx/media3/exoplayer/c;->s:LJ3/a;

    .line 577
    .line 578
    invoke-interface {v6, v12, v13}, LV3/d;->a(Landroid/os/Handler;LV3/d$a;)V

    .line 579
    .line 580
    .line 581
    iget-object v6, v1, Landroidx/media3/exoplayer/c;->w:Landroidx/media3/exoplayer/c$b;

    .line 582
    .line 583
    invoke-virtual {v10, v6}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    .line 584
    .line 585
    .line 586
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 587
    .line 588
    const/16 v10, 0x1f

    .line 589
    .line 590
    if-lt v6, v10, :cond_5

    .line 591
    .line 592
    iget-object v10, v1, Landroidx/media3/exoplayer/c;->e:Landroid/content/Context;

    .line 593
    .line 594
    iget-boolean v12, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->z:Z

    .line 595
    .line 596
    iget-object v13, v14, Landroidx/media3/exoplayer/d;->k:Landroid/os/Looper;

    .line 597
    .line 598
    invoke-virtual {v4, v13, v2}, LC3/Q;->createHandler(Landroid/os/Looper;Landroid/os/Handler$Callback;)LC3/S;

    .line 599
    .line 600
    .line 601
    move-result-object v13

    .line 602
    new-instance v14, LI3/L;

    .line 603
    .line 604
    invoke-direct {v14, v10, v12, v1, v7}, LI3/L;-><init>(Landroid/content/Context;ZLandroidx/media3/exoplayer/c;LJ3/R0;)V

    .line 605
    .line 606
    .line 607
    invoke-virtual {v13, v14}, LC3/S;->post(Ljava/lang/Runnable;)Z

    .line 608
    .line 609
    .line 610
    :cond_5
    new-instance v14, LC3/f;

    .line 611
    .line 612
    const/4 v13, 0x0

    .line 613
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 614
    .line 615
    .line 616
    move-result-object v15

    .line 617
    new-instance v7, LI3/w;

    .line 618
    .line 619
    invoke-direct {v7, v1, v13}, LI3/w;-><init>(Ljava/lang/Object;I)V

    .line 620
    .line 621
    .line 622
    move-object/from16 v18, v4

    .line 623
    .line 624
    move-object/from16 v17, v5

    .line 625
    .line 626
    move-object/from16 v19, v7

    .line 627
    .line 628
    move-object/from16 v16, v9

    .line 629
    .line 630
    invoke-direct/range {v14 .. v19}, LC3/f;-><init>(Ljava/lang/Object;Landroid/os/Looper;Landroid/os/Looper;LC3/Q;LC3/f$a;)V

    .line 631
    .line 632
    .line 633
    move-object/from16 v30, v18

    .line 634
    .line 635
    iput-object v14, v1, Landroidx/media3/exoplayer/c;->C:LC3/f;

    .line 636
    .line 637
    new-instance v4, LI3/y;

    .line 638
    .line 639
    invoke-direct {v4, v1, v13}, LI3/y;-><init>(Ljava/lang/Object;I)V

    .line 640
    .line 641
    .line 642
    invoke-virtual {v14, v4}, LC3/f;->a(Ljava/lang/Runnable;)V

    .line 643
    .line 644
    .line 645
    new-instance v14, LA3/c;

    .line 646
    .line 647
    iget-object v15, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->a:Landroid/content/Context;

    .line 648
    .line 649
    iget-object v4, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->i:Landroid/os/Looper;

    .line 650
    .line 651
    iget-object v5, v1, Landroidx/media3/exoplayer/c;->w:Landroidx/media3/exoplayer/c$b;

    .line 652
    .line 653
    move-object/from16 v17, v4

    .line 654
    .line 655
    move-object/from16 v18, v5

    .line 656
    .line 657
    move-object/from16 v19, v30

    .line 658
    .line 659
    invoke-direct/range {v14 .. v19}, LA3/c;-><init>(Landroid/content/Context;Landroid/os/Looper;Landroid/os/Looper;LA3/c$b;LC3/Q;)V

    .line 660
    .line 661
    .line 662
    move-object/from16 v5, v16

    .line 663
    .line 664
    move-object/from16 v4, v19

    .line 665
    .line 666
    iput-object v14, v1, Landroidx/media3/exoplayer/c;->y:LA3/c;

    .line 667
    .line 668
    invoke-virtual {v14}, LA3/c;->a()V

    .line 669
    .line 670
    .line 671
    iget v7, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->v:I

    .line 672
    .line 673
    const v9, 0x7fffffff

    .line 674
    .line 675
    .line 676
    if-eq v7, v9, :cond_7

    .line 677
    .line 678
    iget v7, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->w:I

    .line 679
    .line 680
    if-eq v7, v9, :cond_7

    .line 681
    .line 682
    iget v7, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->x:I

    .line 683
    .line 684
    if-eq v7, v9, :cond_7

    .line 685
    .line 686
    iget v7, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->y:I

    .line 687
    .line 688
    if-ne v7, v9, :cond_6

    .line 689
    .line 690
    goto :goto_4

    .line 691
    :cond_6
    const/4 v7, 0x1

    .line 692
    goto :goto_5

    .line 693
    :cond_7
    :goto_4
    const/4 v7, 0x0

    .line 694
    :goto_5
    new-instance v9, LC3/i0;

    .line 695
    .line 696
    invoke-direct {v9, v3, v5, v4}, LC3/i0;-><init>(Landroid/content/Context;Landroid/os/Looper;LC3/Q;)V

    .line 697
    .line 698
    .line 699
    iput-object v9, v1, Landroidx/media3/exoplayer/c;->z:LC3/i0;

    .line 700
    .line 701
    iget-boolean v10, v9, LC3/i0;->d:Z

    .line 702
    .line 703
    if-ne v10, v7, :cond_8

    .line 704
    .line 705
    goto :goto_6

    .line 706
    :cond_8
    iput-boolean v7, v9, LC3/i0;->d:Z

    .line 707
    .line 708
    iget-boolean v10, v9, LC3/i0;->e:Z

    .line 709
    .line 710
    invoke-virtual {v9, v7, v10}, LC3/i0;->a(ZZ)V

    .line 711
    .line 712
    .line 713
    :goto_6
    new-instance v9, LC3/n0;

    .line 714
    .line 715
    invoke-direct {v9, v3, v5, v4}, LC3/n0;-><init>(Landroid/content/Context;Landroid/os/Looper;LC3/Q;)V

    .line 716
    .line 717
    .line 718
    iput-object v9, v1, Landroidx/media3/exoplayer/c;->A:LC3/n0;

    .line 719
    .line 720
    const/4 v4, 0x2

    .line 721
    if-ne v7, v4, :cond_9

    .line 722
    .line 723
    const/4 v4, 0x1

    .line 724
    goto :goto_7

    .line 725
    :cond_9
    const/4 v4, 0x0

    .line 726
    :goto_7
    iget-boolean v5, v9, LC3/n0;->d:Z

    .line 727
    .line 728
    if-ne v5, v4, :cond_a

    .line 729
    .line 730
    goto :goto_8

    .line 731
    :cond_a
    iput-boolean v4, v9, LC3/n0;->d:Z

    .line 732
    .line 733
    iget-boolean v5, v9, LC3/n0;->e:Z

    .line 734
    .line 735
    invoke-virtual {v9, v4, v5}, LC3/n0;->a(ZZ)V

    .line 736
    .line 737
    .line 738
    :goto_8
    sget-object v4, Lz3/o;->e:Lz3/o;

    .line 739
    .line 740
    iput-object v4, v1, Landroidx/media3/exoplayer/c;->i0:Lz3/o;

    .line 741
    .line 742
    sget-object v4, Lz3/W;->d:Lz3/W;

    .line 743
    .line 744
    iput-object v4, v1, Landroidx/media3/exoplayer/c;->j0:Lz3/W;

    .line 745
    .line 746
    sget-object v4, LC3/L;->c:LC3/L;

    .line 747
    .line 748
    iput-object v4, v1, Landroidx/media3/exoplayer/c;->Y:LC3/L;

    .line 749
    .line 750
    const/16 v4, 0x22

    .line 751
    .line 752
    if-lt v6, v4, :cond_b

    .line 753
    .line 754
    new-instance v15, Landroidx/media3/exoplayer/c$e;

    .line 755
    .line 756
    invoke-direct {v15, v1, v3}, Landroidx/media3/exoplayer/c$e;-><init>(Landroidx/media3/exoplayer/c;Landroid/content/Context;)V

    .line 757
    .line 758
    .line 759
    goto :goto_9

    .line 760
    :cond_b
    move-object v15, v2

    .line 761
    :goto_9
    iput-object v15, v1, Landroidx/media3/exoplayer/c;->E:Landroidx/media3/exoplayer/c$e;

    .line 762
    .line 763
    new-instance v2, Landroidx/media3/exoplayer/c$a;

    .line 764
    .line 765
    invoke-direct {v2}, Landroidx/media3/exoplayer/c$a;-><init>()V

    .line 766
    .line 767
    .line 768
    iput-object v2, v1, Landroidx/media3/exoplayer/c;->F:Landroidx/media3/exoplayer/c$a;

    .line 769
    .line 770
    new-instance v2, Landroidx/media3/exoplayer/c$a;

    .line 771
    .line 772
    invoke-direct {v2}, Landroidx/media3/exoplayer/c$a;-><init>()V

    .line 773
    .line 774
    .line 775
    iput-object v2, v1, Landroidx/media3/exoplayer/c;->G:Landroidx/media3/exoplayer/c$a;

    .line 776
    .line 777
    new-instance v2, LC3/O;

    .line 778
    .line 779
    move-object v3, v2

    .line 780
    iget-object v2, v1, Landroidx/media3/exoplayer/c;->w:Landroidx/media3/exoplayer/c$b;

    .line 781
    .line 782
    move-object v4, v3

    .line 783
    iget-object v3, v1, Landroidx/media3/exoplayer/c;->v:LC3/Q;

    .line 784
    .line 785
    move-object v5, v4

    .line 786
    iget v4, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->v:I

    .line 787
    .line 788
    move-object v6, v5

    .line 789
    iget v5, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->w:I

    .line 790
    .line 791
    move-object v7, v6

    .line 792
    iget v6, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->x:I

    .line 793
    .line 794
    iget v0, v0, Landroidx/media3/exoplayer/ExoPlayer$b;->y:I

    .line 795
    .line 796
    move-object/from16 v36, v7

    .line 797
    .line 798
    move v7, v0

    .line 799
    move-object/from16 v0, v36

    .line 800
    .line 801
    invoke-direct/range {v0 .. v7}, LC3/O;-><init>(Landroidx/media3/exoplayer/c;LC3/O$a;LC3/Q;IIII)V

    .line 802
    .line 803
    .line 804
    iput-object v0, v1, Landroidx/media3/exoplayer/c;->D:LC3/O;

    .line 805
    .line 806
    iget-object v0, v1, Landroidx/media3/exoplayer/c;->O:LI3/z0;

    .line 807
    .line 808
    const/16 v2, 0x26

    .line 809
    .line 810
    invoke-interface {v8, v2, v0}, LC3/t;->obtainMessage(ILjava/lang/Object;)LC3/S$a;

    .line 811
    .line 812
    .line 813
    move-result-object v0

    .line 814
    invoke-virtual {v0}, LC3/S$a;->b()V

    .line 815
    .line 816
    .line 817
    iget-object v0, v1, Landroidx/media3/exoplayer/c;->Z:Lz3/f;

    .line 818
    .line 819
    const/16 v10, 0x1f

    .line 820
    .line 821
    const/4 v13, 0x0

    .line 822
    invoke-interface {v8, v10, v13, v13, v0}, LC3/t;->obtainMessage(IIILjava/lang/Object;)LC3/S$a;

    .line 823
    .line 824
    .line 825
    move-result-object v0

    .line 826
    invoke-virtual {v0}, LC3/S$a;->b()V

    .line 827
    .line 828
    .line 829
    iget-object v0, v1, Landroidx/media3/exoplayer/c;->Z:Lz3/f;

    .line 830
    .line 831
    const/4 v2, 0x3

    .line 832
    const/4 v12, 0x1

    .line 833
    invoke-virtual {v1, v12, v2, v0}, Landroidx/media3/exoplayer/c;->E0(IILjava/lang/Object;)V

    .line 834
    .line 835
    .line 836
    iget v0, v1, Landroidx/media3/exoplayer/c;->X:I

    .line 837
    .line 838
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 839
    .line 840
    .line 841
    move-result-object v0

    .line 842
    const/4 v2, 0x4

    .line 843
    const/4 v4, 0x2

    .line 844
    invoke-virtual {v1, v4, v2, v0}, Landroidx/media3/exoplayer/c;->E0(IILjava/lang/Object;)V

    .line 845
    .line 846
    .line 847
    const/16 v35, 0x0

    .line 848
    .line 849
    invoke-static/range {v35 .. v35}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 850
    .line 851
    .line 852
    move-result-object v0

    .line 853
    const/4 v2, 0x5

    .line 854
    invoke-virtual {v1, v4, v2, v0}, Landroidx/media3/exoplayer/c;->E0(IILjava/lang/Object;)V

    .line 855
    .line 856
    .line 857
    iget-boolean v0, v1, Landroidx/media3/exoplayer/c;->c0:Z

    .line 858
    .line 859
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 860
    .line 861
    .line 862
    move-result-object v0

    .line 863
    const/16 v2, 0x9

    .line 864
    .line 865
    const/4 v12, 0x1

    .line 866
    invoke-virtual {v1, v12, v2, v0}, Landroidx/media3/exoplayer/c;->E0(IILjava/lang/Object;)V

    .line 867
    .line 868
    .line 869
    iget-object v0, v1, Landroidx/media3/exoplayer/c;->x:Landroidx/media3/exoplayer/c$c;

    .line 870
    .line 871
    const/4 v2, 0x6

    .line 872
    const/16 v3, 0x8

    .line 873
    .line 874
    invoke-virtual {v1, v2, v3, v0}, Landroidx/media3/exoplayer/c;->E0(IILjava/lang/Object;)V

    .line 875
    .line 876
    .line 877
    iget v0, v1, Landroidx/media3/exoplayer/c;->g0:I

    .line 878
    .line 879
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 880
    .line 881
    .line 882
    move-result-object v0

    .line 883
    const/16 v2, 0x10

    .line 884
    .line 885
    invoke-virtual {v1, v11, v2, v0}, Landroidx/media3/exoplayer/c;->E0(IILjava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 886
    .line 887
    .line 888
    iget-object v0, v1, Landroidx/media3/exoplayer/c;->d:LC3/n;

    .line 889
    .line 890
    invoke-virtual {v0}, LC3/n;->d()Z

    .line 891
    .line 892
    .line 893
    return-void

    .line 894
    :goto_a
    iget-object v1, v1, Landroidx/media3/exoplayer/c;->d:LC3/n;

    .line 895
    .line 896
    invoke-virtual {v1}, LC3/n;->d()Z

    .line 897
    .line 898
    .line 899
    throw v0

    .line 900
    nop

    .line 901
    :array_0
    .array-data 4
        0x1
        0x2
        0x3
        0xd
        0xe
        0xf
        0x10
        0x11
        0x12
        0x13
        0x1f
        0x14
        0x1e
        0x15
        0x23
        0x16
        0x18
        0x1b
        0x1c
        0x20
    .end array-data
.end method

.method public static x0(LI3/s0;)J
    .locals 6

    .line 1
    new-instance v0, Lz3/M$d;

    .line 2
    .line 3
    invoke-direct {v0}, Lz3/M$d;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lz3/M$b;

    .line 7
    .line 8
    invoke-direct {v1}, Lz3/M$b;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, LI3/s0;->a:Lz3/M;

    .line 12
    .line 13
    iget-object v3, p0, LI3/s0;->b:LR3/v$b;

    .line 14
    .line 15
    iget-object v3, v3, LR3/v$b;->a:Ljava/lang/Object;

    .line 16
    .line 17
    invoke-virtual {v2, v3, v1}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 18
    .line 19
    .line 20
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    iget-wide v4, p0, LI3/s0;->c:J

    .line 26
    .line 27
    cmp-long v2, v4, v2

    .line 28
    .line 29
    if-nez v2, :cond_0

    .line 30
    .line 31
    iget v1, v1, Lz3/M$b;->c:I

    .line 32
    .line 33
    const-wide/16 v2, 0x0

    .line 34
    .line 35
    iget-object p0, p0, LI3/s0;->a:Lz3/M;

    .line 36
    .line 37
    invoke-virtual {p0, v1, v0, v2, v3}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    iget-wide v0, p0, Lz3/M$d;->m:J

    .line 42
    .line 43
    return-wide v0

    .line 44
    :cond_0
    iget-wide v0, v1, Lz3/M$b;->e:J

    .line 45
    .line 46
    add-long/2addr v0, v4

    .line 47
    return-wide v0
.end method

.method public static y0(LI3/s0;I)LI3/s0;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, LI3/s0;->h(I)LI3/s0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p1, v0, :cond_1

    .line 7
    .line 8
    const/4 v0, 0x4

    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-object p0

    .line 13
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 14
    invoke-virtual {p0, p1}, LI3/s0;->b(Z)LI3/s0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method


# virtual methods
.method public final A()Lz3/Q;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 5
    .line 6
    iget-object p0, p0, LI3/s0;->i:LU3/w;

    .line 7
    .line 8
    iget-object p0, p0, LU3/w;->d:Lz3/Q;

    .line 9
    .line 10
    return-object p0
.end method

.method public final A0(Lz3/M;IJ)Landroid/util/Pair;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz3/M;",
            "IJ)",
            "Landroid/util/Pair<",
            "Ljava/lang/Object;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lz3/M;->p()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iput p2, p0, Landroidx/media3/exoplayer/c;->p0:I

    .line 10
    .line 11
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    cmp-long p1, p3, p1

    .line 17
    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    move-wide p3, v1

    .line 21
    :cond_0
    iput-wide p3, p0, Landroidx/media3/exoplayer/c;->q0:J

    .line 22
    .line 23
    const/4 p0, 0x0

    .line 24
    return-object p0

    .line 25
    :cond_1
    const/4 v0, -0x1

    .line 26
    if-eq p2, v0, :cond_3

    .line 27
    .line 28
    invoke-virtual {p1}, Lz3/M;->o()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-lt p2, v0, :cond_2

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_2
    :goto_0
    move v3, p2

    .line 36
    goto :goto_2

    .line 37
    :cond_3
    :goto_1
    iget-boolean p2, p0, Landroidx/media3/exoplayer/c;->I:Z

    .line 38
    .line 39
    invoke-virtual {p1, p2}, Lz3/M;->a(Z)I

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    iget-object p3, p0, Lz3/h;->a:Lz3/M$d;

    .line 44
    .line 45
    invoke-virtual {p1, p2, p3, v1, v2}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 46
    .line 47
    .line 48
    move-result-object p3

    .line 49
    iget-wide p3, p3, Lz3/M$d;->m:J

    .line 50
    .line 51
    invoke-static {p3, p4}, LC3/d0;->e0(J)J

    .line 52
    .line 53
    .line 54
    move-result-wide p3

    .line 55
    goto :goto_0

    .line 56
    :goto_2
    invoke-static {p3, p4}, LC3/d0;->N(J)J

    .line 57
    .line 58
    .line 59
    move-result-wide v4

    .line 60
    iget-object v1, p0, Lz3/h;->a:Lz3/M$d;

    .line 61
    .line 62
    iget-object v2, p0, Landroidx/media3/exoplayer/c;->o:Lz3/M$b;

    .line 63
    .line 64
    move-object v0, p1

    .line 65
    invoke-virtual/range {v0 .. v5}, Lz3/M;->i(Lz3/M$d;Lz3/M$b;IJ)Landroid/util/Pair;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0
.end method

.method public final B0(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->Y:LC3/L;

    .line 2
    .line 3
    iget v1, v0, LC3/L;->a:I

    .line 4
    .line 5
    if-ne p1, v1, :cond_1

    .line 6
    .line 7
    iget v0, v0, LC3/L;->b:I

    .line 8
    .line 9
    if-eq p2, v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-void

    .line 13
    :cond_1
    :goto_0
    new-instance v0, LC3/L;

    .line 14
    .line 15
    invoke-direct {v0, p1, p2}, LC3/L;-><init>(II)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Landroidx/media3/exoplayer/c;->Y:LC3/L;

    .line 19
    .line 20
    new-instance v0, LI3/s;

    .line 21
    .line 22
    invoke-direct {v0, p1, p2}, LI3/s;-><init>(II)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 26
    .line 27
    const/16 v2, 0x18

    .line 28
    .line 29
    invoke-virtual {v1, v2, v0}, LC3/w;->f(ILC3/w$a;)V

    .line 30
    .line 31
    .line 32
    new-instance v0, LC3/L;

    .line 33
    .line 34
    invoke-direct {v0, p1, p2}, LC3/L;-><init>(II)V

    .line 35
    .line 36
    .line 37
    const/4 p1, 0x2

    .line 38
    const/16 p2, 0xe

    .line 39
    .line 40
    invoke-virtual {p0, p1, p2, v0}, Landroidx/media3/exoplayer/c;->E0(IILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final C()LB3/c;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->d0:LB3/c;

    .line 5
    .line 6
    return-object p0
.end method

.method public final C0(LI3/s0;II)LI3/s0;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    move/from16 v7, p2

    .line 6
    .line 7
    move/from16 v8, p3

    .line 8
    .line 9
    invoke-virtual/range {p0 .. p1}, Landroidx/media3/exoplayer/c;->v0(LI3/s0;)I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    invoke-virtual/range {p0 .. p1}, Landroidx/media3/exoplayer/c;->t0(LI3/s0;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v4

    .line 17
    iget v1, v0, Landroidx/media3/exoplayer/c;->J:I

    .line 18
    .line 19
    const/4 v9, 0x1

    .line 20
    add-int/2addr v1, v9

    .line 21
    iput v1, v0, Landroidx/media3/exoplayer/c;->J:I

    .line 22
    .line 23
    add-int/lit8 v1, v8, -0x1

    .line 24
    .line 25
    :goto_0
    iget-object v2, v0, Landroidx/media3/exoplayer/c;->p:Ljava/util/ArrayList;

    .line 26
    .line 27
    if-lt v1, v7, :cond_0

    .line 28
    .line 29
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    add-int/lit8 v1, v1, -0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget-object v1, v0, Landroidx/media3/exoplayer/c;->P:LR3/L;

    .line 36
    .line 37
    invoke-interface {v1, v7, v8}, LR3/L;->cloneAndRemove(II)LR3/L$a;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iput-object v1, v0, Landroidx/media3/exoplayer/c;->P:LR3/L;

    .line 42
    .line 43
    new-instance v1, LI3/v0;

    .line 44
    .line 45
    iget-object v10, v0, Landroidx/media3/exoplayer/c;->P:LR3/L;

    .line 46
    .line 47
    invoke-direct {v1, v2, v10}, LI3/v0;-><init>(Ljava/util/ArrayList;LR3/L;)V

    .line 48
    .line 49
    .line 50
    iget-object v15, v6, LI3/s0;->a:Lz3/M;

    .line 51
    .line 52
    move-object v2, v1

    .line 53
    move-object v1, v15

    .line 54
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/exoplayer/c;->w0(Lz3/M;LI3/v0;IJ)Landroid/util/Pair;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {v0, v6, v2, v4}, Landroidx/media3/exoplayer/c;->z0(LI3/s0;Lz3/M;Landroid/util/Pair;)LI3/s0;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    iget v4, v1, LI3/s0;->e:I

    .line 63
    .line 64
    if-eq v4, v9, :cond_1

    .line 65
    .line 66
    const/4 v5, 0x4

    .line 67
    if-eq v4, v5, :cond_1

    .line 68
    .line 69
    if-lt v3, v7, :cond_1

    .line 70
    .line 71
    if-ge v3, v8, :cond_1

    .line 72
    .line 73
    iget-object v3, v6, LI3/s0;->b:LR3/v$b;

    .line 74
    .line 75
    iget-object v14, v3, LR3/v$b;->a:Ljava/lang/Object;

    .line 76
    .line 77
    iget v12, v0, Landroidx/media3/exoplayer/c;->H:I

    .line 78
    .line 79
    iget-boolean v13, v0, Landroidx/media3/exoplayer/c;->I:Z

    .line 80
    .line 81
    iget-object v10, v0, Lz3/h;->a:Lz3/M$d;

    .line 82
    .line 83
    iget-object v11, v0, Landroidx/media3/exoplayer/c;->o:Lz3/M$b;

    .line 84
    .line 85
    move-object/from16 v16, v2

    .line 86
    .line 87
    invoke-static/range {v10 .. v16}, Landroidx/media3/exoplayer/d;->T(Lz3/M$d;Lz3/M$b;IZLjava/lang/Object;Lz3/M;Lz3/M;)I

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    const/4 v3, -0x1

    .line 92
    if-ne v2, v3, :cond_1

    .line 93
    .line 94
    invoke-static {v1, v5}, Landroidx/media3/exoplayer/c;->y0(LI3/s0;I)LI3/s0;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    :cond_1
    iget-object v2, v0, Landroidx/media3/exoplayer/c;->P:LR3/L;

    .line 99
    .line 100
    iget-object v0, v0, Landroidx/media3/exoplayer/c;->l:Landroidx/media3/exoplayer/d;

    .line 101
    .line 102
    iget-object v0, v0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 103
    .line 104
    const/16 v3, 0x14

    .line 105
    .line 106
    invoke-interface {v0, v3, v7, v8, v2}, LC3/t;->obtainMessage(IIILjava/lang/Object;)LC3/S$a;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {v0}, LC3/S$a;->b()V

    .line 111
    .line 112
    .line 113
    return-object v1
.end method

.method public final D(Z)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final D0()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->V:LJ4/i4$g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->w:Landroidx/media3/exoplayer/c$b;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, LJ4/i4$g;->removeCallback(Landroid/view/SurfaceHolder$Callback;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Landroidx/media3/exoplayer/c;->V:LJ4/i4$g;

    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final E(Lz3/y;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->S:Lz3/y;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lz3/y;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iput-object p1, p0, Landroidx/media3/exoplayer/c;->S:Lz3/y;

    .line 17
    .line 18
    new-instance p1, LA6/c;

    .line 19
    .line 20
    invoke-direct {p1, p0}, LA6/c;-><init>(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 24
    .line 25
    const/16 v0, 0xf

    .line 26
    .line 27
    invoke-virtual {p0, v0, p1}, LC3/w;->f(ILC3/w$a;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final E0(IILjava/lang/Object;)V
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->g:[Landroidx/media3/exoplayer/j;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    const/4 v4, -0x1

    .line 7
    if-ge v3, v1, :cond_2

    .line 8
    .line 9
    aget-object v5, v0, v3

    .line 10
    .line 11
    if-eq p1, v4, :cond_0

    .line 12
    .line 13
    invoke-interface {v5}, Landroidx/media3/exoplayer/j;->getTrackType()I

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    if-ne v4, p1, :cond_1

    .line 18
    .line 19
    :cond_0
    invoke-virtual {p0, v5}, Landroidx/media3/exoplayer/c;->s0(Landroidx/media3/exoplayer/i$b;)Landroidx/media3/exoplayer/i;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    iget-boolean v5, v4, Landroidx/media3/exoplayer/i;->f:Z

    .line 24
    .line 25
    xor-int/lit8 v5, v5, 0x1

    .line 26
    .line 27
    invoke-static {v5}, LF3/m;->y(Z)V

    .line 28
    .line 29
    .line 30
    iput p2, v4, Landroidx/media3/exoplayer/i;->c:I

    .line 31
    .line 32
    iget-boolean v5, v4, Landroidx/media3/exoplayer/i;->f:Z

    .line 33
    .line 34
    xor-int/lit8 v5, v5, 0x1

    .line 35
    .line 36
    invoke-static {v5}, LF3/m;->y(Z)V

    .line 37
    .line 38
    .line 39
    iput-object p3, v4, Landroidx/media3/exoplayer/i;->d:Ljava/lang/Object;

    .line 40
    .line 41
    invoke-virtual {v4}, Landroidx/media3/exoplayer/i;->b()V

    .line 42
    .line 43
    .line 44
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->h:[Landroidx/media3/exoplayer/j;

    .line 48
    .line 49
    array-length v1, v0

    .line 50
    :goto_1
    if-ge v2, v1, :cond_5

    .line 51
    .line 52
    aget-object v3, v0, v2

    .line 53
    .line 54
    if-eqz v3, :cond_4

    .line 55
    .line 56
    if-eq p1, v4, :cond_3

    .line 57
    .line 58
    invoke-interface {v3}, Landroidx/media3/exoplayer/j;->getTrackType()I

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    if-ne v5, p1, :cond_4

    .line 63
    .line 64
    :cond_3
    invoke-virtual {p0, v3}, Landroidx/media3/exoplayer/c;->s0(Landroidx/media3/exoplayer/i$b;)Landroidx/media3/exoplayer/i;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    iget-boolean v5, v3, Landroidx/media3/exoplayer/i;->f:Z

    .line 69
    .line 70
    xor-int/lit8 v5, v5, 0x1

    .line 71
    .line 72
    invoke-static {v5}, LF3/m;->y(Z)V

    .line 73
    .line 74
    .line 75
    iput p2, v3, Landroidx/media3/exoplayer/i;->c:I

    .line 76
    .line 77
    iget-boolean v5, v3, Landroidx/media3/exoplayer/i;->f:Z

    .line 78
    .line 79
    xor-int/lit8 v5, v5, 0x1

    .line 80
    .line 81
    invoke-static {v5}, LF3/m;->y(Z)V

    .line 82
    .line 83
    .line 84
    iput-object p3, v3, Landroidx/media3/exoplayer/i;->d:Ljava/lang/Object;

    .line 85
    .line 86
    invoke-virtual {v3}, Landroidx/media3/exoplayer/i;->b()V

    .line 87
    .line 88
    .line 89
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_5
    return-void
.end method

.method public final F()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Landroidx/media3/exoplayer/c;->a0:F

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    cmpl-float v0, v0, v1

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/c;->setVolume(F)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final F0(Ljava/util/ArrayList;IJZ)V
    .locals 14

    .line 1
    move/from16 v1, p2

    .line 2
    .line 3
    iget-object v2, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 4
    .line 5
    invoke-virtual {p0, v2}, Landroidx/media3/exoplayer/c;->v0(LI3/s0;)I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->getCurrentPosition()J

    .line 10
    .line 11
    .line 12
    move-result-wide v3

    .line 13
    iget v5, p0, Landroidx/media3/exoplayer/c;->J:I

    .line 14
    .line 15
    const/4 v6, 0x1

    .line 16
    add-int/2addr v5, v6

    .line 17
    iput v5, p0, Landroidx/media3/exoplayer/c;->J:I

    .line 18
    .line 19
    iget-object v5, p0, Landroidx/media3/exoplayer/c;->p:Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-virtual {v5}, Ljava/util/ArrayList;->clear()V

    .line 22
    .line 23
    .line 24
    new-instance v8, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    const/4 v13, 0x0

    .line 30
    move v7, v13

    .line 31
    :goto_0
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 32
    .line 33
    .line 34
    move-result v9

    .line 35
    if-ge v7, v9, :cond_0

    .line 36
    .line 37
    new-instance v9, Landroidx/media3/exoplayer/h$c;

    .line 38
    .line 39
    invoke-virtual {p1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v11

    .line 43
    check-cast v11, LR3/v;

    .line 44
    .line 45
    iget-boolean v12, p0, Landroidx/media3/exoplayer/c;->q:Z

    .line 46
    .line 47
    invoke-direct {v9, v11, v12}, Landroidx/media3/exoplayer/h$c;-><init>(LR3/v;Z)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    new-instance v11, Landroidx/media3/exoplayer/c$d;

    .line 54
    .line 55
    iget-object v12, v9, Landroidx/media3/exoplayer/h$c;->b:Ljava/lang/Object;

    .line 56
    .line 57
    iget-object v9, v9, Landroidx/media3/exoplayer/h$c;->a:LR3/s;

    .line 58
    .line 59
    invoke-direct {v11, v12, v9}, Landroidx/media3/exoplayer/c$d;-><init>(Ljava/lang/Object;LR3/s;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v5, v7, v11}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    add-int/lit8 v7, v7, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    iget-object v7, p0, Landroidx/media3/exoplayer/c;->P:LR3/L;

    .line 69
    .line 70
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 71
    .line 72
    .line 73
    move-result v9

    .line 74
    invoke-interface {v7, v9}, LR3/L;->b(I)LR3/L;

    .line 75
    .line 76
    .line 77
    move-result-object v7

    .line 78
    iput-object v7, p0, Landroidx/media3/exoplayer/c;->P:LR3/L;

    .line 79
    .line 80
    new-instance v7, LI3/v0;

    .line 81
    .line 82
    iget-object v9, p0, Landroidx/media3/exoplayer/c;->P:LR3/L;

    .line 83
    .line 84
    invoke-direct {v7, v5, v9}, LI3/v0;-><init>(Ljava/util/ArrayList;LR3/L;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v7}, Lz3/M;->p()Z

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    iget v9, v7, LI3/v0;->h:I

    .line 92
    .line 93
    if-nez v5, :cond_2

    .line 94
    .line 95
    if-ge v1, v9, :cond_1

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_1
    new-instance v0, Lz3/u;

    .line 99
    .line 100
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 101
    .line 102
    .line 103
    throw v0

    .line 104
    :cond_2
    :goto_1
    const/4 v5, -0x1

    .line 105
    if-eqz p5, :cond_3

    .line 106
    .line 107
    iget-boolean v1, p0, Landroidx/media3/exoplayer/c;->I:Z

    .line 108
    .line 109
    invoke-virtual {v7, v1}, LI3/a;->a(Z)I

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    :goto_2
    move v10, v1

    .line 119
    goto :goto_3

    .line 120
    :cond_3
    if-ne v1, v5, :cond_4

    .line 121
    .line 122
    move v10, v2

    .line 123
    move-wide v2, v3

    .line 124
    goto :goto_3

    .line 125
    :cond_4
    move-wide/from16 v2, p3

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :goto_3
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 129
    .line 130
    invoke-virtual {p0, v7, v10, v2, v3}, Landroidx/media3/exoplayer/c;->A0(Lz3/M;IJ)Landroid/util/Pair;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    invoke-virtual {p0, v1, v7, v4}, Landroidx/media3/exoplayer/c;->z0(LI3/s0;Lz3/M;Landroid/util/Pair;)LI3/s0;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    iget v4, v1, LI3/s0;->e:I

    .line 139
    .line 140
    if-ne v4, v6, :cond_5

    .line 141
    .line 142
    move v4, v6

    .line 143
    goto :goto_5

    .line 144
    :cond_5
    invoke-virtual {v7}, Lz3/M;->p()Z

    .line 145
    .line 146
    .line 147
    move-result v7

    .line 148
    const/4 v11, 0x4

    .line 149
    if-eqz v7, :cond_6

    .line 150
    .line 151
    :goto_4
    move v4, v11

    .line 152
    goto :goto_5

    .line 153
    :cond_6
    if-ne v10, v5, :cond_7

    .line 154
    .line 155
    goto :goto_5

    .line 156
    :cond_7
    if-lt v10, v9, :cond_8

    .line 157
    .line 158
    goto :goto_4

    .line 159
    :cond_8
    const/4 v4, 0x2

    .line 160
    :goto_5
    invoke-static {v1, v4}, Landroidx/media3/exoplayer/c;->y0(LI3/s0;I)LI3/s0;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    invoke-static {v2, v3}, LC3/d0;->N(J)J

    .line 165
    .line 166
    .line 167
    move-result-wide v11

    .line 168
    iget-object v9, p0, Landroidx/media3/exoplayer/c;->P:LR3/L;

    .line 169
    .line 170
    iget-object v2, p0, Landroidx/media3/exoplayer/c;->l:Landroidx/media3/exoplayer/d;

    .line 171
    .line 172
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 173
    .line 174
    .line 175
    new-instance v7, Landroidx/media3/exoplayer/d$b;

    .line 176
    .line 177
    invoke-direct/range {v7 .. v12}, Landroidx/media3/exoplayer/d$b;-><init>(Ljava/util/ArrayList;LR3/L;IJ)V

    .line 178
    .line 179
    .line 180
    iget-object v2, v2, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 181
    .line 182
    const/16 v3, 0x11

    .line 183
    .line 184
    invoke-interface {v2, v3, v7}, LC3/t;->obtainMessage(ILjava/lang/Object;)LC3/S$a;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    invoke-virtual {v2}, LC3/S$a;->b()V

    .line 189
    .line 190
    .line 191
    iget-object v2, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 192
    .line 193
    iget-object v2, v2, LI3/s0;->b:LR3/v$b;

    .line 194
    .line 195
    iget-object v2, v2, LR3/v$b;->a:Ljava/lang/Object;

    .line 196
    .line 197
    iget-object v3, v1, LI3/s0;->b:LR3/v$b;

    .line 198
    .line 199
    iget-object v3, v3, LR3/v$b;->a:Ljava/lang/Object;

    .line 200
    .line 201
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v2

    .line 205
    if-nez v2, :cond_9

    .line 206
    .line 207
    iget-object v2, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 208
    .line 209
    iget-object v2, v2, LI3/s0;->a:Lz3/M;

    .line 210
    .line 211
    invoke-virtual {v2}, Lz3/M;->p()Z

    .line 212
    .line 213
    .line 214
    move-result v2

    .line 215
    if-nez v2, :cond_9

    .line 216
    .line 217
    move v3, v6

    .line 218
    goto :goto_6

    .line 219
    :cond_9
    move v3, v13

    .line 220
    :goto_6
    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/c;->u0(LI3/s0;)J

    .line 221
    .line 222
    .line 223
    move-result-wide v5

    .line 224
    const/4 v2, 0x0

    .line 225
    const/4 v4, 0x4

    .line 226
    const/4 v7, -0x1

    .line 227
    const/4 v8, 0x0

    .line 228
    move-object v0, p0

    .line 229
    invoke-virtual/range {v0 .. v8}, Landroidx/media3/exoplayer/c;->K0(LI3/s0;IZIJIZ)V

    .line 230
    .line 231
    .line 232
    return-void
.end method

.method public final G()V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final G0(Landroid/view/Surface;)V
    .locals 10

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->T:Landroid/view/Surface;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    if-eq v0, p1, :cond_0

    .line 7
    .line 8
    move v0, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-wide v4, p0, Landroidx/media3/exoplayer/c;->B:J

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-wide v4, v2

    .line 22
    :goto_1
    iget-object v6, p0, Landroidx/media3/exoplayer/c;->l:Landroidx/media3/exoplayer/d;

    .line 23
    .line 24
    iget-boolean v7, v6, Landroidx/media3/exoplayer/d;->m0:Z

    .line 25
    .line 26
    if-nez v7, :cond_3

    .line 27
    .line 28
    iget-object v7, v6, Landroidx/media3/exoplayer/d;->k:Landroid/os/Looper;

    .line 29
    .line 30
    invoke-virtual {v7}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 31
    .line 32
    .line 33
    move-result-object v7

    .line 34
    invoke-virtual {v7}, Ljava/lang/Thread;->isAlive()Z

    .line 35
    .line 36
    .line 37
    move-result v7

    .line 38
    if-nez v7, :cond_2

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_2
    new-instance v7, LC3/n;

    .line 42
    .line 43
    iget-object v8, v6, Landroidx/media3/exoplayer/d;->Q:LC3/Q;

    .line 44
    .line 45
    invoke-direct {v7, v8}, LC3/n;-><init>(LC3/Q;)V

    .line 46
    .line 47
    .line 48
    new-instance v8, Landroid/util/Pair;

    .line 49
    .line 50
    invoke-direct {v8, p1, v7}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object v6, v6, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 54
    .line 55
    const/16 v9, 0x1e

    .line 56
    .line 57
    invoke-interface {v6, v9, v8}, LC3/t;->obtainMessage(ILjava/lang/Object;)LC3/S$a;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    invoke-virtual {v6}, LC3/S$a;->b()V

    .line 62
    .line 63
    .line 64
    cmp-long v2, v4, v2

    .line 65
    .line 66
    if-eqz v2, :cond_3

    .line 67
    .line 68
    invoke-virtual {v7, v4, v5}, LC3/n;->c(J)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    :cond_3
    :goto_2
    if-eqz v0, :cond_4

    .line 73
    .line 74
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->T:Landroid/view/Surface;

    .line 75
    .line 76
    iget-object v2, p0, Landroidx/media3/exoplayer/c;->U:Landroid/view/Surface;

    .line 77
    .line 78
    if-ne v0, v2, :cond_4

    .line 79
    .line 80
    invoke-virtual {v2}, Landroid/view/Surface;->release()V

    .line 81
    .line 82
    .line 83
    const/4 v0, 0x0

    .line 84
    iput-object v0, p0, Landroidx/media3/exoplayer/c;->U:Landroid/view/Surface;

    .line 85
    .line 86
    :cond_4
    iput-object p1, p0, Landroidx/media3/exoplayer/c;->T:Landroid/view/Surface;

    .line 87
    .line 88
    if-nez v1, :cond_5

    .line 89
    .line 90
    new-instance p1, LI3/a0;

    .line 91
    .line 92
    const-string v0, "Detaching surface timed out."

    .line 93
    .line 94
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    new-instance v0, LI3/k;

    .line 98
    .line 99
    const/4 v1, 0x2

    .line 100
    const/16 v2, 0x3eb

    .line 101
    .line 102
    invoke-direct {v0, v1, p1, v2}, LI3/k;-><init>(ILjava/lang/Exception;I)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/c;->H0(LI3/k;)V

    .line 106
    .line 107
    .line 108
    :cond_5
    return-void
.end method

.method public final H()Lz3/P;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->i:LU3/v;

    .line 5
    .line 6
    invoke-virtual {v0}, LU3/v;->a()Lz3/P;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-boolean v1, p0, Landroidx/media3/exoplayer/c;->M:Z

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Lz3/P;->a()Lz3/P$b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->N:LUf/L;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Lz3/P$b;->f(Ljava/util/Set;)Lz3/P$b;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p0}, Lz3/P$b;->b()Lz3/P;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_0
    return-object v0
.end method

.method public final H0(LI3/k;)V
    .locals 11

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 2
    .line 3
    iget-object v1, v0, LI3/s0;->b:LR3/v$b;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LI3/s0;->c(LR3/v$b;)LI3/s0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-wide v1, v0, LI3/s0;->s:J

    .line 10
    .line 11
    iput-wide v1, v0, LI3/s0;->q:J

    .line 12
    .line 13
    const-wide/16 v1, 0x0

    .line 14
    .line 15
    iput-wide v1, v0, LI3/s0;->r:J

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/c;->y0(LI3/s0;I)LI3/s0;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0, p1}, LI3/s0;->f(LI3/k;)LI3/s0;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :cond_0
    move-object v3, v0

    .line 29
    iget p1, p0, Landroidx/media3/exoplayer/c;->J:I

    .line 30
    .line 31
    add-int/2addr p1, v1

    .line 32
    iput p1, p0, Landroidx/media3/exoplayer/c;->J:I

    .line 33
    .line 34
    iget-object p1, p0, Landroidx/media3/exoplayer/c;->l:Landroidx/media3/exoplayer/d;

    .line 35
    .line 36
    iget-object p1, p1, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 37
    .line 38
    const/4 v0, 0x6

    .line 39
    invoke-interface {p1, v0}, LC3/t;->obtainMessage(I)LC3/S$a;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, LC3/S$a;->b()V

    .line 44
    .line 45
    .line 46
    const/4 v6, 0x5

    .line 47
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    const/4 v4, 0x0

    .line 53
    const/4 v5, 0x0

    .line 54
    const/4 v9, -0x1

    .line 55
    const/4 v10, 0x0

    .line 56
    move-object v2, p0

    .line 57
    invoke-virtual/range {v2 .. v10}, Landroidx/media3/exoplayer/c;->K0(LI3/s0;IZIJIZ)V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public final I0()V
    .locals 14

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->Q:Lz3/F$a;

    .line 3
    .line 4
    sget v2, LC3/d0;->a:I

    .line 5
    .line 6
    iget-object v2, p0, Landroidx/media3/exoplayer/c;->f:Landroidx/media3/exoplayer/c;

    .line 7
    .line 8
    invoke-virtual {v2}, Landroidx/media3/exoplayer/c;->isPlayingAd()Z

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    invoke-virtual {v2}, Lz3/h;->k()Z

    .line 13
    .line 14
    .line 15
    move-result v4

    .line 16
    invoke-virtual {v2}, Lz3/h;->d()Z

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    invoke-virtual {v2}, Lz3/h;->B()Z

    .line 21
    .line 22
    .line 23
    move-result v6

    .line 24
    invoke-virtual {v2}, Lz3/h;->l0()Z

    .line 25
    .line 26
    .line 27
    move-result v7

    .line 28
    invoke-virtual {v2}, Lz3/h;->i()Z

    .line 29
    .line 30
    .line 31
    move-result v8

    .line 32
    invoke-virtual {v2}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v2}, Lz3/M;->p()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    new-instance v9, Lz3/F$a$a;

    .line 41
    .line 42
    invoke-direct {v9}, Lz3/F$a$a;-><init>()V

    .line 43
    .line 44
    .line 45
    iget-object v10, p0, Landroidx/media3/exoplayer/c;->c:Lz3/F$a;

    .line 46
    .line 47
    iget-object v10, v10, Lz3/F$a;->a:Lz3/q;

    .line 48
    .line 49
    iget-object v11, v9, Lz3/F$a$a;->a:Lz3/q$a;

    .line 50
    .line 51
    invoke-virtual {v11, v10}, Lz3/q$a;->b(Lz3/q;)V

    .line 52
    .line 53
    .line 54
    xor-int/lit8 v10, v3, 0x1

    .line 55
    .line 56
    const/4 v11, 0x4

    .line 57
    invoke-virtual {v9, v11, v10}, Lz3/F$a$a;->a(IZ)V

    .line 58
    .line 59
    .line 60
    const/4 v11, 0x0

    .line 61
    if-eqz v4, :cond_0

    .line 62
    .line 63
    if-nez v3, :cond_0

    .line 64
    .line 65
    move v12, v0

    .line 66
    goto :goto_0

    .line 67
    :cond_0
    move v12, v11

    .line 68
    :goto_0
    const/4 v13, 0x5

    .line 69
    invoke-virtual {v9, v13, v12}, Lz3/F$a$a;->a(IZ)V

    .line 70
    .line 71
    .line 72
    if-eqz v5, :cond_1

    .line 73
    .line 74
    if-nez v3, :cond_1

    .line 75
    .line 76
    move v12, v0

    .line 77
    goto :goto_1

    .line 78
    :cond_1
    move v12, v11

    .line 79
    :goto_1
    const/4 v13, 0x6

    .line 80
    invoke-virtual {v9, v13, v12}, Lz3/F$a$a;->a(IZ)V

    .line 81
    .line 82
    .line 83
    if-nez v2, :cond_3

    .line 84
    .line 85
    if-nez v5, :cond_2

    .line 86
    .line 87
    if-eqz v7, :cond_2

    .line 88
    .line 89
    if-eqz v4, :cond_3

    .line 90
    .line 91
    :cond_2
    if-nez v3, :cond_3

    .line 92
    .line 93
    move v5, v0

    .line 94
    goto :goto_2

    .line 95
    :cond_3
    move v5, v11

    .line 96
    :goto_2
    const/4 v12, 0x7

    .line 97
    invoke-virtual {v9, v12, v5}, Lz3/F$a$a;->a(IZ)V

    .line 98
    .line 99
    .line 100
    if-eqz v6, :cond_4

    .line 101
    .line 102
    if-nez v3, :cond_4

    .line 103
    .line 104
    move v5, v0

    .line 105
    goto :goto_3

    .line 106
    :cond_4
    move v5, v11

    .line 107
    :goto_3
    const/16 v12, 0x8

    .line 108
    .line 109
    invoke-virtual {v9, v12, v5}, Lz3/F$a$a;->a(IZ)V

    .line 110
    .line 111
    .line 112
    if-nez v2, :cond_6

    .line 113
    .line 114
    if-nez v6, :cond_5

    .line 115
    .line 116
    if-eqz v7, :cond_6

    .line 117
    .line 118
    if-eqz v8, :cond_6

    .line 119
    .line 120
    :cond_5
    if-nez v3, :cond_6

    .line 121
    .line 122
    move v2, v0

    .line 123
    goto :goto_4

    .line 124
    :cond_6
    move v2, v11

    .line 125
    :goto_4
    const/16 v5, 0x9

    .line 126
    .line 127
    invoke-virtual {v9, v5, v2}, Lz3/F$a$a;->a(IZ)V

    .line 128
    .line 129
    .line 130
    const/16 v2, 0xa

    .line 131
    .line 132
    invoke-virtual {v9, v2, v10}, Lz3/F$a$a;->a(IZ)V

    .line 133
    .line 134
    .line 135
    if-eqz v4, :cond_7

    .line 136
    .line 137
    if-nez v3, :cond_7

    .line 138
    .line 139
    move v2, v0

    .line 140
    goto :goto_5

    .line 141
    :cond_7
    move v2, v11

    .line 142
    :goto_5
    const/16 v5, 0xb

    .line 143
    .line 144
    invoke-virtual {v9, v5, v2}, Lz3/F$a$a;->a(IZ)V

    .line 145
    .line 146
    .line 147
    if-eqz v4, :cond_8

    .line 148
    .line 149
    if-nez v3, :cond_8

    .line 150
    .line 151
    goto :goto_6

    .line 152
    :cond_8
    move v0, v11

    .line 153
    :goto_6
    const/16 v2, 0xc

    .line 154
    .line 155
    invoke-virtual {v9, v2, v0}, Lz3/F$a$a;->a(IZ)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v9}, Lz3/F$a$a;->b()Lz3/F$a;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    iput-object v0, p0, Landroidx/media3/exoplayer/c;->Q:Lz3/F$a;

    .line 163
    .line 164
    invoke-virtual {v0, v1}, Lz3/F$a;->equals(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    if-nez v0, :cond_9

    .line 169
    .line 170
    new-instance v0, LI3/B;

    .line 171
    .line 172
    invoke-direct {v0, p0}, LI3/B;-><init>(Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 176
    .line 177
    const/16 v1, 0xd

    .line 178
    .line 179
    invoke-virtual {p0, v1, v0}, LC3/w;->c(ILC3/w$a;)V

    .line 180
    .line 181
    .line 182
    :cond_9
    return-void
.end method

.method public final J()I
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    return p0
.end method

.method public final J0(ZI)V
    .locals 13

    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/c;->M:Z

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move v0, v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 10
    .line 11
    iget v0, v0, LI3/s0;->n:I

    .line 12
    .line 13
    if-ne v0, v2, :cond_1

    .line 14
    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    move v0, v2

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 v0, 0x0

    .line 20
    :goto_0
    iget-object v3, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 21
    .line 22
    iget-boolean v4, v3, LI3/s0;->l:Z

    .line 23
    .line 24
    if-ne v4, p1, :cond_2

    .line 25
    .line 26
    iget v4, v3, LI3/s0;->n:I

    .line 27
    .line 28
    if-ne v4, v0, :cond_2

    .line 29
    .line 30
    iget v4, v3, LI3/s0;->m:I

    .line 31
    .line 32
    if-ne v4, p2, :cond_2

    .line 33
    .line 34
    return-void

    .line 35
    :cond_2
    iget v4, p0, Landroidx/media3/exoplayer/c;->J:I

    .line 36
    .line 37
    add-int/2addr v4, v2

    .line 38
    iput v4, p0, Landroidx/media3/exoplayer/c;->J:I

    .line 39
    .line 40
    iget-boolean v4, v3, LI3/s0;->p:Z

    .line 41
    .line 42
    if-eqz v4, :cond_3

    .line 43
    .line 44
    invoke-virtual {v3}, LI3/s0;->a()LI3/s0;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    :cond_3
    invoke-virtual {v3, p2, v0, p1}, LI3/s0;->e(IIZ)LI3/s0;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    shl-int/2addr v0, v1

    .line 53
    or-int/2addr p2, v0

    .line 54
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->l:Landroidx/media3/exoplayer/d;

    .line 55
    .line 56
    iget-object v0, v0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 57
    .line 58
    invoke-interface {v0, v2, p1, p2}, LC3/t;->obtainMessage(III)LC3/S$a;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, LC3/S$a;->b()V

    .line 63
    .line 64
    .line 65
    const/4 v8, 0x5

    .line 66
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    const/4 v6, 0x0

    .line 72
    const/4 v7, 0x0

    .line 73
    const/4 v11, -0x1

    .line 74
    const/4 v12, 0x0

    .line 75
    move-object v4, p0

    .line 76
    invoke-virtual/range {v4 .. v12}, Landroidx/media3/exoplayer/c;->K0(LI3/s0;IZIJIZ)V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public final K0(LI3/s0;IZIJIZ)V
    .locals 33

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, p4

    .line 1
    iget-object v3, v0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 2
    iput-object v1, v0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 3
    iget-object v4, v3, LI3/s0;->a:Lz3/M;

    iget-object v5, v1, LI3/s0;->a:Lz3/M;

    invoke-virtual {v4, v5}, Lz3/M;->equals(Ljava/lang/Object;)Z

    move-result v4

    .line 4
    iget-object v5, v3, LI3/s0;->a:Lz3/M;

    .line 5
    iget-object v6, v1, LI3/s0;->a:Lz3/M;

    .line 6
    invoke-virtual {v6}, Lz3/M;->p()Z

    move-result v7

    const/4 v8, -0x1

    .line 7
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const/4 v10, 0x1

    const-wide/16 v13, 0x0

    if-eqz v7, :cond_0

    .line 8
    invoke-virtual {v5}, Lz3/M;->p()Z

    move-result v7

    if-eqz v7, :cond_0

    .line 9
    new-instance v5, Landroid/util/Pair;

    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v5, v6, v9}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/16 v16, 0x3

    :goto_0
    const/16 v17, 0x2

    const/16 v18, 0x0

    goto/16 :goto_2

    .line 10
    :cond_0
    invoke-virtual {v6}, Lz3/M;->p()Z

    move-result v7

    const/16 v16, 0x3

    invoke-virtual {v5}, Lz3/M;->p()Z

    move-result v12

    if-eq v7, v12, :cond_1

    .line 11
    new-instance v5, Landroid/util/Pair;

    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-direct {v5, v6, v7}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    .line 12
    :cond_1
    iget-object v7, v3, LI3/s0;->b:LR3/v$b;

    iget-object v12, v7, LR3/v$b;->a:Ljava/lang/Object;

    const/16 v17, 0x2

    .line 13
    iget-object v11, v0, Landroidx/media3/exoplayer/c;->o:Lz3/M$b;

    invoke-virtual {v5, v12, v11}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    move-result-object v12

    iget v12, v12, Lz3/M$b;->c:I

    .line 14
    iget-object v8, v0, Lz3/h;->a:Lz3/M$d;

    invoke-virtual {v5, v12, v8, v13, v14}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    move-result-object v5

    .line 15
    iget-object v5, v5, Lz3/M$d;->a:Ljava/lang/Object;

    .line 16
    iget-object v12, v1, LI3/s0;->b:LR3/v$b;

    const/16 v18, 0x0

    iget-object v15, v12, LR3/v$b;->a:Ljava/lang/Object;

    .line 17
    invoke-virtual {v6, v15, v11}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    move-result-object v11

    iget v11, v11, Lz3/M$b;->c:I

    .line 18
    invoke-virtual {v6, v11, v8, v13, v14}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    move-result-object v6

    .line 19
    iget-object v6, v6, Lz3/M$d;->a:Ljava/lang/Object;

    .line 20
    invoke-virtual {v5, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5

    if-eqz p3, :cond_2

    if-nez v2, :cond_2

    move v5, v10

    goto :goto_1

    :cond_2
    if-eqz p3, :cond_3

    if-ne v2, v10, :cond_3

    move/from16 v5, v17

    goto :goto_1

    :cond_3
    if-nez v4, :cond_4

    move/from16 v5, v16

    .line 21
    :goto_1
    new-instance v6, Landroid/util/Pair;

    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-direct {v6, v7, v5}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v5, v6

    goto :goto_2

    .line 22
    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0

    :cond_5
    if-eqz p3, :cond_6

    if-nez v2, :cond_6

    .line 23
    iget-wide v5, v7, LR3/v$b;->d:J

    iget-wide v7, v12, LR3/v$b;->d:J

    cmp-long v5, v5, v7

    if-gez v5, :cond_6

    .line 24
    new-instance v5, Landroid/util/Pair;

    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-direct {v5, v6, v7}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_2

    :cond_6
    if-eqz p3, :cond_7

    if-ne v2, v10, :cond_7

    if-eqz p8, :cond_7

    .line 25
    new-instance v5, Landroid/util/Pair;

    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-direct {v5, v6, v7}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_2

    .line 26
    :cond_7
    new-instance v5, Landroid/util/Pair;

    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v5, v6, v9}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 27
    :goto_2
    iget-object v6, v5, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    .line 28
    iget-object v5, v5, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v5, Ljava/lang/Integer;

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-eqz v6, :cond_9

    .line 29
    iget-object v8, v1, LI3/s0;->a:Lz3/M;

    invoke-virtual {v8}, Lz3/M;->p()Z

    move-result v8

    if-nez v8, :cond_8

    .line 30
    iget-object v8, v1, LI3/s0;->a:Lz3/M;

    iget-object v9, v1, LI3/s0;->b:LR3/v$b;

    iget-object v9, v9, LR3/v$b;->a:Ljava/lang/Object;

    iget-object v11, v0, Landroidx/media3/exoplayer/c;->o:Lz3/M$b;

    .line 31
    invoke-virtual {v8, v9, v11}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    move-result-object v8

    iget v8, v8, Lz3/M$b;->c:I

    .line 32
    iget-object v9, v1, LI3/s0;->a:Lz3/M;

    iget-object v11, v0, Lz3/h;->a:Lz3/M$d;

    .line 33
    invoke-virtual {v9, v8, v11, v13, v14}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    move-result-object v8

    .line 34
    iget-object v8, v8, Lz3/M$d;->c:Lz3/w;

    goto :goto_3

    :cond_8
    const/4 v8, 0x0

    .line 35
    :goto_3
    sget-object v9, Lz3/y;->L:Lz3/y;

    iput-object v9, v0, Landroidx/media3/exoplayer/c;->n0:Lz3/y;

    goto :goto_4

    :cond_9
    const/4 v8, 0x0

    :goto_4
    if-nez v6, :cond_a

    .line 36
    iget-object v9, v3, LI3/s0;->j:Ljava/util/List;

    iget-object v11, v1, LI3/s0;->j:Ljava/util/List;

    .line 37
    invoke-interface {v9, v11}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_d

    .line 38
    :cond_a
    iget-object v9, v0, Landroidx/media3/exoplayer/c;->n0:Lz3/y;

    .line 39
    invoke-virtual {v9}, Lz3/y;->a()Lz3/y$a;

    move-result-object v9

    iget-object v11, v1, LI3/s0;->j:Ljava/util/List;

    move/from16 v12, v18

    .line 40
    :goto_5
    invoke-interface {v11}, Ljava/util/List;->size()I

    move-result v15

    if-ge v12, v15, :cond_c

    .line 41
    invoke-interface {v11, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lz3/z;

    move/from16 v7, v18

    .line 42
    :goto_6
    iget-object v10, v15, Lz3/z;->a:[Lz3/z$a;

    .line 43
    array-length v13, v10

    if-ge v7, v13, :cond_b

    .line 44
    aget-object v10, v10, v7

    .line 45
    invoke-interface {v10, v9}, Lz3/z$a;->a(Lz3/y$a;)V

    add-int/lit8 v7, v7, 0x1

    const-wide/16 v13, 0x0

    goto :goto_6

    :cond_b
    add-int/lit8 v12, v12, 0x1

    const/4 v10, 0x1

    const-wide/16 v13, 0x0

    goto :goto_5

    .line 46
    :cond_c
    new-instance v7, Lz3/y;

    invoke-direct {v7, v9}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 47
    iput-object v7, v0, Landroidx/media3/exoplayer/c;->n0:Lz3/y;

    .line 48
    :cond_d
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->q0()Lz3/y;

    move-result-object v7

    .line 49
    iget-object v9, v0, Landroidx/media3/exoplayer/c;->R:Lz3/y;

    invoke-virtual {v7, v9}, Lz3/y;->equals(Ljava/lang/Object;)Z

    move-result v9

    .line 50
    iput-object v7, v0, Landroidx/media3/exoplayer/c;->R:Lz3/y;

    .line 51
    iget-boolean v7, v3, LI3/s0;->l:Z

    iget-boolean v10, v1, LI3/s0;->l:Z

    if-eq v7, v10, :cond_e

    const/4 v7, 0x1

    goto :goto_7

    :cond_e
    move/from16 v7, v18

    .line 52
    :goto_7
    iget v10, v3, LI3/s0;->e:I

    iget v11, v1, LI3/s0;->e:I

    if-eq v10, v11, :cond_f

    const/4 v10, 0x1

    goto :goto_8

    :cond_f
    move/from16 v10, v18

    :goto_8
    if-nez v10, :cond_10

    if-eqz v7, :cond_11

    .line 53
    :cond_10
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->L0()V

    .line 54
    :cond_11
    iget-boolean v11, v3, LI3/s0;->g:Z

    iget-boolean v12, v1, LI3/s0;->g:Z

    if-eq v11, v12, :cond_12

    const/4 v11, 0x1

    goto :goto_9

    :cond_12
    move/from16 v11, v18

    :goto_9
    if-nez v4, :cond_13

    .line 55
    iget-object v4, v0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    new-instance v12, LI3/r;

    move/from16 v13, p2

    invoke-direct {v12, v1, v13}, LI3/r;-><init>(LI3/s0;I)V

    move/from16 v13, v18

    invoke-virtual {v4, v13, v12}, LC3/w;->c(ILC3/w$a;)V

    :cond_13
    if-eqz p3, :cond_1b

    .line 56
    new-instance v4, Lz3/M$b;

    invoke-direct {v4}, Lz3/M$b;-><init>()V

    .line 57
    iget-object v12, v3, LI3/s0;->a:Lz3/M;

    invoke-virtual {v12}, Lz3/M;->p()Z

    move-result v12

    if-nez v12, :cond_14

    .line 58
    iget-object v12, v3, LI3/s0;->b:LR3/v$b;

    iget-object v12, v12, LR3/v$b;->a:Ljava/lang/Object;

    .line 59
    iget-object v13, v3, LI3/s0;->a:Lz3/M;

    invoke-virtual {v13, v12, v4}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 60
    iget v13, v4, Lz3/M$b;->c:I

    .line 61
    iget-object v14, v3, LI3/s0;->a:Lz3/M;

    invoke-virtual {v14, v12}, Lz3/M;->b(Ljava/lang/Object;)I

    move-result v14

    .line 62
    iget-object v15, v3, LI3/s0;->a:Lz3/M;

    move/from16 v18, v6

    iget-object v6, v0, Lz3/h;->a:Lz3/M$d;

    move/from16 v19, v9

    move/from16 v20, v10

    const-wide/16 v9, 0x0

    .line 63
    invoke-virtual {v15, v13, v6, v9, v10}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    move-result-object v6

    .line 64
    iget-object v6, v6, Lz3/M$d;->a:Ljava/lang/Object;

    .line 65
    iget-object v9, v0, Lz3/h;->a:Lz3/M$d;

    iget-object v9, v9, Lz3/M$d;->c:Lz3/w;

    move-object/from16 v22, v6

    move-object/from16 v24, v9

    move-object/from16 v25, v12

    move/from16 v23, v13

    move/from16 v26, v14

    goto :goto_a

    :cond_14
    move/from16 v18, v6

    move/from16 v19, v9

    move/from16 v20, v10

    move/from16 v23, p7

    move/from16 v26, v23

    const/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    :goto_a
    if-nez v2, :cond_17

    .line 66
    iget-object v6, v3, LI3/s0;->b:LR3/v$b;

    invoke-virtual {v6}, LR3/v$b;->b()Z

    move-result v6

    if-eqz v6, :cond_15

    .line 67
    iget-object v6, v3, LI3/s0;->b:LR3/v$b;

    iget v9, v6, LR3/v$b;->b:I

    iget v6, v6, LR3/v$b;->c:I

    .line 68
    invoke-virtual {v4, v9, v6}, Lz3/M$b;->a(II)J

    move-result-wide v9

    .line 69
    invoke-static {v3}, Landroidx/media3/exoplayer/c;->x0(LI3/s0;)J

    move-result-wide v12

    goto :goto_d

    .line 70
    :cond_15
    iget-object v6, v3, LI3/s0;->b:LR3/v$b;

    iget v6, v6, LR3/v$b;->e:I

    const/4 v9, -0x1

    if-eq v6, v9, :cond_16

    .line 71
    iget-object v4, v0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    invoke-static {v4}, Landroidx/media3/exoplayer/c;->x0(LI3/s0;)J

    move-result-wide v9

    :goto_b
    move-wide v12, v9

    goto :goto_d

    .line 72
    :cond_16
    iget-wide v9, v4, Lz3/M$b;->e:J

    iget-wide v12, v4, Lz3/M$b;->d:J

    :goto_c
    add-long/2addr v9, v12

    goto :goto_b

    .line 73
    :cond_17
    iget-object v6, v3, LI3/s0;->b:LR3/v$b;

    invoke-virtual {v6}, LR3/v$b;->b()Z

    move-result v6

    if-eqz v6, :cond_18

    .line 74
    iget-wide v9, v3, LI3/s0;->s:J

    .line 75
    invoke-static {v3}, Landroidx/media3/exoplayer/c;->x0(LI3/s0;)J

    move-result-wide v12

    goto :goto_d

    .line 76
    :cond_18
    iget-wide v9, v4, Lz3/M$b;->e:J

    iget-wide v12, v3, LI3/s0;->s:J

    goto :goto_c

    .line 77
    :goto_d
    new-instance v21, Lz3/F$d;

    .line 78
    invoke-static {v9, v10}, LC3/d0;->e0(J)J

    move-result-wide v27

    .line 79
    invoke-static {v12, v13}, LC3/d0;->e0(J)J

    move-result-wide v29

    iget-object v4, v3, LI3/s0;->b:LR3/v$b;

    iget v6, v4, LR3/v$b;->b:I

    iget v4, v4, LR3/v$b;->c:I

    move/from16 v32, v4

    move/from16 v31, v6

    invoke-direct/range {v21 .. v32}, Lz3/F$d;-><init>(Ljava/lang/Object;ILz3/w;Ljava/lang/Object;IJJII)V

    move-object/from16 v4, v21

    .line 80
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->Z()I

    move-result v6

    .line 81
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->getCurrentPeriodIndex()I

    move-result v9

    .line 82
    iget-object v10, v0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    iget-object v10, v10, LI3/s0;->a:Lz3/M;

    invoke-virtual {v10}, Lz3/M;->p()Z

    move-result v10

    if-nez v10, :cond_19

    .line 83
    iget-object v9, v0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    iget-object v10, v9, LI3/s0;->b:LR3/v$b;

    iget-object v10, v10, LR3/v$b;->a:Ljava/lang/Object;

    .line 84
    iget-object v9, v9, LI3/s0;->a:Lz3/M;

    iget-object v12, v0, Landroidx/media3/exoplayer/c;->o:Lz3/M$b;

    invoke-virtual {v9, v10, v12}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 85
    iget-object v9, v0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    iget-object v9, v9, LI3/s0;->a:Lz3/M;

    invoke-virtual {v9, v10}, Lz3/M;->b(Ljava/lang/Object;)I

    move-result v9

    .line 86
    iget-object v12, v0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    iget-object v12, v12, LI3/s0;->a:Lz3/M;

    .line 87
    iget-object v13, v0, Lz3/h;->a:Lz3/M$d;

    const-wide/16 v14, 0x0

    invoke-virtual {v12, v6, v13, v14, v15}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    move-result-object v12

    .line 88
    iget-object v12, v12, Lz3/M$d;->a:Ljava/lang/Object;

    .line 89
    iget-object v13, v13, Lz3/M$d;->c:Lz3/w;

    move-object/from16 v25, v10

    move-object/from16 v22, v12

    move-object/from16 v24, v13

    :goto_e
    move/from16 v26, v9

    goto :goto_f

    :cond_19
    const/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    goto :goto_e

    .line 90
    :goto_f
    invoke-static/range {p5 .. p6}, LC3/d0;->e0(J)J

    move-result-wide v27

    .line 91
    new-instance v21, Lz3/F$d;

    .line 92
    iget-object v9, v0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    iget-object v9, v9, LI3/s0;->b:LR3/v$b;

    invoke-virtual {v9}, LR3/v$b;->b()Z

    move-result v9

    if-eqz v9, :cond_1a

    .line 93
    iget-object v9, v0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    invoke-static {v9}, Landroidx/media3/exoplayer/c;->x0(LI3/s0;)J

    move-result-wide v9

    invoke-static {v9, v10}, LC3/d0;->e0(J)J

    move-result-wide v9

    move-wide/from16 v29, v9

    goto :goto_10

    :cond_1a
    move-wide/from16 v29, v27

    .line 94
    :goto_10
    iget-object v9, v0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    iget-object v9, v9, LI3/s0;->b:LR3/v$b;

    iget v10, v9, LR3/v$b;->b:I

    iget v9, v9, LR3/v$b;->c:I

    move/from16 v23, v6

    move/from16 v32, v9

    move/from16 v31, v10

    invoke-direct/range {v21 .. v32}, Lz3/F$d;-><init>(Ljava/lang/Object;ILz3/w;Ljava/lang/Object;IJJII)V

    move-object/from16 v6, v21

    .line 95
    iget-object v9, v0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    new-instance v10, LI3/H;

    invoke-direct {v10, v4, v6, v2}, LI3/H;-><init>(Lz3/F$d;Lz3/F$d;I)V

    const/16 v2, 0xb

    invoke-virtual {v9, v2, v10}, LC3/w;->c(ILC3/w$a;)V

    goto :goto_11

    :cond_1b
    move/from16 v18, v6

    move/from16 v19, v9

    move/from16 v20, v10

    :goto_11
    if-eqz v18, :cond_1c

    .line 96
    iget-object v2, v0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    new-instance v4, LI3/I;

    invoke-direct {v4, v8, v5}, LI3/I;-><init>(Ljava/lang/Object;I)V

    const/4 v5, 0x1

    invoke-virtual {v2, v5, v4}, LC3/w;->c(ILC3/w$a;)V

    .line 97
    :cond_1c
    iget-object v2, v3, LI3/s0;->f:LI3/k;

    iget-object v4, v1, LI3/s0;->f:LI3/k;

    if-eq v2, v4, :cond_1d

    .line 98
    iget-object v2, v0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    new-instance v4, LG4/E;

    const/4 v5, 0x1

    invoke-direct {v4, v1, v5}, LG4/E;-><init>(Ljava/lang/Object;I)V

    const/16 v5, 0xa

    invoke-virtual {v2, v5, v4}, LC3/w;->c(ILC3/w$a;)V

    .line 99
    iget-object v2, v1, LI3/s0;->f:LI3/k;

    if-eqz v2, :cond_1d

    .line 100
    iget-object v2, v0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    new-instance v4, LI3/J;

    const/4 v6, 0x0

    invoke-direct {v4, v1, v6}, LI3/J;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v2, v5, v4}, LC3/w;->c(ILC3/w$a;)V

    .line 101
    :cond_1d
    iget-object v2, v3, LI3/s0;->i:LU3/w;

    iget-object v4, v1, LI3/s0;->i:LU3/w;

    if-eq v2, v4, :cond_1e

    .line 102
    iget-object v2, v0, Landroidx/media3/exoplayer/c;->i:LU3/v;

    iget-object v4, v4, LU3/w;->e:LU3/t$a;

    invoke-virtual {v2, v4}, LU3/v;->c(LU3/t$a;)V

    .line 103
    iget-object v2, v0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    new-instance v4, LI3/K;

    invoke-direct {v4, v1}, LI3/K;-><init>(Ljava/lang/Object;)V

    move/from16 v5, v17

    invoke-virtual {v2, v5, v4}, LC3/w;->c(ILC3/w$a;)V

    :cond_1e
    if-nez v19, :cond_1f

    .line 104
    iget-object v2, v0, Landroidx/media3/exoplayer/c;->R:Lz3/y;

    .line 105
    iget-object v4, v0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    new-instance v5, LG8/r;

    const/4 v6, 0x1

    invoke-direct {v5, v2, v6}, LG8/r;-><init>(Ljava/lang/Object;I)V

    const/16 v2, 0xe

    invoke-virtual {v4, v2, v5}, LC3/w;->c(ILC3/w$a;)V

    :cond_1f
    if-eqz v11, :cond_20

    .line 106
    iget-object v2, v0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    new-instance v4, LEa/m;

    const/4 v5, 0x2

    invoke-direct {v4, v1, v5}, LEa/m;-><init>(Ljava/lang/Object;I)V

    move/from16 v5, v16

    invoke-virtual {v2, v5, v4}, LC3/w;->c(ILC3/w$a;)V

    :cond_20
    if-nez v20, :cond_21

    if-eqz v7, :cond_22

    .line 107
    :cond_21
    iget-object v2, v0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    new-instance v4, LG8/s;

    const/4 v5, 0x1

    invoke-direct {v4, v1, v5}, LG8/s;-><init>(Ljava/lang/Object;I)V

    const/4 v9, -0x1

    invoke-virtual {v2, v9, v4}, LC3/w;->c(ILC3/w$a;)V

    :cond_22
    if-eqz v20, :cond_23

    .line 108
    iget-object v2, v0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    new-instance v4, LG8/t;

    const/4 v5, 0x2

    invoke-direct {v4, v1, v5}, LG8/t;-><init>(Ljava/lang/Object;I)V

    const/4 v5, 0x4

    invoke-virtual {v2, v5, v4}, LC3/w;->c(ILC3/w$a;)V

    :cond_23
    if-nez v7, :cond_24

    .line 109
    iget v2, v3, LI3/s0;->m:I

    iget v4, v1, LI3/s0;->m:I

    if-eq v2, v4, :cond_25

    .line 110
    :cond_24
    iget-object v2, v0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    new-instance v4, LI3/x;

    const/4 v5, 0x0

    invoke-direct {v4, v1, v5}, LI3/x;-><init>(Ljava/lang/Object;I)V

    const/4 v5, 0x5

    invoke-virtual {v2, v5, v4}, LC3/w;->c(ILC3/w$a;)V

    .line 111
    :cond_25
    iget v2, v3, LI3/s0;->n:I

    iget v4, v1, LI3/s0;->n:I

    if-eq v2, v4, :cond_26

    .line 112
    iget-object v2, v0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    new-instance v4, LA6/g;

    const/4 v5, 0x1

    invoke-direct {v4, v1, v5}, LA6/g;-><init>(Ljava/lang/Object;I)V

    const/4 v5, 0x6

    invoke-virtual {v2, v5, v4}, LC3/w;->c(ILC3/w$a;)V

    .line 113
    :cond_26
    invoke-virtual {v3}, LI3/s0;->m()Z

    move-result v2

    invoke-virtual {v1}, LI3/s0;->m()Z

    move-result v4

    if-eq v2, v4, :cond_27

    .line 114
    iget-object v2, v0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    new-instance v4, LI3/G;

    const/4 v5, 0x0

    invoke-direct {v4, v1, v5}, LI3/G;-><init>(Ljava/lang/Object;I)V

    const/4 v5, 0x7

    invoke-virtual {v2, v5, v4}, LC3/w;->c(ILC3/w$a;)V

    .line 115
    :cond_27
    iget-object v2, v3, LI3/s0;->o:Lz3/E;

    iget-object v4, v1, LI3/s0;->o:Lz3/E;

    invoke-virtual {v2, v4}, Lz3/E;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_28

    .line 116
    iget-object v2, v0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    new-instance v4, LA6/i;

    const/4 v5, 0x1

    invoke-direct {v4, v1, v5}, LA6/i;-><init>(Ljava/lang/Object;I)V

    const/16 v5, 0xc

    invoke-virtual {v2, v5, v4}, LC3/w;->c(ILC3/w$a;)V

    .line 117
    :cond_28
    invoke-virtual {v0}, Landroidx/media3/exoplayer/c;->I0()V

    .line 118
    iget-object v2, v0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    invoke-virtual {v2}, LC3/w;->b()V

    .line 119
    iget-boolean v2, v3, LI3/s0;->p:Z

    iget-boolean v1, v1, LI3/s0;->p:Z

    if-eq v2, v1, :cond_29

    .line 120
    iget-object v0, v0, Landroidx/media3/exoplayer/c;->n:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_12
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_29

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/ExoPlayer$a;

    .line 121
    invoke-interface {v1}, Landroidx/media3/exoplayer/ExoPlayer$a;->b()V

    goto :goto_12

    :cond_29
    return-void
.end method

.method public final L()Lz3/F$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->Q:Lz3/F$a;

    .line 5
    .line 6
    return-object p0
.end method

.method public final L0()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->getPlaybackState()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->A:LC3/n0;

    .line 6
    .line 7
    iget-object v2, p0, Landroidx/media3/exoplayer/c;->z:LC3/i0;

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    const/4 v4, 0x0

    .line 11
    if-eq v0, v3, :cond_3

    .line 12
    .line 13
    const/4 v5, 0x2

    .line 14
    if-eq v0, v5, :cond_1

    .line 15
    .line 16
    const/4 v5, 0x3

    .line 17
    if-eq v0, v5, :cond_1

    .line 18
    .line 19
    const/4 p0, 0x4

    .line 20
    if-ne v0, p0, :cond_0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 33
    .line 34
    iget-boolean v0, v0, LI3/s0;->p:Z

    .line 35
    .line 36
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->getPlayWhenReady()Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-eqz v5, :cond_2

    .line 41
    .line 42
    if-nez v0, :cond_2

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    move v3, v4

    .line 46
    :goto_0
    invoke-virtual {v2, v3}, LC3/i0;->b(Z)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->getPlayWhenReady()Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    invoke-virtual {v1, p0}, LC3/n0;->b(Z)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_3
    :goto_1
    invoke-virtual {v2, v4}, LC3/i0;->b(Z)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1, v4}, LC3/n0;->b(Z)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final M(Lz3/P;)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->i:LU3/v;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    instance-of v1, v0, LU3/n;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    goto :goto_2

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->H()Lz3/P;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget-boolean v2, p0, Landroidx/media3/exoplayer/c;->M:Z

    .line 19
    .line 20
    if-eqz v2, :cond_2

    .line 21
    .line 22
    iget-object v2, p1, Lz3/P;->I:LUf/L;

    .line 23
    .line 24
    iput-object v2, p0, Landroidx/media3/exoplayer/c;->N:LUf/L;

    .line 25
    .line 26
    iget-object v2, p0, Landroidx/media3/exoplayer/c;->O:LI3/z0;

    .line 27
    .line 28
    iget-object v2, v2, LI3/z0;->a:LUf/L;

    .line 29
    .line 30
    invoke-virtual {p1}, Lz3/P;->a()Lz3/P$b;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v2}, LUf/C;->r()LUf/z0;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    if-eqz v4, :cond_1

    .line 43
    .line 44
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    check-cast v4, Ljava/lang/Integer;

    .line 49
    .line 50
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    const/4 v5, 0x1

    .line 55
    invoke-virtual {v3, v4, v5}, Lz3/P$b;->h(IZ)Lz3/P$b;

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    invoke-virtual {v3}, Lz3/P$b;->b()Lz3/P;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    goto :goto_1

    .line 64
    :cond_2
    move-object v2, p1

    .line 65
    :goto_1
    invoke-virtual {v0}, LU3/v;->a()Lz3/P;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-virtual {v2, v3}, Lz3/P;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-nez v3, :cond_3

    .line 74
    .line 75
    invoke-virtual {v0, v2}, LU3/v;->g(Lz3/P;)V

    .line 76
    .line 77
    .line 78
    :cond_3
    invoke-virtual {v1, p1}, Lz3/P;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-nez v0, :cond_4

    .line 83
    .line 84
    new-instance v0, LI3/z;

    .line 85
    .line 86
    invoke-direct {v0, p1}, LI3/z;-><init>(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 90
    .line 91
    const/16 p1, 0x13

    .line 92
    .line 93
    invoke-virtual {p0, p1, v0}, LC3/w;->f(ILC3/w$a;)V

    .line 94
    .line 95
    .line 96
    :cond_4
    :goto_2
    return-void
.end method

.method public final M0()V
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->d:LC3/n;

    .line 2
    .line 3
    invoke-virtual {v0}, LC3/n;->b()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->t:Landroid/os/Looper;

    .line 11
    .line 12
    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    if-eq v0, v2, :cond_2

    .line 17
    .line 18
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    sget v2, LC3/d0;->a:I

    .line 35
    .line 36
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 37
    .line 38
    const-string v2, "Player is accessed on the wrong thread.\nCurrent thread: \'"

    .line 39
    .line 40
    const-string v3, "\'\nExpected thread: \'"

    .line 41
    .line 42
    const-string v4, "\'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread"

    .line 43
    .line 44
    invoke-static {v2, v0, v3, v1, v4}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget-boolean v1, p0, Landroidx/media3/exoplayer/c;->e0:Z

    .line 49
    .line 50
    if-nez v1, :cond_1

    .line 51
    .line 52
    iget-boolean v1, p0, Landroidx/media3/exoplayer/c;->f0:Z

    .line 53
    .line 54
    if-eqz v1, :cond_0

    .line 55
    .line 56
    const/4 v1, 0x0

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 61
    .line 62
    .line 63
    :goto_0
    invoke-static {v0, v1}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    const/4 v0, 0x1

    .line 67
    iput-boolean v0, p0, Landroidx/media3/exoplayer/c;->f0:Z

    .line 68
    .line 69
    return-void

    .line 70
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 71
    .line 72
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    throw p0

    .line 76
    :cond_2
    return-void
.end method

.method public final N()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-wide v0, p0, Landroidx/media3/exoplayer/c;->m0:J

    .line 5
    .line 6
    return-wide v0
.end method

.method public final O()Lz3/W;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->j0:Lz3/W;

    .line 5
    .line 6
    return-object p0
.end method

.method public final Q()Lz3/o;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->i0:Lz3/o;

    .line 5
    .line 6
    return-object p0
.end method

.method public final R(II)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final T(Ljava/util/List;IJ)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;IJ)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/c;->r0(Ljava/util/List;)Ljava/util/ArrayList;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 9
    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    move-object v0, p0

    .line 13
    move v2, p2

    .line 14
    move-wide v3, p3

    .line 15
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/exoplayer/c;->F0(Ljava/util/ArrayList;IJZ)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final U()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-wide v0, p0, Landroidx/media3/exoplayer/c;->l0:J

    .line 5
    .line 6
    return-wide v0
.end method

.method public final V(ILjava/util/List;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, Landroidx/media3/exoplayer/c;->r0(Ljava/util/List;)Ljava/util/ArrayList;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 9
    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x1

    .line 13
    if-ltz p1, :cond_0

    .line 14
    .line 15
    move v5, v4

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v5, v3

    .line 18
    :goto_0
    invoke-static {v5}, LF3/m;->n(Z)V

    .line 19
    .line 20
    .line 21
    iget-object v5, p0, Landroidx/media3/exoplayer/c;->p:Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    invoke-static {p1, v5}, Ljava/lang/Math;->min(II)I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    iget-object v5, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 32
    .line 33
    iget-object v5, v5, LI3/s0;->a:Lz3/M;

    .line 34
    .line 35
    invoke-virtual {v5}, Lz3/M;->p()Z

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    if-eqz v5, :cond_2

    .line 40
    .line 41
    iget v1, p0, Landroidx/media3/exoplayer/c;->p0:I

    .line 42
    .line 43
    const/4 v5, -0x1

    .line 44
    if-ne v1, v5, :cond_1

    .line 45
    .line 46
    move v5, v4

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    move v5, v3

    .line 49
    :goto_1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 50
    .line 51
    .line 52
    move-object v1, v2

    .line 53
    const/4 v2, -0x1

    .line 54
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    move-object v0, p0

    .line 60
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/exoplayer/c;->F0(Ljava/util/ArrayList;IJZ)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_2
    iget-object v3, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 65
    .line 66
    invoke-virtual {p0, v3, v1, v2}, Landroidx/media3/exoplayer/c;->p0(LI3/s0;ILjava/util/ArrayList;)LI3/s0;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    const/4 v7, -0x1

    .line 71
    const/4 v8, 0x0

    .line 72
    const/4 v2, 0x0

    .line 73
    const/4 v3, 0x0

    .line 74
    const/4 v4, 0x5

    .line 75
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    move-object v0, p0

    .line 81
    invoke-virtual/range {v0 .. v8}, Landroidx/media3/exoplayer/c;->K0(LI3/s0;IZIJIZ)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public final X()Lz3/y;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->S:Lz3/y;

    .line 5
    .line 6
    return-object p0
.end method

.method public final Y(Lz3/F$c;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, LC3/w;->a(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final Z()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/c;->v0(LI3/s0;)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    const/4 v0, -0x1

    .line 11
    if-ne p0, v0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    :cond_0
    return p0
.end method

.method public final a()LI3/k;
    .locals 0

    .line 2
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 3
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    iget-object p0, p0, LI3/s0;->f:LI3/k;

    return-object p0
.end method

.method public final bridge synthetic a()Lz3/D;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->a()LI3/k;

    move-result-object p0

    return-object p0
.end method

.method public final b(Lz3/E;)V
    .locals 10

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 5
    .line 6
    iget-object v0, v0, LI3/s0;->o:Lz3/E;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lz3/E;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, LI3/s0;->g(Lz3/E;)LI3/s0;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iget v0, p0, Landroidx/media3/exoplayer/c;->J:I

    .line 22
    .line 23
    add-int/lit8 v0, v0, 0x1

    .line 24
    .line 25
    iput v0, p0, Landroidx/media3/exoplayer/c;->J:I

    .line 26
    .line 27
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->l:Landroidx/media3/exoplayer/d;

    .line 28
    .line 29
    iget-object v0, v0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 30
    .line 31
    const/4 v1, 0x4

    .line 32
    invoke-interface {v0, v1, p1}, LC3/t;->obtainMessage(ILjava/lang/Object;)LC3/S$a;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, LC3/S$a;->b()V

    .line 37
    .line 38
    .line 39
    const/4 v5, 0x5

    .line 40
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    const/4 v3, 0x0

    .line 46
    const/4 v4, 0x0

    .line 47
    const/4 v8, -0x1

    .line 48
    const/4 v9, 0x0

    .line 49
    move-object v1, p0

    .line 50
    invoke-virtual/range {v1 .. v9}, Landroidx/media3/exoplayer/c;->K0(LI3/s0;IZIJIZ)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final b0(III)V
    .locals 10

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    const/4 v3, 0x1

    .line 5
    if-ltz p1, :cond_0

    .line 6
    .line 7
    if-gt p1, p2, :cond_0

    .line 8
    .line 9
    if-ltz p3, :cond_0

    .line 10
    .line 11
    move v4, v3

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v4, 0x0

    .line 14
    :goto_0
    invoke-static {v4}, LF3/m;->n(Z)V

    .line 15
    .line 16
    .line 17
    iget-object v4, p0, Landroidx/media3/exoplayer/c;->p:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    invoke-static {p2, v5}, Ljava/lang/Math;->min(II)I

    .line 24
    .line 25
    .line 26
    move-result v7

    .line 27
    sub-int v1, v7, p1

    .line 28
    .line 29
    sub-int v1, v5, v1

    .line 30
    .line 31
    invoke-static {p3, v1}, Ljava/lang/Math;->min(II)I

    .line 32
    .line 33
    .line 34
    move-result v8

    .line 35
    if-ge p1, v5, :cond_2

    .line 36
    .line 37
    if-eq p1, v7, :cond_2

    .line 38
    .line 39
    if-ne p1, v8, :cond_1

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    iget v2, p0, Landroidx/media3/exoplayer/c;->J:I

    .line 47
    .line 48
    add-int/2addr v2, v3

    .line 49
    iput v2, p0, Landroidx/media3/exoplayer/c;->J:I

    .line 50
    .line 51
    invoke-static {p1, v7, v8, v4}, LC3/d0;->M(IIILjava/util/ArrayList;)V

    .line 52
    .line 53
    .line 54
    iget-object v2, p0, Landroidx/media3/exoplayer/c;->P:LR3/L;

    .line 55
    .line 56
    invoke-interface {v2}, LR3/L;->a()LR3/L;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    iput-object v2, p0, Landroidx/media3/exoplayer/c;->P:LR3/L;

    .line 61
    .line 62
    new-instance v2, LI3/v0;

    .line 63
    .line 64
    iget-object v3, p0, Landroidx/media3/exoplayer/c;->P:LR3/L;

    .line 65
    .line 66
    invoke-direct {v2, v4, v3}, LI3/v0;-><init>(Ljava/util/ArrayList;LR3/L;)V

    .line 67
    .line 68
    .line 69
    iget-object v9, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 70
    .line 71
    invoke-virtual {p0, v9}, Landroidx/media3/exoplayer/c;->v0(LI3/s0;)I

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    iget-object v4, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 76
    .line 77
    invoke-virtual {p0, v4}, Landroidx/media3/exoplayer/c;->t0(LI3/s0;)J

    .line 78
    .line 79
    .line 80
    move-result-wide v4

    .line 81
    move-object v0, p0

    .line 82
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/exoplayer/c;->w0(Lz3/M;LI3/v0;IJ)Landroid/util/Pair;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {p0, v9, v2, v1}, Landroidx/media3/exoplayer/c;->z0(LI3/s0;Lz3/M;Landroid/util/Pair;)LI3/s0;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    iget-object v2, p0, Landroidx/media3/exoplayer/c;->P:LR3/L;

    .line 91
    .line 92
    iget-object v3, p0, Landroidx/media3/exoplayer/c;->l:Landroidx/media3/exoplayer/d;

    .line 93
    .line 94
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    new-instance v4, Landroidx/media3/exoplayer/d$c;

    .line 98
    .line 99
    invoke-direct {v4, p1, v7, v8, v2}, Landroidx/media3/exoplayer/d$c;-><init>(IIILR3/L;)V

    .line 100
    .line 101
    .line 102
    iget-object v2, v3, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 103
    .line 104
    const/16 v3, 0x13

    .line 105
    .line 106
    invoke-interface {v2, v3, v4}, LC3/t;->obtainMessage(ILjava/lang/Object;)LC3/S$a;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-virtual {v2}, LC3/S$a;->b()V

    .line 111
    .line 112
    .line 113
    const/4 v4, 0x5

    .line 114
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    const/4 v2, 0x0

    .line 120
    const/4 v3, 0x0

    .line 121
    const/4 v7, -0x1

    .line 122
    const/4 v8, 0x0

    .line 123
    move-object v0, p0

    .line 124
    invoke-virtual/range {v0 .. v8}, Landroidx/media3/exoplayer/c;->K0(LI3/s0;IZIJIZ)V

    .line 125
    .line 126
    .line 127
    :cond_2
    :goto_1
    return-void
.end method

.method public final d0()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    return p0
.end method

.method public final e0(I)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final f0(LJ4/i4$g;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->D0()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/c;->G0(Landroid/view/Surface;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v1, v1}, Landroidx/media3/exoplayer/c;->B0(II)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->D0()V

    .line 22
    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    iput-boolean v2, p0, Landroidx/media3/exoplayer/c;->W:Z

    .line 26
    .line 27
    iput-object p1, p0, Landroidx/media3/exoplayer/c;->V:LJ4/i4$g;

    .line 28
    .line 29
    iget-object v2, p0, Landroidx/media3/exoplayer/c;->w:Landroidx/media3/exoplayer/c$b;

    .line 30
    .line 31
    iput-object v2, p1, LJ4/i4$g;->c:Landroid/view/SurfaceHolder$Callback;

    .line 32
    .line 33
    iget-object v2, p1, LJ4/i4$g;->a:Landroid/view/Surface;

    .line 34
    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    invoke-virtual {v2}, Landroid/view/Surface;->isValid()Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    invoke-virtual {p0, v2}, Landroidx/media3/exoplayer/c;->G0(Landroid/view/Surface;)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p1, LJ4/i4$g;->b:Landroid/graphics/Rect;

    .line 47
    .line 48
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    invoke-virtual {p0, v0, p1}, Landroidx/media3/exoplayer/c;->B0(II)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_1
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/c;->G0(Landroid/view/Surface;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v1, v1}, Landroidx/media3/exoplayer/c;->B0(II)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final getApplicationLooper()Landroid/os/Looper;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->t:Landroid/os/Looper;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getAudioAttributes()Lz3/f;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->Z:Lz3/f;

    .line 5
    .line 6
    return-object p0
.end method

.method public final getBufferedPosition()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->isPlayingAd()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 11
    .line 12
    iget-object v1, v0, LI3/s0;->k:LR3/v$b;

    .line 13
    .line 14
    iget-object v0, v0, LI3/s0;->b:LR3/v$b;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, LR3/v$b;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 23
    .line 24
    iget-wide v0, p0, LI3/s0;->q:J

    .line 25
    .line 26
    invoke-static {v0, v1}, LC3/d0;->e0(J)J

    .line 27
    .line 28
    .line 29
    move-result-wide v0

    .line 30
    return-wide v0

    .line 31
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->getDuration()J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    return-wide v0

    .line 36
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->getContentBufferedPosition()J

    .line 37
    .line 38
    .line 39
    move-result-wide v0

    .line 40
    return-wide v0
.end method

.method public final getContentBufferedPosition()J
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 5
    .line 6
    iget-object v0, v0, LI3/s0;->a:Lz3/M;

    .line 7
    .line 8
    invoke-virtual {v0}, Lz3/M;->p()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-wide v0, p0, Landroidx/media3/exoplayer/c;->q0:J

    .line 15
    .line 16
    return-wide v0

    .line 17
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 18
    .line 19
    iget-object v1, v0, LI3/s0;->k:LR3/v$b;

    .line 20
    .line 21
    iget-wide v1, v1, LR3/v$b;->d:J

    .line 22
    .line 23
    iget-object v3, v0, LI3/s0;->b:LR3/v$b;

    .line 24
    .line 25
    iget-wide v3, v3, LR3/v$b;->d:J

    .line 26
    .line 27
    cmp-long v1, v1, v3

    .line 28
    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    iget-object v0, v0, LI3/s0;->a:Lz3/M;

    .line 32
    .line 33
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->Z()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    iget-object p0, p0, Lz3/h;->a:Lz3/M$d;

    .line 38
    .line 39
    const-wide/16 v2, 0x0

    .line 40
    .line 41
    invoke-virtual {v0, v1, p0, v2, v3}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    iget-wide v0, p0, Lz3/M$d;->n:J

    .line 46
    .line 47
    invoke-static {v0, v1}, LC3/d0;->e0(J)J

    .line 48
    .line 49
    .line 50
    move-result-wide v0

    .line 51
    return-wide v0

    .line 52
    :cond_1
    iget-wide v0, v0, LI3/s0;->q:J

    .line 53
    .line 54
    iget-object v2, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 55
    .line 56
    iget-object v2, v2, LI3/s0;->k:LR3/v$b;

    .line 57
    .line 58
    invoke-virtual {v2}, LR3/v$b;->b()Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_3

    .line 63
    .line 64
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 65
    .line 66
    iget-object v1, v0, LI3/s0;->a:Lz3/M;

    .line 67
    .line 68
    iget-object v0, v0, LI3/s0;->k:LR3/v$b;

    .line 69
    .line 70
    iget-object v0, v0, LR3/v$b;->a:Ljava/lang/Object;

    .line 71
    .line 72
    iget-object v2, p0, Landroidx/media3/exoplayer/c;->o:Lz3/M$b;

    .line 73
    .line 74
    invoke-virtual {v1, v0, v2}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 79
    .line 80
    iget-object v1, v1, LI3/s0;->k:LR3/v$b;

    .line 81
    .line 82
    iget v1, v1, LR3/v$b;->b:I

    .line 83
    .line 84
    invoke-virtual {v0, v1}, Lz3/M$b;->d(I)J

    .line 85
    .line 86
    .line 87
    move-result-wide v1

    .line 88
    const-wide/high16 v3, -0x8000000000000000L

    .line 89
    .line 90
    cmp-long v3, v1, v3

    .line 91
    .line 92
    if-nez v3, :cond_2

    .line 93
    .line 94
    iget-wide v0, v0, Lz3/M$b;->d:J

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_2
    move-wide v0, v1

    .line 98
    :cond_3
    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 99
    .line 100
    iget-object v3, v2, LI3/s0;->a:Lz3/M;

    .line 101
    .line 102
    iget-object v2, v2, LI3/s0;->k:LR3/v$b;

    .line 103
    .line 104
    iget-object v2, v2, LR3/v$b;->a:Ljava/lang/Object;

    .line 105
    .line 106
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->o:Lz3/M$b;

    .line 107
    .line 108
    invoke-virtual {v3, v2, p0}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 109
    .line 110
    .line 111
    iget-wide v2, p0, Lz3/M$b;->e:J

    .line 112
    .line 113
    add-long/2addr v0, v2

    .line 114
    invoke-static {v0, v1}, LC3/d0;->e0(J)J

    .line 115
    .line 116
    .line 117
    move-result-wide v0

    .line 118
    return-wide v0
.end method

.method public final getContentPosition()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/c;->t0(LI3/s0;)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    return-wide v0
.end method

.method public final getCurrentAdGroupIndex()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->isPlayingAd()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 11
    .line 12
    iget-object p0, p0, LI3/s0;->b:LR3/v$b;

    .line 13
    .line 14
    iget p0, p0, LR3/v$b;->b:I

    .line 15
    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, -0x1

    .line 18
    return p0
.end method

.method public final getCurrentAdIndexInAdGroup()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->isPlayingAd()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 11
    .line 12
    iget-object p0, p0, LI3/s0;->b:LR3/v$b;

    .line 13
    .line 14
    iget p0, p0, LR3/v$b;->c:I

    .line 15
    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, -0x1

    .line 18
    return p0
.end method

.method public final getCurrentPeriodIndex()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 5
    .line 6
    iget-object v0, v0, LI3/s0;->a:Lz3/M;

    .line 7
    .line 8
    invoke-virtual {v0}, Lz3/M;->p()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget p0, p0, Landroidx/media3/exoplayer/c;->p0:I

    .line 15
    .line 16
    const/4 v0, -0x1

    .line 17
    if-ne p0, v0, :cond_0

    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    :cond_0
    return p0

    .line 21
    :cond_1
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 22
    .line 23
    iget-object v0, p0, LI3/s0;->a:Lz3/M;

    .line 24
    .line 25
    iget-object p0, p0, LI3/s0;->b:LR3/v$b;

    .line 26
    .line 27
    iget-object p0, p0, LR3/v$b;->a:Ljava/lang/Object;

    .line 28
    .line 29
    invoke-virtual {v0, p0}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    return p0
.end method

.method public final getCurrentPosition()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/c;->u0(LI3/s0;)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    invoke-static {v0, v1}, LC3/d0;->e0(J)J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    return-wide v0
.end method

.method public final getCurrentTimeline()Lz3/M;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 5
    .line 6
    iget-object p0, p0, LI3/s0;->a:Lz3/M;

    .line 7
    .line 8
    return-object p0
.end method

.method public final getDuration()J
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->isPlayingAd()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 11
    .line 12
    iget-object v1, v0, LI3/s0;->b:LR3/v$b;

    .line 13
    .line 14
    iget-object v0, v0, LI3/s0;->a:Lz3/M;

    .line 15
    .line 16
    iget-object v2, v1, LR3/v$b;->a:Ljava/lang/Object;

    .line 17
    .line 18
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->o:Lz3/M$b;

    .line 19
    .line 20
    invoke-virtual {v0, v2, p0}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 21
    .line 22
    .line 23
    iget v0, v1, LR3/v$b;->b:I

    .line 24
    .line 25
    iget v1, v1, LR3/v$b;->c:I

    .line 26
    .line 27
    invoke-virtual {p0, v0, v1}, Lz3/M$b;->a(II)J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    invoke-static {v0, v1}, LC3/d0;->e0(J)J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    return-wide v0

    .line 36
    :cond_0
    invoke-virtual {p0}, Lz3/h;->getContentDuration()J

    .line 37
    .line 38
    .line 39
    move-result-wide v0

    .line 40
    return-wide v0
.end method

.method public final getPlayWhenReady()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 5
    .line 6
    iget-boolean p0, p0, LI3/s0;->l:Z

    .line 7
    .line 8
    return p0
.end method

.method public final getPlaybackParameters()Lz3/E;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 5
    .line 6
    iget-object p0, p0, LI3/s0;->o:Lz3/E;

    .line 7
    .line 8
    return-object p0
.end method

.method public final getPlaybackState()I
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 5
    .line 6
    iget p0, p0, LI3/s0;->e:I

    .line 7
    .line 8
    return p0
.end method

.method public final getPlaybackSuppressionReason()I
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 5
    .line 6
    iget p0, p0, LI3/s0;->n:I

    .line 7
    .line 8
    return p0
.end method

.method public final getRepeatMode()I
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget p0, p0, Landroidx/media3/exoplayer/c;->H:I

    .line 5
    .line 6
    return p0
.end method

.method public final getShuffleModeEnabled()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-boolean p0, p0, Landroidx/media3/exoplayer/c;->I:Z

    .line 5
    .line 6
    return p0
.end method

.method public final getTotalBufferedDuration()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 5
    .line 6
    iget-wide v0, p0, LI3/s0;->r:J

    .line 7
    .line 8
    invoke-static {v0, v1}, LC3/d0;->e0(J)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    return-wide v0
.end method

.method public final getVolume()F
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget p0, p0, Landroidx/media3/exoplayer/c;->a0:F

    .line 5
    .line 6
    return p0
.end method

.method public final i0()Lz3/y;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->R:Lz3/y;

    .line 5
    .line 6
    return-object p0
.end method

.method public final isLoading()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 5
    .line 6
    iget-boolean p0, p0, LI3/s0;->g:Z

    .line 7
    .line 8
    return p0
.end method

.method public final isPlayingAd()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 5
    .line 6
    iget-object p0, p0, LI3/s0;->b:LR3/v$b;

    .line 7
    .line 8
    invoke-virtual {p0}, LR3/v$b;->b()Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public final isScrubbingModeEnabled()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-boolean p0, p0, Landroidx/media3/exoplayer/c;->M:Z

    .line 5
    .line 6
    return p0
.end method

.method public final j0(Ljava/util/List;)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/c;->r0(Ljava/util/List;)Ljava/util/ArrayList;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 9
    .line 10
    .line 11
    const/4 v2, -0x1

    .line 12
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    const/4 v5, 0x1

    .line 18
    move-object v0, p0

    .line 19
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/exoplayer/c;->F0(Ljava/util/ArrayList;IJZ)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final k0()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-wide v0, p0, Landroidx/media3/exoplayer/c;->k0:J

    .line 5
    .line 6
    return-wide v0
.end method

.method public final m(Lz3/F$c;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LC3/w;->e(Lz3/F$c;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final m0(IIJZ)V
    .locals 11

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    const/4 v2, -0x1

    .line 5
    if-ne p1, v2, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    const/4 v2, 0x1

    .line 9
    if-ltz p1, :cond_1

    .line 10
    .line 11
    move v3, v2

    .line 12
    goto :goto_0

    .line 13
    :cond_1
    const/4 v3, 0x0

    .line 14
    :goto_0
    invoke-static {v3}, LF3/m;->n(Z)V

    .line 15
    .line 16
    .line 17
    iget-object v3, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 18
    .line 19
    iget-object v3, v3, LI3/s0;->a:Lz3/M;

    .line 20
    .line 21
    invoke-virtual {v3}, Lz3/M;->p()Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-nez v4, :cond_2

    .line 26
    .line 27
    invoke-virtual {v3}, Lz3/M;->o()I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-lt p1, v4, :cond_2

    .line 32
    .line 33
    :goto_1
    return-void

    .line 34
    :cond_2
    iget-object v4, p0, Landroidx/media3/exoplayer/c;->s:LJ3/a;

    .line 35
    .line 36
    invoke-interface {v4}, LJ3/a;->e()V

    .line 37
    .line 38
    .line 39
    iget v4, p0, Landroidx/media3/exoplayer/c;->J:I

    .line 40
    .line 41
    add-int/2addr v4, v2

    .line 42
    iput v4, p0, Landroidx/media3/exoplayer/c;->J:I

    .line 43
    .line 44
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->isPlayingAd()Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_3

    .line 49
    .line 50
    const-string v1, "seekTo ignored because an ad is playing"

    .line 51
    .line 52
    invoke-static {v1}, LC3/x;->g(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    new-instance v1, Landroidx/media3/exoplayer/d$e;

    .line 56
    .line 57
    iget-object v3, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 58
    .line 59
    invoke-direct {v1, v3}, Landroidx/media3/exoplayer/d$e;-><init>(LI3/s0;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/d$e;->a(I)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->k:LI3/v;

    .line 66
    .line 67
    iget-object v0, v0, LI3/v;->b:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v0, Landroidx/media3/exoplayer/c;

    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    new-instance v2, LI3/A;

    .line 75
    .line 76
    const/4 v3, 0x0

    .line 77
    invoke-direct {v2, v0, v3, v1}, LI3/A;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    iget-object v0, v0, Landroidx/media3/exoplayer/c;->j:LC3/t;

    .line 81
    .line 82
    invoke-interface {v0, v2}, LC3/t;->post(Ljava/lang/Runnable;)Z

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_3
    iget-object v4, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 87
    .line 88
    iget v5, v4, LI3/s0;->e:I

    .line 89
    .line 90
    const/4 v6, 0x3

    .line 91
    if-eq v5, v6, :cond_4

    .line 92
    .line 93
    const/4 v7, 0x4

    .line 94
    if-ne v5, v7, :cond_5

    .line 95
    .line 96
    invoke-virtual {v3}, Lz3/M;->p()Z

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    if-nez v5, :cond_5

    .line 101
    .line 102
    :cond_4
    iget-object v4, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 103
    .line 104
    const/4 v5, 0x2

    .line 105
    invoke-virtual {v4, v5}, LI3/s0;->h(I)LI3/s0;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    :cond_5
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->Z()I

    .line 110
    .line 111
    .line 112
    move-result v7

    .line 113
    invoke-virtual {p0, v3, p1, p3, p4}, Landroidx/media3/exoplayer/c;->A0(Lz3/M;IJ)Landroid/util/Pair;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    invoke-virtual {p0, v4, v3, v5}, Landroidx/media3/exoplayer/c;->z0(LI3/s0;Lz3/M;Landroid/util/Pair;)LI3/s0;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    invoke-static {p3, p4}, LC3/d0;->N(J)J

    .line 122
    .line 123
    .line 124
    move-result-wide v8

    .line 125
    iget-object v5, p0, Landroidx/media3/exoplayer/c;->l:Landroidx/media3/exoplayer/d;

    .line 126
    .line 127
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    .line 129
    .line 130
    new-instance v10, Landroidx/media3/exoplayer/d$g;

    .line 131
    .line 132
    invoke-direct {v10, v3, p1, v8, v9}, Landroidx/media3/exoplayer/d$g;-><init>(Lz3/M;IJ)V

    .line 133
    .line 134
    .line 135
    iget-object v1, v5, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 136
    .line 137
    invoke-interface {v1, v6, v10}, LC3/t;->obtainMessage(ILjava/lang/Object;)LC3/S$a;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    invoke-virtual {v1}, LC3/S$a;->b()V

    .line 142
    .line 143
    .line 144
    const/16 v1, 0xb

    .line 145
    .line 146
    if-ne p2, v1, :cond_6

    .line 147
    .line 148
    const/4 v2, 0x7

    .line 149
    :cond_6
    invoke-virtual {p0, v4}, Landroidx/media3/exoplayer/c;->u0(LI3/s0;)J

    .line 150
    .line 151
    .line 152
    move-result-wide v5

    .line 153
    move-object v1, v4

    .line 154
    move v4, v2

    .line 155
    const/4 v2, 0x0

    .line 156
    const/4 v3, 0x1

    .line 157
    move-object v0, p0

    .line 158
    move/from16 v8, p5

    .line 159
    .line 160
    invoke-virtual/range {v0 .. v8}, Landroidx/media3/exoplayer/c;->K0(LI3/s0;IZIJIZ)V

    .line 161
    .line 162
    .line 163
    return-void
.end method

.method public final o(IZ)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final p()V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final p0(LI3/s0;ILjava/util/ArrayList;)LI3/s0;
    .locals 9

    .line 1
    iget-object v1, p1, LI3/s0;->a:Lz3/M;

    .line 2
    .line 3
    iget v0, p0, Landroidx/media3/exoplayer/c;->J:I

    .line 4
    .line 5
    add-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    iput v0, p0, Landroidx/media3/exoplayer/c;->J:I

    .line 8
    .line 9
    new-instance v6, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    const/4 v8, 0x0

    .line 15
    move v0, v8

    .line 16
    :goto_0
    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    iget-object v3, p0, Landroidx/media3/exoplayer/c;->p:Ljava/util/ArrayList;

    .line 21
    .line 22
    if-ge v0, v2, :cond_0

    .line 23
    .line 24
    new-instance v2, Landroidx/media3/exoplayer/h$c;

    .line 25
    .line 26
    invoke-virtual {p3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    check-cast v4, LR3/v;

    .line 31
    .line 32
    iget-boolean v5, p0, Landroidx/media3/exoplayer/c;->q:Z

    .line 33
    .line 34
    invoke-direct {v2, v4, v5}, Landroidx/media3/exoplayer/h$c;-><init>(LR3/v;Z)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    add-int v4, v0, p2

    .line 41
    .line 42
    new-instance v5, Landroidx/media3/exoplayer/c$d;

    .line 43
    .line 44
    iget-object v7, v2, Landroidx/media3/exoplayer/h$c;->b:Ljava/lang/Object;

    .line 45
    .line 46
    iget-object v2, v2, Landroidx/media3/exoplayer/h$c;->a:LR3/s;

    .line 47
    .line 48
    invoke-direct {v5, v7, v2}, Landroidx/media3/exoplayer/c$d;-><init>(Ljava/lang/Object;LR3/s;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v3, v4, v5}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    add-int/lit8 v0, v0, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    iget-object p3, p0, Landroidx/media3/exoplayer/c;->P:LR3/L;

    .line 58
    .line 59
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    invoke-interface {p3, p2, v0}, LR3/L;->cloneAndInsert(II)LR3/L$a;

    .line 64
    .line 65
    .line 66
    move-result-object p3

    .line 67
    iput-object p3, p0, Landroidx/media3/exoplayer/c;->P:LR3/L;

    .line 68
    .line 69
    new-instance v2, LI3/v0;

    .line 70
    .line 71
    iget-object p3, p0, Landroidx/media3/exoplayer/c;->P:LR3/L;

    .line 72
    .line 73
    invoke-direct {v2, v3, p3}, LI3/v0;-><init>(Ljava/util/ArrayList;LR3/L;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/c;->v0(LI3/s0;)I

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/c;->t0(LI3/s0;)J

    .line 81
    .line 82
    .line 83
    move-result-wide v4

    .line 84
    move-object v0, p0

    .line 85
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/exoplayer/c;->w0(Lz3/M;LI3/v0;IJ)Landroid/util/Pair;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-virtual {v0, p1, v2, p0}, Landroidx/media3/exoplayer/c;->z0(LI3/s0;Lz3/M;Landroid/util/Pair;)LI3/s0;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    iget-object v4, v0, Landroidx/media3/exoplayer/c;->P:LR3/L;

    .line 94
    .line 95
    iget-object p1, v0, Landroidx/media3/exoplayer/c;->l:Landroidx/media3/exoplayer/d;

    .line 96
    .line 97
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    new-instance v2, Landroidx/media3/exoplayer/d$b;

    .line 101
    .line 102
    const/4 v5, -0x1

    .line 103
    move-object v3, v6

    .line 104
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    invoke-direct/range {v2 .. v7}, Landroidx/media3/exoplayer/d$b;-><init>(Ljava/util/ArrayList;LR3/L;IJ)V

    .line 110
    .line 111
    .line 112
    iget-object p1, p1, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 113
    .line 114
    const/16 p3, 0x12

    .line 115
    .line 116
    invoke-interface {p1, p3, p2, v8, v2}, LC3/t;->obtainMessage(IIILjava/lang/Object;)LC3/S$a;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {p1}, LC3/S$a;->b()V

    .line 121
    .line 122
    .line 123
    return-object p0
.end method

.method public final prepare()V
    .locals 12

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 5
    .line 6
    iget v1, v0, LI3/s0;->e:I

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    if-eq v1, v2, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, LI3/s0;->f(LI3/k;)LI3/s0;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, v0, LI3/s0;->a:Lz3/M;

    .line 18
    .line 19
    invoke-virtual {v1}, Lz3/M;->p()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    const/4 v1, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v1, 0x2

    .line 28
    :goto_0
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/c;->y0(LI3/s0;I)LI3/s0;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    iget v0, p0, Landroidx/media3/exoplayer/c;->J:I

    .line 33
    .line 34
    add-int/2addr v0, v2

    .line 35
    iput v0, p0, Landroidx/media3/exoplayer/c;->J:I

    .line 36
    .line 37
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->l:Landroidx/media3/exoplayer/d;

    .line 38
    .line 39
    iget-object v0, v0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 40
    .line 41
    const/16 v1, 0x1d

    .line 42
    .line 43
    invoke-interface {v0, v1}, LC3/t;->obtainMessage(I)LC3/S$a;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, LC3/S$a;->b()V

    .line 48
    .line 49
    .line 50
    const/4 v7, 0x5

    .line 51
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    const/4 v5, 0x1

    .line 57
    const/4 v6, 0x0

    .line 58
    const/4 v10, -0x1

    .line 59
    const/4 v11, 0x0

    .line 60
    move-object v3, p0

    .line 61
    invoke-virtual/range {v3 .. v11}, Landroidx/media3/exoplayer/c;->K0(LI3/s0;IZIJIZ)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public final q(I)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final q0()Lz3/y;
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->getCurrentTimeline()Lz3/M;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lz3/M;->p()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->n0:Lz3/y;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->Z()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const-wide/16 v2, 0x0

    .line 19
    .line 20
    iget-object v4, p0, Lz3/h;->a:Lz3/M$d;

    .line 21
    .line 22
    invoke-virtual {v0, v1, v4, v2, v3}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v0, v0, Lz3/M$d;->c:Lz3/w;

    .line 27
    .line 28
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->n0:Lz3/y;

    .line 29
    .line 30
    invoke-virtual {p0}, Lz3/y;->a()Lz3/y$a;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    iget-object v0, v0, Lz3/w;->d:Lz3/y;

    .line 35
    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    goto/16 :goto_0

    .line 39
    .line 40
    :cond_1
    iget-object v1, v0, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 41
    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    iput-object v1, p0, Lz3/y$a;->a:Ljava/lang/CharSequence;

    .line 45
    .line 46
    :cond_2
    iget-object v1, v0, Lz3/y;->b:Ljava/lang/CharSequence;

    .line 47
    .line 48
    if-eqz v1, :cond_3

    .line 49
    .line 50
    iput-object v1, p0, Lz3/y$a;->b:Ljava/lang/CharSequence;

    .line 51
    .line 52
    :cond_3
    iget-object v1, v0, Lz3/y;->c:Ljava/lang/CharSequence;

    .line 53
    .line 54
    if-eqz v1, :cond_4

    .line 55
    .line 56
    iput-object v1, p0, Lz3/y$a;->c:Ljava/lang/CharSequence;

    .line 57
    .line 58
    :cond_4
    iget-object v1, v0, Lz3/y;->d:Ljava/lang/CharSequence;

    .line 59
    .line 60
    if-eqz v1, :cond_5

    .line 61
    .line 62
    iput-object v1, p0, Lz3/y$a;->d:Ljava/lang/CharSequence;

    .line 63
    .line 64
    :cond_5
    iget-object v1, v0, Lz3/y;->e:Ljava/lang/CharSequence;

    .line 65
    .line 66
    if-eqz v1, :cond_6

    .line 67
    .line 68
    iput-object v1, p0, Lz3/y$a;->e:Ljava/lang/CharSequence;

    .line 69
    .line 70
    :cond_6
    iget-object v1, v0, Lz3/y;->f:Ljava/lang/CharSequence;

    .line 71
    .line 72
    if-eqz v1, :cond_7

    .line 73
    .line 74
    iput-object v1, p0, Lz3/y$a;->f:Ljava/lang/CharSequence;

    .line 75
    .line 76
    :cond_7
    iget-object v1, v0, Lz3/y;->g:Ljava/lang/CharSequence;

    .line 77
    .line 78
    if-eqz v1, :cond_8

    .line 79
    .line 80
    iput-object v1, p0, Lz3/y$a;->g:Ljava/lang/CharSequence;

    .line 81
    .line 82
    :cond_8
    iget-object v1, v0, Lz3/y;->h:Ljava/lang/Long;

    .line 83
    .line 84
    if-eqz v1, :cond_9

    .line 85
    .line 86
    invoke-virtual {p0, v1}, Lz3/y$a;->c(Ljava/lang/Long;)V

    .line 87
    .line 88
    .line 89
    :cond_9
    iget-object v1, v0, Lz3/y;->i:Lz3/G;

    .line 90
    .line 91
    if-eqz v1, :cond_a

    .line 92
    .line 93
    iput-object v1, p0, Lz3/y$a;->i:Lz3/G;

    .line 94
    .line 95
    :cond_a
    iget-object v1, v0, Lz3/y;->j:Lz3/G;

    .line 96
    .line 97
    if-eqz v1, :cond_b

    .line 98
    .line 99
    iput-object v1, p0, Lz3/y$a;->j:Lz3/G;

    .line 100
    .line 101
    :cond_b
    iget-object v1, v0, Lz3/y;->k:[B

    .line 102
    .line 103
    iget-object v2, v0, Lz3/y;->n:Landroid/net/Uri;

    .line 104
    .line 105
    if-nez v2, :cond_c

    .line 106
    .line 107
    if-eqz v1, :cond_d

    .line 108
    .line 109
    :cond_c
    iput-object v2, p0, Lz3/y$a;->n:Landroid/net/Uri;

    .line 110
    .line 111
    iget-object v2, v0, Lz3/y;->m:Ljava/lang/Integer;

    .line 112
    .line 113
    invoke-virtual {p0, v1, v2}, Lz3/y$a;->b([BLjava/lang/Integer;)V

    .line 114
    .line 115
    .line 116
    iget-object v1, v0, Lz3/y;->l:Lz3/j;

    .line 117
    .line 118
    iput-object v1, p0, Lz3/y$a;->l:Lz3/j;

    .line 119
    .line 120
    :cond_d
    iget-object v1, v0, Lz3/y;->o:Ljava/lang/Integer;

    .line 121
    .line 122
    if-eqz v1, :cond_e

    .line 123
    .line 124
    iput-object v1, p0, Lz3/y$a;->o:Ljava/lang/Integer;

    .line 125
    .line 126
    :cond_e
    iget-object v1, v0, Lz3/y;->p:Ljava/lang/Integer;

    .line 127
    .line 128
    if-eqz v1, :cond_f

    .line 129
    .line 130
    iput-object v1, p0, Lz3/y$a;->p:Ljava/lang/Integer;

    .line 131
    .line 132
    :cond_f
    iget-object v1, v0, Lz3/y;->q:Ljava/lang/Integer;

    .line 133
    .line 134
    if-eqz v1, :cond_10

    .line 135
    .line 136
    iput-object v1, p0, Lz3/y$a;->q:Ljava/lang/Integer;

    .line 137
    .line 138
    :cond_10
    iget-object v1, v0, Lz3/y;->r:Ljava/lang/Boolean;

    .line 139
    .line 140
    if-eqz v1, :cond_11

    .line 141
    .line 142
    iput-object v1, p0, Lz3/y$a;->r:Ljava/lang/Boolean;

    .line 143
    .line 144
    :cond_11
    iget-object v1, v0, Lz3/y;->s:Ljava/lang/Boolean;

    .line 145
    .line 146
    if-eqz v1, :cond_12

    .line 147
    .line 148
    iput-object v1, p0, Lz3/y$a;->s:Ljava/lang/Boolean;

    .line 149
    .line 150
    :cond_12
    iget-object v1, v0, Lz3/y;->t:Ljava/lang/Integer;

    .line 151
    .line 152
    if-eqz v1, :cond_13

    .line 153
    .line 154
    iput-object v1, p0, Lz3/y$a;->t:Ljava/lang/Integer;

    .line 155
    .line 156
    :cond_13
    iget-object v1, v0, Lz3/y;->u:Ljava/lang/Integer;

    .line 157
    .line 158
    if-eqz v1, :cond_14

    .line 159
    .line 160
    iput-object v1, p0, Lz3/y$a;->t:Ljava/lang/Integer;

    .line 161
    .line 162
    :cond_14
    iget-object v1, v0, Lz3/y;->v:Ljava/lang/Integer;

    .line 163
    .line 164
    if-eqz v1, :cond_15

    .line 165
    .line 166
    iput-object v1, p0, Lz3/y$a;->u:Ljava/lang/Integer;

    .line 167
    .line 168
    :cond_15
    iget-object v1, v0, Lz3/y;->w:Ljava/lang/Integer;

    .line 169
    .line 170
    if-eqz v1, :cond_16

    .line 171
    .line 172
    iput-object v1, p0, Lz3/y$a;->v:Ljava/lang/Integer;

    .line 173
    .line 174
    :cond_16
    iget-object v1, v0, Lz3/y;->x:Ljava/lang/Integer;

    .line 175
    .line 176
    if-eqz v1, :cond_17

    .line 177
    .line 178
    iput-object v1, p0, Lz3/y$a;->w:Ljava/lang/Integer;

    .line 179
    .line 180
    :cond_17
    iget-object v1, v0, Lz3/y;->y:Ljava/lang/Integer;

    .line 181
    .line 182
    if-eqz v1, :cond_18

    .line 183
    .line 184
    iput-object v1, p0, Lz3/y$a;->x:Ljava/lang/Integer;

    .line 185
    .line 186
    :cond_18
    iget-object v1, v0, Lz3/y;->z:Ljava/lang/Integer;

    .line 187
    .line 188
    if-eqz v1, :cond_19

    .line 189
    .line 190
    iput-object v1, p0, Lz3/y$a;->y:Ljava/lang/Integer;

    .line 191
    .line 192
    :cond_19
    iget-object v1, v0, Lz3/y;->A:Ljava/lang/CharSequence;

    .line 193
    .line 194
    if-eqz v1, :cond_1a

    .line 195
    .line 196
    iput-object v1, p0, Lz3/y$a;->z:Ljava/lang/CharSequence;

    .line 197
    .line 198
    :cond_1a
    iget-object v1, v0, Lz3/y;->B:Ljava/lang/CharSequence;

    .line 199
    .line 200
    if-eqz v1, :cond_1b

    .line 201
    .line 202
    iput-object v1, p0, Lz3/y$a;->A:Ljava/lang/CharSequence;

    .line 203
    .line 204
    :cond_1b
    iget-object v1, v0, Lz3/y;->C:Ljava/lang/CharSequence;

    .line 205
    .line 206
    if-eqz v1, :cond_1c

    .line 207
    .line 208
    iput-object v1, p0, Lz3/y$a;->B:Ljava/lang/CharSequence;

    .line 209
    .line 210
    :cond_1c
    iget-object v1, v0, Lz3/y;->D:Ljava/lang/Integer;

    .line 211
    .line 212
    if-eqz v1, :cond_1d

    .line 213
    .line 214
    iput-object v1, p0, Lz3/y$a;->C:Ljava/lang/Integer;

    .line 215
    .line 216
    :cond_1d
    iget-object v1, v0, Lz3/y;->E:Ljava/lang/Integer;

    .line 217
    .line 218
    if-eqz v1, :cond_1e

    .line 219
    .line 220
    iput-object v1, p0, Lz3/y$a;->D:Ljava/lang/Integer;

    .line 221
    .line 222
    :cond_1e
    iget-object v1, v0, Lz3/y;->F:Ljava/lang/CharSequence;

    .line 223
    .line 224
    if-eqz v1, :cond_1f

    .line 225
    .line 226
    iput-object v1, p0, Lz3/y$a;->E:Ljava/lang/CharSequence;

    .line 227
    .line 228
    :cond_1f
    iget-object v1, v0, Lz3/y;->G:Ljava/lang/CharSequence;

    .line 229
    .line 230
    if-eqz v1, :cond_20

    .line 231
    .line 232
    iput-object v1, p0, Lz3/y$a;->F:Ljava/lang/CharSequence;

    .line 233
    .line 234
    :cond_20
    iget-object v1, v0, Lz3/y;->H:Ljava/lang/CharSequence;

    .line 235
    .line 236
    if-eqz v1, :cond_21

    .line 237
    .line 238
    iput-object v1, p0, Lz3/y$a;->G:Ljava/lang/CharSequence;

    .line 239
    .line 240
    :cond_21
    iget-object v1, v0, Lz3/y;->I:Ljava/lang/Integer;

    .line 241
    .line 242
    if-eqz v1, :cond_22

    .line 243
    .line 244
    iput-object v1, p0, Lz3/y$a;->H:Ljava/lang/Integer;

    .line 245
    .line 246
    :cond_22
    iget-object v1, v0, Lz3/y;->J:Landroid/os/Bundle;

    .line 247
    .line 248
    if-eqz v1, :cond_23

    .line 249
    .line 250
    iput-object v1, p0, Lz3/y$a;->I:Landroid/os/Bundle;

    .line 251
    .line 252
    :cond_23
    iget-object v0, v0, Lz3/y;->K:LUf/E;

    .line 253
    .line 254
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 255
    .line 256
    .line 257
    move-result v1

    .line 258
    if-nez v1, :cond_24

    .line 259
    .line 260
    invoke-static {v0}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    iput-object v0, p0, Lz3/y$a;->J:LUf/E;

    .line 265
    .line 266
    :cond_24
    :goto_0
    new-instance v0, Lz3/y;

    .line 267
    .line 268
    invoke-direct {v0, p0}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 269
    .line 270
    .line 271
    return-object v0
.end method

.method public final r0(Ljava/util/List;)Ljava/util/ArrayList;
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_0

    .line 12
    .line 13
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lz3/w;

    .line 18
    .line 19
    iget-object v3, p0, Landroidx/media3/exoplayer/c;->r:LR3/v$a;

    .line 20
    .line 21
    invoke-interface {v3, v2}, LR3/v$a;->b(Lz3/w;)LR3/v;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-object v0
.end method

.method public final release()V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 3
    .line 4
    const-string v2, "Release "

    .line 5
    .line 6
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, " [AndroidXMedia3/1.10.1] ["

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    sget-object v2, LC3/d0;->e:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, "] ["

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    sget-object v2, Lz3/x;->a:Ljava/util/HashSet;

    .line 36
    .line 37
    const-class v2, Lz3/x;

    .line 38
    .line 39
    monitor-enter v2

    .line 40
    :try_start_0
    sget-object v3, Lz3/x;->b:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    monitor-exit v2

    .line 43
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v2, "]"

    .line 47
    .line 48
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-static {v1}, LC3/x;->f(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 59
    .line 60
    .line 61
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->y:LA3/c;

    .line 62
    .line 63
    invoke-virtual {v1}, LA3/c;->a()V

    .line 64
    .line 65
    .line 66
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->z:LC3/i0;

    .line 67
    .line 68
    const/4 v2, 0x0

    .line 69
    invoke-virtual {v1, v2}, LC3/i0;->b(Z)V

    .line 70
    .line 71
    .line 72
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->A:LC3/n0;

    .line 73
    .line 74
    invoke-virtual {v1, v2}, LC3/n0;->b(Z)V

    .line 75
    .line 76
    .line 77
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->E:Landroidx/media3/exoplayer/c$e;

    .line 78
    .line 79
    if-eqz v1, :cond_1

    .line 80
    .line 81
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 82
    .line 83
    const/16 v3, 0x22

    .line 84
    .line 85
    if-lt v2, v3, :cond_1

    .line 86
    .line 87
    iget-object v2, v1, Landroidx/media3/exoplayer/c$e;->a:Ljava/lang/ref/WeakReference;

    .line 88
    .line 89
    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    check-cast v2, Landroid/content/Context;

    .line 94
    .line 95
    if-nez v2, :cond_0

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_0
    iget-object v1, v1, Landroidx/media3/exoplayer/c$e;->b:LI3/S;

    .line 99
    .line 100
    invoke-static {v2, v1}, LI3/Q;->a(Landroid/content/Context;LI3/S;)V

    .line 101
    .line 102
    .line 103
    :cond_1
    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->D:LC3/O;

    .line 104
    .line 105
    iget-object v2, v1, LC3/O;->f:LC3/t;

    .line 106
    .line 107
    invoke-interface {v2}, LC3/t;->b()V

    .line 108
    .line 109
    .line 110
    iget-object v2, v1, LC3/O;->b:LC3/N;

    .line 111
    .line 112
    iget-object v1, v1, LC3/O;->a:Landroidx/media3/exoplayer/c;

    .line 113
    .line 114
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/c;->m(Lz3/F$c;)V

    .line 115
    .line 116
    .line 117
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->l:Landroidx/media3/exoplayer/d;

    .line 118
    .line 119
    iget-boolean v2, v1, Landroidx/media3/exoplayer/d;->m0:Z

    .line 120
    .line 121
    if-nez v2, :cond_3

    .line 122
    .line 123
    iget-object v2, v1, Landroidx/media3/exoplayer/d;->k:Landroid/os/Looper;

    .line 124
    .line 125
    invoke-virtual {v2}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    invoke-virtual {v2}, Ljava/lang/Thread;->isAlive()Z

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    if-nez v2, :cond_2

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_2
    iput-boolean v0, v1, Landroidx/media3/exoplayer/d;->m0:Z

    .line 137
    .line 138
    new-instance v2, LC3/n;

    .line 139
    .line 140
    iget-object v3, v1, Landroidx/media3/exoplayer/d;->Q:LC3/Q;

    .line 141
    .line 142
    invoke-direct {v2, v3}, LC3/n;-><init>(LC3/Q;)V

    .line 143
    .line 144
    .line 145
    iget-object v3, v1, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 146
    .line 147
    const/4 v4, 0x7

    .line 148
    invoke-interface {v3, v4, v2}, LC3/t;->obtainMessage(ILjava/lang/Object;)LC3/S$a;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    invoke-virtual {v3}, LC3/S$a;->b()V

    .line 153
    .line 154
    .line 155
    iget-wide v3, v1, Landroidx/media3/exoplayer/d;->X:J

    .line 156
    .line 157
    invoke-virtual {v2, v3, v4}, LC3/n;->c(J)Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    goto :goto_2

    .line 162
    :cond_3
    :goto_1
    move v1, v0

    .line 163
    :goto_2
    if-nez v1, :cond_4

    .line 164
    .line 165
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 166
    .line 167
    new-instance v2, LH6/d;

    .line 168
    .line 169
    invoke-direct {v2, v0}, LH6/d;-><init>(I)V

    .line 170
    .line 171
    .line 172
    const/16 v3, 0xa

    .line 173
    .line 174
    invoke-virtual {v1, v3, v2}, LC3/w;->f(ILC3/w$a;)V

    .line 175
    .line 176
    .line 177
    :cond_4
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 178
    .line 179
    invoke-virtual {v1}, LC3/w;->d()V

    .line 180
    .line 181
    .line 182
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->j:LC3/t;

    .line 183
    .line 184
    invoke-interface {v1}, LC3/t;->b()V

    .line 185
    .line 186
    .line 187
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->u:LV3/d;

    .line 188
    .line 189
    iget-object v2, p0, Landroidx/media3/exoplayer/c;->s:LJ3/a;

    .line 190
    .line 191
    invoke-interface {v1, v2}, LV3/d;->b(LV3/d$a;)V

    .line 192
    .line 193
    .line 194
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 195
    .line 196
    iget-boolean v2, v1, LI3/s0;->p:Z

    .line 197
    .line 198
    if-eqz v2, :cond_5

    .line 199
    .line 200
    invoke-virtual {v1}, LI3/s0;->a()LI3/s0;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    iput-object v1, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 205
    .line 206
    :cond_5
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 207
    .line 208
    invoke-static {v1, v0}, Landroidx/media3/exoplayer/c;->y0(LI3/s0;I)LI3/s0;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    iput-object v1, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 213
    .line 214
    iget-object v2, v1, LI3/s0;->b:LR3/v$b;

    .line 215
    .line 216
    invoke-virtual {v1, v2}, LI3/s0;->c(LR3/v$b;)LI3/s0;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    iput-object v1, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 221
    .line 222
    iget-wide v2, v1, LI3/s0;->s:J

    .line 223
    .line 224
    iput-wide v2, v1, LI3/s0;->q:J

    .line 225
    .line 226
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 227
    .line 228
    const-wide/16 v2, 0x0

    .line 229
    .line 230
    iput-wide v2, v1, LI3/s0;->r:J

    .line 231
    .line 232
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->s:LJ3/a;

    .line 233
    .line 234
    invoke-interface {v1}, LJ3/a;->release()V

    .line 235
    .line 236
    .line 237
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->D0()V

    .line 238
    .line 239
    .line 240
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->U:Landroid/view/Surface;

    .line 241
    .line 242
    const/4 v2, 0x0

    .line 243
    if-eqz v1, :cond_6

    .line 244
    .line 245
    invoke-virtual {v1}, Landroid/view/Surface;->release()V

    .line 246
    .line 247
    .line 248
    iput-object v2, p0, Landroidx/media3/exoplayer/c;->U:Landroid/view/Surface;

    .line 249
    .line 250
    :cond_6
    sget-object v1, LB3/c;->d:LB3/c;

    .line 251
    .line 252
    iput-object v1, p0, Landroidx/media3/exoplayer/c;->d0:LB3/c;

    .line 253
    .line 254
    iput-boolean v0, p0, Landroidx/media3/exoplayer/c;->h0:Z

    .line 255
    .line 256
    return-void

    .line 257
    :catchall_0
    move-exception p0

    .line 258
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 259
    throw p0
.end method

.method public final s(IILjava/util/List;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    const/4 v4, 0x0

    .line 5
    const/4 v5, 0x1

    .line 6
    if-ltz p1, :cond_0

    .line 7
    .line 8
    if-lt p2, p1, :cond_0

    .line 9
    .line 10
    move v6, v5

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v6, v4

    .line 13
    :goto_0
    invoke-static {v6}, LF3/m;->n(Z)V

    .line 14
    .line 15
    .line 16
    iget-object v6, p0, Landroidx/media3/exoplayer/c;->p:Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 19
    .line 20
    .line 21
    move-result v7

    .line 22
    if-le p1, v7, :cond_1

    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    invoke-static {p2, v7}, Ljava/lang/Math;->min(II)I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    sub-int v7, v2, p1

    .line 30
    .line 31
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 32
    .line 33
    .line 34
    move-result v8

    .line 35
    if-eq v7, v8, :cond_2

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_2
    move v7, p1

    .line 39
    :goto_1
    if-ge v7, v2, :cond_6

    .line 40
    .line 41
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v8

    .line 45
    check-cast v8, Landroidx/media3/exoplayer/c$d;

    .line 46
    .line 47
    iget-object v8, v8, Landroidx/media3/exoplayer/c$d;->b:LR3/s;

    .line 48
    .line 49
    sub-int v9, v7, p1

    .line 50
    .line 51
    invoke-interface {p3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v9

    .line 55
    check-cast v9, Lz3/w;

    .line 56
    .line 57
    iget-object v8, v8, LR3/V;->k:LR3/v;

    .line 58
    .line 59
    invoke-interface {v8, v9}, LR3/v;->g(Lz3/w;)Z

    .line 60
    .line 61
    .line 62
    move-result v8

    .line 63
    if-nez v8, :cond_5

    .line 64
    .line 65
    :goto_2
    invoke-virtual {p0, p3}, Landroidx/media3/exoplayer/c;->r0(Ljava/util/List;)Ljava/util/ArrayList;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    iget-object v3, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 70
    .line 71
    iget-object v3, v3, LI3/s0;->a:Lz3/M;

    .line 72
    .line 73
    invoke-virtual {v3}, Lz3/M;->p()Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-eqz v3, :cond_4

    .line 78
    .line 79
    iget v2, p0, Landroidx/media3/exoplayer/c;->p0:I

    .line 80
    .line 81
    const/4 v3, -0x1

    .line 82
    if-ne v2, v3, :cond_3

    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_3
    move v5, v4

    .line 86
    :goto_3
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 87
    .line 88
    .line 89
    const/4 v2, -0x1

    .line 90
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    move-object v0, p0

    .line 96
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/exoplayer/c;->F0(Ljava/util/ArrayList;IJZ)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_4
    iget-object v3, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 101
    .line 102
    invoke-virtual {p0, v3, v2, v1}, Landroidx/media3/exoplayer/c;->p0(LI3/s0;ILjava/util/ArrayList;)LI3/s0;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-virtual {p0, v1, p1, v2}, Landroidx/media3/exoplayer/c;->C0(LI3/s0;II)LI3/s0;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    iget-object v2, v1, LI3/s0;->b:LR3/v$b;

    .line 111
    .line 112
    iget-object v2, v2, LR3/v$b;->a:Ljava/lang/Object;

    .line 113
    .line 114
    iget-object v3, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 115
    .line 116
    iget-object v3, v3, LI3/s0;->b:LR3/v$b;

    .line 117
    .line 118
    iget-object v3, v3, LR3/v$b;->a:Ljava/lang/Object;

    .line 119
    .line 120
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    xor-int/lit8 v3, v2, 0x1

    .line 125
    .line 126
    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/c;->u0(LI3/s0;)J

    .line 127
    .line 128
    .line 129
    move-result-wide v5

    .line 130
    const/4 v2, 0x0

    .line 131
    const/4 v4, 0x4

    .line 132
    const/4 v7, -0x1

    .line 133
    const/4 v8, 0x0

    .line 134
    move-object v0, p0

    .line 135
    invoke-virtual/range {v0 .. v8}, Landroidx/media3/exoplayer/c;->K0(LI3/s0;IZIJIZ)V

    .line 136
    .line 137
    .line 138
    return-void

    .line 139
    :cond_5
    add-int/2addr v7, v5

    .line 140
    goto :goto_1

    .line 141
    :cond_6
    iget v1, p0, Landroidx/media3/exoplayer/c;->J:I

    .line 142
    .line 143
    add-int/2addr v1, v5

    .line 144
    iput v1, p0, Landroidx/media3/exoplayer/c;->J:I

    .line 145
    .line 146
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->l:Landroidx/media3/exoplayer/d;

    .line 147
    .line 148
    iget-object v1, v1, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 149
    .line 150
    const/16 v4, 0x1b

    .line 151
    .line 152
    invoke-interface {v1, v4, p1, v2, p3}, LC3/t;->obtainMessage(IIILjava/lang/Object;)LC3/S$a;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    invoke-virtual {v1}, LC3/S$a;->b()V

    .line 157
    .line 158
    .line 159
    move v1, p1

    .line 160
    :goto_4
    if-ge v1, v2, :cond_8

    .line 161
    .line 162
    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v4

    .line 166
    check-cast v4, Landroidx/media3/exoplayer/c$d;

    .line 167
    .line 168
    iget-object v7, v4, Landroidx/media3/exoplayer/c$d;->c:Lz3/M;

    .line 169
    .line 170
    sub-int v9, v1, p1

    .line 171
    .line 172
    invoke-interface {p3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v9

    .line 176
    check-cast v9, Lz3/w;

    .line 177
    .line 178
    sget v10, LR3/S;->g:I

    .line 179
    .line 180
    instance-of v10, v7, LR3/S;

    .line 181
    .line 182
    if-eqz v10, :cond_7

    .line 183
    .line 184
    new-instance v10, LR3/S;

    .line 185
    .line 186
    check-cast v7, LR3/S;

    .line 187
    .line 188
    iget-object v7, v7, LR3/o;->e:Lz3/M;

    .line 189
    .line 190
    invoke-direct {v10, v7, v9}, LR3/S;-><init>(Lz3/M;Lz3/w;)V

    .line 191
    .line 192
    .line 193
    goto :goto_5

    .line 194
    :cond_7
    new-instance v10, LR3/S;

    .line 195
    .line 196
    invoke-direct {v10, v7, v9}, LR3/S;-><init>(Lz3/M;Lz3/w;)V

    .line 197
    .line 198
    .line 199
    :goto_5
    iput-object v10, v4, Landroidx/media3/exoplayer/c$d;->c:Lz3/M;

    .line 200
    .line 201
    add-int/2addr v1, v5

    .line 202
    goto :goto_4

    .line 203
    :cond_8
    new-instance v1, LI3/v0;

    .line 204
    .line 205
    iget-object v2, p0, Landroidx/media3/exoplayer/c;->P:LR3/L;

    .line 206
    .line 207
    invoke-direct {v1, v6, v2}, LI3/v0;-><init>(Ljava/util/ArrayList;LR3/L;)V

    .line 208
    .line 209
    .line 210
    iget-object v2, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 211
    .line 212
    invoke-virtual {v2, v1}, LI3/s0;->j(Lz3/M;)LI3/s0;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    const/4 v7, -0x1

    .line 217
    const/4 v8, 0x0

    .line 218
    const/4 v2, 0x0

    .line 219
    const/4 v3, 0x0

    .line 220
    const/4 v4, 0x4

    .line 221
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    move-object v0, p0

    .line 227
    invoke-virtual/range {v0 .. v8}, Landroidx/media3/exoplayer/c;->K0(LI3/s0;IZIJIZ)V

    .line 228
    .line 229
    .line 230
    return-void
.end method

.method public final s0(Landroidx/media3/exoplayer/i$b;)Landroidx/media3/exoplayer/i;
    .locals 8

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/c;->v0(LI3/s0;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    new-instance v1, Landroidx/media3/exoplayer/i;

    .line 8
    .line 9
    iget-object v2, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 10
    .line 11
    iget-object v4, v2, LI3/s0;->a:Lz3/M;

    .line 12
    .line 13
    const/4 v2, -0x1

    .line 14
    if-ne v0, v2, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    :cond_0
    move v5, v0

    .line 18
    iget-object v2, p0, Landroidx/media3/exoplayer/c;->l:Landroidx/media3/exoplayer/d;

    .line 19
    .line 20
    iget-object v7, v2, Landroidx/media3/exoplayer/d;->k:Landroid/os/Looper;

    .line 21
    .line 22
    iget-object v6, p0, Landroidx/media3/exoplayer/c;->v:LC3/Q;

    .line 23
    .line 24
    move-object v3, p1

    .line 25
    invoke-direct/range {v1 .. v7}, Landroidx/media3/exoplayer/i;-><init>(Landroidx/media3/exoplayer/i$a;Landroidx/media3/exoplayer/i$b;Lz3/M;ILC3/Q;Landroid/os/Looper;)V

    .line 26
    .line 27
    .line 28
    return-object v1
.end method

.method public final setImageOutput(Landroidx/media3/exoplayer/image/ImageOutput;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x4

    .line 5
    const/16 v1, 0xf

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1, p1}, Landroidx/media3/exoplayer/c;->E0(IILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final setPlayWhenReady(Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    invoke-virtual {p0, p1, v0}, Landroidx/media3/exoplayer/c;->J0(ZI)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setRepeatMode(I)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Landroidx/media3/exoplayer/c;->H:I

    .line 5
    .line 6
    if-eq v0, p1, :cond_0

    .line 7
    .line 8
    iput p1, p0, Landroidx/media3/exoplayer/c;->H:I

    .line 9
    .line 10
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->l:Landroidx/media3/exoplayer/d;

    .line 11
    .line 12
    iget-object v0, v0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 13
    .line 14
    const/16 v1, 0xb

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-interface {v0, v1, p1, v2}, LC3/t;->obtainMessage(III)LC3/S$a;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, LC3/S$a;->b()V

    .line 22
    .line 23
    .line 24
    new-instance v0, LI3/t;

    .line 25
    .line 26
    invoke-direct {v0, p1}, LI3/t;-><init>(I)V

    .line 27
    .line 28
    .line 29
    const/16 p1, 0x8

    .line 30
    .line 31
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 32
    .line 33
    invoke-virtual {v1, p1, v0}, LC3/w;->c(ILC3/w$a;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->I0()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, LC3/w;->b()V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public final setScrubbingModeEnabled(Z)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Landroidx/media3/exoplayer/c;->M:Z

    .line 5
    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iput-boolean p1, p0, Landroidx/media3/exoplayer/c;->M:Z

    .line 10
    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->O:LI3/z0;

    .line 12
    .line 13
    iget-object v1, v0, LI3/z0;->a:LUf/L;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_3

    .line 20
    .line 21
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->i:LU3/v;

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    instance-of v2, v1, LU3/n;

    .line 27
    .line 28
    if-eqz v2, :cond_3

    .line 29
    .line 30
    invoke-virtual {v1}, LU3/v;->a()Lz3/P;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    iget-object v3, v2, Lz3/P;->I:LUf/L;

    .line 37
    .line 38
    iput-object v3, p0, Landroidx/media3/exoplayer/c;->N:LUf/L;

    .line 39
    .line 40
    invoke-virtual {v2}, Lz3/P;->a()Lz3/P$b;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    iget-object v0, v0, LI3/z0;->a:LUf/L;

    .line 45
    .line 46
    invoke-virtual {v0}, LUf/C;->r()LUf/z0;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    if-eqz v4, :cond_1

    .line 55
    .line 56
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    check-cast v4, Ljava/lang/Integer;

    .line 61
    .line 62
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    const/4 v5, 0x1

    .line 67
    invoke-virtual {v3, v4, v5}, Lz3/P$b;->h(IZ)Lz3/P$b;

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    invoke-virtual {v3}, Lz3/P$b;->b()Lz3/P;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    goto :goto_1

    .line 76
    :cond_2
    invoke-virtual {v2}, Lz3/P;->a()Lz3/P$b;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    iget-object v3, p0, Landroidx/media3/exoplayer/c;->N:LUf/L;

    .line 81
    .line 82
    invoke-virtual {v0, v3}, Lz3/P$b;->f(Ljava/util/Set;)Lz3/P$b;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v0}, Lz3/P$b;->b()Lz3/P;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    const/4 v3, 0x0

    .line 91
    iput-object v3, p0, Landroidx/media3/exoplayer/c;->N:LUf/L;

    .line 92
    .line 93
    :goto_1
    invoke-virtual {v0, v2}, Lz3/P;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    if-nez v2, :cond_3

    .line 98
    .line 99
    invoke-virtual {v1, v0}, LU3/v;->g(Lz3/P;)V

    .line 100
    .line 101
    .line 102
    :cond_3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->l:Landroidx/media3/exoplayer/d;

    .line 107
    .line 108
    iget-object v0, v0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 109
    .line 110
    const/16 v1, 0x24

    .line 111
    .line 112
    invoke-interface {v0, v1, p1}, LC3/t;->obtainMessage(ILjava/lang/Object;)LC3/S$a;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {p1}, LC3/S$a;->b()V

    .line 117
    .line 118
    .line 119
    iget-object p1, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 120
    .line 121
    iget-boolean v0, p1, LI3/s0;->l:Z

    .line 122
    .line 123
    iget p1, p1, LI3/s0;->m:I

    .line 124
    .line 125
    invoke-virtual {p0, v0, p1}, Landroidx/media3/exoplayer/c;->J0(ZI)V

    .line 126
    .line 127
    .line 128
    return-void
.end method

.method public final setShuffleModeEnabled(Z)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Landroidx/media3/exoplayer/c;->I:Z

    .line 5
    .line 6
    if-eq v0, p1, :cond_0

    .line 7
    .line 8
    iput-boolean p1, p0, Landroidx/media3/exoplayer/c;->I:Z

    .line 9
    .line 10
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->l:Landroidx/media3/exoplayer/d;

    .line 11
    .line 12
    iget-object v0, v0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 13
    .line 14
    const/16 v1, 0xc

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-interface {v0, v1, p1, v2}, LC3/t;->obtainMessage(III)LC3/S$a;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, LC3/S$a;->b()V

    .line 22
    .line 23
    .line 24
    new-instance v0, LI3/D;

    .line 25
    .line 26
    invoke-direct {v0, p1}, LI3/D;-><init>(Z)V

    .line 27
    .line 28
    .line 29
    const/16 p1, 0x9

    .line 30
    .line 31
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 32
    .line 33
    invoke-virtual {v1, p1, v0}, LC3/w;->c(ILC3/w$a;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->I0()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, LC3/w;->b()V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public final setVideoSurface(Landroid/view/Surface;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->D0()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/c;->G0(Landroid/view/Surface;)V

    .line 8
    .line 9
    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, -0x1

    .line 15
    :goto_0
    invoke-virtual {p0, p1, p1}, Landroidx/media3/exoplayer/c;->B0(II)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final setVolume(F)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    const/high16 v1, 0x3f800000    # 1.0f

    .line 6
    .line 7
    invoke-static {p1, v0, v1}, LC3/d0;->i(FFF)F

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget v1, p0, Landroidx/media3/exoplayer/c;->a0:F

    .line 12
    .line 13
    cmpl-float v2, v1, p1

    .line 14
    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    cmpl-float v0, p1, v0

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    move v1, p1

    .line 23
    :cond_1
    iput v1, p0, Landroidx/media3/exoplayer/c;->b0:F

    .line 24
    .line 25
    iput p1, p0, Landroidx/media3/exoplayer/c;->a0:F

    .line 26
    .line 27
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->l:Landroidx/media3/exoplayer/d;

    .line 32
    .line 33
    iget-object v1, v1, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 34
    .line 35
    const/16 v2, 0x20

    .line 36
    .line 37
    invoke-interface {v1, v2, v0}, LC3/t;->obtainMessage(ILjava/lang/Object;)LC3/S$a;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, LC3/S$a;->b()V

    .line 42
    .line 43
    .line 44
    new-instance v0, LI3/C;

    .line 45
    .line 46
    invoke-direct {v0, p1}, LI3/C;-><init>(F)V

    .line 47
    .line 48
    .line 49
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 50
    .line 51
    const/16 p1, 0x16

    .line 52
    .line 53
    invoke-virtual {p0, p1, v0}, LC3/w;->f(ILC3/w$a;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final stop()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/c;->H0(LI3/k;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, LB3/c;

    .line 9
    .line 10
    sget-object v1, LUf/l0;->e:LUf/l0;

    .line 11
    .line 12
    iget-object v2, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 13
    .line 14
    iget-wide v2, v2, LI3/s0;->s:J

    .line 15
    .line 16
    invoke-direct {v0, v2, v3, v1}, LB3/c;-><init>(JLjava/util/List;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Landroidx/media3/exoplayer/c;->d0:LB3/c;

    .line 20
    .line 21
    return-void
.end method

.method public final t0(LI3/s0;)J
    .locals 7

    .line 1
    iget-object v0, p1, LI3/s0;->b:LR3/v$b;

    .line 2
    .line 3
    invoke-virtual {v0}, LR3/v$b;->b()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p1, LI3/s0;->b:LR3/v$b;

    .line 10
    .line 11
    iget-object v0, v0, LR3/v$b;->a:Ljava/lang/Object;

    .line 12
    .line 13
    iget-object v1, p1, LI3/s0;->a:Lz3/M;

    .line 14
    .line 15
    iget-object v2, p0, Landroidx/media3/exoplayer/c;->o:Lz3/M$b;

    .line 16
    .line 17
    invoke-virtual {v1, v0, v2}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 18
    .line 19
    .line 20
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    iget-wide v5, p1, LI3/s0;->c:J

    .line 26
    .line 27
    cmp-long v0, v5, v3

    .line 28
    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/c;->v0(LI3/s0;)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    const-wide/16 v2, 0x0

    .line 36
    .line 37
    iget-object p0, p0, Lz3/h;->a:Lz3/M$d;

    .line 38
    .line 39
    invoke-virtual {v1, p1, p0, v2, v3}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    iget-wide p0, p0, Lz3/M$d;->m:J

    .line 44
    .line 45
    invoke-static {p0, p1}, LC3/d0;->e0(J)J

    .line 46
    .line 47
    .line 48
    move-result-wide p0

    .line 49
    return-wide p0

    .line 50
    :cond_0
    iget-wide p0, v2, Lz3/M$b;->e:J

    .line 51
    .line 52
    invoke-static {p0, p1}, LC3/d0;->e0(J)J

    .line 53
    .line 54
    .line 55
    move-result-wide p0

    .line 56
    invoke-static {v5, v6}, LC3/d0;->e0(J)J

    .line 57
    .line 58
    .line 59
    move-result-wide v0

    .line 60
    add-long/2addr v0, p0

    .line 61
    return-wide v0

    .line 62
    :cond_1
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/c;->u0(LI3/s0;)J

    .line 63
    .line 64
    .line 65
    move-result-wide p0

    .line 66
    invoke-static {p0, p1}, LC3/d0;->e0(J)J

    .line 67
    .line 68
    .line 69
    move-result-wide p0

    .line 70
    return-wide p0
.end method

.method public final u(Lz3/f;Z)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Landroidx/media3/exoplayer/c;->h0:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/c;->Z:Lz3/f;

    .line 10
    .line 11
    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    iput-object p1, p0, Landroidx/media3/exoplayer/c;->Z:Lz3/f;

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    const/4 v2, 0x3

    .line 23
    invoke-virtual {p0, v0, v2, p1}, Landroidx/media3/exoplayer/c;->E0(IILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    new-instance v0, LI3/F;

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-direct {v0, p1, v2}, LI3/F;-><init>(Ljava/lang/Object;I)V

    .line 30
    .line 31
    .line 32
    const/16 p1, 0x14

    .line 33
    .line 34
    invoke-virtual {v1, p1, v0}, LC3/w;->c(ILC3/w$a;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    iget-object p1, p0, Landroidx/media3/exoplayer/c;->Z:Lz3/f;

    .line 38
    .line 39
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->l:Landroidx/media3/exoplayer/d;

    .line 40
    .line 41
    iget-object p0, p0, Landroidx/media3/exoplayer/d;->h:LC3/t;

    .line 42
    .line 43
    const/16 v0, 0x1f

    .line 44
    .line 45
    const/4 v2, 0x0

    .line 46
    invoke-interface {p0, v0, p2, v2, p1}, LC3/t;->obtainMessage(IIILjava/lang/Object;)LC3/S$a;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-virtual {p0}, LC3/S$a;->b()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1}, LC3/w;->b()V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final u0(LI3/s0;)J
    .locals 3

    .line 1
    iget-object v0, p1, LI3/s0;->a:Lz3/M;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz3/M;->p()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-wide p0, p0, Landroidx/media3/exoplayer/c;->q0:J

    .line 10
    .line 11
    invoke-static {p0, p1}, LC3/d0;->N(J)J

    .line 12
    .line 13
    .line 14
    move-result-wide p0

    .line 15
    return-wide p0

    .line 16
    :cond_0
    iget-boolean v0, p1, LI3/s0;->p:Z

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1}, LI3/s0;->l()J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-wide v0, p1, LI3/s0;->s:J

    .line 26
    .line 27
    :goto_0
    iget-object v2, p1, LI3/s0;->b:LR3/v$b;

    .line 28
    .line 29
    invoke-virtual {v2}, LR3/v$b;->b()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    return-wide v0

    .line 36
    :cond_2
    iget-object v2, p1, LI3/s0;->a:Lz3/M;

    .line 37
    .line 38
    iget-object p1, p1, LI3/s0;->b:LR3/v$b;

    .line 39
    .line 40
    iget-object p1, p1, LR3/v$b;->a:Ljava/lang/Object;

    .line 41
    .line 42
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->o:Lz3/M$b;

    .line 43
    .line 44
    invoke-virtual {v2, p1, p0}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 45
    .line 46
    .line 47
    iget-wide p0, p0, Lz3/M$b;->e:J

    .line 48
    .line 49
    add-long/2addr v0, p0

    .line 50
    return-wide v0
.end method

.method public final v(II)V
    .locals 11

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    if-ltz p1, :cond_0

    .line 6
    .line 7
    if-lt p2, p1, :cond_0

    .line 8
    .line 9
    move v1, v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    :goto_0
    invoke-static {v1}, LF3/m;->n(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->p:Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-static {p2, v1}, Ljava/lang/Math;->min(II)I

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    if-ge p1, v1, :cond_2

    .line 26
    .line 27
    if-ne p1, p2, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    iget-object v1, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 31
    .line 32
    invoke-virtual {p0, v1, p1, p2}, Landroidx/media3/exoplayer/c;->C0(LI3/s0;II)LI3/s0;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    iget-object p1, v3, LI3/s0;->b:LR3/v$b;

    .line 37
    .line 38
    iget-object p1, p1, LR3/v$b;->a:Ljava/lang/Object;

    .line 39
    .line 40
    iget-object p2, p0, Landroidx/media3/exoplayer/c;->o0:LI3/s0;

    .line 41
    .line 42
    iget-object p2, p2, LI3/s0;->b:LR3/v$b;

    .line 43
    .line 44
    iget-object p2, p2, LR3/v$b;->a:Ljava/lang/Object;

    .line 45
    .line 46
    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    xor-int/lit8 v5, p1, 0x1

    .line 51
    .line 52
    invoke-virtual {p0, v3}, Landroidx/media3/exoplayer/c;->u0(LI3/s0;)J

    .line 53
    .line 54
    .line 55
    move-result-wide v7

    .line 56
    const/4 v4, 0x0

    .line 57
    const/4 v6, 0x4

    .line 58
    const/4 v9, -0x1

    .line 59
    const/4 v10, 0x0

    .line 60
    move-object v2, p0

    .line 61
    invoke-virtual/range {v2 .. v10}, Landroidx/media3/exoplayer/c;->K0(LI3/s0;IZIJIZ)V

    .line 62
    .line 63
    .line 64
    :cond_2
    :goto_1
    return-void
.end method

.method public final v0(LI3/s0;)I
    .locals 1

    .line 1
    iget-object v0, p1, LI3/s0;->a:Lz3/M;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz3/M;->p()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget p0, p0, Landroidx/media3/exoplayer/c;->p0:I

    .line 10
    .line 11
    return p0

    .line 12
    :cond_0
    iget-object v0, p1, LI3/s0;->b:LR3/v$b;

    .line 13
    .line 14
    iget-object v0, v0, LR3/v$b;->a:Ljava/lang/Object;

    .line 15
    .line 16
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->o:Lz3/M$b;

    .line 17
    .line 18
    iget-object p1, p1, LI3/s0;->a:Lz3/M;

    .line 19
    .line 20
    invoke-virtual {p1, v0, p0}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    iget p0, p0, Lz3/M$b;->c:I

    .line 25
    .line 26
    return p0
.end method

.method public final w0(Lz3/M;LI3/v0;IJ)Landroid/util/Pair;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v7, p2

    .line 4
    .line 5
    invoke-virtual/range {p1 .. p1}, Lz3/M;->p()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    const/4 v10, -0x1

    .line 15
    if-nez v1, :cond_3

    .line 16
    .line 17
    invoke-virtual {v7}, Lz3/M;->p()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-static/range {p4 .. p5}, LC3/d0;->N(J)J

    .line 25
    .line 26
    .line 27
    move-result-wide v15

    .line 28
    iget-object v12, v0, Lz3/h;->a:Lz3/M$d;

    .line 29
    .line 30
    iget-object v13, v0, Landroidx/media3/exoplayer/c;->o:Lz3/M$b;

    .line 31
    .line 32
    move-object/from16 v11, p1

    .line 33
    .line 34
    move/from16 v14, p3

    .line 35
    .line 36
    invoke-virtual/range {v11 .. v16}, Lz3/M;->i(Lz3/M$d;Lz3/M$b;IJ)Landroid/util/Pair;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    iget-object v5, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 41
    .line 42
    invoke-virtual {v7, v5}, LI3/a;->b(Ljava/lang/Object;)I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eq v2, v10, :cond_1

    .line 47
    .line 48
    return-object v1

    .line 49
    :cond_1
    iget v3, v0, Landroidx/media3/exoplayer/c;->H:I

    .line 50
    .line 51
    iget-boolean v4, v0, Landroidx/media3/exoplayer/c;->I:Z

    .line 52
    .line 53
    iget-object v1, v0, Lz3/h;->a:Lz3/M$d;

    .line 54
    .line 55
    iget-object v2, v0, Landroidx/media3/exoplayer/c;->o:Lz3/M$b;

    .line 56
    .line 57
    move-object/from16 v6, p1

    .line 58
    .line 59
    invoke-static/range {v1 .. v7}, Landroidx/media3/exoplayer/d;->T(Lz3/M$d;Lz3/M$b;IZLjava/lang/Object;Lz3/M;Lz3/M;)I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eq v1, v10, :cond_2

    .line 64
    .line 65
    iget-object v2, v0, Lz3/h;->a:Lz3/M$d;

    .line 66
    .line 67
    const-wide/16 v3, 0x0

    .line 68
    .line 69
    invoke-virtual {v7, v1, v2, v3, v4}, LI3/a;->m(ILz3/M$d;J)Lz3/M$d;

    .line 70
    .line 71
    .line 72
    iget-wide v2, v2, Lz3/M$d;->m:J

    .line 73
    .line 74
    invoke-static {v2, v3}, LC3/d0;->e0(J)J

    .line 75
    .line 76
    .line 77
    move-result-wide v2

    .line 78
    invoke-virtual {v0, v7, v1, v2, v3}, Landroidx/media3/exoplayer/c;->A0(Lz3/M;IJ)Landroid/util/Pair;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    return-object v0

    .line 83
    :cond_2
    invoke-virtual {v0, v7, v10, v8, v9}, Landroidx/media3/exoplayer/c;->A0(Lz3/M;IJ)Landroid/util/Pair;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    return-object v0

    .line 88
    :cond_3
    :goto_0
    invoke-virtual/range {p1 .. p1}, Lz3/M;->p()Z

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    if-nez v1, :cond_4

    .line 93
    .line 94
    invoke-virtual {v7}, Lz3/M;->p()Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-eqz v1, :cond_4

    .line 99
    .line 100
    const/4 v1, 0x1

    .line 101
    goto :goto_1

    .line 102
    :cond_4
    const/4 v1, 0x0

    .line 103
    :goto_1
    if-eqz v1, :cond_5

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_5
    move/from16 v10, p3

    .line 107
    .line 108
    :goto_2
    if-eqz v1, :cond_6

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_6
    move-wide/from16 v8, p4

    .line 112
    .line 113
    :goto_3
    invoke-virtual {v0, v7, v10, v8, v9}, Landroidx/media3/exoplayer/c;->A0(Lz3/M;IJ)Landroid/util/Pair;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    return-object v0
.end method

.method public final x()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Landroidx/media3/exoplayer/c;->a0:F

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    cmpl-float v0, v0, v1

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget v0, p0, Landroidx/media3/exoplayer/c;->b0:F

    .line 12
    .line 13
    cmpl-float v1, v0, v1

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/c;->setVolume(F)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final z(I)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/c;->M0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final z0(LI3/s0;Lz3/M;Landroid/util/Pair;)LI3/s0;
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/s0;",
            "Lz3/M;",
            "Landroid/util/Pair<",
            "Ljava/lang/Object;",
            "Ljava/lang/Long;",
            ">;)",
            "LI3/s0;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    invoke-virtual {v1}, Lz3/M;->p()Z

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x1

    .line 13
    if-nez v3, :cond_1

    .line 14
    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v3, v4

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    move v3, v5

    .line 21
    :goto_1
    invoke-static {v3}, LF3/m;->n(Z)V

    .line 22
    .line 23
    .line 24
    move-object/from16 v3, p1

    .line 25
    .line 26
    iget-object v6, v3, LI3/s0;->a:Lz3/M;

    .line 27
    .line 28
    invoke-virtual/range {p0 .. p1}, Landroidx/media3/exoplayer/c;->t0(LI3/s0;)J

    .line 29
    .line 30
    .line 31
    move-result-wide v7

    .line 32
    invoke-virtual/range {p1 .. p2}, LI3/s0;->j(Lz3/M;)LI3/s0;

    .line 33
    .line 34
    .line 35
    move-result-object v9

    .line 36
    invoke-virtual {v1}, Lz3/M;->p()Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_2

    .line 41
    .line 42
    sget-object v10, LI3/s0;->u:LR3/v$b;

    .line 43
    .line 44
    iget-wide v1, v0, Landroidx/media3/exoplayer/c;->q0:J

    .line 45
    .line 46
    invoke-static {v1, v2}, LC3/d0;->N(J)J

    .line 47
    .line 48
    .line 49
    move-result-wide v11

    .line 50
    sget-object v19, LR3/T;->d:LR3/T;

    .line 51
    .line 52
    iget-object v0, v0, Landroidx/media3/exoplayer/c;->b:LU3/w;

    .line 53
    .line 54
    sget-object v21, LUf/l0;->e:LUf/l0;

    .line 55
    .line 56
    const-wide/16 v17, 0x0

    .line 57
    .line 58
    move-wide v13, v11

    .line 59
    move-wide v15, v11

    .line 60
    move-object/from16 v20, v0

    .line 61
    .line 62
    invoke-virtual/range {v9 .. v21}, LI3/s0;->d(LR3/v$b;JJJJLR3/T;LU3/w;Ljava/util/List;)LI3/s0;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {v0, v10}, LI3/s0;->c(LR3/v$b;)LI3/s0;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iget-wide v1, v0, LI3/s0;->s:J

    .line 71
    .line 72
    iput-wide v1, v0, LI3/s0;->q:J

    .line 73
    .line 74
    return-object v0

    .line 75
    :cond_2
    iget-object v3, v9, LI3/s0;->b:LR3/v$b;

    .line 76
    .line 77
    iget-object v3, v3, LR3/v$b;->a:Ljava/lang/Object;

    .line 78
    .line 79
    sget v10, LC3/d0;->a:I

    .line 80
    .line 81
    iget-object v10, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 82
    .line 83
    invoke-virtual {v3, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v10

    .line 87
    if-nez v10, :cond_3

    .line 88
    .line 89
    new-instance v11, LR3/v$b;

    .line 90
    .line 91
    iget-object v12, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 92
    .line 93
    invoke-direct {v11, v12}, LR3/v$b;-><init>(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_3
    iget-object v11, v9, LI3/s0;->b:LR3/v$b;

    .line 98
    .line 99
    :goto_2
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v2, Ljava/lang/Long;

    .line 102
    .line 103
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 104
    .line 105
    .line 106
    move-result-wide v12

    .line 107
    invoke-static {v7, v8}, LC3/d0;->N(J)J

    .line 108
    .line 109
    .line 110
    move-result-wide v7

    .line 111
    invoke-virtual {v6}, Lz3/M;->p()Z

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    if-nez v2, :cond_4

    .line 116
    .line 117
    iget-object v2, v0, Landroidx/media3/exoplayer/c;->o:Lz3/M$b;

    .line 118
    .line 119
    invoke-virtual {v6, v3, v2}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    iget-wide v14, v2, Lz3/M$b;->e:J

    .line 124
    .line 125
    sub-long/2addr v7, v14

    .line 126
    if-eqz v10, :cond_4

    .line 127
    .line 128
    sub-long v14, v7, v12

    .line 129
    .line 130
    const-wide/16 v16, 0x1

    .line 131
    .line 132
    cmp-long v2, v14, v16

    .line 133
    .line 134
    if-nez v2, :cond_4

    .line 135
    .line 136
    iget-object v2, v0, Landroidx/media3/exoplayer/c;->o:Lz3/M$b;

    .line 137
    .line 138
    invoke-virtual {v6, v3, v2}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    iget-wide v2, v2, Lz3/M$b;->d:J

    .line 143
    .line 144
    cmp-long v2, v7, v2

    .line 145
    .line 146
    if-nez v2, :cond_4

    .line 147
    .line 148
    sub-long v7, v7, v16

    .line 149
    .line 150
    :cond_4
    if-eqz v10, :cond_5

    .line 151
    .line 152
    cmp-long v2, v12, v7

    .line 153
    .line 154
    if-gez v2, :cond_6

    .line 155
    .line 156
    :cond_5
    move v1, v10

    .line 157
    move-object v10, v11

    .line 158
    move-wide v11, v12

    .line 159
    goto/16 :goto_6

    .line 160
    .line 161
    :cond_6
    if-nez v2, :cond_a

    .line 162
    .line 163
    iget-object v2, v9, LI3/s0;->k:LR3/v$b;

    .line 164
    .line 165
    iget-object v2, v2, LR3/v$b;->a:Ljava/lang/Object;

    .line 166
    .line 167
    invoke-virtual {v1, v2}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 168
    .line 169
    .line 170
    move-result v2

    .line 171
    const/4 v3, -0x1

    .line 172
    if-eq v2, v3, :cond_8

    .line 173
    .line 174
    iget-object v3, v0, Landroidx/media3/exoplayer/c;->o:Lz3/M$b;

    .line 175
    .line 176
    invoke-virtual {v1, v2, v3, v4}, Lz3/M;->f(ILz3/M$b;Z)Lz3/M$b;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    iget v2, v2, Lz3/M$b;->c:I

    .line 181
    .line 182
    iget-object v3, v11, LR3/v$b;->a:Ljava/lang/Object;

    .line 183
    .line 184
    iget-object v4, v0, Landroidx/media3/exoplayer/c;->o:Lz3/M$b;

    .line 185
    .line 186
    invoke-virtual {v1, v3, v4}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 187
    .line 188
    .line 189
    move-result-object v3

    .line 190
    iget v3, v3, Lz3/M$b;->c:I

    .line 191
    .line 192
    if-eq v2, v3, :cond_7

    .line 193
    .line 194
    goto :goto_3

    .line 195
    :cond_7
    return-object v9

    .line 196
    :cond_8
    :goto_3
    iget-object v2, v11, LR3/v$b;->a:Ljava/lang/Object;

    .line 197
    .line 198
    iget-object v3, v0, Landroidx/media3/exoplayer/c;->o:Lz3/M$b;

    .line 199
    .line 200
    invoke-virtual {v1, v2, v3}, Lz3/M;->g(Ljava/lang/Object;Lz3/M$b;)Lz3/M$b;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v11}, LR3/v$b;->b()Z

    .line 204
    .line 205
    .line 206
    move-result v1

    .line 207
    if-eqz v1, :cond_9

    .line 208
    .line 209
    iget-object v0, v0, Landroidx/media3/exoplayer/c;->o:Lz3/M$b;

    .line 210
    .line 211
    iget v1, v11, LR3/v$b;->b:I

    .line 212
    .line 213
    iget v2, v11, LR3/v$b;->c:I

    .line 214
    .line 215
    invoke-virtual {v0, v1, v2}, Lz3/M$b;->a(II)J

    .line 216
    .line 217
    .line 218
    move-result-wide v0

    .line 219
    :goto_4
    move-object v10, v11

    .line 220
    goto :goto_5

    .line 221
    :cond_9
    iget-object v0, v0, Landroidx/media3/exoplayer/c;->o:Lz3/M$b;

    .line 222
    .line 223
    iget-wide v0, v0, Lz3/M$b;->d:J

    .line 224
    .line 225
    goto :goto_4

    .line 226
    :goto_5
    iget-wide v11, v9, LI3/s0;->s:J

    .line 227
    .line 228
    iget-wide v13, v9, LI3/s0;->s:J

    .line 229
    .line 230
    iget-wide v2, v9, LI3/s0;->d:J

    .line 231
    .line 232
    iget-wide v4, v9, LI3/s0;->s:J

    .line 233
    .line 234
    sub-long v17, v0, v4

    .line 235
    .line 236
    iget-object v4, v9, LI3/s0;->h:LR3/T;

    .line 237
    .line 238
    iget-object v5, v9, LI3/s0;->i:LU3/w;

    .line 239
    .line 240
    iget-object v6, v9, LI3/s0;->j:Ljava/util/List;

    .line 241
    .line 242
    move-wide v15, v2

    .line 243
    move-object/from16 v19, v4

    .line 244
    .line 245
    move-object/from16 v20, v5

    .line 246
    .line 247
    move-object/from16 v21, v6

    .line 248
    .line 249
    invoke-virtual/range {v9 .. v21}, LI3/s0;->d(LR3/v$b;JJJJLR3/T;LU3/w;Ljava/util/List;)LI3/s0;

    .line 250
    .line 251
    .line 252
    move-result-object v2

    .line 253
    invoke-virtual {v2, v10}, LI3/s0;->c(LR3/v$b;)LI3/s0;

    .line 254
    .line 255
    .line 256
    move-result-object v2

    .line 257
    iput-wide v0, v2, LI3/s0;->q:J

    .line 258
    .line 259
    return-object v2

    .line 260
    :cond_a
    move-object v10, v11

    .line 261
    invoke-virtual {v10}, LR3/v$b;->b()Z

    .line 262
    .line 263
    .line 264
    move-result v0

    .line 265
    xor-int/2addr v0, v5

    .line 266
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 267
    .line 268
    .line 269
    iget-wide v0, v9, LI3/s0;->r:J

    .line 270
    .line 271
    sub-long v2, v12, v7

    .line 272
    .line 273
    sub-long/2addr v0, v2

    .line 274
    const-wide/16 v2, 0x0

    .line 275
    .line 276
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 277
    .line 278
    .line 279
    move-result-wide v17

    .line 280
    iget-wide v0, v9, LI3/s0;->q:J

    .line 281
    .line 282
    iget-object v2, v9, LI3/s0;->k:LR3/v$b;

    .line 283
    .line 284
    iget-object v3, v9, LI3/s0;->b:LR3/v$b;

    .line 285
    .line 286
    invoke-virtual {v2, v3}, LR3/v$b;->equals(Ljava/lang/Object;)Z

    .line 287
    .line 288
    .line 289
    move-result v2

    .line 290
    if-eqz v2, :cond_b

    .line 291
    .line 292
    add-long v0, v12, v17

    .line 293
    .line 294
    :cond_b
    iget-object v2, v9, LI3/s0;->h:LR3/T;

    .line 295
    .line 296
    iget-object v3, v9, LI3/s0;->i:LU3/w;

    .line 297
    .line 298
    iget-object v4, v9, LI3/s0;->j:Ljava/util/List;

    .line 299
    .line 300
    move-wide v11, v12

    .line 301
    move-wide v13, v11

    .line 302
    move-wide v15, v11

    .line 303
    move-object/from16 v19, v2

    .line 304
    .line 305
    move-object/from16 v20, v3

    .line 306
    .line 307
    move-object/from16 v21, v4

    .line 308
    .line 309
    invoke-virtual/range {v9 .. v21}, LI3/s0;->d(LR3/v$b;JJJJLR3/T;LU3/w;Ljava/util/List;)LI3/s0;

    .line 310
    .line 311
    .line 312
    move-result-object v2

    .line 313
    iput-wide v0, v2, LI3/s0;->q:J

    .line 314
    .line 315
    return-object v2

    .line 316
    :goto_6
    invoke-virtual {v10}, LR3/v$b;->b()Z

    .line 317
    .line 318
    .line 319
    move-result v2

    .line 320
    xor-int/2addr v2, v5

    .line 321
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 322
    .line 323
    .line 324
    if-nez v1, :cond_c

    .line 325
    .line 326
    sget-object v2, LR3/T;->d:LR3/T;

    .line 327
    .line 328
    :goto_7
    move-object/from16 v19, v2

    .line 329
    .line 330
    goto :goto_8

    .line 331
    :cond_c
    iget-object v2, v9, LI3/s0;->h:LR3/T;

    .line 332
    .line 333
    goto :goto_7

    .line 334
    :goto_8
    if-nez v1, :cond_d

    .line 335
    .line 336
    iget-object v0, v0, Landroidx/media3/exoplayer/c;->b:LU3/w;

    .line 337
    .line 338
    :goto_9
    move-object/from16 v20, v0

    .line 339
    .line 340
    goto :goto_a

    .line 341
    :cond_d
    iget-object v0, v9, LI3/s0;->i:LU3/w;

    .line 342
    .line 343
    goto :goto_9

    .line 344
    :goto_a
    if-nez v1, :cond_e

    .line 345
    .line 346
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 347
    .line 348
    sget-object v0, LUf/l0;->e:LUf/l0;

    .line 349
    .line 350
    :goto_b
    move-object/from16 v21, v0

    .line 351
    .line 352
    goto :goto_c

    .line 353
    :cond_e
    iget-object v0, v9, LI3/s0;->j:Ljava/util/List;

    .line 354
    .line 355
    goto :goto_b

    .line 356
    :goto_c
    const-wide/16 v17, 0x0

    .line 357
    .line 358
    move-wide v13, v11

    .line 359
    move-wide v15, v11

    .line 360
    invoke-virtual/range {v9 .. v21}, LI3/s0;->d(LR3/v$b;JJJJLR3/T;LU3/w;Ljava/util/List;)LI3/s0;

    .line 361
    .line 362
    .line 363
    move-result-object v0

    .line 364
    invoke-virtual {v0, v10}, LI3/s0;->c(LR3/v$b;)LI3/s0;

    .line 365
    .line 366
    .line 367
    move-result-object v0

    .line 368
    iput-wide v11, v0, LI3/s0;->q:J

    .line 369
    .line 370
    return-object v0
.end method
