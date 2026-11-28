.class public final Lqk/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lok/d;


# static fields
.field public static final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Lnk/g;

.field public final b:Lok/f;

.field public final c:Lqk/f;

.field public volatile d:Lqk/r;

.field public final e:Ljk/z;

.field public volatile f:Z


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    const-string v8, ":method"

    .line 2
    .line 3
    const-string v9, ":path"

    .line 4
    .line 5
    const-string v0, "connection"

    .line 6
    .line 7
    const-string v1, "host"

    .line 8
    .line 9
    const-string v2, "keep-alive"

    .line 10
    .line 11
    const-string v3, "proxy-connection"

    .line 12
    .line 13
    const-string v4, "te"

    .line 14
    .line 15
    const-string v5, "transfer-encoding"

    .line 16
    .line 17
    const-string v6, "encoding"

    .line 18
    .line 19
    const-string v7, "upgrade"

    .line 20
    .line 21
    const-string v10, ":scheme"

    .line 22
    .line 23
    const-string v11, ":authority"

    .line 24
    .line 25
    filled-new-array/range {v0 .. v11}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, Lkk/b;->l([Ljava/lang/Object;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sput-object v0, Lqk/p;->g:Ljava/util/List;

    .line 34
    .line 35
    const-string v5, "te"

    .line 36
    .line 37
    const-string v6, "transfer-encoding"

    .line 38
    .line 39
    const-string v1, "connection"

    .line 40
    .line 41
    const-string v2, "host"

    .line 42
    .line 43
    const-string v3, "keep-alive"

    .line 44
    .line 45
    const-string v4, "proxy-connection"

    .line 46
    .line 47
    const-string v7, "encoding"

    .line 48
    .line 49
    const-string v8, "upgrade"

    .line 50
    .line 51
    filled-new-array/range {v1 .. v8}, [Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {v0}, Lkk/b;->l([Ljava/lang/Object;)Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    sput-object v0, Lqk/p;->h:Ljava/util/List;

    .line 60
    .line 61
    return-void
.end method

.method public constructor <init>(Ljk/y;Lnk/g;Lok/f;Lqk/f;)V
    .locals 1

    .line 1
    const-string v0, "client"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "connection"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "http2Connection"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p2, p0, Lqk/p;->a:Lnk/g;

    .line 20
    .line 21
    iput-object p3, p0, Lqk/p;->b:Lok/f;

    .line 22
    .line 23
    iput-object p4, p0, Lqk/p;->c:Lqk/f;

    .line 24
    .line 25
    sget-object p2, Ljk/z;->H2_PRIOR_KNOWLEDGE:Ljk/z;

    .line 26
    .line 27
    iget-object p1, p1, Ljk/y;->V:Ljava/util/List;

    .line 28
    .line 29
    invoke-interface {p1, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    sget-object p2, Ljk/z;->HTTP_2:Ljk/z;

    .line 37
    .line 38
    :goto_0
    iput-object p2, p0, Lqk/p;->e:Ljk/z;

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 0

    .line 1
    iget-object p0, p0, Lqk/p;->d:Lqk/r;

    .line 2
    .line 3
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lqk/r;->f()Lqk/r$a;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Lqk/r$a;->close()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final b()Lnk/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lqk/p;->a:Lnk/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c(Ljk/D;)Lwk/I;
    .locals 0

    .line 1
    iget-object p0, p0, Lqk/p;->d:Lqk/r;

    .line 2
    .line 3
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lqk/r;->i:Lqk/r$b;

    .line 7
    .line 8
    return-object p0
.end method

.method public final cancel()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lqk/p;->f:Z

    .line 3
    .line 4
    iget-object p0, p0, Lqk/p;->d:Lqk/r;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    sget-object v0, Lqk/b;->CANCEL:Lqk/b;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lqk/r;->e(Lqk/b;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final d(Ljk/A;)V
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    const-string v1, "request"

    .line 3
    .line 4
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lqk/p;->d:Lqk/r;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v1, p1, Ljk/A;->d:Ljk/C;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    move v1, v0

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    move v1, v2

    .line 20
    :goto_0
    new-instance v3, Ljava/util/ArrayList;

    .line 21
    .line 22
    iget-object v4, p1, Ljk/A;->c:Ljk/t;

    .line 23
    .line 24
    invoke-virtual {v4}, Ljk/t;->size()I

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    add-int/lit8 v5, v5, 0x4

    .line 29
    .line 30
    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 31
    .line 32
    .line 33
    new-instance v5, Lqk/c;

    .line 34
    .line 35
    sget-object v6, Lqk/c;->f:Lwk/i;

    .line 36
    .line 37
    iget-object v7, p1, Ljk/A;->b:Ljava/lang/String;

    .line 38
    .line 39
    invoke-direct {v5, v6, v7}, Lqk/c;-><init>(Lwk/i;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    new-instance v5, Lqk/c;

    .line 46
    .line 47
    sget-object v6, Lqk/c;->g:Lwk/i;

    .line 48
    .line 49
    const-string v7, "url"

    .line 50
    .line 51
    iget-object v8, p1, Ljk/A;->a:Ljk/u;

    .line 52
    .line 53
    invoke-static {v8, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v8}, Ljk/u;->b()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v7

    .line 60
    invoke-virtual {v8}, Ljk/u;->d()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v9

    .line 64
    if-eqz v9, :cond_2

    .line 65
    .line 66
    new-instance v10, Ljava/lang/StringBuilder;

    .line 67
    .line 68
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const/16 v7, 0x3f

    .line 75
    .line 76
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v7

    .line 86
    :cond_2
    invoke-direct {v5, v6, v7}, Lqk/c;-><init>(Lwk/i;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    const-string v5, "Host"

    .line 93
    .line 94
    iget-object p1, p1, Ljk/A;->c:Ljk/t;

    .line 95
    .line 96
    invoke-virtual {p1, v5}, Ljk/t;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    if-eqz p1, :cond_3

    .line 101
    .line 102
    new-instance v5, Lqk/c;

    .line 103
    .line 104
    sget-object v6, Lqk/c;->i:Lwk/i;

    .line 105
    .line 106
    invoke-direct {v5, v6, p1}, Lqk/c;-><init>(Lwk/i;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    :cond_3
    new-instance p1, Lqk/c;

    .line 113
    .line 114
    sget-object v5, Lqk/c;->h:Lwk/i;

    .line 115
    .line 116
    iget-object v6, v8, Ljk/u;->a:Ljava/lang/String;

    .line 117
    .line 118
    invoke-direct {p1, v5, v6}, Lqk/c;-><init>(Lwk/i;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v3, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    invoke-virtual {v4}, Ljk/t;->size()I

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    move v5, v2

    .line 129
    :goto_1
    if-ge v5, p1, :cond_6

    .line 130
    .line 131
    invoke-virtual {v4, v5}, Ljk/t;->e(I)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v6

    .line 135
    sget-object v7, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 136
    .line 137
    const-string v8, "US"

    .line 138
    .line 139
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v6, v7}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v6

    .line 146
    const-string v7, "this as java.lang.String).toLowerCase(locale)"

    .line 147
    .line 148
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    sget-object v7, Lqk/p;->g:Ljava/util/List;

    .line 152
    .line 153
    invoke-interface {v7, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v7

    .line 157
    if-eqz v7, :cond_4

    .line 158
    .line 159
    const-string v7, "te"

    .line 160
    .line 161
    invoke-virtual {v6, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v7

    .line 165
    if-eqz v7, :cond_5

    .line 166
    .line 167
    invoke-virtual {v4, v5}, Ljk/t;->q(I)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v7

    .line 171
    const-string v8, "trailers"

    .line 172
    .line 173
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v7

    .line 177
    if-eqz v7, :cond_5

    .line 178
    .line 179
    :cond_4
    new-instance v7, Lqk/c;

    .line 180
    .line 181
    invoke-virtual {v4, v5}, Ljk/t;->q(I)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v8

    .line 185
    invoke-direct {v7, v6, v8}, Lqk/c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    :cond_5
    add-int/2addr v5, v0

    .line 192
    goto :goto_1

    .line 193
    :cond_6
    iget-object v8, p0, Lqk/p;->c:Lqk/f;

    .line 194
    .line 195
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 196
    .line 197
    .line 198
    xor-int/lit8 v9, v1, 0x1

    .line 199
    .line 200
    iget-object p1, v8, Lqk/f;->Y:Lqk/s;

    .line 201
    .line 202
    monitor-enter p1

    .line 203
    :try_start_0
    monitor-enter v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 204
    :try_start_1
    iget v4, v8, Lqk/f;->e:I

    .line 205
    .line 206
    const v5, 0x3fffffff    # 1.9999999f

    .line 207
    .line 208
    .line 209
    if-le v4, v5, :cond_7

    .line 210
    .line 211
    sget-object v4, Lqk/b;->REFUSED_STREAM:Lqk/b;

    .line 212
    .line 213
    invoke-virtual {v8, v4}, Lqk/f;->i(Lqk/b;)V

    .line 214
    .line 215
    .line 216
    goto :goto_2

    .line 217
    :catchall_0
    move-exception v0

    .line 218
    move-object p0, v0

    .line 219
    goto/16 :goto_4

    .line 220
    .line 221
    :cond_7
    :goto_2
    iget-boolean v4, v8, Lqk/f;->f:Z

    .line 222
    .line 223
    if-nez v4, :cond_d

    .line 224
    .line 225
    iget v7, v8, Lqk/f;->e:I

    .line 226
    .line 227
    add-int/lit8 v4, v7, 0x2

    .line 228
    .line 229
    iput v4, v8, Lqk/f;->e:I

    .line 230
    .line 231
    new-instance v6, Lqk/r;

    .line 232
    .line 233
    const/4 v11, 0x0

    .line 234
    const/4 v10, 0x0

    .line 235
    invoke-direct/range {v6 .. v11}, Lqk/r;-><init>(ILqk/f;ZZLjk/t;)V

    .line 236
    .line 237
    .line 238
    if-eqz v1, :cond_9

    .line 239
    .line 240
    iget-wide v4, v8, Lqk/f;->V:J

    .line 241
    .line 242
    iget-wide v10, v8, Lqk/f;->W:J

    .line 243
    .line 244
    cmp-long v1, v4, v10

    .line 245
    .line 246
    if-gez v1, :cond_9

    .line 247
    .line 248
    iget-wide v4, v6, Lqk/r;->e:J

    .line 249
    .line 250
    iget-wide v10, v6, Lqk/r;->f:J

    .line 251
    .line 252
    cmp-long v1, v4, v10

    .line 253
    .line 254
    if-ltz v1, :cond_8

    .line 255
    .line 256
    goto :goto_3

    .line 257
    :cond_8
    move v0, v2

    .line 258
    :cond_9
    :goto_3
    invoke-virtual {v6}, Lqk/r;->h()Z

    .line 259
    .line 260
    .line 261
    move-result v1

    .line 262
    if-eqz v1, :cond_a

    .line 263
    .line 264
    iget-object v1, v8, Lqk/f;->b:Ljava/util/LinkedHashMap;

    .line 265
    .line 266
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    invoke-interface {v1, v2, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    :cond_a
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 274
    .line 275
    :try_start_2
    monitor-exit v8

    .line 276
    iget-object v1, v8, Lqk/f;->Y:Lqk/s;

    .line 277
    .line 278
    invoke-virtual {v1, v9, v7, v3}, Lqk/s;->i(ZILjava/util/ArrayList;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 279
    .line 280
    .line 281
    monitor-exit p1

    .line 282
    if-eqz v0, :cond_b

    .line 283
    .line 284
    iget-object p1, v8, Lqk/f;->Y:Lqk/s;

    .line 285
    .line 286
    invoke-virtual {p1}, Lqk/s;->flush()V

    .line 287
    .line 288
    .line 289
    :cond_b
    iput-object v6, p0, Lqk/p;->d:Lqk/r;

    .line 290
    .line 291
    iget-boolean p1, p0, Lqk/p;->f:Z

    .line 292
    .line 293
    if-nez p1, :cond_c

    .line 294
    .line 295
    iget-object p1, p0, Lqk/p;->d:Lqk/r;

    .line 296
    .line 297
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 298
    .line 299
    .line 300
    iget-object p1, p1, Lqk/r;->k:Lqk/r$c;

    .line 301
    .line 302
    iget-object v0, p0, Lqk/p;->b:Lok/f;

    .line 303
    .line 304
    iget v0, v0, Lok/f;->g:I

    .line 305
    .line 306
    int-to-long v0, v0

    .line 307
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 308
    .line 309
    invoke-virtual {p1, v0, v1}, Lwk/J;->g(J)Lwk/J;

    .line 310
    .line 311
    .line 312
    iget-object p1, p0, Lqk/p;->d:Lqk/r;

    .line 313
    .line 314
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 315
    .line 316
    .line 317
    iget-object p1, p1, Lqk/r;->l:Lqk/r$c;

    .line 318
    .line 319
    iget-object p0, p0, Lqk/p;->b:Lok/f;

    .line 320
    .line 321
    iget p0, p0, Lok/f;->h:I

    .line 322
    .line 323
    int-to-long v0, p0

    .line 324
    invoke-virtual {p1, v0, v1}, Lwk/J;->g(J)Lwk/J;

    .line 325
    .line 326
    .line 327
    return-void

    .line 328
    :cond_c
    iget-object p0, p0, Lqk/p;->d:Lqk/r;

    .line 329
    .line 330
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 331
    .line 332
    .line 333
    sget-object p1, Lqk/b;->CANCEL:Lqk/b;

    .line 334
    .line 335
    invoke-virtual {p0, p1}, Lqk/r;->e(Lqk/b;)V

    .line 336
    .line 337
    .line 338
    new-instance p0, Ljava/io/IOException;

    .line 339
    .line 340
    const-string p1, "Canceled"

    .line 341
    .line 342
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    throw p0

    .line 346
    :catchall_1
    move-exception v0

    .line 347
    move-object p0, v0

    .line 348
    goto :goto_5

    .line 349
    :cond_d
    :try_start_3
    new-instance p0, Lqk/a;

    .line 350
    .line 351
    invoke-direct {p0}, Ljava/io/IOException;-><init>()V

    .line 352
    .line 353
    .line 354
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 355
    :goto_4
    :try_start_4
    monitor-exit v8

    .line 356
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 357
    :goto_5
    monitor-exit p1

    .line 358
    throw p0
.end method

.method public final e(Ljk/A;J)Lwk/G;
    .locals 0

    .line 1
    const-string p2, "request"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lqk/p;->d:Lqk/r;

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lqk/r;->f()Lqk/r$a;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final f(Z)Ljk/D$a;
    .locals 9

    .line 1
    iget-object v0, p0, Lqk/p;->d:Lqk/r;

    .line 2
    .line 3
    if-eqz v0, :cond_8

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v1, v0, Lqk/r;->k:Lqk/r$c;

    .line 7
    .line 8
    invoke-virtual {v1}, Lwk/b;->h()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 9
    .line 10
    .line 11
    :goto_0
    :try_start_1
    iget-object v1, v0, Lqk/r;->g:Ljava/util/ArrayDeque;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iget-object v1, v0, Lqk/r;->m:Lqk/b;

    .line 20
    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Lqk/r;->k()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p0

    .line 28
    goto/16 :goto_4

    .line 29
    .line 30
    :cond_0
    :try_start_2
    iget-object v1, v0, Lqk/r;->k:Lqk/r$c;

    .line 31
    .line 32
    invoke-virtual {v1}, Lqk/r$c;->k()V

    .line 33
    .line 34
    .line 35
    iget-object v1, v0, Lqk/r;->g:Ljava/util/ArrayDeque;

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-nez v1, :cond_6

    .line 42
    .line 43
    iget-object v1, v0, Lqk/r;->g:Ljava/util/ArrayDeque;

    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->removeFirst()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const-string v2, "headersQueue.removeFirst()"

    .line 50
    .line 51
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    check-cast v1, Ljk/t;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 55
    .line 56
    monitor-exit v0

    .line 57
    iget-object p0, p0, Lqk/p;->e:Ljk/z;

    .line 58
    .line 59
    const-string v0, "protocol"

    .line 60
    .line 61
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    new-instance v0, Ljk/t$a;

    .line 65
    .line 66
    invoke-direct {v0}, Ljk/t$a;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1}, Ljk/t;->size()I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    const/4 v3, 0x0

    .line 74
    const/4 v4, 0x0

    .line 75
    move-object v5, v3

    .line 76
    :goto_1
    if-ge v4, v2, :cond_3

    .line 77
    .line 78
    invoke-virtual {v1, v4}, Ljk/t;->e(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    invoke-virtual {v1, v4}, Ljk/t;->q(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v7

    .line 86
    const-string v8, ":status"

    .line 87
    .line 88
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v8

    .line 92
    if-eqz v8, :cond_1

    .line 93
    .line 94
    new-instance v5, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    const-string v6, "HTTP/1.1 "

    .line 97
    .line 98
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    invoke-static {v5}, Lok/i$a;->a(Ljava/lang/String;)Lok/i;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    goto :goto_2

    .line 113
    :cond_1
    sget-object v8, Lqk/p;->h:Ljava/util/List;

    .line 114
    .line 115
    invoke-interface {v8, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v8

    .line 119
    if-nez v8, :cond_2

    .line 120
    .line 121
    invoke-virtual {v0, v6, v7}, Ljk/t$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    :cond_2
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_3
    if-eqz v5, :cond_5

    .line 128
    .line 129
    new-instance v1, Ljk/D$a;

    .line 130
    .line 131
    invoke-direct {v1}, Ljk/D$a;-><init>()V

    .line 132
    .line 133
    .line 134
    iput-object p0, v1, Ljk/D$a;->b:Ljk/z;

    .line 135
    .line 136
    iget p0, v5, Lok/i;->b:I

    .line 137
    .line 138
    iput p0, v1, Ljk/D$a;->c:I

    .line 139
    .line 140
    iget-object p0, v5, Lok/i;->c:Ljava/lang/String;

    .line 141
    .line 142
    iput-object p0, v1, Ljk/D$a;->d:Ljava/lang/String;

    .line 143
    .line 144
    invoke-virtual {v0}, Ljk/t$a;->e()Ljk/t;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    invoke-virtual {v1, p0}, Ljk/D$a;->c(Ljk/t;)V

    .line 149
    .line 150
    .line 151
    if-eqz p1, :cond_4

    .line 152
    .line 153
    iget p0, v1, Ljk/D$a;->c:I

    .line 154
    .line 155
    const/16 p1, 0x64

    .line 156
    .line 157
    if-ne p0, p1, :cond_4

    .line 158
    .line 159
    return-object v3

    .line 160
    :cond_4
    return-object v1

    .line 161
    :cond_5
    new-instance p0, Ljava/net/ProtocolException;

    .line 162
    .line 163
    const-string p1, "Expected \':status\' header not present"

    .line 164
    .line 165
    invoke-direct {p0, p1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    throw p0

    .line 169
    :catchall_1
    move-exception p0

    .line 170
    goto :goto_5

    .line 171
    :cond_6
    :try_start_3
    iget-object p0, v0, Lqk/r;->n:Ljava/io/IOException;

    .line 172
    .line 173
    if-eqz p0, :cond_7

    .line 174
    .line 175
    goto :goto_3

    .line 176
    :cond_7
    new-instance p0, Lqk/w;

    .line 177
    .line 178
    iget-object p1, v0, Lqk/r;->m:Lqk/b;

    .line 179
    .line 180
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    invoke-direct {p0, p1}, Lqk/w;-><init>(Lqk/b;)V

    .line 184
    .line 185
    .line 186
    :goto_3
    throw p0

    .line 187
    :goto_4
    iget-object p1, v0, Lqk/r;->k:Lqk/r$c;

    .line 188
    .line 189
    invoke-virtual {p1}, Lqk/r$c;->k()V

    .line 190
    .line 191
    .line 192
    throw p0

    .line 193
    :goto_5
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 194
    throw p0

    .line 195
    :cond_8
    new-instance p0, Ljava/io/IOException;

    .line 196
    .line 197
    const-string p1, "stream wasn\'t created"

    .line 198
    .line 199
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    throw p0
.end method

.method public final g()V
    .locals 0

    .line 1
    iget-object p0, p0, Lqk/p;->c:Lqk/f;

    .line 2
    .line 3
    invoke-virtual {p0}, Lqk/f;->flush()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final h(Ljk/D;)J
    .locals 0

    .line 1
    invoke-static {p1}, Lok/e;->a(Ljk/D;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    const-wide/16 p0, 0x0

    .line 8
    .line 9
    return-wide p0

    .line 10
    :cond_0
    invoke-static {p1}, Lkk/b;->k(Ljk/D;)J

    .line 11
    .line 12
    .line 13
    move-result-wide p0

    .line 14
    return-wide p0
.end method
