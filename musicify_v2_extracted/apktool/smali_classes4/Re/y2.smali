.class public final LRe/y2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final a:Ljava/net/URL;

.field public final b:[B

.field public final c:LRe/u2;

.field public final d:Ljava/lang/String;

.field public final e:Ljava/util/HashMap;

.field public final synthetic f:LRe/w2;


# direct methods
.method public constructor <init>(LRe/w2;Ljava/lang/String;Ljava/net/URL;[BLjava/util/HashMap;LRe/u2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRe/y2;->f:LRe/w2;

    .line 5
    .line 6
    invoke-static {p2}, Lne/m;->e(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iput-object p3, p0, LRe/y2;->a:Ljava/net/URL;

    .line 10
    .line 11
    iput-object p4, p0, LRe/y2;->b:[B

    .line 12
    .line 13
    iput-object p6, p0, LRe/y2;->c:LRe/u2;

    .line 14
    .line 15
    iput-object p2, p0, LRe/y2;->d:Ljava/lang/String;

    .line 16
    .line 17
    iput-object p5, p0, LRe/y2;->e:Ljava/util/HashMap;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a(ILjava/io/IOException;[BLjava/util/Map;)V
    .locals 2

    .line 1
    iget-object v0, p0, LRe/y2;->f:LRe/w2;

    .line 2
    .line 3
    invoke-virtual {v0}, LRe/u1;->k()LRe/O0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LRe/x2;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object p0, v1, LRe/x2;->a:LRe/y2;

    .line 13
    .line 14
    iput p1, v1, LRe/x2;->b:I

    .line 15
    .line 16
    iput-object p2, v1, LRe/x2;->c:Ljava/io/IOException;

    .line 17
    .line 18
    iput-object p3, v1, LRe/x2;->d:[B

    .line 19
    .line 20
    iput-object p4, v1, LRe/x2;->e:Ljava/util/Map;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final run()V
    .locals 11

    .line 1
    iget-object v0, p0, LRe/y2;->d:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "Error closing HTTP compressed POST connection output stream. appId"

    .line 4
    .line 5
    iget-object v2, p0, LRe/y2;->f:LRe/w2;

    .line 6
    .line 7
    iget-object v3, v2, LRe/u1;->a:LRe/R0;

    .line 8
    .line 9
    iget-object v3, v3, LRe/R0;->k:LRe/O0;

    .line 10
    .line 11
    invoke-static {v3}, LRe/R0;->h(LRe/x1;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v3}, LRe/O0;->u()V

    .line 15
    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    :try_start_0
    iget-object v5, p0, LRe/y2;->a:Ljava/net/URL;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_4
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 20
    .line 21
    :try_start_1
    const-class v6, Lcom/google/android/gms/internal/measurement/h0;

    .line 22
    .line 23
    monitor-enter v6

    .line 24
    monitor-exit v6
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_5
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 25
    :try_start_2
    invoke-virtual {v5}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    instance-of v6, v5, Ljava/net/HttpURLConnection;

    .line 30
    .line 31
    if-eqz v6, :cond_2

    .line 32
    .line 33
    check-cast v5, Ljava/net/HttpURLConnection;

    .line 34
    .line 35
    invoke-virtual {v5, v4}, Ljava/net/URLConnection;->setDefaultUseCaches(Z)V

    .line 36
    .line 37
    .line 38
    const v6, 0xea60

    .line 39
    .line 40
    .line 41
    invoke-virtual {v5, v6}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 42
    .line 43
    .line 44
    const v6, 0xee48

    .line 45
    .line 46
    .line 47
    invoke-virtual {v5, v6}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v5, v4}, Ljava/net/HttpURLConnection;->setInstanceFollowRedirects(Z)V

    .line 51
    .line 52
    .line 53
    const/4 v6, 0x1

    .line 54
    invoke-virtual {v5, v6}, Ljava/net/URLConnection;->setDoInput(Z)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_4
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 55
    .line 56
    .line 57
    :try_start_3
    iget-object v7, p0, LRe/y2;->e:Ljava/util/HashMap;

    .line 58
    .line 59
    if-eqz v7, :cond_0

    .line 60
    .line 61
    invoke-virtual {v7}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    invoke-interface {v7}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    :goto_0
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    if-eqz v8, :cond_0

    .line 74
    .line 75
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v8

    .line 79
    check-cast v8, Ljava/util/Map$Entry;

    .line 80
    .line 81
    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v9

    .line 85
    check-cast v9, Ljava/lang/String;

    .line 86
    .line 87
    invoke-interface {v8}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v8

    .line 91
    check-cast v8, Ljava/lang/String;

    .line 92
    .line 93
    invoke-virtual {v5, v9, v8}, Ljava/net/URLConnection;->addRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :catchall_0
    move-exception v6

    .line 98
    move-object v7, v3

    .line 99
    :goto_1
    move-object v8, v7

    .line 100
    goto/16 :goto_8

    .line 101
    .line 102
    :catch_0
    move-exception v6

    .line 103
    move-object v7, v3

    .line 104
    :goto_2
    move-object v8, v7

    .line 105
    goto/16 :goto_a

    .line 106
    .line 107
    :cond_0
    iget-object v7, p0, LRe/y2;->b:[B
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 108
    .line 109
    if-eqz v7, :cond_1

    .line 110
    .line 111
    :try_start_4
    new-instance v8, Ljava/io/ByteArrayOutputStream;

    .line 112
    .line 113
    invoke-direct {v8}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 114
    .line 115
    .line 116
    new-instance v9, Ljava/util/zip/GZIPOutputStream;

    .line 117
    .line 118
    invoke-direct {v9, v8}, Ljava/util/zip/GZIPOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v9, v7}, Ljava/io/OutputStream;->write([B)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v9}, Ljava/io/OutputStream;->close()V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v8}, Ljava/io/ByteArrayOutputStream;->close()V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v8}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 131
    .line 132
    .line 133
    move-result-object v7
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 134
    :try_start_5
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    .line 135
    .line 136
    .line 137
    move-result-object v8

    .line 138
    iget-object v8, v8, LRe/m0;->H:LRe/o0;

    .line 139
    .line 140
    const-string v9, "Uploading data. size"

    .line 141
    .line 142
    array-length v10, v7

    .line 143
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 144
    .line 145
    .line 146
    move-result-object v10

    .line 147
    invoke-virtual {v8, v10, v9}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v5, v6}, Ljava/net/URLConnection;->setDoOutput(Z)V

    .line 151
    .line 152
    .line 153
    const-string v6, "Content-Encoding"

    .line 154
    .line 155
    const-string v8, "gzip"

    .line 156
    .line 157
    invoke-virtual {v5, v6, v8}, Ljava/net/URLConnection;->addRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    array-length v6, v7

    .line 161
    invoke-virtual {v5, v6}, Ljava/net/HttpURLConnection;->setFixedLengthStreamingMode(I)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v5}, Ljava/net/URLConnection;->connect()V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v5}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    .line 168
    .line 169
    .line 170
    move-result-object v6
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 171
    :try_start_6
    invoke-virtual {v6, v7}, Ljava/io/OutputStream;->write([B)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v6}, Ljava/io/OutputStream;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 175
    .line 176
    .line 177
    goto :goto_3

    .line 178
    :catchall_1
    move-exception v7

    .line 179
    move-object v8, v7

    .line 180
    move-object v7, v6

    .line 181
    move-object v6, v8

    .line 182
    move-object v8, v3

    .line 183
    goto :goto_8

    .line 184
    :catch_1
    move-exception v7

    .line 185
    move-object v8, v7

    .line 186
    move-object v7, v6

    .line 187
    move-object v6, v8

    .line 188
    move-object v8, v3

    .line 189
    goto/16 :goto_a

    .line 190
    .line 191
    :catch_2
    move-exception v6

    .line 192
    :try_start_7
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    .line 193
    .line 194
    .line 195
    move-result-object v7

    .line 196
    iget-object v7, v7, LRe/m0;->f:LRe/o0;

    .line 197
    .line 198
    const-string v8, "Failed to gzip post request content"

    .line 199
    .line 200
    invoke-virtual {v7, v6, v8}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    throw v6

    .line 204
    :cond_1
    :goto_3
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 205
    .line 206
    .line 207
    move-result v4

    .line 208
    invoke-virtual {v5}, Ljava/net/URLConnection;->getHeaderFields()Ljava/util/Map;

    .line 209
    .line 210
    .line 211
    move-result-object v6
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 212
    :try_start_8
    invoke-static {v5}, LRe/w2;->m(Ljava/net/HttpURLConnection;)[B

    .line 213
    .line 214
    .line 215
    move-result-object v0
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_3
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 216
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 217
    .line 218
    .line 219
    invoke-virtual {p0, v4, v3, v0, v6}, LRe/y2;->a(ILjava/io/IOException;[BLjava/util/Map;)V

    .line 220
    .line 221
    .line 222
    return-void

    .line 223
    :catchall_2
    move-exception v7

    .line 224
    move-object v8, v6

    .line 225
    move-object v6, v7

    .line 226
    move-object v7, v3

    .line 227
    goto :goto_8

    .line 228
    :catch_3
    move-exception v7

    .line 229
    move-object v8, v6

    .line 230
    move-object v6, v7

    .line 231
    move-object v7, v3

    .line 232
    goto :goto_a

    .line 233
    :catchall_3
    move-exception v6

    .line 234
    :goto_4
    move-object v5, v3

    .line 235
    move-object v7, v5

    .line 236
    goto/16 :goto_1

    .line 237
    .line 238
    :catch_4
    move-exception v6

    .line 239
    :goto_5
    move-object v5, v3

    .line 240
    move-object v7, v5

    .line 241
    goto/16 :goto_2

    .line 242
    .line 243
    :cond_2
    :try_start_9
    new-instance v5, Ljava/io/IOException;

    .line 244
    .line 245
    const-string v6, "Failed to obtain HTTP connection"

    .line 246
    .line 247
    invoke-direct {v5, v6}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    throw v5
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_4
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 251
    :goto_6
    move-object v6, v5

    .line 252
    goto :goto_4

    .line 253
    :goto_7
    move-object v6, v5

    .line 254
    goto :goto_5

    .line 255
    :catchall_4
    move-exception v5

    .line 256
    goto :goto_6

    .line 257
    :catch_5
    move-exception v5

    .line 258
    goto :goto_7

    .line 259
    :goto_8
    if-eqz v7, :cond_3

    .line 260
    .line 261
    :try_start_a
    invoke-virtual {v7}, Ljava/io/OutputStream;->close()V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_6

    .line 262
    .line 263
    .line 264
    goto :goto_9

    .line 265
    :catch_6
    move-exception v7

    .line 266
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    invoke-static {v0}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    iget-object v2, v2, LRe/m0;->f:LRe/o0;

    .line 275
    .line 276
    invoke-virtual {v2, v1, v0, v7}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 277
    .line 278
    .line 279
    :cond_3
    :goto_9
    if-eqz v5, :cond_4

    .line 280
    .line 281
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 282
    .line 283
    .line 284
    :cond_4
    invoke-virtual {p0, v4, v3, v3, v8}, LRe/y2;->a(ILjava/io/IOException;[BLjava/util/Map;)V

    .line 285
    .line 286
    .line 287
    throw v6

    .line 288
    :goto_a
    if-eqz v7, :cond_5

    .line 289
    .line 290
    :try_start_b
    invoke-virtual {v7}, Ljava/io/OutputStream;->close()V
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_7

    .line 291
    .line 292
    .line 293
    goto :goto_b

    .line 294
    :catch_7
    move-exception v7

    .line 295
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    invoke-static {v0}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    iget-object v2, v2, LRe/m0;->f:LRe/o0;

    .line 304
    .line 305
    invoke-virtual {v2, v1, v0, v7}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 306
    .line 307
    .line 308
    :cond_5
    :goto_b
    if-eqz v5, :cond_6

    .line 309
    .line 310
    invoke-virtual {v5}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 311
    .line 312
    .line 313
    :cond_6
    invoke-virtual {p0, v4, v6, v3, v8}, LRe/y2;->a(ILjava/io/IOException;[BLjava/util/Map;)V

    .line 314
    .line 315
    .line 316
    return-void
.end method
