.class public final LR3/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LR3/v$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR3/n$a;,
        LR3/n$b;
    }
.end annotation


# instance fields
.field public final a:LR3/n$a;

.field public final b:LF3/f$a;

.field public c:Lw4/e;

.field public final d:J

.field public final e:J

.field public final f:J

.field public final g:F

.field public final h:F

.field public i:Z


# direct methods
.method public constructor <init>(LF3/f$a;LZ3/k;)V
    .locals 2

    .line 1
    new-instance v0, Lw4/e;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LR3/n;->b:LF3/f$a;

    .line 10
    .line 11
    iput-object v0, p0, LR3/n;->c:Lw4/e;

    .line 12
    .line 13
    new-instance v1, LR3/n$a;

    .line 14
    .line 15
    invoke-direct {v1, p2, v0}, LR3/n$a;-><init>(LZ3/k;Lw4/e;)V

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, LR3/n;->a:LR3/n$a;

    .line 19
    .line 20
    iget-object p2, v1, LR3/n$a;->d:LF3/f$a;

    .line 21
    .line 22
    if-eq p1, p2, :cond_0

    .line 23
    .line 24
    iput-object p1, v1, LR3/n$a;->d:LF3/f$a;

    .line 25
    .line 26
    iget-object p1, v1, LR3/n$a;->b:Ljava/util/HashMap;

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/util/HashMap;->clear()V

    .line 29
    .line 30
    .line 31
    iget-object p1, v1, LR3/n$a;->c:Ljava/util/HashMap;

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/util/HashMap;->clear()V

    .line 34
    .line 35
    .line 36
    :cond_0
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    iput-wide p1, p0, LR3/n;->d:J

    .line 42
    .line 43
    iput-wide p1, p0, LR3/n;->e:J

    .line 44
    .line 45
    iput-wide p1, p0, LR3/n;->f:J

    .line 46
    .line 47
    const p1, -0x800001

    .line 48
    .line 49
    .line 50
    iput p1, p0, LR3/n;->g:F

    .line 51
    .line 52
    iput p1, p0, LR3/n;->h:F

    .line 53
    .line 54
    const/4 p1, 0x1

    .line 55
    iput-boolean p1, p0, LR3/n;->i:Z

    .line 56
    .line 57
    return-void
.end method

.method public static f(Ljava/lang/Class;LF3/f$a;)LR3/v$a;
    .locals 1

    .line 1
    :try_start_0
    const-class v0, LF3/f$a;

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, LR3/v$a;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    return-object p0

    .line 22
    :catch_0
    move-exception p0

    .line 23
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    throw p1
.end method


# virtual methods
.method public final a(Lw4/e;)V
    .locals 1

    .line 1
    iput-object p1, p0, LR3/n;->c:Lw4/e;

    .line 2
    .line 3
    iget-object p0, p0, LR3/n;->a:LR3/n$a;

    .line 4
    .line 5
    iput-object p1, p0, LR3/n$a;->f:Lw4/e;

    .line 6
    .line 7
    iget-object v0, p0, LR3/n$a;->a:LZ3/k;

    .line 8
    .line 9
    monitor-enter v0

    .line 10
    :try_start_0
    iput-object p1, v0, LZ3/k;->c:Lw4/e;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    monitor-exit v0

    .line 13
    iget-object p0, p0, LR3/n$a;->c:Ljava/util/HashMap;

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, LR3/v$a;

    .line 34
    .line 35
    invoke-interface {v0, p1}, LR3/v$a;->a(Lw4/e;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    return-void

    .line 40
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    throw p0

    .line 42
    :catchall_0
    move-exception p0

    .line 43
    goto :goto_1
.end method

.method public final b(Lz3/w;)LR3/v;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, v1, Lz3/w;->b:Lz3/w$g;

    .line 7
    .line 8
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget-object v3, v1, Lz3/w;->b:Lz3/w$g;

    .line 12
    .line 13
    iget-object v3, v3, Lz3/w$g;->a:Landroid/net/Uri;

    .line 14
    .line 15
    invoke-virtual {v3}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    const/4 v4, 0x0

    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    const-string v5, "ssai"

    .line 23
    .line 24
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-nez v3, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    throw v4

    .line 32
    :cond_1
    :goto_0
    iget-object v3, v1, Lz3/w;->b:Lz3/w$g;

    .line 33
    .line 34
    iget-object v3, v3, Lz3/w$g;->b:Ljava/lang/String;

    .line 35
    .line 36
    const-string v5, "application/x-image-uri"

    .line 37
    .line 38
    invoke-static {v3, v5}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-nez v3, :cond_10

    .line 43
    .line 44
    iget-object v3, v1, Lz3/w;->b:Lz3/w$g;

    .line 45
    .line 46
    iget-object v4, v3, Lz3/w$g;->a:Landroid/net/Uri;

    .line 47
    .line 48
    iget-object v3, v3, Lz3/w$g;->b:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v4, v3}, LC3/d0;->F(Landroid/net/Uri;Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    iget-object v4, v1, Lz3/w;->b:Lz3/w$g;

    .line 55
    .line 56
    iget-wide v4, v4, Lz3/w$g;->h:J

    .line 57
    .line 58
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    cmp-long v4, v4, v6

    .line 64
    .line 65
    if-eqz v4, :cond_2

    .line 66
    .line 67
    iget-object v4, v0, LR3/n;->a:LR3/n$a;

    .line 68
    .line 69
    iget-object v4, v4, LR3/n$a;->a:LZ3/k;

    .line 70
    .line 71
    monitor-enter v4

    .line 72
    :try_start_0
    iput v2, v4, LZ3/k;->e:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 73
    .line 74
    monitor-exit v4

    .line 75
    iget-object v4, v0, LR3/n;->a:LR3/n$a;

    .line 76
    .line 77
    iget-object v5, v4, LR3/n$a;->a:LZ3/k;

    .line 78
    .line 79
    monitor-enter v5

    .line 80
    :try_start_1
    iput v2, v5, LZ3/k;->f:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 81
    .line 82
    monitor-exit v5

    .line 83
    goto :goto_1

    .line 84
    :catchall_0
    move-exception v0

    .line 85
    :try_start_2
    monitor-exit v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 86
    throw v0

    .line 87
    :catchall_1
    move-exception v0

    .line 88
    :try_start_3
    monitor-exit v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 89
    throw v0

    .line 90
    :cond_2
    :goto_1
    :try_start_4
    iget-object v4, v0, LR3/n;->a:LR3/n$a;

    .line 91
    .line 92
    invoke-virtual {v4, v3}, LR3/n$a;->a(I)LR3/v$a;

    .line 93
    .line 94
    .line 95
    move-result-object v3
    :try_end_4
    .catch Ljava/lang/ClassNotFoundException; {:try_start_4 .. :try_end_4} :catch_0

    .line 96
    iget-object v4, v1, Lz3/w;->c:Lz3/w$f;

    .line 97
    .line 98
    invoke-virtual {v4}, Lz3/w$f;->a()Lz3/w$f$a;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    iget-object v5, v1, Lz3/w;->c:Lz3/w$f;

    .line 103
    .line 104
    iget-wide v8, v5, Lz3/w$f;->a:J

    .line 105
    .line 106
    cmp-long v8, v8, v6

    .line 107
    .line 108
    if-nez v8, :cond_3

    .line 109
    .line 110
    iget-wide v8, v0, LR3/n;->d:J

    .line 111
    .line 112
    iput-wide v8, v4, Lz3/w$f$a;->a:J

    .line 113
    .line 114
    :cond_3
    iget v8, v5, Lz3/w$f;->d:F

    .line 115
    .line 116
    const v9, -0x800001

    .line 117
    .line 118
    .line 119
    cmpl-float v8, v8, v9

    .line 120
    .line 121
    if-nez v8, :cond_4

    .line 122
    .line 123
    iget v8, v0, LR3/n;->g:F

    .line 124
    .line 125
    iput v8, v4, Lz3/w$f$a;->d:F

    .line 126
    .line 127
    :cond_4
    iget v8, v5, Lz3/w$f;->e:F

    .line 128
    .line 129
    cmpl-float v8, v8, v9

    .line 130
    .line 131
    if-nez v8, :cond_5

    .line 132
    .line 133
    iget v8, v0, LR3/n;->h:F

    .line 134
    .line 135
    iput v8, v4, Lz3/w$f$a;->e:F

    .line 136
    .line 137
    :cond_5
    iget-wide v8, v5, Lz3/w$f;->b:J

    .line 138
    .line 139
    cmp-long v8, v8, v6

    .line 140
    .line 141
    if-nez v8, :cond_6

    .line 142
    .line 143
    iget-wide v8, v0, LR3/n;->e:J

    .line 144
    .line 145
    iput-wide v8, v4, Lz3/w$f$a;->b:J

    .line 146
    .line 147
    :cond_6
    iget-wide v8, v5, Lz3/w$f;->c:J

    .line 148
    .line 149
    cmp-long v5, v8, v6

    .line 150
    .line 151
    if-nez v5, :cond_7

    .line 152
    .line 153
    iget-wide v5, v0, LR3/n;->f:J

    .line 154
    .line 155
    iput-wide v5, v4, Lz3/w$f$a;->c:J

    .line 156
    .line 157
    :cond_7
    new-instance v5, Lz3/w$f;

    .line 158
    .line 159
    invoke-direct {v5, v4}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 160
    .line 161
    .line 162
    iget-object v4, v1, Lz3/w;->c:Lz3/w$f;

    .line 163
    .line 164
    invoke-virtual {v5, v4}, Lz3/w$f;->equals(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v4

    .line 168
    if-nez v4, :cond_8

    .line 169
    .line 170
    invoke-virtual {v1}, Lz3/w;->a()Lz3/w$b;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    invoke-virtual {v5}, Lz3/w$f;->a()Lz3/w$f$a;

    .line 175
    .line 176
    .line 177
    move-result-object v4

    .line 178
    iput-object v4, v1, Lz3/w$b;->l:Lz3/w$f$a;

    .line 179
    .line 180
    invoke-virtual {v1}, Lz3/w$b;->a()Lz3/w;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    :cond_8
    invoke-interface {v3, v1}, LR3/v$a;->b(Lz3/w;)LR3/v;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    iget-object v4, v1, Lz3/w;->b:Lz3/w$g;

    .line 189
    .line 190
    iget-object v4, v4, Lz3/w$g;->g:LUf/E;

    .line 191
    .line 192
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 193
    .line 194
    .line 195
    move-result v5

    .line 196
    const/4 v6, 0x0

    .line 197
    if-nez v5, :cond_c

    .line 198
    .line 199
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 200
    .line 201
    .line 202
    move-result v5

    .line 203
    add-int/2addr v5, v2

    .line 204
    new-array v5, v5, [LR3/v;

    .line 205
    .line 206
    aput-object v3, v5, v6

    .line 207
    .line 208
    move v3, v6

    .line 209
    :goto_2
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 210
    .line 211
    .line 212
    move-result v7

    .line 213
    if-ge v3, v7, :cond_b

    .line 214
    .line 215
    iget-boolean v7, v0, LR3/n;->i:Z

    .line 216
    .line 217
    const/4 v8, -0x1

    .line 218
    if-eqz v7, :cond_a

    .line 219
    .line 220
    new-instance v7, Lz3/r$a;

    .line 221
    .line 222
    invoke-direct {v7}, Lz3/r$a;-><init>()V

    .line 223
    .line 224
    .line 225
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v9

    .line 229
    check-cast v9, Lz3/w$j;

    .line 230
    .line 231
    iget-object v9, v9, Lz3/w$j;->b:Ljava/lang/String;

    .line 232
    .line 233
    invoke-static {v9}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v9

    .line 237
    iput-object v9, v7, Lz3/r$a;->n:Ljava/lang/String;

    .line 238
    .line 239
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v9

    .line 243
    check-cast v9, Lz3/w$j;

    .line 244
    .line 245
    iget-object v9, v9, Lz3/w$j;->c:Ljava/lang/String;

    .line 246
    .line 247
    iput-object v9, v7, Lz3/r$a;->d:Ljava/lang/String;

    .line 248
    .line 249
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v9

    .line 253
    check-cast v9, Lz3/w$j;

    .line 254
    .line 255
    iget v9, v9, Lz3/w$j;->d:I

    .line 256
    .line 257
    iput v9, v7, Lz3/r$a;->e:I

    .line 258
    .line 259
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v9

    .line 263
    check-cast v9, Lz3/w$j;

    .line 264
    .line 265
    iget v9, v9, Lz3/w$j;->e:I

    .line 266
    .line 267
    iput v9, v7, Lz3/r$a;->f:I

    .line 268
    .line 269
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v9

    .line 273
    check-cast v9, Lz3/w$j;

    .line 274
    .line 275
    iget-object v9, v9, Lz3/w$j;->f:Ljava/lang/String;

    .line 276
    .line 277
    iput-object v9, v7, Lz3/r$a;->b:Ljava/lang/String;

    .line 278
    .line 279
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v9

    .line 283
    check-cast v9, Lz3/w$j;

    .line 284
    .line 285
    iget-object v9, v9, Lz3/w$j;->g:Ljava/lang/String;

    .line 286
    .line 287
    iput-object v9, v7, Lz3/r$a;->a:Ljava/lang/String;

    .line 288
    .line 289
    new-instance v9, Lz3/r;

    .line 290
    .line 291
    invoke-direct {v9, v7}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 292
    .line 293
    .line 294
    new-instance v7, LH6/b;

    .line 295
    .line 296
    const/4 v10, 0x2

    .line 297
    invoke-direct {v7, v0, v10, v9}, LH6/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 298
    .line 299
    .line 300
    iget-object v13, v0, LR3/n;->b:LF3/f$a;

    .line 301
    .line 302
    new-instance v14, LA6/k;

    .line 303
    .line 304
    invoke-direct {v14, v7}, LA6/k;-><init>(Ljava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    new-instance v7, Landroidx/media3/exoplayer/drm/d;

    .line 308
    .line 309
    invoke-direct {v7}, Landroidx/media3/exoplayer/drm/d;-><init>()V

    .line 310
    .line 311
    .line 312
    new-instance v10, LV3/h;

    .line 313
    .line 314
    invoke-direct {v10, v8}, LV3/h;-><init>(I)V

    .line 315
    .line 316
    .line 317
    iget-object v8, v0, LR3/n;->c:Lw4/e;

    .line 318
    .line 319
    invoke-virtual {v8, v9}, Lw4/e;->a(Lz3/r;)Z

    .line 320
    .line 321
    .line 322
    move-result v8

    .line 323
    if-eqz v8, :cond_9

    .line 324
    .line 325
    invoke-virtual {v9}, Lz3/r;->a()Lz3/r$a;

    .line 326
    .line 327
    .line 328
    move-result-object v8

    .line 329
    const-string v11, "application/x-media3-cues"

    .line 330
    .line 331
    invoke-static {v11}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v11

    .line 335
    iput-object v11, v8, Lz3/r$a;->n:Ljava/lang/String;

    .line 336
    .line 337
    iget-object v11, v9, Lz3/r;->o:Ljava/lang/String;

    .line 338
    .line 339
    iput-object v11, v8, Lz3/r$a;->j:Ljava/lang/String;

    .line 340
    .line 341
    iget-object v11, v0, LR3/n;->c:Lw4/e;

    .line 342
    .line 343
    invoke-virtual {v11, v9}, Lw4/e;->b(Lz3/r;)I

    .line 344
    .line 345
    .line 346
    move-result v9

    .line 347
    iput v9, v8, Lz3/r$a;->L:I

    .line 348
    .line 349
    new-instance v9, Lz3/r;

    .line 350
    .line 351
    invoke-direct {v9, v8}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 352
    .line 353
    .line 354
    :cond_9
    move-object/from16 v18, v9

    .line 355
    .line 356
    add-int/lit8 v8, v3, 0x1

    .line 357
    .line 358
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v9

    .line 362
    check-cast v9, Lz3/w$j;

    .line 363
    .line 364
    iget-object v9, v9, Lz3/w$j;->a:Landroid/net/Uri;

    .line 365
    .line 366
    invoke-virtual {v9}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v9

    .line 370
    invoke-static {v9}, Lz3/w;->c(Ljava/lang/String;)Lz3/w;

    .line 371
    .line 372
    .line 373
    move-result-object v12

    .line 374
    iget-object v9, v12, Lz3/w;->b:Lz3/w$g;

    .line 375
    .line 376
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 377
    .line 378
    .line 379
    new-instance v11, LR3/G;

    .line 380
    .line 381
    invoke-interface {v7, v12}, Landroidx/media3/exoplayer/drm/l;->get(Lz3/w;)Landroidx/media3/exoplayer/drm/k;

    .line 382
    .line 383
    .line 384
    move-result-object v15

    .line 385
    const/high16 v17, 0x100000

    .line 386
    .line 387
    move-object/from16 v16, v10

    .line 388
    .line 389
    invoke-direct/range {v11 .. v18}, LR3/G;-><init>(Lz3/w;LF3/f$a;LA6/k;Landroidx/media3/exoplayer/drm/k;LV3/i;ILz3/r;)V

    .line 390
    .line 391
    .line 392
    aput-object v11, v5, v8

    .line 393
    .line 394
    goto :goto_3

    .line 395
    :cond_a
    iget-object v7, v0, LR3/n;->b:LF3/f$a;

    .line 396
    .line 397
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 398
    .line 399
    .line 400
    new-instance v9, LV3/h;

    .line 401
    .line 402
    invoke-direct {v9, v8}, LV3/h;-><init>(I)V

    .line 403
    .line 404
    .line 405
    add-int/lit8 v8, v3, 0x1

    .line 406
    .line 407
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 408
    .line 409
    .line 410
    move-result-object v10

    .line 411
    check-cast v10, Lz3/w$j;

    .line 412
    .line 413
    new-instance v11, LR3/O;

    .line 414
    .line 415
    invoke-direct {v11, v10, v7, v9}, LR3/O;-><init>(Lz3/w$j;LF3/f$a;LV3/i;)V

    .line 416
    .line 417
    .line 418
    aput-object v11, v5, v8

    .line 419
    .line 420
    :goto_3
    add-int/2addr v3, v2

    .line 421
    goto/16 :goto_2

    .line 422
    .line 423
    :cond_b
    new-instance v3, LR3/B;

    .line 424
    .line 425
    invoke-direct {v3, v5}, LR3/B;-><init>([LR3/v;)V

    .line 426
    .line 427
    .line 428
    :cond_c
    iget-object v0, v1, Lz3/w;->e:Lz3/w$d;

    .line 429
    .line 430
    iget-wide v4, v0, Lz3/w$c;->b:J

    .line 431
    .line 432
    const-wide/16 v7, 0x0

    .line 433
    .line 434
    cmp-long v4, v4, v7

    .line 435
    .line 436
    if-nez v4, :cond_d

    .line 437
    .line 438
    iget-wide v4, v0, Lz3/w$c;->d:J

    .line 439
    .line 440
    const-wide/high16 v9, -0x8000000000000000L

    .line 441
    .line 442
    cmp-long v4, v4, v9

    .line 443
    .line 444
    if-nez v4, :cond_d

    .line 445
    .line 446
    iget-boolean v0, v0, Lz3/w$c;->f:Z

    .line 447
    .line 448
    if-nez v0, :cond_d

    .line 449
    .line 450
    goto :goto_4

    .line 451
    :cond_d
    new-instance v0, LR3/e$a;

    .line 452
    .line 453
    invoke-direct {v0, v3}, LR3/e$a;-><init>(LR3/v;)V

    .line 454
    .line 455
    .line 456
    iget-object v3, v1, Lz3/w;->e:Lz3/w$d;

    .line 457
    .line 458
    iget-wide v4, v3, Lz3/w$c;->b:J

    .line 459
    .line 460
    cmp-long v7, v4, v7

    .line 461
    .line 462
    if-ltz v7, :cond_e

    .line 463
    .line 464
    move v6, v2

    .line 465
    :cond_e
    invoke-static {v6}, LF3/m;->n(Z)V

    .line 466
    .line 467
    .line 468
    iget-boolean v6, v0, LR3/e$a;->h:Z

    .line 469
    .line 470
    xor-int/2addr v6, v2

    .line 471
    invoke-static {v6}, LF3/m;->y(Z)V

    .line 472
    .line 473
    .line 474
    iput-wide v4, v0, LR3/e$a;->b:J

    .line 475
    .line 476
    iget-wide v4, v3, Lz3/w$c;->d:J

    .line 477
    .line 478
    iget-boolean v6, v0, LR3/e$a;->h:Z

    .line 479
    .line 480
    xor-int/2addr v6, v2

    .line 481
    invoke-static {v6}, LF3/m;->y(Z)V

    .line 482
    .line 483
    .line 484
    iput-wide v4, v0, LR3/e$a;->c:J

    .line 485
    .line 486
    iget-boolean v4, v3, Lz3/w$c;->g:Z

    .line 487
    .line 488
    xor-int/2addr v4, v2

    .line 489
    iget-boolean v5, v0, LR3/e$a;->h:Z

    .line 490
    .line 491
    xor-int/2addr v5, v2

    .line 492
    invoke-static {v5}, LF3/m;->y(Z)V

    .line 493
    .line 494
    .line 495
    iput-boolean v4, v0, LR3/e$a;->d:Z

    .line 496
    .line 497
    iget-boolean v4, v3, Lz3/w$c;->e:Z

    .line 498
    .line 499
    iget-boolean v5, v0, LR3/e$a;->h:Z

    .line 500
    .line 501
    xor-int/2addr v5, v2

    .line 502
    invoke-static {v5}, LF3/m;->y(Z)V

    .line 503
    .line 504
    .line 505
    iput-boolean v4, v0, LR3/e$a;->e:Z

    .line 506
    .line 507
    iget-boolean v4, v3, Lz3/w$c;->f:Z

    .line 508
    .line 509
    iget-boolean v5, v0, LR3/e$a;->h:Z

    .line 510
    .line 511
    xor-int/2addr v5, v2

    .line 512
    invoke-static {v5}, LF3/m;->y(Z)V

    .line 513
    .line 514
    .line 515
    iput-boolean v4, v0, LR3/e$a;->f:Z

    .line 516
    .line 517
    iget-boolean v3, v3, Lz3/w$c;->h:Z

    .line 518
    .line 519
    iget-boolean v4, v0, LR3/e$a;->h:Z

    .line 520
    .line 521
    xor-int/2addr v4, v2

    .line 522
    invoke-static {v4}, LF3/m;->y(Z)V

    .line 523
    .line 524
    .line 525
    iput-boolean v3, v0, LR3/e$a;->g:Z

    .line 526
    .line 527
    iget-boolean v3, v0, LR3/e$a;->h:Z

    .line 528
    .line 529
    xor-int/2addr v3, v2

    .line 530
    invoke-static {v3}, LF3/m;->y(Z)V

    .line 531
    .line 532
    .line 533
    iput-boolean v2, v0, LR3/e$a;->h:Z

    .line 534
    .line 535
    new-instance v3, LR3/e;

    .line 536
    .line 537
    invoke-direct {v3, v0}, LR3/e;-><init>(LR3/e$a;)V

    .line 538
    .line 539
    .line 540
    :goto_4
    iget-object v0, v1, Lz3/w;->b:Lz3/w$g;

    .line 541
    .line 542
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 543
    .line 544
    .line 545
    iget-object v0, v1, Lz3/w;->b:Lz3/w$g;

    .line 546
    .line 547
    iget-object v0, v0, Lz3/w$g;->d:Lz3/w$a;

    .line 548
    .line 549
    if-nez v0, :cond_f

    .line 550
    .line 551
    return-object v3

    .line 552
    :cond_f
    const-string v0, "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider."

    .line 553
    .line 554
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V

    .line 555
    .line 556
    .line 557
    return-object v3

    .line 558
    :catch_0
    move-exception v0

    .line 559
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 560
    .line 561
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/Throwable;)V

    .line 562
    .line 563
    .line 564
    throw v1

    .line 565
    :cond_10
    iget-object v0, v1, Lz3/w;->b:Lz3/w$g;

    .line 566
    .line 567
    iget-wide v0, v0, Lz3/w$g;->h:J

    .line 568
    .line 569
    sget v0, LC3/d0;->a:I

    .line 570
    .line 571
    throw v4
.end method

.method public final c(Z)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iput-boolean p1, p0, LR3/n;->i:Z

    .line 2
    .line 3
    iget-object p0, p0, LR3/n;->a:LR3/n$a;

    .line 4
    .line 5
    iput-boolean p1, p0, LR3/n$a;->e:Z

    .line 6
    .line 7
    iget-object v0, p0, LR3/n$a;->a:LZ3/k;

    .line 8
    .line 9
    monitor-enter v0

    .line 10
    :try_start_0
    iput-boolean p1, v0, LZ3/k;->b:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    monitor-exit v0

    .line 13
    iget-object p0, p0, LR3/n$a;->c:Ljava/util/HashMap;

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, LR3/v$a;

    .line 34
    .line 35
    invoke-interface {v0, p1}, LR3/v$a;->c(Z)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    return-void

    .line 40
    :catchall_0
    move-exception p0

    .line 41
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    throw p0
.end method

.method public final d()V
    .locals 0

    .line 1
    iget-object p0, p0, LR3/n;->a:LR3/n$a;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final e(I)V
    .locals 0

    .line 1
    iget-object p0, p0, LR3/n;->a:LR3/n$a;

    .line 2
    .line 3
    iput p1, p0, LR3/n$a;->g:I

    .line 4
    .line 5
    iget-object p0, p0, LR3/n$a;->a:LZ3/k;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iput p1, p0, LZ3/k;->d:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    monitor-exit p0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    throw p1
.end method
