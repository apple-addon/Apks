.class public final Landroidx/media3/exoplayer/drm/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/media3/exoplayer/drm/x;


# instance fields
.field public final a:LF3/f$a;

.field public final b:Ljava/util/HashMap;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLF3/f$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    if-eqz p2, :cond_1

    .line 5
    .line 6
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    goto :goto_1

    .line 15
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 16
    :goto_1
    invoke-static {p1}, LF3/m;->n(Z)V

    .line 17
    .line 18
    .line 19
    iput-object p3, p0, Landroidx/media3/exoplayer/drm/u;->a:LF3/f$a;

    .line 20
    .line 21
    new-instance p1, Ljava/util/HashMap;

    .line 22
    .line 23
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Landroidx/media3/exoplayer/drm/u;->b:Ljava/util/HashMap;

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final executeProvisionRequest(Ljava/util/UUID;Landroidx/media3/exoplayer/drm/p$b;)Landroidx/media3/exoplayer/drm/x$a;
    .locals 28
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/drm/y;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    invoke-static/range {p1 .. p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    iget-object v1, v0, Landroidx/media3/exoplayer/drm/p$b;->b:Ljava/lang/String;

    .line 10
    .line 11
    sget v1, LC3/d0;->a:I

    .line 12
    .line 13
    new-instance v1, Ljava/lang/String;

    .line 14
    .line 15
    sget-object v2, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    iget-object v3, v0, Landroidx/media3/exoplayer/drm/p$b;->a:[B

    .line 18
    .line 19
    invoke-direct {v1, v3, v2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 20
    .line 21
    .line 22
    const-string v1, "{\"signedRequest\":\""

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-string v4, "\"}"

    .line 29
    .line 30
    invoke-virtual {v4, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    filled-new-array {v1, v3, v2}, [[B

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const/4 v2, 0x0

    .line 39
    move v3, v2

    .line 40
    move v4, v3

    .line 41
    :goto_0
    const/4 v5, 0x3

    .line 42
    if-ge v3, v5, :cond_0

    .line 43
    .line 44
    aget-object v5, v1, v3

    .line 45
    .line 46
    array-length v5, v5

    .line 47
    add-int/2addr v4, v5

    .line 48
    add-int/lit8 v3, v3, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    new-array v8, v4, [B

    .line 52
    .line 53
    move v3, v2

    .line 54
    move v6, v3

    .line 55
    :goto_1
    if-ge v3, v5, :cond_1

    .line 56
    .line 57
    aget-object v7, v1, v3

    .line 58
    .line 59
    array-length v9, v7

    .line 60
    invoke-static {v7, v2, v8, v6, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 61
    .line 62
    .line 63
    array-length v7, v7

    .line 64
    add-int/2addr v6, v7

    .line 65
    add-int/lit8 v3, v3, 0x1

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_1
    move-object/from16 v3, p0

    .line 69
    .line 70
    iget-object v1, v3, Landroidx/media3/exoplayer/drm/u;->a:LF3/f$a;

    .line 71
    .line 72
    invoke-interface {v1}, LF3/f$a;->createDataSource()LF3/f;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    sget-object v3, LXf/a;->i:LXf/a;

    .line 77
    .line 78
    invoke-virtual {v3}, LXf/a;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    const-string v5, "Content-Type"

    .line 87
    .line 88
    invoke-static {v5, v3}, LFi/i;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    const-string v6, "Content-Length"

    .line 92
    .line 93
    invoke-static {v6, v4}, LFi/i;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    filled-new-array {v5, v3, v6, v4}, [Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    const/4 v4, 0x2

    .line 101
    const/4 v5, 0x0

    .line 102
    invoke-static {v4, v3, v5}, LUf/m0;->j(I[Ljava/lang/Object;LUf/G$a;)LUf/m0;

    .line 103
    .line 104
    .line 105
    move-result-object v17

    .line 106
    new-instance v3, LF3/A;

    .line 107
    .line 108
    invoke-direct {v3, v1}, LF3/A;-><init>(LF3/f;)V

    .line 109
    .line 110
    .line 111
    sget-object v1, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 112
    .line 113
    iget-object v0, v0, Landroidx/media3/exoplayer/drm/p$b;->b:Ljava/lang/String;

    .line 114
    .line 115
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    const-string v0, "The uri must be set."

    .line 120
    .line 121
    invoke-static {v6, v0}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    new-instance v19, LF3/n;

    .line 125
    .line 126
    const-wide/16 v13, -0x1

    .line 127
    .line 128
    const/4 v15, 0x0

    .line 129
    const-wide/16 v9, 0x0

    .line 130
    .line 131
    const/4 v7, 0x2

    .line 132
    const-wide/16 v11, 0x0

    .line 133
    .line 134
    const/16 v16, 0x1

    .line 135
    .line 136
    move-object v1, v5

    .line 137
    move-object/from16 v5, v19

    .line 138
    .line 139
    invoke-direct/range {v5 .. v17}, LF3/n;-><init>(Landroid/net/Uri;I[BJJJLjava/lang/String;ILjava/util/Map;)V

    .line 140
    .line 141
    .line 142
    move v5, v2

    .line 143
    move-object/from16 v4, v19

    .line 144
    .line 145
    :goto_2
    :try_start_0
    new-instance v6, LF3/l;

    .line 146
    .line 147
    invoke-direct {v6, v3, v4}, LF3/l;-><init>(LF3/f;LF3/n;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 148
    .line 149
    .line 150
    :try_start_1
    invoke-static {v6}, LVf/b;->b(Ljava/io/InputStream;)[B

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    new-instance v18, LR3/q;

    .line 155
    .line 156
    iget-object v7, v3, LF3/A;->c:Landroid/net/Uri;

    .line 157
    .line 158
    iget-object v8, v3, LF3/A;->d:Ljava/util/Map;

    .line 159
    .line 160
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 161
    .line 162
    .line 163
    move-result-wide v22

    .line 164
    array-length v9, v0

    .line 165
    int-to-long v9, v9

    .line 166
    const-wide/16 v24, 0x0

    .line 167
    .line 168
    move-object/from16 v20, v7

    .line 169
    .line 170
    move-object/from16 v21, v8

    .line 171
    .line 172
    move-wide/from16 v26, v9

    .line 173
    .line 174
    invoke-direct/range {v18 .. v27}, LR3/q;-><init>(LF3/n;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 175
    .line 176
    .line 177
    move-object/from16 v7, v18

    .line 178
    .line 179
    new-instance v8, Landroidx/media3/exoplayer/drm/x$a$a;

    .line 180
    .line 181
    invoke-direct {v8, v0}, Landroidx/media3/exoplayer/drm/x$a$a;-><init>([B)V

    .line 182
    .line 183
    .line 184
    iput-object v7, v8, Landroidx/media3/exoplayer/drm/x$a$a;->b:LR3/q;

    .line 185
    .line 186
    new-instance v0, Landroidx/media3/exoplayer/drm/x$a;

    .line 187
    .line 188
    invoke-direct {v0, v8}, Landroidx/media3/exoplayer/drm/x$a;-><init>(Landroidx/media3/exoplayer/drm/x$a$a;)V
    :try_end_1
    .catch LF3/w; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 189
    .line 190
    .line 191
    :try_start_2
    invoke-static {v6}, LC3/d0;->h(Ljava/io/Closeable;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 192
    .line 193
    .line 194
    return-object v0

    .line 195
    :catch_0
    move-exception v0

    .line 196
    move-object v15, v0

    .line 197
    goto :goto_5

    .line 198
    :catchall_0
    move-exception v0

    .line 199
    goto :goto_4

    .line 200
    :catch_1
    move-exception v0

    .line 201
    :try_start_3
    iget v7, v0, LF3/w;->c:I

    .line 202
    .line 203
    const/16 v8, 0x133

    .line 204
    .line 205
    if-eq v7, v8, :cond_2

    .line 206
    .line 207
    const/16 v8, 0x134

    .line 208
    .line 209
    if-ne v7, v8, :cond_3

    .line 210
    .line 211
    :cond_2
    const/4 v7, 0x5

    .line 212
    if-ge v5, v7, :cond_3

    .line 213
    .line 214
    iget-object v7, v0, LF3/w;->d:Ljava/util/Map;

    .line 215
    .line 216
    if-eqz v7, :cond_3

    .line 217
    .line 218
    const-string v8, "Location"

    .line 219
    .line 220
    invoke-interface {v7, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v7

    .line 224
    check-cast v7, Ljava/util/List;

    .line 225
    .line 226
    if-eqz v7, :cond_3

    .line 227
    .line 228
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 229
    .line 230
    .line 231
    move-result v8

    .line 232
    if-nez v8, :cond_3

    .line 233
    .line 234
    invoke-interface {v7, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v7

    .line 238
    check-cast v7, Ljava/lang/String;

    .line 239
    .line 240
    goto :goto_3

    .line 241
    :cond_3
    move-object v7, v1

    .line 242
    :goto_3
    if-eqz v7, :cond_4

    .line 243
    .line 244
    add-int/lit8 v5, v5, 0x1

    .line 245
    .line 246
    invoke-virtual {v4}, LF3/n;->a()LF3/n$a;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    invoke-static {v7}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 251
    .line 252
    .line 253
    move-result-object v4

    .line 254
    iput-object v4, v0, LF3/n$a;->a:Landroid/net/Uri;

    .line 255
    .line 256
    invoke-virtual {v0}, LF3/n$a;->a()LF3/n;

    .line 257
    .line 258
    .line 259
    move-result-object v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 260
    :try_start_4
    invoke-static {v6}, LC3/d0;->h(Ljava/io/Closeable;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 261
    .line 262
    .line 263
    goto :goto_2

    .line 264
    :cond_4
    :try_start_5
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 265
    :goto_4
    :try_start_6
    invoke-static {v6}, LC3/d0;->h(Ljava/io/Closeable;)V

    .line 266
    .line 267
    .line 268
    throw v0
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 269
    :goto_5
    invoke-virtual {v15}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    iget-object v0, v3, LF3/A;->c:Landroid/net/Uri;

    .line 273
    .line 274
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    new-instance v9, Landroidx/media3/exoplayer/drm/y;

    .line 278
    .line 279
    iget-object v11, v3, LF3/A;->c:Landroid/net/Uri;

    .line 280
    .line 281
    iget-object v0, v3, LF3/A;->a:LF3/f;

    .line 282
    .line 283
    invoke-interface {v0}, LF3/f;->getResponseHeaders()Ljava/util/Map;

    .line 284
    .line 285
    .line 286
    move-result-object v12

    .line 287
    iget-wide v13, v3, LF3/A;->b:J

    .line 288
    .line 289
    move-object/from16 v10, v19

    .line 290
    .line 291
    invoke-direct/range {v9 .. v15}, Landroidx/media3/exoplayer/drm/y;-><init>(LF3/n;Landroid/net/Uri;Ljava/util/Map;JLjava/lang/Exception;)V

    .line 292
    .line 293
    .line 294
    throw v9
.end method
