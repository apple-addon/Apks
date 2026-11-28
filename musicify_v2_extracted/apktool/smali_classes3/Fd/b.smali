.class public final synthetic LFd/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LJ4/G2$e;
.implements LJ4/i4$f;
.implements LU3/n$g$a;
.implements Lcom/airbnb/epoxy/b0;
.implements LDh/e;
.implements LVe/g;
.implements Lcom/airbnb/epoxy/e0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LJ4/r4;)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    iput v0, p0, LFd/b;->a:I

    sget-object v0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LFd/b;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, LFd/b;->a:I

    iput-object p1, p0, LFd/b;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(ILz3/N;[I)LUf/l0;
    .locals 8

    .line 1
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 2
    .line 3
    new-instance v0, LUf/E$a;

    .line 4
    .line 5
    invoke-direct {v0}, LUf/E$a;-><init>()V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    move v5, v1

    .line 10
    :goto_0
    iget v1, p2, Lz3/N;->a:I

    .line 11
    .line 12
    if-ge v5, v1, :cond_0

    .line 13
    .line 14
    new-instance v2, LU3/n$b;

    .line 15
    .line 16
    aget v7, p3, v5

    .line 17
    .line 18
    iget-object v1, p0, LFd/b;->b:Ljava/lang/Object;

    .line 19
    .line 20
    move-object v6, v1

    .line 21
    check-cast v6, LU3/n$d;

    .line 22
    .line 23
    move v3, p1

    .line 24
    move-object v4, p2

    .line 25
    invoke-direct/range {v2 .. v7}, LU3/n$b;-><init>(ILz3/N;ILU3/n$d;I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v2}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    add-int/lit8 v5, v5, 0x1

    .line 32
    .line 33
    move p1, v3

    .line 34
    move-object p2, v4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {v0}, LUf/E$a;->g()LUf/l0;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    iget-object p0, p0, LFd/b;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/settings/fragment/e;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->g:LKa/c;

    .line 8
    .line 9
    const/16 v1, 0x1e

    .line 10
    .line 11
    invoke-virtual {v0, p1, v1}, LKa/c;->t(Lcom/apple/android/medialibrary/results/l;I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/settings/fragment/e;->u1()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public b(LFd/c$a;)LFd/c$b;
    .locals 21

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p0

    .line 4
    .line 5
    iget-object v1, v1, LFd/b;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, LFd/c;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    const-string v2, "TRuntime."

    .line 13
    .line 14
    const-string v3, "CctTransportBackend"

    .line 15
    .line 16
    invoke-virtual {v2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    const/4 v5, 0x4

    .line 21
    invoke-static {v4, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    iget-object v6, v0, LFd/c$a;->a:Ljava/net/URL;

    .line 26
    .line 27
    if-eqz v4, :cond_0

    .line 28
    .line 29
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    const-string v7, "Making request to: %s"

    .line 34
    .line 35
    invoke-static {v7, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    :cond_0
    invoke-virtual {v6}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    check-cast v4, Ljava/net/HttpURLConnection;

    .line 43
    .line 44
    const/16 v6, 0x7530

    .line 45
    .line 46
    invoke-virtual {v4, v6}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 47
    .line 48
    .line 49
    iget v6, v1, LFd/c;->g:I

    .line 50
    .line 51
    invoke-virtual {v4, v6}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 52
    .line 53
    .line 54
    const/4 v6, 0x1

    .line 55
    invoke-virtual {v4, v6}, Ljava/net/URLConnection;->setDoOutput(Z)V

    .line 56
    .line 57
    .line 58
    const/4 v6, 0x0

    .line 59
    invoke-virtual {v4, v6}, Ljava/net/HttpURLConnection;->setInstanceFollowRedirects(Z)V

    .line 60
    .line 61
    .line 62
    const-string v6, "POST"

    .line 63
    .line 64
    invoke-virtual {v4, v6}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const-string v6, "User-Agent"

    .line 68
    .line 69
    const-string v7, "datatransport/3.3.0 android/"

    .line 70
    .line 71
    invoke-virtual {v4, v6, v7}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    const-string v6, "Content-Encoding"

    .line 75
    .line 76
    const-string v7, "gzip"

    .line 77
    .line 78
    invoke-virtual {v4, v6, v7}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    const-string v8, "Content-Type"

    .line 82
    .line 83
    const-string v9, "application/json"

    .line 84
    .line 85
    invoke-virtual {v4, v8, v9}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    const-string v9, "Accept-Encoding"

    .line 89
    .line 90
    invoke-virtual {v4, v9, v7}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    iget-object v9, v0, LFd/c$a;->c:Ljava/lang/String;

    .line 94
    .line 95
    if-eqz v9, :cond_1

    .line 96
    .line 97
    const-string v10, "X-Goog-Api-Key"

    .line 98
    .line 99
    invoke-virtual {v4, v10, v9}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    :cond_1
    const/4 v12, 0x0

    .line 103
    :try_start_0
    invoke-virtual {v4}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    .line 104
    .line 105
    .line 106
    move-result-object v13
    :try_end_0
    .catch Ljava/net/ConnectException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0
    .catch LIg/b; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    .line 107
    :try_start_1
    new-instance v14, Ljava/util/zip/GZIPOutputStream;

    .line 108
    .line 109
    invoke-direct {v14, v13}, Ljava/util/zip/GZIPOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 110
    .line 111
    .line 112
    :try_start_2
    iget-object v1, v1, LFd/c;->a:LCk/q0;

    .line 113
    .line 114
    iget-object v0, v0, LFd/c$a;->b:LGd/d;

    .line 115
    .line 116
    new-instance v15, Ljava/io/BufferedWriter;

    .line 117
    .line 118
    new-instance v9, Ljava/io/OutputStreamWriter;

    .line 119
    .line 120
    invoke-direct {v9, v14}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;)V

    .line 121
    .line 122
    .line 123
    invoke-direct {v15, v9}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;)V

    .line 124
    .line 125
    .line 126
    move-object/from16 v16, v15

    .line 127
    .line 128
    new-instance v15, LKg/e;

    .line 129
    .line 130
    iget-object v1, v1, LCk/q0;->a:Ljava/lang/Object;

    .line 131
    .line 132
    check-cast v1, LKg/d;

    .line 133
    .line 134
    iget-object v9, v1, LKg/d;->a:Ljava/util/HashMap;

    .line 135
    .line 136
    iget-object v10, v1, LKg/d;->b:Ljava/util/HashMap;

    .line 137
    .line 138
    iget-object v11, v1, LKg/d;->c:LKg/a;

    .line 139
    .line 140
    iget-boolean v1, v1, LKg/d;->d:Z

    .line 141
    .line 142
    move/from16 v20, v1

    .line 143
    .line 144
    move-object/from16 v17, v9

    .line 145
    .line 146
    move-object/from16 v18, v10

    .line 147
    .line 148
    move-object/from16 v19, v11

    .line 149
    .line 150
    invoke-direct/range {v15 .. v20}, LKg/e;-><init>(Ljava/io/Writer;Ljava/util/HashMap;Ljava/util/HashMap;LKg/a;Z)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v15, v0}, LKg/e;->h(Ljava/lang/Object;)LKg/e;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v15}, LKg/e;->j()V

    .line 157
    .line 158
    .line 159
    iget-object v0, v15, LKg/e;->b:Landroid/util/JsonWriter;

    .line 160
    .line 161
    invoke-virtual {v0}, Landroid/util/JsonWriter;->flush()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    .line 162
    .line 163
    .line 164
    :try_start_3
    invoke-virtual {v14}, Ljava/io/OutputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    .line 165
    .line 166
    .line 167
    if-eqz v13, :cond_2

    .line 168
    .line 169
    :try_start_4
    invoke-virtual {v13}, Ljava/io/OutputStream;->close()V
    :try_end_4
    .catch Ljava/net/ConnectException; {:try_start_4 .. :try_end_4} :catch_0
    .catch Ljava/net/UnknownHostException; {:try_start_4 .. :try_end_4} :catch_0
    .catch LIg/b; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1

    .line 170
    .line 171
    .line 172
    goto :goto_0

    .line 173
    :catch_0
    const/4 v1, 0x6

    .line 174
    const-wide/16 v4, 0x0

    .line 175
    .line 176
    goto/16 :goto_c

    .line 177
    .line 178
    :cond_2
    :goto_0
    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 179
    .line 180
    .line 181
    move-result v0

    .line 182
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    invoke-virtual {v2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    invoke-static {v2, v5}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 191
    .line 192
    .line 193
    move-result v2

    .line 194
    if-eqz v2, :cond_3

    .line 195
    .line 196
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    const-string v2, "Status Code: %d"

    .line 201
    .line 202
    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    :cond_3
    const-string v1, "Content-Type: %s"

    .line 206
    .line 207
    invoke-virtual {v4, v8}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v2

    .line 211
    invoke-static {v3, v1, v2}, LLd/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    const-string v1, "Content-Encoding: %s"

    .line 215
    .line 216
    invoke-virtual {v4, v6}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    invoke-static {v3, v1, v2}, LLd/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    const/16 v1, 0x12e

    .line 224
    .line 225
    if-eq v0, v1, :cond_b

    .line 226
    .line 227
    const/16 v1, 0x12d

    .line 228
    .line 229
    if-eq v0, v1, :cond_b

    .line 230
    .line 231
    const/16 v1, 0x133

    .line 232
    .line 233
    if-ne v0, v1, :cond_4

    .line 234
    .line 235
    goto :goto_6

    .line 236
    :cond_4
    const/16 v1, 0xc8

    .line 237
    .line 238
    if-eq v0, v1, :cond_5

    .line 239
    .line 240
    new-instance v1, LFd/c$b;

    .line 241
    .line 242
    const-wide/16 v2, 0x0

    .line 243
    .line 244
    invoke-direct {v1, v0, v12, v2, v3}, LFd/c$b;-><init>(ILjava/net/URL;J)V

    .line 245
    .line 246
    .line 247
    return-object v1

    .line 248
    :cond_5
    invoke-virtual {v4}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    :try_start_5
    invoke-virtual {v4, v6}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    invoke-virtual {v7, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v2

    .line 260
    if-eqz v2, :cond_6

    .line 261
    .line 262
    new-instance v2, Ljava/util/zip/GZIPInputStream;

    .line 263
    .line 264
    invoke-direct {v2, v1}, Ljava/util/zip/GZIPInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 265
    .line 266
    .line 267
    goto :goto_1

    .line 268
    :cond_6
    move-object v2, v1

    .line 269
    :goto_1
    :try_start_6
    new-instance v3, Ljava/io/BufferedReader;

    .line 270
    .line 271
    new-instance v4, Ljava/io/InputStreamReader;

    .line 272
    .line 273
    invoke-direct {v4, v2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 274
    .line 275
    .line 276
    invoke-direct {v3, v4}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 277
    .line 278
    .line 279
    invoke-static {v3}, LGd/v;->a(Ljava/io/BufferedReader;)LGd/l;

    .line 280
    .line 281
    .line 282
    move-result-object v3

    .line 283
    iget-wide v3, v3, LGd/l;->a:J

    .line 284
    .line 285
    new-instance v5, LFd/c$b;

    .line 286
    .line 287
    invoke-direct {v5, v0, v12, v3, v4}, LFd/c$b;-><init>(ILjava/net/URL;J)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 288
    .line 289
    .line 290
    if-eqz v2, :cond_7

    .line 291
    .line 292
    :try_start_7
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 293
    .line 294
    .line 295
    goto :goto_2

    .line 296
    :catchall_0
    move-exception v0

    .line 297
    move-object v2, v0

    .line 298
    goto :goto_4

    .line 299
    :cond_7
    :goto_2
    if-eqz v1, :cond_8

    .line 300
    .line 301
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V

    .line 302
    .line 303
    .line 304
    :cond_8
    return-object v5

    .line 305
    :catchall_1
    move-exception v0

    .line 306
    move-object v3, v0

    .line 307
    if-eqz v2, :cond_9

    .line 308
    .line 309
    :try_start_8
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 310
    .line 311
    .line 312
    goto :goto_3

    .line 313
    :catchall_2
    move-exception v0

    .line 314
    :try_start_9
    invoke-virtual {v3, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 315
    .line 316
    .line 317
    :cond_9
    :goto_3
    throw v3
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 318
    :goto_4
    if-eqz v1, :cond_a

    .line 319
    .line 320
    :try_start_a
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 321
    .line 322
    .line 323
    goto :goto_5

    .line 324
    :catchall_3
    move-exception v0

    .line 325
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 326
    .line 327
    .line 328
    :cond_a
    :goto_5
    throw v2

    .line 329
    :cond_b
    :goto_6
    const-string v1, "Location"

    .line 330
    .line 331
    invoke-virtual {v4, v1}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v1

    .line 335
    new-instance v2, LFd/c$b;

    .line 336
    .line 337
    new-instance v3, Ljava/net/URL;

    .line 338
    .line 339
    invoke-direct {v3, v1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    const-wide/16 v4, 0x0

    .line 343
    .line 344
    invoke-direct {v2, v0, v3, v4, v5}, LFd/c$b;-><init>(ILjava/net/URL;J)V

    .line 345
    .line 346
    .line 347
    return-object v2

    .line 348
    :catchall_4
    move-exception v0

    .line 349
    move-object v1, v0

    .line 350
    goto :goto_a

    .line 351
    :goto_7
    move-object v1, v0

    .line 352
    goto :goto_8

    .line 353
    :catchall_5
    move-exception v0

    .line 354
    goto :goto_7

    .line 355
    :goto_8
    :try_start_b
    invoke-virtual {v14}, Ljava/io/OutputStream;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 356
    .line 357
    .line 358
    goto :goto_9

    .line 359
    :catchall_6
    move-exception v0

    .line 360
    :try_start_c
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 361
    .line 362
    .line 363
    :goto_9
    throw v1
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 364
    :goto_a
    if-eqz v13, :cond_c

    .line 365
    .line 366
    :try_start_d
    invoke-virtual {v13}, Ljava/io/OutputStream;->close()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_7

    .line 367
    .line 368
    .line 369
    goto :goto_b

    .line 370
    :catchall_7
    move-exception v0

    .line 371
    :try_start_e
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 372
    .line 373
    .line 374
    :cond_c
    :goto_b
    throw v1
    :try_end_e
    .catch Ljava/net/ConnectException; {:try_start_e .. :try_end_e} :catch_0
    .catch Ljava/net/UnknownHostException; {:try_start_e .. :try_end_e} :catch_0
    .catch LIg/b; {:try_start_e .. :try_end_e} :catch_1
    .catch Ljava/io/IOException; {:try_start_e .. :try_end_e} :catch_1

    .line 375
    :catch_1
    invoke-virtual {v2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object v0

    .line 379
    const/4 v1, 0x6

    .line 380
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 381
    .line 382
    .line 383
    new-instance v0, LFd/c$b;

    .line 384
    .line 385
    const/16 v1, 0x190

    .line 386
    .line 387
    const-wide/16 v4, 0x0

    .line 388
    .line 389
    invoke-direct {v0, v1, v12, v4, v5}, LFd/c$b;-><init>(ILjava/net/URL;J)V

    .line 390
    .line 391
    .line 392
    goto :goto_d

    .line 393
    :goto_c
    invoke-virtual {v2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 398
    .line 399
    .line 400
    new-instance v0, LFd/c$b;

    .line 401
    .line 402
    const/16 v1, 0x1f4

    .line 403
    .line 404
    invoke-direct {v0, v1, v12, v4, v5}, LFd/c$b;-><init>(ILjava/net/URL;J)V

    .line 405
    .line 406
    .line 407
    :goto_d
    return-object v0
.end method

.method public c(LJ4/q2$d;I)V
    .locals 1

    .line 1
    iget-object p0, p0, LFd/b;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJ4/r4;

    .line 4
    .line 5
    sget-object v0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 6
    .line 7
    invoke-interface {p1, p2, p0, v0}, LJ4/q2$d;->e(ILJ4/r4;Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, LFd/b;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, LJ4/e4;

    .line 7
    .line 8
    invoke-direct {v0, p1, p2, p3}, LJ4/e4;-><init>(LJ4/G2;LJ4/q2$e;I)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LFd/b;->b:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, LJ4/i4$f;

    .line 14
    .line 15
    invoke-static {p1, p2, p3, p0, v0}, LJ4/i4;->j1(LJ4/G2;LJ4/q2$e;ILJ4/i4$f;LC3/o;)LZf/q;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :pswitch_0
    iget-object p0, p0, LFd/b;->b:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, LUf/l0;

    .line 23
    .line 24
    invoke-virtual {p1, p2, p0}, LJ4/G2;->r(LJ4/q2$e;LUf/l0;)LZf/q;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method

.method public i(Lcom/airbnb/epoxy/w;Ljava/lang/Object;Landroid/view/View;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/D0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p0, p0, LFd/b;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 8
    .line 9
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->b(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/apple/android/music/D0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LFd/b;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LJ4/m4;

    .line 6
    .line 7
    iget p0, p0, LJ4/m4;->h:I

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lz3/F$c;->onRepeatModeChanged(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/p0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p0, p0, LFd/b;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;

    .line 8
    .line 9
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;->c(Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;Lcom/apple/android/music/p0;Lcom/airbnb/epoxy/l$a;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LFd/b;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LBa/a0;

    .line 4
    .line 5
    invoke-static {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->b(LBa/a0;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
