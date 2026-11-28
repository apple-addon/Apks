.class public final LR3/F$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LV3/j$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR3/F;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation


# instance fields
.field public final a:Landroid/net/Uri;

.field public final b:LF3/A;

.field public final c:LR3/c;

.field public final d:LR3/F;

.field public final e:LC3/n;

.field public final f:LZ3/E;

.field public volatile g:Z

.field public h:Z

.field public i:J

.field public j:LF3/n;

.field public k:LZ3/M;

.field public l:Z

.field public final synthetic m:LR3/F;


# direct methods
.method public constructor <init>(LR3/F;Landroid/net/Uri;LF3/f;LR3/c;LR3/F;LC3/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR3/F$b;->m:LR3/F;

    .line 5
    .line 6
    iput-object p2, p0, LR3/F$b;->a:Landroid/net/Uri;

    .line 7
    .line 8
    new-instance p1, LF3/A;

    .line 9
    .line 10
    invoke-direct {p1, p3}, LF3/A;-><init>(LF3/f;)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, LR3/F$b;->b:LF3/A;

    .line 14
    .line 15
    iput-object p4, p0, LR3/F$b;->c:LR3/c;

    .line 16
    .line 17
    iput-object p5, p0, LR3/F$b;->d:LR3/F;

    .line 18
    .line 19
    iput-object p6, p0, LR3/F$b;->e:LC3/n;

    .line 20
    .line 21
    new-instance p1, LZ3/E;

    .line 22
    .line 23
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, LR3/F$b;->f:LZ3/E;

    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    iput-boolean p1, p0, LR3/F$b;->h:Z

    .line 30
    .line 31
    sget-object p1, LR3/q;->g:Ljava/util/concurrent/atomic/AtomicLong;

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    .line 34
    .line 35
    .line 36
    const-wide/16 p1, 0x0

    .line 37
    .line 38
    const/4 p3, 0x0

    .line 39
    invoke-virtual {p0, p1, p2, p3}, LR3/F$b;->a(JLjava/lang/String;)LF3/n;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, LR3/F$b;->j:LF3/n;

    .line 44
    .line 45
    return-void
.end method


# virtual methods
.method public final a(JLjava/lang/String;)LF3/n;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    sget-object v2, LR3/F;->u0:Ljava/util/Map;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const-string v3, "W/"

    .line 10
    .line 11
    invoke-virtual {v1, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-nez v3, :cond_0

    .line 16
    .line 17
    invoke-static {}, LUf/G;->a()LUf/G$a;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-virtual {v3, v2}, LUf/G$a;->f(Ljava/util/Map;)LUf/G$a;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const-string v3, "If-Range"

    .line 26
    .line 27
    invoke-virtual {v2, v3, v1}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1}, LUf/G$a;->b()LUf/G;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    :cond_0
    move-object v15, v2

    .line 36
    sget-object v1, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 37
    .line 38
    iget-object v1, v0, LR3/F$b;->m:LR3/F;

    .line 39
    .line 40
    iget-object v13, v1, LR3/F;->j:Ljava/lang/String;

    .line 41
    .line 42
    iget-object v4, v0, LR3/F$b;->a:Landroid/net/Uri;

    .line 43
    .line 44
    const-string v0, "The uri must be set."

    .line 45
    .line 46
    invoke-static {v4, v0}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    new-instance v3, LF3/n;

    .line 50
    .line 51
    const-wide/16 v11, -0x1

    .line 52
    .line 53
    const/4 v14, 0x6

    .line 54
    const-wide/16 v7, 0x0

    .line 55
    .line 56
    const/4 v5, 0x1

    .line 57
    const/4 v6, 0x0

    .line 58
    move-wide/from16 v9, p1

    .line 59
    .line 60
    invoke-direct/range {v3 .. v15}, LF3/n;-><init>(Landroid/net/Uri;I[BJJJLjava/lang/String;ILjava/util/Map;)V

    .line 61
    .line 62
    .line 63
    return-object v3
.end method

.method public final cancelLoad()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LR3/F$b;->g:Z

    .line 3
    .line 4
    return-void
.end method

.method public final load()V
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v0

    .line 6
    move-object v4, v2

    .line 7
    :goto_0
    if-nez v3, :cond_d

    .line 8
    .line 9
    iget-boolean v5, v1, LR3/F$b;->g:Z

    .line 10
    .line 11
    if-nez v5, :cond_d

    .line 12
    .line 13
    const-wide/16 v5, -0x1

    .line 14
    .line 15
    const/4 v7, 0x1

    .line 16
    :try_start_0
    iget-object v8, v1, LR3/F$b;->f:LZ3/E;

    .line 17
    .line 18
    iget-wide v13, v8, LZ3/E;->a:J

    .line 19
    .line 20
    invoke-virtual {v1, v13, v14, v4}, LR3/F$b;->a(JLjava/lang/String;)LF3/n;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    iput-object v4, v1, LR3/F$b;->j:LF3/n;

    .line 25
    .line 26
    iget-object v8, v1, LR3/F$b;->b:LF3/A;

    .line 27
    .line 28
    invoke-virtual {v8, v4}, LF3/A;->b(LF3/n;)J

    .line 29
    .line 30
    .line 31
    move-result-wide v8

    .line 32
    iget-boolean v4, v1, LR3/F$b;->g:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    if-eqz v4, :cond_2

    .line 35
    .line 36
    if-ne v3, v7, :cond_0

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_0
    iget-object v0, v1, LR3/F$b;->c:LR3/c;

    .line 40
    .line 41
    invoke-virtual {v0}, LR3/c;->a()J

    .line 42
    .line 43
    .line 44
    move-result-wide v2

    .line 45
    cmp-long v0, v2, v5

    .line 46
    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    iget-object v0, v1, LR3/F$b;->f:LZ3/E;

    .line 50
    .line 51
    iget-object v2, v1, LR3/F$b;->c:LR3/c;

    .line 52
    .line 53
    invoke-virtual {v2}, LR3/c;->a()J

    .line 54
    .line 55
    .line 56
    move-result-wide v2

    .line 57
    iput-wide v2, v0, LZ3/E;->a:J

    .line 58
    .line 59
    :cond_1
    :goto_1
    iget-object v0, v1, LR3/F$b;->b:LF3/A;

    .line 60
    .line 61
    invoke-static {v0}, LF3/m;->z(LF3/f;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_2
    :try_start_1
    iget-object v4, v1, LR3/F$b;->b:LF3/A;

    .line 66
    .line 67
    iget-object v4, v4, LF3/A;->a:LF3/f;

    .line 68
    .line 69
    invoke-interface {v4}, LF3/f;->getResponseHeaders()Ljava/util/Map;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    const-string v10, "ETag"

    .line 74
    .line 75
    invoke-interface {v4, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    check-cast v4, Ljava/util/List;

    .line 80
    .line 81
    if-eqz v4, :cond_3

    .line 82
    .line 83
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 84
    .line 85
    .line 86
    move-result v10

    .line 87
    if-nez v10, :cond_3

    .line 88
    .line 89
    invoke-interface {v4, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    check-cast v4, Ljava/lang/String;

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :catchall_0
    move-exception v0

    .line 97
    goto/16 :goto_7

    .line 98
    .line 99
    :cond_3
    move-object v4, v2

    .line 100
    :goto_2
    cmp-long v10, v8, v5

    .line 101
    .line 102
    if-eqz v10, :cond_4

    .line 103
    .line 104
    add-long/2addr v8, v13

    .line 105
    iget-object v10, v1, LR3/F$b;->m:LR3/F;

    .line 106
    .line 107
    iget-object v11, v10, LR3/F;->T:Landroid/os/Handler;

    .line 108
    .line 109
    new-instance v12, LJ4/m0;

    .line 110
    .line 111
    const/4 v15, 0x1

    .line 112
    invoke-direct {v12, v10, v15}, LJ4/m0;-><init>(Ljava/lang/Object;I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v11, v12}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 116
    .line 117
    .line 118
    :cond_4
    move-wide v15, v8

    .line 119
    iget-object v8, v1, LR3/F$b;->m:LR3/F;

    .line 120
    .line 121
    iget-object v9, v1, LR3/F$b;->b:LF3/A;

    .line 122
    .line 123
    iget-object v9, v9, LF3/A;->a:LF3/f;

    .line 124
    .line 125
    invoke-interface {v9}, LF3/f;->getResponseHeaders()Ljava/util/Map;

    .line 126
    .line 127
    .line 128
    move-result-object v9

    .line 129
    invoke-static {v9}, Lm4/b;->b(Ljava/util/Map;)Lm4/b;

    .line 130
    .line 131
    .line 132
    move-result-object v9

    .line 133
    iput-object v9, v8, LR3/F;->V:Lm4/b;

    .line 134
    .line 135
    iget-object v8, v1, LR3/F$b;->b:LF3/A;

    .line 136
    .line 137
    iget-object v9, v1, LR3/F$b;->m:LR3/F;

    .line 138
    .line 139
    iget-object v9, v9, LR3/F;->V:Lm4/b;

    .line 140
    .line 141
    if-eqz v9, :cond_5

    .line 142
    .line 143
    iget v9, v9, Lm4/b;->f:I

    .line 144
    .line 145
    const/4 v10, -0x1

    .line 146
    if-eq v9, v10, :cond_5

    .line 147
    .line 148
    new-instance v10, LR3/p;

    .line 149
    .line 150
    invoke-direct {v10, v8, v9, v1}, LR3/p;-><init>(LF3/f;ILR3/F$b;)V

    .line 151
    .line 152
    .line 153
    iget-object v8, v1, LR3/F$b;->m:LR3/F;

    .line 154
    .line 155
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    .line 157
    .line 158
    new-instance v9, LR3/F$d;

    .line 159
    .line 160
    invoke-direct {v9, v0, v7}, LR3/F$d;-><init>(IZ)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v8, v9}, LR3/F;->s(LR3/F$d;)LZ3/M;

    .line 164
    .line 165
    .line 166
    move-result-object v8

    .line 167
    iput-object v8, v1, LR3/F$b;->k:LZ3/M;

    .line 168
    .line 169
    sget-object v9, LR3/F;->v0:Lz3/r;

    .line 170
    .line 171
    invoke-interface {v8, v9}, LZ3/M;->f(Lz3/r;)V

    .line 172
    .line 173
    .line 174
    goto :goto_3

    .line 175
    :cond_5
    move-object v10, v8

    .line 176
    :goto_3
    iget-object v9, v1, LR3/F$b;->c:LR3/c;

    .line 177
    .line 178
    iget-object v11, v1, LR3/F$b;->a:Landroid/net/Uri;

    .line 179
    .line 180
    iget-object v8, v1, LR3/F$b;->b:LF3/A;

    .line 181
    .line 182
    iget-object v8, v8, LF3/A;->a:LF3/f;

    .line 183
    .line 184
    invoke-interface {v8}, LF3/f;->getResponseHeaders()Ljava/util/Map;

    .line 185
    .line 186
    .line 187
    move-result-object v12

    .line 188
    iget-object v8, v1, LR3/F$b;->d:LR3/F;

    .line 189
    .line 190
    move-object/from16 v17, v8

    .line 191
    .line 192
    invoke-virtual/range {v9 .. v17}, LR3/c;->b(LF3/f;Landroid/net/Uri;Ljava/util/Map;JJLR3/F;)V

    .line 193
    .line 194
    .line 195
    iget-object v8, v1, LR3/F$b;->m:LR3/F;

    .line 196
    .line 197
    iget-object v8, v8, LR3/F;->V:Lm4/b;

    .line 198
    .line 199
    if-eqz v8, :cond_7

    .line 200
    .line 201
    iget-object v8, v1, LR3/F$b;->c:LR3/c;

    .line 202
    .line 203
    iget-object v8, v8, LR3/c;->b:LZ3/n;

    .line 204
    .line 205
    if-nez v8, :cond_6

    .line 206
    .line 207
    goto :goto_4

    .line 208
    :cond_6
    invoke-interface {v8}, LZ3/n;->d()LZ3/n;

    .line 209
    .line 210
    .line 211
    move-result-object v8

    .line 212
    instance-of v9, v8, Ls4/d;

    .line 213
    .line 214
    if-eqz v9, :cond_7

    .line 215
    .line 216
    check-cast v8, Ls4/d;

    .line 217
    .line 218
    iput-boolean v7, v8, Ls4/d;->s:Z

    .line 219
    .line 220
    :cond_7
    :goto_4
    iget-boolean v8, v1, LR3/F$b;->h:Z

    .line 221
    .line 222
    if-eqz v8, :cond_8

    .line 223
    .line 224
    iget-object v8, v1, LR3/F$b;->c:LR3/c;

    .line 225
    .line 226
    iget-wide v9, v1, LR3/F$b;->i:J

    .line 227
    .line 228
    iget-object v8, v8, LR3/c;->b:LZ3/n;

    .line 229
    .line 230
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 231
    .line 232
    .line 233
    invoke-interface {v8, v13, v14, v9, v10}, LZ3/n;->seek(JJ)V

    .line 234
    .line 235
    .line 236
    iput-boolean v0, v1, LR3/F$b;->h:Z

    .line 237
    .line 238
    :cond_8
    :goto_5
    if-nez v3, :cond_9

    .line 239
    .line 240
    iget-boolean v8, v1, LR3/F$b;->g:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 241
    .line 242
    if-nez v8, :cond_9

    .line 243
    .line 244
    :try_start_2
    iget-object v8, v1, LR3/F$b;->e:LC3/n;

    .line 245
    .line 246
    invoke-virtual {v8}, LC3/n;->a()V
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 247
    .line 248
    .line 249
    :try_start_3
    iget-object v8, v1, LR3/F$b;->c:LR3/c;

    .line 250
    .line 251
    iget-object v9, v1, LR3/F$b;->f:LZ3/E;

    .line 252
    .line 253
    iget-object v10, v8, LR3/c;->b:LZ3/n;

    .line 254
    .line 255
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 256
    .line 257
    .line 258
    iget-object v8, v8, LR3/c;->c:LZ3/j;

    .line 259
    .line 260
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 261
    .line 262
    .line 263
    invoke-interface {v10, v8, v9}, LZ3/n;->c(LZ3/o;LZ3/E;)I

    .line 264
    .line 265
    .line 266
    move-result v3

    .line 267
    iget-object v8, v1, LR3/F$b;->c:LR3/c;

    .line 268
    .line 269
    invoke-virtual {v8}, LR3/c;->a()J

    .line 270
    .line 271
    .line 272
    move-result-wide v8

    .line 273
    iget-object v10, v1, LR3/F$b;->m:LR3/F;

    .line 274
    .line 275
    iget-wide v10, v10, LR3/F;->k:J

    .line 276
    .line 277
    add-long/2addr v10, v13

    .line 278
    cmp-long v10, v8, v10

    .line 279
    .line 280
    if-lez v10, :cond_8

    .line 281
    .line 282
    iget-object v10, v1, LR3/F$b;->e:LC3/n;

    .line 283
    .line 284
    monitor-enter v10
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 285
    :try_start_4
    iput-boolean v0, v10, LC3/n;->b:Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 286
    .line 287
    :try_start_5
    monitor-exit v10

    .line 288
    iget-object v10, v1, LR3/F$b;->m:LR3/F;

    .line 289
    .line 290
    iget-object v11, v10, LR3/F;->T:Landroid/os/Handler;

    .line 291
    .line 292
    iget-object v10, v10, LR3/F;->Q:LR3/D;

    .line 293
    .line 294
    invoke-virtual {v11, v10}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 295
    .line 296
    .line 297
    move-wide v13, v8

    .line 298
    goto :goto_5

    .line 299
    :catchall_1
    move-exception v0

    .line 300
    :try_start_6
    monitor-exit v10
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 301
    :try_start_7
    throw v0

    .line 302
    :catch_0
    new-instance v0, Ljava/io/InterruptedIOException;

    .line 303
    .line 304
    invoke-direct {v0}, Ljava/io/InterruptedIOException;-><init>()V

    .line 305
    .line 306
    .line 307
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 308
    :cond_9
    if-ne v3, v7, :cond_a

    .line 309
    .line 310
    move v3, v0

    .line 311
    goto :goto_6

    .line 312
    :cond_a
    iget-object v7, v1, LR3/F$b;->c:LR3/c;

    .line 313
    .line 314
    invoke-virtual {v7}, LR3/c;->a()J

    .line 315
    .line 316
    .line 317
    move-result-wide v7

    .line 318
    cmp-long v5, v7, v5

    .line 319
    .line 320
    if-eqz v5, :cond_b

    .line 321
    .line 322
    iget-object v5, v1, LR3/F$b;->f:LZ3/E;

    .line 323
    .line 324
    iget-object v6, v1, LR3/F$b;->c:LR3/c;

    .line 325
    .line 326
    invoke-virtual {v6}, LR3/c;->a()J

    .line 327
    .line 328
    .line 329
    move-result-wide v6

    .line 330
    iput-wide v6, v5, LZ3/E;->a:J

    .line 331
    .line 332
    :cond_b
    :goto_6
    iget-object v5, v1, LR3/F$b;->b:LF3/A;

    .line 333
    .line 334
    invoke-static {v5}, LF3/m;->z(LF3/f;)V

    .line 335
    .line 336
    .line 337
    goto/16 :goto_0

    .line 338
    .line 339
    :goto_7
    if-eq v3, v7, :cond_c

    .line 340
    .line 341
    iget-object v2, v1, LR3/F$b;->c:LR3/c;

    .line 342
    .line 343
    invoke-virtual {v2}, LR3/c;->a()J

    .line 344
    .line 345
    .line 346
    move-result-wide v2

    .line 347
    cmp-long v2, v2, v5

    .line 348
    .line 349
    if-eqz v2, :cond_c

    .line 350
    .line 351
    iget-object v2, v1, LR3/F$b;->f:LZ3/E;

    .line 352
    .line 353
    iget-object v3, v1, LR3/F$b;->c:LR3/c;

    .line 354
    .line 355
    invoke-virtual {v3}, LR3/c;->a()J

    .line 356
    .line 357
    .line 358
    move-result-wide v3

    .line 359
    iput-wide v3, v2, LZ3/E;->a:J

    .line 360
    .line 361
    :cond_c
    iget-object v1, v1, LR3/F$b;->b:LF3/A;

    .line 362
    .line 363
    invoke-static {v1}, LF3/m;->z(LF3/f;)V

    .line 364
    .line 365
    .line 366
    throw v0

    .line 367
    :cond_d
    return-void
.end method
