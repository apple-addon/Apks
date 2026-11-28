.class public final LRe/t0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final a:Ljava/net/URL;

.field public final b:[B

.field public final c:LRe/s0;

.field public final d:Ljava/lang/String;

.field public final e:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:LRe/p0;


# direct methods
.method public constructor <init>(LRe/p0;Ljava/lang/String;Ljava/net/URL;[BLjava/util/Map;LRe/s0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/net/URL;",
            "[B",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "LRe/s0;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRe/t0;->f:LRe/p0;

    .line 5
    .line 6
    invoke-static {p2}, Lne/m;->e(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-static {p3}, Lne/m;->h(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iput-object p3, p0, LRe/t0;->a:Ljava/net/URL;

    .line 13
    .line 14
    iput-object p4, p0, LRe/t0;->b:[B

    .line 15
    .line 16
    iput-object p6, p0, LRe/t0;->c:LRe/s0;

    .line 17
    .line 18
    iput-object p2, p0, LRe/t0;->d:Ljava/lang/String;

    .line 19
    .line 20
    iput-object p5, p0, LRe/t0;->e:Ljava/util/Map;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v2, v1, LRe/t0;->d:Ljava/lang/String;

    .line 4
    .line 5
    const-string v3, "Error closing HTTP compressed POST connection output stream. appId"

    .line 6
    .line 7
    iget-object v4, v1, LRe/t0;->f:LRe/p0;

    .line 8
    .line 9
    iget-object v0, v4, LRe/u1;->a:LRe/R0;

    .line 10
    .line 11
    iget-object v0, v0, LRe/R0;->k:LRe/O0;

    .line 12
    .line 13
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, LRe/O0;->u()V

    .line 17
    .line 18
    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v6, 0x0

    .line 21
    :try_start_0
    iget-object v0, v1, LRe/t0;->a:Ljava/net/URL;

    .line 22
    .line 23
    const-class v7, Lcom/google/android/gms/internal/measurement/h0;

    .line 24
    .line 25
    monitor-enter v7

    .line 26
    monitor-exit v7

    .line 27
    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    instance-of v7, v0, Ljava/net/HttpURLConnection;

    .line 32
    .line 33
    if-eqz v7, :cond_2

    .line 34
    .line 35
    move-object v7, v0

    .line 36
    check-cast v7, Ljava/net/HttpURLConnection;

    .line 37
    .line 38
    invoke-virtual {v7, v6}, Ljava/net/URLConnection;->setDefaultUseCaches(Z)V

    .line 39
    .line 40
    .line 41
    const v0, 0xea60

    .line 42
    .line 43
    .line 44
    invoke-virtual {v7, v0}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 45
    .line 46
    .line 47
    const v0, 0xee48

    .line 48
    .line 49
    .line 50
    invoke-virtual {v7, v0}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v7, v6}, Ljava/net/HttpURLConnection;->setInstanceFollowRedirects(Z)V

    .line 54
    .line 55
    .line 56
    const/4 v0, 0x1

    .line 57
    invoke-virtual {v7, v0}, Ljava/net/URLConnection;->setDoInput(Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_4
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 58
    .line 59
    .line 60
    :try_start_1
    iget-object v8, v1, LRe/t0;->e:Ljava/util/Map;

    .line 61
    .line 62
    if-eqz v8, :cond_0

    .line 63
    .line 64
    invoke-interface {v8}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    invoke-interface {v8}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 69
    .line 70
    .line 71
    move-result-object v8

    .line 72
    :goto_0
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 73
    .line 74
    .line 75
    move-result v9

    .line 76
    if-eqz v9, :cond_0

    .line 77
    .line 78
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v9

    .line 82
    check-cast v9, Ljava/util/Map$Entry;

    .line 83
    .line 84
    invoke-interface {v9}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v10

    .line 88
    check-cast v10, Ljava/lang/String;

    .line 89
    .line 90
    invoke-interface {v9}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v9

    .line 94
    check-cast v9, Ljava/lang/String;

    .line 95
    .line 96
    invoke-virtual {v7, v10, v9}, Ljava/net/URLConnection;->addRequestProperty(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :catchall_0
    move-exception v0

    .line 101
    move-object v9, v5

    .line 102
    :goto_1
    move-object/from16 v16, v9

    .line 103
    .line 104
    :goto_2
    move v13, v6

    .line 105
    :goto_3
    move-object v5, v0

    .line 106
    goto/16 :goto_7

    .line 107
    .line 108
    :catch_0
    move-exception v0

    .line 109
    move-object v11, v0

    .line 110
    move-object v13, v5

    .line 111
    :goto_4
    move v10, v6

    .line 112
    goto/16 :goto_9

    .line 113
    .line 114
    :cond_0
    iget-object v8, v1, LRe/t0;->b:[B

    .line 115
    .line 116
    if-eqz v8, :cond_1

    .line 117
    .line 118
    :try_start_2
    invoke-virtual {v4}, LRe/T3;->h()LRe/j4;

    .line 119
    .line 120
    .line 121
    move-result-object v9

    .line 122
    invoke-virtual {v9, v8}, LRe/j4;->T([B)[B

    .line 123
    .line 124
    .line 125
    move-result-object v8

    .line 126
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 127
    .line 128
    .line 129
    move-result-object v9

    .line 130
    iget-object v9, v9, LRe/m0;->H:LRe/o0;

    .line 131
    .line 132
    const-string v10, "Uploading data. size"

    .line 133
    .line 134
    array-length v11, v8

    .line 135
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    .line 137
    .line 138
    move-result-object v11

    .line 139
    invoke-virtual {v9, v11, v10}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v7, v0}, Ljava/net/URLConnection;->setDoOutput(Z)V

    .line 143
    .line 144
    .line 145
    const-string v0, "Content-Encoding"

    .line 146
    .line 147
    const-string v9, "gzip"

    .line 148
    .line 149
    invoke-virtual {v7, v0, v9}, Ljava/net/URLConnection;->addRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    array-length v0, v8

    .line 153
    invoke-virtual {v7, v0}, Ljava/net/HttpURLConnection;->setFixedLengthStreamingMode(I)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v7}, Ljava/net/URLConnection;->connect()V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v7}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    .line 160
    .line 161
    .line 162
    move-result-object v9
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 163
    :try_start_3
    invoke-virtual {v9, v8}, Ljava/io/OutputStream;->write([B)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v9}, Ljava/io/OutputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 167
    .line 168
    .line 169
    goto :goto_5

    .line 170
    :catchall_1
    move-exception v0

    .line 171
    move-object/from16 v16, v5

    .line 172
    .line 173
    goto :goto_2

    .line 174
    :catch_1
    move-exception v0

    .line 175
    move-object v11, v0

    .line 176
    move-object v13, v5

    .line 177
    move v10, v6

    .line 178
    move-object v5, v9

    .line 179
    goto/16 :goto_9

    .line 180
    .line 181
    :cond_1
    :goto_5
    :try_start_4
    invoke-virtual {v7}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 182
    .line 183
    .line 184
    move-result v11
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 185
    :try_start_5
    invoke-virtual {v7}, Ljava/net/URLConnection;->getHeaderFields()Ljava/util/Map;

    .line 186
    .line 187
    .line 188
    move-result-object v14
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_3
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 189
    :try_start_6
    invoke-static {v7}, LRe/p0;->q(Ljava/net/HttpURLConnection;)[B

    .line 190
    .line 191
    .line 192
    move-result-object v13
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_2
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 193
    invoke-virtual {v7}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v4}, LRe/u1;->k()LRe/O0;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    new-instance v8, LRe/r0;

    .line 201
    .line 202
    iget-object v9, v1, LRe/t0;->d:Ljava/lang/String;

    .line 203
    .line 204
    iget-object v10, v1, LRe/t0;->c:LRe/s0;

    .line 205
    .line 206
    const/4 v12, 0x0

    .line 207
    invoke-direct/range {v8 .. v14}, LRe/r0;-><init>(Ljava/lang/String;LRe/s0;ILjava/io/IOException;[BLjava/util/Map;)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v0, v8}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 211
    .line 212
    .line 213
    return-void

    .line 214
    :catchall_2
    move-exception v0

    .line 215
    move-object v9, v5

    .line 216
    move v13, v11

    .line 217
    move-object/from16 v16, v14

    .line 218
    .line 219
    goto :goto_3

    .line 220
    :catch_2
    move-exception v0

    .line 221
    move v10, v11

    .line 222
    move-object v13, v14

    .line 223
    :goto_6
    move-object v11, v0

    .line 224
    goto :goto_9

    .line 225
    :catchall_3
    move-exception v0

    .line 226
    move-object v9, v5

    .line 227
    move-object/from16 v16, v9

    .line 228
    .line 229
    move v13, v11

    .line 230
    goto :goto_3

    .line 231
    :catch_3
    move-exception v0

    .line 232
    move-object v13, v5

    .line 233
    move v10, v11

    .line 234
    goto :goto_6

    .line 235
    :catchall_4
    move-exception v0

    .line 236
    move-object v7, v5

    .line 237
    move-object v9, v7

    .line 238
    goto/16 :goto_1

    .line 239
    .line 240
    :catch_4
    move-exception v0

    .line 241
    move-object v11, v0

    .line 242
    move-object v7, v5

    .line 243
    move-object v13, v7

    .line 244
    goto/16 :goto_4

    .line 245
    .line 246
    :cond_2
    :try_start_7
    new-instance v0, Ljava/io/IOException;

    .line 247
    .line 248
    const-string v7, "Failed to obtain HTTP connection"

    .line 249
    .line 250
    invoke-direct {v0, v7}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    throw v0
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_4
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 254
    :goto_7
    if-eqz v9, :cond_3

    .line 255
    .line 256
    :try_start_8
    invoke-virtual {v9}, Ljava/io/OutputStream;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_5

    .line 257
    .line 258
    .line 259
    goto :goto_8

    .line 260
    :catch_5
    move-exception v0

    .line 261
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 262
    .line 263
    .line 264
    move-result-object v6

    .line 265
    invoke-static {v2}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 266
    .line 267
    .line 268
    move-result-object v2

    .line 269
    iget-object v6, v6, LRe/m0;->f:LRe/o0;

    .line 270
    .line 271
    invoke-virtual {v6, v3, v2, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 272
    .line 273
    .line 274
    :cond_3
    :goto_8
    if-eqz v7, :cond_4

    .line 275
    .line 276
    invoke-virtual {v7}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 277
    .line 278
    .line 279
    :cond_4
    invoke-virtual {v4}, LRe/u1;->k()LRe/O0;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    new-instance v10, LRe/r0;

    .line 284
    .line 285
    iget-object v11, v1, LRe/t0;->d:Ljava/lang/String;

    .line 286
    .line 287
    iget-object v12, v1, LRe/t0;->c:LRe/s0;

    .line 288
    .line 289
    const/4 v14, 0x0

    .line 290
    const/4 v15, 0x0

    .line 291
    invoke-direct/range {v10 .. v16}, LRe/r0;-><init>(Ljava/lang/String;LRe/s0;ILjava/io/IOException;[BLjava/util/Map;)V

    .line 292
    .line 293
    .line 294
    invoke-virtual {v0, v10}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 295
    .line 296
    .line 297
    throw v5

    .line 298
    :goto_9
    if-eqz v5, :cond_5

    .line 299
    .line 300
    :try_start_9
    invoke-virtual {v5}, Ljava/io/OutputStream;->close()V
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_6

    .line 301
    .line 302
    .line 303
    goto :goto_a

    .line 304
    :catch_6
    move-exception v0

    .line 305
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 306
    .line 307
    .line 308
    move-result-object v5

    .line 309
    invoke-static {v2}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 310
    .line 311
    .line 312
    move-result-object v2

    .line 313
    iget-object v5, v5, LRe/m0;->f:LRe/o0;

    .line 314
    .line 315
    invoke-virtual {v5, v3, v2, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 316
    .line 317
    .line 318
    :cond_5
    :goto_a
    if-eqz v7, :cond_6

    .line 319
    .line 320
    invoke-virtual {v7}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 321
    .line 322
    .line 323
    :cond_6
    invoke-virtual {v4}, LRe/u1;->k()LRe/O0;

    .line 324
    .line 325
    .line 326
    move-result-object v0

    .line 327
    new-instance v7, LRe/r0;

    .line 328
    .line 329
    iget-object v8, v1, LRe/t0;->d:Ljava/lang/String;

    .line 330
    .line 331
    iget-object v9, v1, LRe/t0;->c:LRe/s0;

    .line 332
    .line 333
    const/4 v12, 0x0

    .line 334
    invoke-direct/range {v7 .. v13}, LRe/r0;-><init>(Ljava/lang/String;LRe/s0;ILjava/io/IOException;[BLjava/util/Map;)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {v0, v7}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 338
    .line 339
    .line 340
    return-void
.end method
