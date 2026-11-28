.class public final Lbg/g;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lig/C;


# direct methods
.method public constructor <init>(Lig/C;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbg/g;->a:Lig/C;

    .line 5
    .line 6
    return-void
.end method

.method public static final b(Lfg/d;Lfg/b;)Lbg/g;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lfg/d;->a()[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/o;->a()Lcom/google/crypto/tink/shaded/protobuf/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {p0, v0}, Lig/t;->u([BLcom/google/crypto/tink/shaded/protobuf/o;)Lig/t;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Lig/t;->s()Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/h;->size()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const-string v1, "empty keyset"

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    new-instance v0, Lbg/g;

    .line 26
    .line 27
    :try_start_0
    invoke-virtual {p0}, Lig/t;->s()Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/h;->y()[B

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const/4 v2, 0x0

    .line 36
    new-array v2, v2, [B

    .line 37
    .line 38
    invoke-virtual {p1, p0, v2}, Lfg/b;->b([B[B)[B

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/o;->a()Lcom/google/crypto/tink/shaded/protobuf/o;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-static {p0, p1}, Lig/C;->x([BLcom/google/crypto/tink/shaded/protobuf/o;)Lig/C;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-virtual {p0}, Lig/C;->t()I

    .line 51
    .line 52
    .line 53
    move-result p1
    :try_end_0
    .catch Lcom/google/crypto/tink/shaded/protobuf/z; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    if-lez p1, :cond_0

    .line 55
    .line 56
    invoke-direct {v0, p0}, Lbg/g;-><init>(Lig/C;)V

    .line 57
    .line 58
    .line 59
    return-object v0

    .line 60
    :cond_0
    :try_start_1
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 61
    .line 62
    invoke-direct {p0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p0
    :try_end_1
    .catch Lcom/google/crypto/tink/shaded/protobuf/z; {:try_start_1 .. :try_end_1} :catch_0

    .line 66
    :catch_0
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 67
    .line 68
    const-string p1, "invalid keyset, corrupted key material"

    .line 69
    .line 70
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw p0

    .line 74
    :cond_1
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 75
    .line 76
    invoke-direct {p0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw p0
.end method


# virtual methods
.method public final a(Ljava/lang/Class;)Ljava/lang/Object;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<P:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TP;>;)TP;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, Lbg/p;->e:Ljava/util/concurrent/ConcurrentHashMap;

    .line 3
    .line 4
    invoke-virtual {v1, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    check-cast v1, Lbg/m;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-interface {v1}, Lbg/m;->b()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    :goto_0
    const-string v2, "No wrapper found for "

    .line 19
    .line 20
    if-eqz v1, :cond_17

    .line 21
    .line 22
    sget v3, Lbg/q;->a:I

    .line 23
    .line 24
    iget-object p0, p0, Lbg/g;->a:Lig/C;

    .line 25
    .line 26
    invoke-virtual {p0}, Lig/C;->v()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    invoke-virtual {p0}, Lig/C;->u()Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    const/4 v5, 0x0

    .line 39
    move v8, v0

    .line 40
    move v6, v5

    .line 41
    move v7, v6

    .line 42
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v9

    .line 46
    if-eqz v9, :cond_8

    .line 47
    .line 48
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v9

    .line 52
    check-cast v9, Lig/C$c;

    .line 53
    .line 54
    invoke-virtual {v9}, Lig/C$c;->x()Lig/z;

    .line 55
    .line 56
    .line 57
    move-result-object v10

    .line 58
    sget-object v11, Lig/z;->ENABLED:Lig/z;

    .line 59
    .line 60
    if-eq v10, v11, :cond_1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    invoke-virtual {v9}, Lig/C$c;->y()Z

    .line 64
    .line 65
    .line 66
    move-result v10

    .line 67
    if-eqz v10, :cond_7

    .line 68
    .line 69
    invoke-virtual {v9}, Lig/C$c;->w()Lig/I;

    .line 70
    .line 71
    .line 72
    move-result-object v10

    .line 73
    sget-object v11, Lig/I;->UNKNOWN_PREFIX:Lig/I;

    .line 74
    .line 75
    if-eq v10, v11, :cond_6

    .line 76
    .line 77
    invoke-virtual {v9}, Lig/C$c;->x()Lig/z;

    .line 78
    .line 79
    .line 80
    move-result-object v10

    .line 81
    sget-object v11, Lig/z;->UNKNOWN_STATUS:Lig/z;

    .line 82
    .line 83
    if-eq v10, v11, :cond_5

    .line 84
    .line 85
    invoke-virtual {v9}, Lig/C$c;->v()I

    .line 86
    .line 87
    .line 88
    move-result v10

    .line 89
    if-ne v10, v3, :cond_3

    .line 90
    .line 91
    if-nez v7, :cond_2

    .line 92
    .line 93
    move v7, v0

    .line 94
    goto :goto_2

    .line 95
    :cond_2
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 96
    .line 97
    const-string p1, "keyset contains multiple primary keys"

    .line 98
    .line 99
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    throw p0

    .line 103
    :cond_3
    :goto_2
    invoke-virtual {v9}, Lig/C$c;->u()Lig/y;

    .line 104
    .line 105
    .line 106
    move-result-object v9

    .line 107
    invoke-virtual {v9}, Lig/y;->u()Lig/y$c;

    .line 108
    .line 109
    .line 110
    move-result-object v9

    .line 111
    sget-object v10, Lig/y$c;->ASYMMETRIC_PUBLIC:Lig/y$c;

    .line 112
    .line 113
    if-eq v9, v10, :cond_4

    .line 114
    .line 115
    move v8, v5

    .line 116
    :cond_4
    add-int/2addr v6, v0

    .line 117
    goto :goto_1

    .line 118
    :cond_5
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 119
    .line 120
    invoke-virtual {v9}, Lig/C$c;->v()I

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    const-string v0, "key %d has unknown status"

    .line 133
    .line 134
    invoke-static {v0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    throw p0

    .line 142
    :cond_6
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 143
    .line 144
    invoke-virtual {v9}, Lig/C$c;->v()I

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    const-string v0, "key %d has unknown prefix"

    .line 157
    .line 158
    invoke-static {v0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    throw p0

    .line 166
    :cond_7
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 167
    .line 168
    invoke-virtual {v9}, Lig/C$c;->v()I

    .line 169
    .line 170
    .line 171
    move-result p1

    .line 172
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    const-string v0, "key %d has no key data"

    .line 181
    .line 182
    invoke-static {v0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    throw p0

    .line 190
    :cond_8
    if-eqz v6, :cond_16

    .line 191
    .line 192
    if-nez v7, :cond_a

    .line 193
    .line 194
    if-eqz v8, :cond_9

    .line 195
    .line 196
    goto :goto_3

    .line 197
    :cond_9
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 198
    .line 199
    const-string p1, "keyset doesn\'t contain a valid primary key"

    .line 200
    .line 201
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    throw p0

    .line 205
    :cond_a
    :goto_3
    new-instance v3, Lbg/l;

    .line 206
    .line 207
    invoke-direct {v3, v1}, Lbg/l;-><init>(Ljava/lang/Class;)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {p0}, Lig/C;->u()Ljava/util/List;

    .line 211
    .line 212
    .line 213
    move-result-object v4

    .line 214
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 215
    .line 216
    .line 217
    move-result-object v4

    .line 218
    :cond_b
    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 219
    .line 220
    .line 221
    move-result v6

    .line 222
    if-eqz v6, :cond_13

    .line 223
    .line 224
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v6

    .line 228
    check-cast v6, Lig/C$c;

    .line 229
    .line 230
    invoke-virtual {v6}, Lig/C$c;->x()Lig/z;

    .line 231
    .line 232
    .line 233
    move-result-object v7

    .line 234
    sget-object v8, Lig/z;->ENABLED:Lig/z;

    .line 235
    .line 236
    if-ne v7, v8, :cond_b

    .line 237
    .line 238
    invoke-virtual {v6}, Lig/C$c;->u()Lig/y;

    .line 239
    .line 240
    .line 241
    move-result-object v7

    .line 242
    invoke-virtual {v7}, Lig/y;->v()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v7

    .line 246
    invoke-virtual {v6}, Lig/C$c;->u()Lig/y;

    .line 247
    .line 248
    .line 249
    move-result-object v9

    .line 250
    invoke-virtual {v9}, Lig/y;->w()Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 251
    .line 252
    .line 253
    move-result-object v9

    .line 254
    invoke-static {v7, v9, v1}, Lbg/p;->d(Ljava/lang/String;Lcom/google/crypto/tink/shaded/protobuf/h;Ljava/lang/Class;)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v7

    .line 258
    invoke-virtual {v6}, Lig/C$c;->x()Lig/z;

    .line 259
    .line 260
    .line 261
    move-result-object v9

    .line 262
    if-ne v9, v8, :cond_12

    .line 263
    .line 264
    new-instance v9, Lbg/l$a;

    .line 265
    .line 266
    sget-object v10, Lbg/b$a;->a:[I

    .line 267
    .line 268
    invoke-virtual {v6}, Lig/C$c;->w()Lig/I;

    .line 269
    .line 270
    .line 271
    move-result-object v11

    .line 272
    invoke-virtual {v11}, Ljava/lang/Enum;->ordinal()I

    .line 273
    .line 274
    .line 275
    move-result v11

    .line 276
    aget v10, v10, v11

    .line 277
    .line 278
    const/4 v11, 0x5

    .line 279
    if-eq v10, v0, :cond_e

    .line 280
    .line 281
    const/4 v12, 0x2

    .line 282
    if-eq v10, v12, :cond_e

    .line 283
    .line 284
    const/4 v12, 0x3

    .line 285
    if-eq v10, v12, :cond_d

    .line 286
    .line 287
    const/4 v11, 0x4

    .line 288
    if-ne v10, v11, :cond_c

    .line 289
    .line 290
    sget-object v10, Lbg/b;->a:[B

    .line 291
    .line 292
    goto :goto_5

    .line 293
    :cond_c
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 294
    .line 295
    const-string p1, "unknown output prefix type"

    .line 296
    .line 297
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    throw p0

    .line 301
    :cond_d
    invoke-static {v11}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 302
    .line 303
    .line 304
    move-result-object v10

    .line 305
    invoke-virtual {v10, v0}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 306
    .line 307
    .line 308
    move-result-object v10

    .line 309
    invoke-virtual {v6}, Lig/C$c;->v()I

    .line 310
    .line 311
    .line 312
    move-result v11

    .line 313
    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 314
    .line 315
    .line 316
    move-result-object v10

    .line 317
    invoke-virtual {v10}, Ljava/nio/ByteBuffer;->array()[B

    .line 318
    .line 319
    .line 320
    move-result-object v10

    .line 321
    goto :goto_5

    .line 322
    :cond_e
    invoke-static {v11}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 323
    .line 324
    .line 325
    move-result-object v10

    .line 326
    invoke-virtual {v10, v5}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 327
    .line 328
    .line 329
    move-result-object v10

    .line 330
    invoke-virtual {v6}, Lig/C$c;->v()I

    .line 331
    .line 332
    .line 333
    move-result v11

    .line 334
    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 335
    .line 336
    .line 337
    move-result-object v10

    .line 338
    invoke-virtual {v10}, Ljava/nio/ByteBuffer;->array()[B

    .line 339
    .line 340
    .line 341
    move-result-object v10

    .line 342
    :goto_5
    invoke-virtual {v6}, Lig/C$c;->x()Lig/z;

    .line 343
    .line 344
    .line 345
    move-result-object v11

    .line 346
    invoke-virtual {v6}, Lig/C$c;->w()Lig/I;

    .line 347
    .line 348
    .line 349
    move-result-object v12

    .line 350
    invoke-direct {v9, v7, v10, v11, v12}, Lbg/l$a;-><init>(Ljava/lang/Object;[BLig/z;Lig/I;)V

    .line 351
    .line 352
    .line 353
    new-instance v7, Ljava/util/ArrayList;

    .line 354
    .line 355
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    new-instance v10, Lbg/l$b;

    .line 362
    .line 363
    invoke-virtual {v9}, Lbg/l$a;->a()[B

    .line 364
    .line 365
    .line 366
    move-result-object v11

    .line 367
    invoke-direct {v10, v11}, Lbg/l$b;-><init>([B)V

    .line 368
    .line 369
    .line 370
    iget-object v11, v3, Lbg/l;->a:Ljava/util/concurrent/ConcurrentHashMap;

    .line 371
    .line 372
    invoke-static {v7}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 373
    .line 374
    .line 375
    move-result-object v7

    .line 376
    invoke-virtual {v11, v10, v7}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v7

    .line 380
    check-cast v7, Ljava/util/List;

    .line 381
    .line 382
    if-eqz v7, :cond_f

    .line 383
    .line 384
    new-instance v12, Ljava/util/ArrayList;

    .line 385
    .line 386
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 387
    .line 388
    .line 389
    invoke-virtual {v12, v7}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 390
    .line 391
    .line 392
    invoke-virtual {v12, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 393
    .line 394
    .line 395
    invoke-static {v12}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 396
    .line 397
    .line 398
    move-result-object v7

    .line 399
    invoke-virtual {v11, v10, v7}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    :cond_f
    invoke-virtual {v6}, Lig/C$c;->v()I

    .line 403
    .line 404
    .line 405
    move-result v6

    .line 406
    invoke-virtual {p0}, Lig/C;->v()I

    .line 407
    .line 408
    .line 409
    move-result v7

    .line 410
    if-ne v6, v7, :cond_b

    .line 411
    .line 412
    iget-object v6, v9, Lbg/l$a;->c:Lig/z;

    .line 413
    .line 414
    if-ne v6, v8, :cond_11

    .line 415
    .line 416
    invoke-virtual {v9}, Lbg/l$a;->a()[B

    .line 417
    .line 418
    .line 419
    move-result-object v6

    .line 420
    invoke-virtual {v3, v6}, Lbg/l;->a([B)Ljava/util/List;

    .line 421
    .line 422
    .line 423
    move-result-object v6

    .line 424
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    .line 425
    .line 426
    .line 427
    move-result v6

    .line 428
    if-nez v6, :cond_10

    .line 429
    .line 430
    iput-object v9, v3, Lbg/l;->b:Lbg/l$a;

    .line 431
    .line 432
    goto/16 :goto_4

    .line 433
    .line 434
    :cond_10
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 435
    .line 436
    const-string p1, "the primary entry cannot be set to an entry which is not held by this primitive set"

    .line 437
    .line 438
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 439
    .line 440
    .line 441
    throw p0

    .line 442
    :cond_11
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 443
    .line 444
    const-string p1, "the primary entry has to be ENABLED"

    .line 445
    .line 446
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 447
    .line 448
    .line 449
    throw p0

    .line 450
    :cond_12
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 451
    .line 452
    const-string p1, "only ENABLED key is allowed"

    .line 453
    .line 454
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 455
    .line 456
    .line 457
    throw p0

    .line 458
    :cond_13
    sget-object p0, Lbg/p;->e:Ljava/util/concurrent/ConcurrentHashMap;

    .line 459
    .line 460
    invoke-virtual {p0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 461
    .line 462
    .line 463
    move-result-object p0

    .line 464
    check-cast p0, Lbg/m;

    .line 465
    .line 466
    iget-object p1, v3, Lbg/l;->c:Ljava/lang/Class;

    .line 467
    .line 468
    if-eqz p0, :cond_15

    .line 469
    .line 470
    invoke-interface {p0}, Lbg/m;->b()Ljava/lang/Class;

    .line 471
    .line 472
    .line 473
    move-result-object v0

    .line 474
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 475
    .line 476
    .line 477
    move-result v0

    .line 478
    if-eqz v0, :cond_14

    .line 479
    .line 480
    invoke-interface {p0, v3}, Lbg/m;->a(Lbg/l;)Ljava/lang/Object;

    .line 481
    .line 482
    .line 483
    move-result-object p0

    .line 484
    return-object p0

    .line 485
    :cond_14
    new-instance v0, Ljava/security/GeneralSecurityException;

    .line 486
    .line 487
    new-instance v1, Ljava/lang/StringBuilder;

    .line 488
    .line 489
    const-string v2, "Wrong input primitive class, expected "

    .line 490
    .line 491
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 492
    .line 493
    .line 494
    invoke-interface {p0}, Lbg/m;->b()Ljava/lang/Class;

    .line 495
    .line 496
    .line 497
    move-result-object p0

    .line 498
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 499
    .line 500
    .line 501
    const-string p0, ", got "

    .line 502
    .line 503
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 504
    .line 505
    .line 506
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 507
    .line 508
    .line 509
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    move-result-object p0

    .line 513
    invoke-direct {v0, p0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 514
    .line 515
    .line 516
    throw v0

    .line 517
    :cond_15
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 518
    .line 519
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    move-result-object p1

    .line 523
    invoke-virtual {v2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 524
    .line 525
    .line 526
    move-result-object p1

    .line 527
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 528
    .line 529
    .line 530
    throw p0

    .line 531
    :cond_16
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 532
    .line 533
    const-string p1, "keyset must contain at least one ENABLED key"

    .line 534
    .line 535
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 536
    .line 537
    .line 538
    throw p0

    .line 539
    :cond_17
    new-instance p0, Ljava/security/GeneralSecurityException;

    .line 540
    .line 541
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 542
    .line 543
    .line 544
    move-result-object p1

    .line 545
    invoke-virtual {v2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 546
    .line 547
    .line 548
    move-result-object p1

    .line 549
    invoke-direct {p0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 550
    .line 551
    .line 552
    throw p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lbg/g;->a:Lig/C;

    .line 2
    .line 3
    invoke-static {p0}, Lbg/q;->a(Lig/C;)Lig/D;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/w;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
