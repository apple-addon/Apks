.class public final Lok/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljk/v;


# instance fields
.field public final a:Ljk/y;


# direct methods
.method public constructor <init>(Ljk/y;)V
    .locals 1

    .line 1
    const-string v0, "client"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lok/h;->a:Ljk/y;

    .line 10
    .line 11
    return-void
.end method

.method public static d(Ljk/D;I)I
    .locals 1

    .line 1
    const-string v0, "Retry-After"

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljk/D;->b(Ljava/lang/String;Ljk/D;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    return p1

    .line 10
    :cond_0
    const-string p1, "\\d+"

    .line 11
    .line 12
    invoke-static {p1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const-string v0, "compile(...)"

    .line 17
    .line 18
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->matches()Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const-string p1, "valueOf(header)"

    .line 36
    .line 37
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    return p0

    .line 45
    :cond_1
    const p0, 0x7fffffff

    .line 46
    .line 47
    .line 48
    return p0
.end method


# virtual methods
.method public final a(Lok/f;)Ljk/D;
    .locals 30
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    iget-object v0, v2, Lok/f;->e:Ljk/A;

    .line 6
    .line 7
    iget-object v4, v2, Lok/f;->a:Lnk/e;

    .line 8
    .line 9
    sget-object v5, Lbi/x;->a:Lbi/x;

    .line 10
    .line 11
    move-object v8, v5

    .line 12
    const/4 v9, 0x0

    .line 13
    const/4 v10, 0x0

    .line 14
    move-object v5, v0

    .line 15
    :goto_0
    const/4 v0, 0x1

    .line 16
    :goto_1
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    const-string v11, "request"

    .line 20
    .line 21
    invoke-static {v5, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object v11, v4, Lnk/e;->k:Lnk/c;

    .line 25
    .line 26
    if-nez v11, :cond_f

    .line 27
    .line 28
    monitor-enter v4

    .line 29
    :try_start_0
    iget-boolean v11, v4, Lnk/e;->x:Z

    .line 30
    .line 31
    if-nez v11, :cond_e

    .line 32
    .line 33
    iget-boolean v11, v4, Lnk/e;->l:Z

    .line 34
    .line 35
    if-nez v11, :cond_d

    .line 36
    .line 37
    sget-object v11, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 38
    .line 39
    monitor-exit v4

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    new-instance v0, Lnk/d;

    .line 43
    .line 44
    iget-object v11, v4, Lnk/e;->c:Lnk/k;

    .line 45
    .line 46
    iget-object v12, v5, Ljk/A;->a:Ljk/u;

    .line 47
    .line 48
    iget-boolean v13, v12, Ljk/u;->j:Z

    .line 49
    .line 50
    iget-object v14, v4, Lnk/e;->a:Ljk/y;

    .line 51
    .line 52
    if-eqz v13, :cond_1

    .line 53
    .line 54
    iget-object v13, v14, Ljk/y;->Q:Ljavax/net/ssl/SSLSocketFactory;

    .line 55
    .line 56
    if-eqz v13, :cond_0

    .line 57
    .line 58
    iget-object v15, v14, Ljk/y;->W:Ljavax/net/ssl/HostnameVerifier;

    .line 59
    .line 60
    const/16 v16, 0x1

    .line 61
    .line 62
    iget-object v3, v14, Ljk/y;->X:Ljk/g;

    .line 63
    .line 64
    move-object/from16 v24, v3

    .line 65
    .line 66
    move-object/from16 v22, v13

    .line 67
    .line 68
    move-object/from16 v23, v15

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 72
    .line 73
    const-string v1, "CLEARTEXT-only client"

    .line 74
    .line 75
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw v0

    .line 79
    :cond_1
    const/16 v16, 0x1

    .line 80
    .line 81
    const/16 v22, 0x0

    .line 82
    .line 83
    const/16 v23, 0x0

    .line 84
    .line 85
    const/16 v24, 0x0

    .line 86
    .line 87
    :goto_2
    new-instance v17, Ljk/a;

    .line 88
    .line 89
    iget-object v3, v14, Ljk/y;->x:Ljk/o;

    .line 90
    .line 91
    iget-object v13, v14, Ljk/y;->M:Ljavax/net/SocketFactory;

    .line 92
    .line 93
    iget-object v15, v14, Ljk/y;->L:Ljk/b;

    .line 94
    .line 95
    iget-object v7, v14, Ljk/y;->y:Ljava/net/Proxy;

    .line 96
    .line 97
    iget-object v6, v14, Ljk/y;->V:Ljava/util/List;

    .line 98
    .line 99
    move-object/from16 v20, v3

    .line 100
    .line 101
    iget-object v3, v14, Ljk/y;->U:Ljava/util/List;

    .line 102
    .line 103
    iget-object v14, v14, Ljk/y;->H:Ljava/net/ProxySelector;

    .line 104
    .line 105
    move-object/from16 v28, v3

    .line 106
    .line 107
    iget-object v3, v12, Ljk/u;->d:Ljava/lang/String;

    .line 108
    .line 109
    iget v12, v12, Ljk/u;->e:I

    .line 110
    .line 111
    move-object/from16 v18, v3

    .line 112
    .line 113
    move-object/from16 v27, v6

    .line 114
    .line 115
    move-object/from16 v26, v7

    .line 116
    .line 117
    move/from16 v19, v12

    .line 118
    .line 119
    move-object/from16 v21, v13

    .line 120
    .line 121
    move-object/from16 v29, v14

    .line 122
    .line 123
    move-object/from16 v25, v15

    .line 124
    .line 125
    invoke-direct/range {v17 .. v29}, Ljk/a;-><init>(Ljava/lang/String;ILjk/o;Ljavax/net/SocketFactory;Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/HostnameVerifier;Ljk/g;Ljk/b;Ljava/net/Proxy;Ljava/util/List;Ljava/util/List;Ljava/net/ProxySelector;)V

    .line 126
    .line 127
    .line 128
    move-object/from16 v3, v17

    .line 129
    .line 130
    iget-object v6, v4, Lnk/e;->d:Ljk/p;

    .line 131
    .line 132
    invoke-direct {v0, v11, v3, v4, v6}, Lnk/d;-><init>(Lnk/k;Ljk/a;Lnk/e;Ljk/p;)V

    .line 133
    .line 134
    .line 135
    iput-object v0, v4, Lnk/e;->h:Lnk/d;

    .line 136
    .line 137
    goto :goto_3

    .line 138
    :cond_2
    const/16 v16, 0x1

    .line 139
    .line 140
    :goto_3
    :try_start_1
    iget-boolean v0, v4, Lnk/e;->H:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 141
    .line 142
    if-nez v0, :cond_c

    .line 143
    .line 144
    :try_start_2
    invoke-virtual {v2, v5}, Lok/f;->b(Ljk/A;)Ljk/D;

    .line 145
    .line 146
    .line 147
    move-result-object v0
    :try_end_2
    .catch Lnk/l; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 148
    if-eqz v9, :cond_4

    .line 149
    .line 150
    :try_start_3
    invoke-virtual {v0}, Ljk/D;->h()Ljk/D$a;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    invoke-virtual {v9}, Ljk/D;->h()Ljk/D$a;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    const/4 v6, 0x0

    .line 159
    iput-object v6, v3, Ljk/D$a;->g:Ljk/F;

    .line 160
    .line 161
    invoke-virtual {v3}, Ljk/D$a;->a()Ljk/D;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    iget-object v5, v3, Ljk/D;->g:Ljk/F;

    .line 166
    .line 167
    if-nez v5, :cond_3

    .line 168
    .line 169
    iput-object v3, v0, Ljk/D$a;->j:Ljk/D;

    .line 170
    .line 171
    invoke-virtual {v0}, Ljk/D$a;->a()Ljk/D;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    :goto_4
    move-object v9, v0

    .line 176
    goto :goto_5

    .line 177
    :catchall_0
    move-exception v0

    .line 178
    move/from16 v3, v16

    .line 179
    .line 180
    goto/16 :goto_8

    .line 181
    .line 182
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 183
    .line 184
    const-string v1, "priorResponse.body != null"

    .line 185
    .line 186
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 190
    :cond_4
    const/4 v6, 0x0

    .line 191
    goto :goto_4

    .line 192
    :goto_5
    :try_start_4
    iget-object v0, v4, Lnk/e;->k:Lnk/c;

    .line 193
    .line 194
    invoke-virtual {v1, v9, v0}, Lok/h;->b(Ljk/D;Lnk/c;)Ljk/A;

    .line 195
    .line 196
    .line 197
    move-result-object v5
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 198
    if-nez v5, :cond_5

    .line 199
    .line 200
    const/4 v3, 0x0

    .line 201
    invoke-virtual {v4, v3}, Lnk/e;->e(Z)V

    .line 202
    .line 203
    .line 204
    return-object v9

    .line 205
    :cond_5
    :try_start_5
    iget-object v0, v9, Ljk/D;->g:Ljk/F;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 206
    .line 207
    if-eqz v0, :cond_6

    .line 208
    .line 209
    :try_start_6
    invoke-static {v0}, Lkk/b;->d(Ljava/io/Closeable;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 210
    .line 211
    .line 212
    :cond_6
    add-int/lit8 v10, v10, 0x1

    .line 213
    .line 214
    const/16 v0, 0x14

    .line 215
    .line 216
    if-gt v10, v0, :cond_7

    .line 217
    .line 218
    move/from16 v3, v16

    .line 219
    .line 220
    invoke-virtual {v4, v3}, Lnk/e;->e(Z)V

    .line 221
    .line 222
    .line 223
    goto/16 :goto_0

    .line 224
    .line 225
    :cond_7
    :try_start_7
    new-instance v0, Ljava/net/ProtocolException;

    .line 226
    .line 227
    new-instance v1, Ljava/lang/StringBuilder;

    .line 228
    .line 229
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 230
    .line 231
    .line 232
    const-string v2, "Too many follow-up requests: "

    .line 233
    .line 234
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    throw v0

    .line 248
    :catchall_1
    move-exception v0

    .line 249
    const/4 v3, 0x1

    .line 250
    goto :goto_8

    .line 251
    :catch_0
    move-exception v0

    .line 252
    const/4 v6, 0x0

    .line 253
    instance-of v3, v0, Lqk/a;

    .line 254
    .line 255
    const/4 v7, 0x1

    .line 256
    xor-int/2addr v3, v7

    .line 257
    invoke-virtual {v1, v0, v4, v5, v3}, Lok/h;->c(Ljava/io/IOException;Lnk/e;Ljk/A;Z)Z

    .line 258
    .line 259
    .line 260
    move-result v3

    .line 261
    if-eqz v3, :cond_8

    .line 262
    .line 263
    check-cast v8, Ljava/util/Collection;

    .line 264
    .line 265
    invoke-static {v0, v8}, Lbi/v;->v0(Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 266
    .line 267
    .line 268
    move-result-object v8
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 269
    invoke-virtual {v4, v7}, Lnk/e;->e(Z)V

    .line 270
    .line 271
    .line 272
    const/4 v0, 0x0

    .line 273
    goto/16 :goto_1

    .line 274
    .line 275
    :cond_8
    :try_start_8
    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    :goto_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 280
    .line 281
    .line 282
    move-result v2

    .line 283
    if-eqz v2, :cond_9

    .line 284
    .line 285
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v2

    .line 289
    check-cast v2, Ljava/lang/Exception;

    .line 290
    .line 291
    invoke-static {v0, v2}, LL0/a;->g(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 292
    .line 293
    .line 294
    goto :goto_6

    .line 295
    :cond_9
    throw v0

    .line 296
    :catch_1
    move-exception v0

    .line 297
    const/4 v6, 0x0

    .line 298
    iget-object v3, v0, Lnk/l;->b:Ljava/io/IOException;

    .line 299
    .line 300
    const/4 v7, 0x0

    .line 301
    invoke-virtual {v1, v3, v4, v5, v7}, Lok/h;->c(Ljava/io/IOException;Lnk/e;Ljk/A;Z)Z

    .line 302
    .line 303
    .line 304
    move-result v3

    .line 305
    if-eqz v3, :cond_a

    .line 306
    .line 307
    check-cast v8, Ljava/util/Collection;

    .line 308
    .line 309
    iget-object v0, v0, Lnk/l;->a:Ljava/io/IOException;

    .line 310
    .line 311
    invoke-static {v0, v8}, Lbi/v;->v0(Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 312
    .line 313
    .line 314
    move-result-object v8
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 315
    const/4 v3, 0x1

    .line 316
    invoke-virtual {v4, v3}, Lnk/e;->e(Z)V

    .line 317
    .line 318
    .line 319
    move v0, v7

    .line 320
    goto/16 :goto_1

    .line 321
    .line 322
    :cond_a
    :try_start_9
    iget-object v0, v0, Lnk/l;->a:Ljava/io/IOException;

    .line 323
    .line 324
    const-string v1, "<this>"

    .line 325
    .line 326
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 330
    .line 331
    .line 332
    move-result-object v1

    .line 333
    :goto_7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 334
    .line 335
    .line 336
    move-result v2

    .line 337
    if-eqz v2, :cond_b

    .line 338
    .line 339
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object v2

    .line 343
    check-cast v2, Ljava/lang/Exception;

    .line 344
    .line 345
    invoke-static {v0, v2}, LL0/a;->g(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 346
    .line 347
    .line 348
    goto :goto_7

    .line 349
    :cond_b
    throw v0

    .line 350
    :cond_c
    new-instance v0, Ljava/io/IOException;

    .line 351
    .line 352
    const-string v1, "Canceled"

    .line 353
    .line 354
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 355
    .line 356
    .line 357
    throw v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 358
    :goto_8
    invoke-virtual {v4, v3}, Lnk/e;->e(Z)V

    .line 359
    .line 360
    .line 361
    throw v0

    .line 362
    :catchall_2
    move-exception v0

    .line 363
    goto :goto_9

    .line 364
    :cond_d
    :try_start_a
    const-string v0, "Check failed."

    .line 365
    .line 366
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 367
    .line 368
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    throw v1

    .line 372
    :cond_e
    const-string v0, "cannot make a new request because the previous response is still open: please call response.close()"

    .line 373
    .line 374
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 375
    .line 376
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 377
    .line 378
    .line 379
    throw v1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    .line 380
    :goto_9
    monitor-exit v4

    .line 381
    throw v0

    .line 382
    :cond_f
    const-string v0, "Check failed."

    .line 383
    .line 384
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 385
    .line 386
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 387
    .line 388
    .line 389
    throw v1
.end method

.method public final b(Ljk/D;Lnk/c;)Ljk/A;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    iget-object v1, p2, Lnk/c;->f:Lnk/g;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, v1, Lnk/g;->b:Ljk/G;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v1, v0

    .line 12
    :goto_0
    iget v2, p1, Ljk/D;->d:I

    .line 13
    .line 14
    iget-object v3, p1, Ljk/D;->a:Ljk/A;

    .line 15
    .line 16
    iget-object v3, v3, Ljk/A;->b:Ljava/lang/String;

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    const/4 v5, 0x1

    .line 20
    const/16 v6, 0x134

    .line 21
    .line 22
    const/16 v7, 0x133

    .line 23
    .line 24
    if-eq v2, v7, :cond_c

    .line 25
    .line 26
    if-eq v2, v6, :cond_c

    .line 27
    .line 28
    const/16 v8, 0x191

    .line 29
    .line 30
    if-eq v2, v8, :cond_b

    .line 31
    .line 32
    const/16 v8, 0x1a5

    .line 33
    .line 34
    if-eq v2, v8, :cond_9

    .line 35
    .line 36
    const/16 p2, 0x1f7

    .line 37
    .line 38
    if-eq v2, p2, :cond_7

    .line 39
    .line 40
    const/16 p2, 0x197

    .line 41
    .line 42
    if-eq v2, p2, :cond_5

    .line 43
    .line 44
    const/16 p2, 0x198

    .line 45
    .line 46
    if-eq v2, p2, :cond_1

    .line 47
    .line 48
    packed-switch v2, :pswitch_data_0

    .line 49
    .line 50
    .line 51
    goto/16 :goto_2

    .line 52
    .line 53
    :cond_1
    iget-object p0, p0, Lok/h;->a:Ljk/y;

    .line 54
    .line 55
    iget-boolean p0, p0, Ljk/y;->f:Z

    .line 56
    .line 57
    if-nez p0, :cond_2

    .line 58
    .line 59
    goto/16 :goto_2

    .line 60
    .line 61
    :cond_2
    iget-object p0, p1, Ljk/D;->k:Ljk/D;

    .line 62
    .line 63
    if-eqz p0, :cond_3

    .line 64
    .line 65
    iget p0, p0, Ljk/D;->d:I

    .line 66
    .line 67
    if-ne p0, p2, :cond_3

    .line 68
    .line 69
    goto/16 :goto_2

    .line 70
    .line 71
    :cond_3
    invoke-static {p1, v4}, Lok/h;->d(Ljk/D;I)I

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    if-lez p0, :cond_4

    .line 76
    .line 77
    goto/16 :goto_2

    .line 78
    .line 79
    :cond_4
    iget-object p0, p1, Ljk/D;->a:Ljk/A;

    .line 80
    .line 81
    return-object p0

    .line 82
    :cond_5
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    iget-object p1, v1, Ljk/G;->b:Ljava/net/Proxy;

    .line 86
    .line 87
    invoke-virtual {p1}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    sget-object p2, Ljava/net/Proxy$Type;->HTTP:Ljava/net/Proxy$Type;

    .line 92
    .line 93
    if-ne p1, p2, :cond_6

    .line 94
    .line 95
    iget-object p0, p0, Lok/h;->a:Ljk/y;

    .line 96
    .line 97
    iget-object p0, p0, Ljk/y;->L:Ljk/b;

    .line 98
    .line 99
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    return-object v0

    .line 103
    :cond_6
    new-instance p0, Ljava/net/ProtocolException;

    .line 104
    .line 105
    const-string p1, "Received HTTP_PROXY_AUTH (407) code while not using proxy"

    .line 106
    .line 107
    invoke-direct {p0, p1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    throw p0

    .line 111
    :cond_7
    iget-object p0, p1, Ljk/D;->k:Ljk/D;

    .line 112
    .line 113
    if-eqz p0, :cond_8

    .line 114
    .line 115
    iget p0, p0, Ljk/D;->d:I

    .line 116
    .line 117
    if-ne p0, p2, :cond_8

    .line 118
    .line 119
    goto/16 :goto_2

    .line 120
    .line 121
    :cond_8
    const p0, 0x7fffffff

    .line 122
    .line 123
    .line 124
    invoke-static {p1, p0}, Lok/h;->d(Ljk/D;I)I

    .line 125
    .line 126
    .line 127
    move-result p0

    .line 128
    if-nez p0, :cond_11

    .line 129
    .line 130
    iget-object p0, p1, Ljk/D;->a:Ljk/A;

    .line 131
    .line 132
    return-object p0

    .line 133
    :cond_9
    if-eqz p2, :cond_11

    .line 134
    .line 135
    iget-object p0, p2, Lnk/c;->c:Lnk/d;

    .line 136
    .line 137
    iget-object p0, p0, Lnk/d;->b:Ljk/a;

    .line 138
    .line 139
    iget-object p0, p0, Ljk/a;->i:Ljk/u;

    .line 140
    .line 141
    iget-object p0, p0, Ljk/u;->d:Ljava/lang/String;

    .line 142
    .line 143
    iget-object v1, p2, Lnk/c;->f:Lnk/g;

    .line 144
    .line 145
    iget-object v1, v1, Lnk/g;->b:Ljk/G;

    .line 146
    .line 147
    iget-object v1, v1, Ljk/G;->a:Ljk/a;

    .line 148
    .line 149
    iget-object v1, v1, Ljk/a;->i:Ljk/u;

    .line 150
    .line 151
    iget-object v1, v1, Ljk/u;->d:Ljava/lang/String;

    .line 152
    .line 153
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result p0

    .line 157
    if-eqz p0, :cond_a

    .line 158
    .line 159
    goto :goto_2

    .line 160
    :cond_a
    iget-object p0, p2, Lnk/c;->f:Lnk/g;

    .line 161
    .line 162
    monitor-enter p0

    .line 163
    :try_start_0
    iput-boolean v5, p0, Lnk/g;->k:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 164
    .line 165
    monitor-exit p0

    .line 166
    iget-object p0, p1, Ljk/D;->a:Ljk/A;

    .line 167
    .line 168
    return-object p0

    .line 169
    :catchall_0
    move-exception p1

    .line 170
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 171
    throw p1

    .line 172
    :cond_b
    iget-object p0, p0, Lok/h;->a:Ljk/y;

    .line 173
    .line 174
    iget-object p0, p0, Ljk/y;->g:Ljk/b;

    .line 175
    .line 176
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 177
    .line 178
    .line 179
    return-object v0

    .line 180
    :cond_c
    :pswitch_0
    iget-object p0, p0, Lok/h;->a:Ljk/y;

    .line 181
    .line 182
    iget-boolean p2, p0, Ljk/y;->h:Z

    .line 183
    .line 184
    if-nez p2, :cond_d

    .line 185
    .line 186
    goto :goto_2

    .line 187
    :cond_d
    const-string p2, "Location"

    .line 188
    .line 189
    invoke-static {p2, p1}, Ljk/D;->b(Ljava/lang/String;Ljk/D;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object p2

    .line 193
    if-nez p2, :cond_e

    .line 194
    .line 195
    goto :goto_2

    .line 196
    :cond_e
    iget-object v1, p1, Ljk/D;->a:Ljk/A;

    .line 197
    .line 198
    iget-object v2, v1, Ljk/A;->a:Ljk/u;

    .line 199
    .line 200
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v2, p2}, Ljk/u;->g(Ljava/lang/String;)Ljk/u$a;

    .line 204
    .line 205
    .line 206
    move-result-object p2

    .line 207
    if-eqz p2, :cond_f

    .line 208
    .line 209
    invoke-virtual {p2}, Ljk/u$a;->b()Ljk/u;

    .line 210
    .line 211
    .line 212
    move-result-object p2

    .line 213
    goto :goto_1

    .line 214
    :cond_f
    move-object p2, v0

    .line 215
    :goto_1
    if-nez p2, :cond_10

    .line 216
    .line 217
    goto :goto_2

    .line 218
    :cond_10
    iget-object v2, v1, Ljk/A;->a:Ljk/u;

    .line 219
    .line 220
    iget-object v2, v2, Ljk/u;->a:Ljava/lang/String;

    .line 221
    .line 222
    iget-object v8, p2, Ljk/u;->a:Ljava/lang/String;

    .line 223
    .line 224
    invoke-static {v8, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result v2

    .line 228
    if-nez v2, :cond_12

    .line 229
    .line 230
    iget-boolean p0, p0, Ljk/y;->j:Z

    .line 231
    .line 232
    if-nez p0, :cond_12

    .line 233
    .line 234
    :cond_11
    :goto_2
    return-object v0

    .line 235
    :cond_12
    invoke-virtual {v1}, Ljk/A;->b()Ljk/A$a;

    .line 236
    .line 237
    .line 238
    move-result-object p0

    .line 239
    invoke-static {v3}, LG4/L;->d(Ljava/lang/String;)Z

    .line 240
    .line 241
    .line 242
    move-result v2

    .line 243
    if-eqz v2, :cond_17

    .line 244
    .line 245
    const-string v2, "PROPFIND"

    .line 246
    .line 247
    invoke-virtual {v3, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    move-result v8

    .line 251
    iget p1, p1, Ljk/D;->d:I

    .line 252
    .line 253
    if-nez v8, :cond_13

    .line 254
    .line 255
    if-eq p1, v6, :cond_13

    .line 256
    .line 257
    if-ne p1, v7, :cond_14

    .line 258
    .line 259
    :cond_13
    move v4, v5

    .line 260
    :cond_14
    invoke-virtual {v3, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    move-result v2

    .line 264
    if-nez v2, :cond_15

    .line 265
    .line 266
    if-eq p1, v6, :cond_15

    .line 267
    .line 268
    if-eq p1, v7, :cond_15

    .line 269
    .line 270
    const-string p1, "GET"

    .line 271
    .line 272
    invoke-virtual {p0, p1, v0}, Ljk/A$a;->f(Ljava/lang/String;Ljk/C;)V

    .line 273
    .line 274
    .line 275
    goto :goto_3

    .line 276
    :cond_15
    if-eqz v4, :cond_16

    .line 277
    .line 278
    iget-object v0, v1, Ljk/A;->d:Ljk/C;

    .line 279
    .line 280
    :cond_16
    invoke-virtual {p0, v3, v0}, Ljk/A$a;->f(Ljava/lang/String;Ljk/C;)V

    .line 281
    .line 282
    .line 283
    :goto_3
    if-nez v4, :cond_17

    .line 284
    .line 285
    const-string p1, "Transfer-Encoding"

    .line 286
    .line 287
    iget-object v0, p0, Ljk/A$a;->c:Ljk/t$a;

    .line 288
    .line 289
    invoke-virtual {v0, p1}, Ljk/t$a;->g(Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    const-string p1, "Content-Length"

    .line 293
    .line 294
    iget-object v0, p0, Ljk/A$a;->c:Ljk/t$a;

    .line 295
    .line 296
    invoke-virtual {v0, p1}, Ljk/t$a;->g(Ljava/lang/String;)V

    .line 297
    .line 298
    .line 299
    const-string p1, "Content-Type"

    .line 300
    .line 301
    iget-object v0, p0, Ljk/A$a;->c:Ljk/t$a;

    .line 302
    .line 303
    invoke-virtual {v0, p1}, Ljk/t$a;->g(Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    :cond_17
    iget-object p1, v1, Ljk/A;->a:Ljk/u;

    .line 307
    .line 308
    invoke-static {p1, p2}, Lkk/b;->a(Ljk/u;Ljk/u;)Z

    .line 309
    .line 310
    .line 311
    move-result p1

    .line 312
    if-nez p1, :cond_18

    .line 313
    .line 314
    const-string p1, "Authorization"

    .line 315
    .line 316
    iget-object v0, p0, Ljk/A$a;->c:Ljk/t$a;

    .line 317
    .line 318
    invoke-virtual {v0, p1}, Ljk/t$a;->g(Ljava/lang/String;)V

    .line 319
    .line 320
    .line 321
    :cond_18
    iput-object p2, p0, Ljk/A$a;->a:Ljk/u;

    .line 322
    .line 323
    invoke-virtual {p0}, Ljk/A$a;->b()Ljk/A;

    .line 324
    .line 325
    .line 326
    move-result-object p0

    .line 327
    return-object p0

    .line 328
    nop

    .line 329
    :pswitch_data_0
    .packed-switch 0x12c
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final c(Ljava/io/IOException;Lnk/e;Ljk/A;Z)Z
    .locals 2

    .line 1
    iget-object p0, p0, Lok/h;->a:Ljk/y;

    .line 2
    .line 3
    iget-boolean p0, p0, Ljk/y;->f:Z

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    if-nez p0, :cond_0

    .line 7
    .line 8
    goto/16 :goto_5

    .line 9
    .line 10
    :cond_0
    if-eqz p4, :cond_1

    .line 11
    .line 12
    instance-of p0, p1, Ljava/io/FileNotFoundException;

    .line 13
    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    return p3

    .line 17
    :cond_1
    instance-of p0, p1, Ljava/net/ProtocolException;

    .line 18
    .line 19
    if-eqz p0, :cond_2

    .line 20
    .line 21
    return p3

    .line 22
    :cond_2
    instance-of p0, p1, Ljava/io/InterruptedIOException;

    .line 23
    .line 24
    if-eqz p0, :cond_3

    .line 25
    .line 26
    instance-of p0, p1, Ljava/net/SocketTimeoutException;

    .line 27
    .line 28
    if-eqz p0, :cond_10

    .line 29
    .line 30
    if-nez p4, :cond_10

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_3
    instance-of p0, p1, Ljavax/net/ssl/SSLHandshakeException;

    .line 34
    .line 35
    if-eqz p0, :cond_4

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    instance-of p0, p0, Ljava/security/cert/CertificateException;

    .line 42
    .line 43
    if-eqz p0, :cond_4

    .line 44
    .line 45
    goto/16 :goto_5

    .line 46
    .line 47
    :cond_4
    instance-of p0, p1, Ljavax/net/ssl/SSLPeerUnverifiedException;

    .line 48
    .line 49
    if-eqz p0, :cond_5

    .line 50
    .line 51
    return p3

    .line 52
    :cond_5
    :goto_0
    iget-object p0, p2, Lnk/e;->h:Lnk/d;

    .line 53
    .line 54
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget p1, p0, Lnk/d;->g:I

    .line 58
    .line 59
    const/4 p2, 0x1

    .line 60
    if-nez p1, :cond_6

    .line 61
    .line 62
    iget p4, p0, Lnk/d;->h:I

    .line 63
    .line 64
    if-nez p4, :cond_6

    .line 65
    .line 66
    iget p4, p0, Lnk/d;->i:I

    .line 67
    .line 68
    if-nez p4, :cond_6

    .line 69
    .line 70
    move p0, p3

    .line 71
    goto :goto_4

    .line 72
    :cond_6
    iget-object p4, p0, Lnk/d;->j:Ljk/G;

    .line 73
    .line 74
    if-eqz p4, :cond_7

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_7
    const/4 p4, 0x0

    .line 78
    if-gt p1, p2, :cond_c

    .line 79
    .line 80
    iget p1, p0, Lnk/d;->h:I

    .line 81
    .line 82
    if-gt p1, p2, :cond_c

    .line 83
    .line 84
    iget p1, p0, Lnk/d;->i:I

    .line 85
    .line 86
    if-lez p1, :cond_8

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_8
    iget-object p1, p0, Lnk/d;->c:Lnk/e;

    .line 90
    .line 91
    iget-object p1, p1, Lnk/e;->j:Lnk/g;

    .line 92
    .line 93
    if-nez p1, :cond_9

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_9
    monitor-enter p1

    .line 97
    :try_start_0
    iget v0, p1, Lnk/g;->l:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 98
    .line 99
    if-eqz v0, :cond_a

    .line 100
    .line 101
    monitor-exit p1

    .line 102
    goto :goto_1

    .line 103
    :cond_a
    :try_start_1
    iget-object v0, p1, Lnk/g;->b:Ljk/G;

    .line 104
    .line 105
    iget-object v0, v0, Ljk/G;->a:Ljk/a;

    .line 106
    .line 107
    iget-object v0, v0, Ljk/a;->i:Ljk/u;

    .line 108
    .line 109
    iget-object v1, p0, Lnk/d;->b:Ljk/a;

    .line 110
    .line 111
    iget-object v1, v1, Ljk/a;->i:Ljk/u;

    .line 112
    .line 113
    invoke-static {v0, v1}, Lkk/b;->a(Ljk/u;Ljk/u;)Z

    .line 114
    .line 115
    .line 116
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 117
    if-nez v0, :cond_b

    .line 118
    .line 119
    monitor-exit p1

    .line 120
    goto :goto_1

    .line 121
    :cond_b
    :try_start_2
    iget-object p4, p1, Lnk/g;->b:Ljk/G;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 122
    .line 123
    monitor-exit p1

    .line 124
    goto :goto_1

    .line 125
    :catchall_0
    move-exception p0

    .line 126
    monitor-exit p1

    .line 127
    throw p0

    .line 128
    :cond_c
    :goto_1
    if-eqz p4, :cond_d

    .line 129
    .line 130
    iput-object p4, p0, Lnk/d;->j:Ljk/G;

    .line 131
    .line 132
    :goto_2
    move p0, p2

    .line 133
    goto :goto_4

    .line 134
    :cond_d
    iget-object p1, p0, Lnk/d;->e:Lnk/m$a;

    .line 135
    .line 136
    if-eqz p1, :cond_e

    .line 137
    .line 138
    invoke-virtual {p1}, Lnk/m$a;->a()Z

    .line 139
    .line 140
    .line 141
    move-result p1

    .line 142
    if-ne p1, p2, :cond_e

    .line 143
    .line 144
    goto :goto_3

    .line 145
    :cond_e
    iget-object p0, p0, Lnk/d;->f:Lnk/m;

    .line 146
    .line 147
    if-nez p0, :cond_f

    .line 148
    .line 149
    :goto_3
    goto :goto_2

    .line 150
    :cond_f
    invoke-virtual {p0}, Lnk/m;->a()Z

    .line 151
    .line 152
    .line 153
    move-result p0

    .line 154
    :goto_4
    if-nez p0, :cond_11

    .line 155
    .line 156
    :cond_10
    :goto_5
    return p3

    .line 157
    :cond_11
    return p2
.end method
