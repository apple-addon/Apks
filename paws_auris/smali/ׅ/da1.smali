.class public final Lׅ/da1;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final A:Lׅ/da1;

.field public static final B:Lokio/ByteString;

.field public static final А:Ljava/util/List;


# instance fields
.field public final В:Lׅ/l10;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget-object v0, Lokio/ByteString;->Companion:Lokio/ByteString$Companion;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    new-array v1, v1, [B

    .line 5
    .line 6
    const/16 v2, 0x2a

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-byte v2, v1, v3

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lokio/ByteString$Companion;->of([B)Lokio/ByteString;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lׅ/da1;->B:Lokio/ByteString;

    .line 16
    .line 17
    const-string v0, "*"

    .line 18
    .line 19
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, Lׅ/da1;->А:Ljava/util/List;

    .line 24
    .line 25
    new-instance v0, Lׅ/da1;

    .line 26
    .line 27
    new-instance v1, Lׅ/l10;

    .line 28
    .line 29
    const/4 v2, 0x2

    .line 30
    invoke-direct {v1, v2}, Lׅ/l10;-><init>(I)V

    .line 31
    .line 32
    .line 33
    invoke-direct {v0, v1}, Lׅ/da1;-><init>(Lׅ/l10;)V

    .line 34
    .line 35
    .line 36
    sput-object v0, Lׅ/da1;->A:Lׅ/da1;

    .line 37
    .line 38
    return-void
.end method

.method public constructor <init>(Lׅ/l10;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/da1;->В:Lׅ/l10;

    .line 5
    .line 6
    return-void
.end method

.method public static B(Ljava/lang/String;)Ljava/util/List;
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    new-array v1, v0, [C

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    const/16 v3, 0x2e

    .line 6
    .line 7
    aput-char v3, v1, v2

    .line 8
    .line 9
    invoke-static {p0, v1}, Lkotlin/text/StringsKt;->g(Ljava/lang/String;[C)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->p(Ljava/util/List;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string v3, ""

    .line 18
    .line 19
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    sub-int/2addr v1, v0

    .line 30
    if-gez v1, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move v2, v1

    .line 34
    :goto_0
    invoke-static {v2, p0}, Lkotlin/collections/CollectionsKt;->b(ILjava/util/List;)Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    :cond_1
    return-object p0
.end method


# virtual methods
.method public final В(Ljava/lang/String;)Ljava/lang/String;
    .locals 13

    .line 1
    const-string v0, "domain"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Ljava/net/IDN;->toUnicode(Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, Lׅ/da1;->B(Ljava/lang/String;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lׅ/da1;->В:Lׅ/l10;

    .line 18
    .line 19
    iget-object v2, v1, Lׅ/l10;->В:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v2, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    const/4 v4, 0x1

    .line 28
    const/4 v5, 0x0

    .line 29
    if-nez v3, :cond_1

    .line 30
    .line 31
    invoke-virtual {v2, v5, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    :goto_0
    :try_start_0
    invoke-virtual {v1}, Lׅ/l10;->x()V
    :try_end_0
    .catch Ljava/io/InterruptedIOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    .line 40
    .line 41
    if-eqz v2, :cond_2

    .line 42
    .line 43
    :goto_1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v2}, Ljava/lang/Thread;->interrupt()V

    .line 48
    .line 49
    .line 50
    goto :goto_3

    .line 51
    :catchall_0
    move-exception p1

    .line 52
    goto :goto_2

    .line 53
    :catch_0
    move-exception v3

    .line 54
    :try_start_1
    iput-object v3, v1, Lׅ/l10;->х:Ljava/lang/Object;

    .line 55
    .line 56
    if-eqz v2, :cond_2

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :catch_1
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 60
    .line 61
    .line 62
    const/4 v2, 0x1

    .line 63
    goto :goto_0

    .line 64
    :goto_2
    if-eqz v2, :cond_0

    .line 65
    .line 66
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 71
    .line 72
    .line 73
    :cond_0
    throw p1

    .line 74
    :cond_1
    :try_start_2
    iget-object v2, v1, Lׅ/l10;->B:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v2, Ljava/util/concurrent/CountDownLatch;

    .line 77
    .line 78
    invoke-virtual {v2}, Ljava/util/concurrent/CountDownLatch;->await()V
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_2

    .line 79
    .line 80
    .line 81
    goto :goto_3

    .line 82
    :catch_2
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v2}, Ljava/lang/Thread;->interrupt()V

    .line 87
    .line 88
    .line 89
    :cond_2
    :goto_3
    iget-object v2, v1, Lׅ/l10;->А:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v2, Lokio/ByteString;

    .line 92
    .line 93
    if-eqz v2, :cond_19

    .line 94
    .line 95
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    new-array v3, v2, [Lokio/ByteString;

    .line 100
    .line 101
    const/4 v6, 0x0

    .line 102
    :goto_4
    if-ge v6, v2, :cond_3

    .line 103
    .line 104
    sget-object v7, Lokio/ByteString;->Companion:Lokio/ByteString$Companion;

    .line 105
    .line 106
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v8

    .line 110
    check-cast v8, Ljava/lang/String;

    .line 111
    .line 112
    invoke-virtual {v7, v8}, Lokio/ByteString$Companion;->encodeUtf8(Ljava/lang/String;)Lokio/ByteString;

    .line 113
    .line 114
    .line 115
    move-result-object v7

    .line 116
    aput-object v7, v3, v6

    .line 117
    .line 118
    add-int/lit8 v6, v6, 0x1

    .line 119
    .line 120
    goto :goto_4

    .line 121
    :cond_3
    const/4 v6, 0x0

    .line 122
    :goto_5
    const-string v7, "bytes"

    .line 123
    .line 124
    const/4 v8, 0x0

    .line 125
    if-ge v6, v2, :cond_6

    .line 126
    .line 127
    iget-object v9, v1, Lׅ/l10;->А:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast v9, Lokio/ByteString;

    .line 130
    .line 131
    if-eqz v9, :cond_5

    .line 132
    .line 133
    invoke-static {v9, v3, v6}, Lׅ/xy;->B(Lokio/ByteString;[Lokio/ByteString;I)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v9

    .line 137
    if-eqz v9, :cond_4

    .line 138
    .line 139
    goto :goto_6

    .line 140
    :cond_4
    add-int/lit8 v6, v6, 0x1

    .line 141
    .line 142
    goto :goto_5

    .line 143
    :cond_5
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    throw v8

    .line 147
    :cond_6
    move-object v9, v8

    .line 148
    :goto_6
    if-le v2, v4, :cond_9

    .line 149
    .line 150
    invoke-virtual {v3}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v6

    .line 154
    check-cast v6, [Lokio/ByteString;

    .line 155
    .line 156
    array-length v10, v6

    .line 157
    sub-int/2addr v10, v4

    .line 158
    const/4 v11, 0x0

    .line 159
    :goto_7
    if-ge v11, v10, :cond_9

    .line 160
    .line 161
    sget-object v12, Lׅ/da1;->B:Lokio/ByteString;

    .line 162
    .line 163
    aput-object v12, v6, v11

    .line 164
    .line 165
    iget-object v12, v1, Lׅ/l10;->А:Ljava/lang/Object;

    .line 166
    .line 167
    check-cast v12, Lokio/ByteString;

    .line 168
    .line 169
    if-eqz v12, :cond_8

    .line 170
    .line 171
    invoke-static {v12, v6, v11}, Lׅ/xy;->B(Lokio/ByteString;[Lokio/ByteString;I)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v12

    .line 175
    if-eqz v12, :cond_7

    .line 176
    .line 177
    goto :goto_8

    .line 178
    :cond_7
    add-int/lit8 v11, v11, 0x1

    .line 179
    .line 180
    goto :goto_7

    .line 181
    :cond_8
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    throw v8

    .line 185
    :cond_9
    move-object v12, v8

    .line 186
    :goto_8
    if-eqz v12, :cond_c

    .line 187
    .line 188
    sub-int/2addr v2, v4

    .line 189
    const/4 v6, 0x0

    .line 190
    :goto_9
    if-ge v6, v2, :cond_c

    .line 191
    .line 192
    iget-object v7, v1, Lׅ/l10;->A:Ljava/lang/Object;

    .line 193
    .line 194
    check-cast v7, Lokio/ByteString;

    .line 195
    .line 196
    if-eqz v7, :cond_b

    .line 197
    .line 198
    invoke-static {v7, v3, v6}, Lׅ/xy;->B(Lokio/ByteString;[Lokio/ByteString;I)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v7

    .line 202
    if-eqz v7, :cond_a

    .line 203
    .line 204
    goto :goto_a

    .line 205
    :cond_a
    add-int/lit8 v6, v6, 0x1

    .line 206
    .line 207
    goto :goto_9

    .line 208
    :cond_b
    const-string p1, "exceptionBytes"

    .line 209
    .line 210
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    throw v8

    .line 214
    :cond_c
    move-object v7, v8

    .line 215
    :goto_a
    const/16 v1, 0x2e

    .line 216
    .line 217
    if-eqz v7, :cond_d

    .line 218
    .line 219
    const-string v2, "!"

    .line 220
    .line 221
    invoke-virtual {v2, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    new-array v3, v4, [C

    .line 226
    .line 227
    aput-char v1, v3, v5

    .line 228
    .line 229
    invoke-static {v2, v3}, Lkotlin/text/StringsKt;->g(Ljava/lang/String;[C)Ljava/util/List;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    goto :goto_c

    .line 234
    :cond_d
    if-nez v9, :cond_e

    .line 235
    .line 236
    if-nez v12, :cond_e

    .line 237
    .line 238
    sget-object v1, Lׅ/da1;->А:Ljava/util/List;

    .line 239
    .line 240
    goto :goto_c

    .line 241
    :cond_e
    sget-object v2, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 242
    .line 243
    if-eqz v9, :cond_f

    .line 244
    .line 245
    new-array v3, v4, [C

    .line 246
    .line 247
    aput-char v1, v3, v5

    .line 248
    .line 249
    invoke-static {v9, v3}, Lkotlin/text/StringsKt;->g(Ljava/lang/String;[C)Ljava/util/List;

    .line 250
    .line 251
    .line 252
    move-result-object v3

    .line 253
    if-nez v3, :cond_10

    .line 254
    .line 255
    :cond_f
    move-object v3, v2

    .line 256
    :cond_10
    if-eqz v12, :cond_12

    .line 257
    .line 258
    new-array v6, v4, [C

    .line 259
    .line 260
    aput-char v1, v6, v5

    .line 261
    .line 262
    invoke-static {v12, v6}, Lkotlin/text/StringsKt;->g(Ljava/lang/String;[C)Ljava/util/List;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    if-nez v1, :cond_11

    .line 267
    .line 268
    goto :goto_b

    .line 269
    :cond_11
    move-object v2, v1

    .line 270
    :cond_12
    :goto_b
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 271
    .line 272
    .line 273
    move-result v1

    .line 274
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 275
    .line 276
    .line 277
    move-result v6

    .line 278
    if-le v1, v6, :cond_13

    .line 279
    .line 280
    move-object v1, v3

    .line 281
    goto :goto_c

    .line 282
    :cond_13
    move-object v1, v2

    .line 283
    :goto_c
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 284
    .line 285
    .line 286
    move-result v2

    .line 287
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 288
    .line 289
    .line 290
    move-result v3

    .line 291
    const/16 v6, 0x21

    .line 292
    .line 293
    if-ne v2, v3, :cond_14

    .line 294
    .line 295
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    check-cast v2, Ljava/lang/String;

    .line 300
    .line 301
    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    .line 302
    .line 303
    .line 304
    move-result v2

    .line 305
    if-eq v2, v6, :cond_14

    .line 306
    .line 307
    return-object v8

    .line 308
    :cond_14
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v2

    .line 312
    check-cast v2, Ljava/lang/String;

    .line 313
    .line 314
    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    .line 315
    .line 316
    .line 317
    move-result v2

    .line 318
    if-ne v2, v6, :cond_15

    .line 319
    .line 320
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 321
    .line 322
    .line 323
    move-result v0

    .line 324
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 325
    .line 326
    .line 327
    move-result v1

    .line 328
    :goto_d
    sub-int/2addr v0, v1

    .line 329
    goto :goto_e

    .line 330
    :cond_15
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 331
    .line 332
    .line 333
    move-result v0

    .line 334
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 335
    .line 336
    .line 337
    move-result v1

    .line 338
    add-int/2addr v1, v4

    .line 339
    goto :goto_d

    .line 340
    :goto_e
    invoke-static {p1}, Lׅ/da1;->B(Ljava/lang/String;)Ljava/util/List;

    .line 341
    .line 342
    .line 343
    move-result-object p1

    .line 344
    new-instance v1, Lkotlin/collections/CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;

    .line 345
    .line 346
    invoke-direct {v1, p1}, Lkotlin/collections/CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;-><init>(Ljava/lang/Iterable;)V

    .line 347
    .line 348
    .line 349
    if-ltz v0, :cond_18

    .line 350
    .line 351
    if-nez v0, :cond_16

    .line 352
    .line 353
    goto :goto_f

    .line 354
    :cond_16
    instance-of p1, v1, Lkotlin/sequences/DropTakeSequence;

    .line 355
    .line 356
    if-eqz p1, :cond_17

    .line 357
    .line 358
    check-cast v1, Lkotlin/sequences/DropTakeSequence;

    .line 359
    .line 360
    invoke-interface {v1, v0}, Lkotlin/sequences/DropTakeSequence;->drop(I)Lkotlin/sequences/Sequence;

    .line 361
    .line 362
    .line 363
    move-result-object v1

    .line 364
    goto :goto_f

    .line 365
    :cond_17
    new-instance p1, Lkotlin/sequences/DropSequence;

    .line 366
    .line 367
    invoke-direct {p1, v1, v0}, Lkotlin/sequences/DropSequence;-><init>(Lkotlin/sequences/Sequence;I)V

    .line 368
    .line 369
    .line 370
    move-object v1, p1

    .line 371
    :goto_f
    const-string p1, "."

    .line 372
    .line 373
    invoke-static {v1, p1}, Lkotlin/sequences/SequencesKt;->B(Lkotlin/sequences/Sequence;Ljava/lang/String;)Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object p1

    .line 377
    return-object p1

    .line 378
    :cond_18
    const-string p1, "Requested element count "

    .line 379
    .line 380
    const-string v1, " is less than zero."

    .line 381
    .line 382
    invoke-static {v0, p1, v1}, Lׅ/fw1;->х(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object p1

    .line 386
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 387
    .line 388
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 389
    .line 390
    .line 391
    move-result-object p1

    .line 392
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    throw v0

    .line 396
    :cond_19
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 397
    .line 398
    new-instance v0, Ljava/lang/StringBuilder;

    .line 399
    .line 400
    const-string v2, "Unable to load "

    .line 401
    .line 402
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 403
    .line 404
    .line 405
    iget-object v2, v1, Lׅ/l10;->Х:Ljava/io/Serializable;

    .line 406
    .line 407
    check-cast v2, Ljava/lang/String;

    .line 408
    .line 409
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 410
    .line 411
    .line 412
    const-string v2, " resource."

    .line 413
    .line 414
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 415
    .line 416
    .line 417
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 422
    .line 423
    .line 424
    iget-object v0, v1, Lׅ/l10;->х:Ljava/lang/Object;

    .line 425
    .line 426
    check-cast v0, Ljava/io/IOException;

    .line 427
    .line 428
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 429
    .line 430
    .line 431
    throw p1
.end method
