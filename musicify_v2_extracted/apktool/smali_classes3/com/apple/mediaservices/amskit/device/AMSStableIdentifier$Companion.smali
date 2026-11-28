.class public final Lcom/apple/mediaservices/amskit/device/AMSStableIdentifier$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/device/AMSStableIdentifier;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0008\u0010\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00062\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u000c\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R3\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060\u000c0\u00118FX\u0086\u0084\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010\u0013\u0012\u0004\u0008\u0016\u0010\u0003\u001a\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00068\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u00068\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u0019R\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010\u0019R\u0014\u0010 \u001a\u00020\u00068\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008 \u0010\u0019\u00a8\u0006!"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/device/AMSStableIdentifier$Companion;",
        "",
        "<init>",
        "()V",
        "Landroid/content/pm/Signature;",
        "signature",
        "",
        "getSignatureHash",
        "(Landroid/content/pm/Signature;)Ljava/lang/String;",
        "Landroid/content/Context;",
        "context",
        "packageName",
        "",
        "expectedHashes",
        "",
        "verifyPackageSignature",
        "(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)Z",
        "",
        "KNOWN_APPLE_APPS$delegate",
        "Lai/k;",
        "getKNOWN_APPLE_APPS",
        "()Ljava/util/Map;",
        "getKNOWN_APPLE_APPS$annotations",
        "KNOWN_APPLE_APPS",
        "TAG",
        "Ljava/lang/String;",
        "PREFS_NAME",
        "KEY_STABLE_ID",
        "COLUMN_IDENTIFIER",
        "COLUMN_ERROR",
        "DEBUG_CERT",
        "BNI_DEBUG_CERT",
        "BNI_RELEASE_CERT",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/device/AMSStableIdentifier$Companion;-><init>()V

    return-void
.end method

.method public static synthetic getKNOWN_APPLE_APPS$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private final getSignatureHash(Landroid/content/pm/Signature;)Ljava/lang/String;
    .locals 22

    .line 1
    sget-object v0, LGj/e;->d:LGj/e;

    .line 2
    .line 3
    iget-boolean v0, v0, LGj/e;->a:Z

    .line 4
    .line 5
    sget-object v0, LGj/e$a;->i:LGj/e$a;

    .line 6
    .line 7
    iget v2, v0, LGj/e$a;->a:I

    .line 8
    .line 9
    new-instance v8, LGj/e;

    .line 10
    .line 11
    new-instance v1, LGj/e$a;

    .line 12
    .line 13
    const/4 v3, 0x1

    .line 14
    const-string v4, ":"

    .line 15
    .line 16
    iget-object v5, v0, LGj/e$a;->d:Ljava/lang/String;

    .line 17
    .line 18
    iget-object v6, v0, LGj/e$a;->e:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v7, v0, LGj/e$a;->f:Ljava/lang/String;

    .line 21
    .line 22
    invoke-direct/range {v1 .. v7}, LGj/e$a;-><init>(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    sget-object v0, LGj/e$b;->b:LGj/e$b;

    .line 26
    .line 27
    invoke-direct {v8, v3, v1, v0}, LGj/e;-><init>(ZLGj/e$a;LGj/e$b;)V

    .line 28
    .line 29
    .line 30
    const-string v0, "SHA-256"

    .line 31
    .line 32
    invoke-static {v0}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual/range {p1 .. p1}, Landroid/content/pm/Signature;->toByteArray()[B

    .line 37
    .line 38
    .line 39
    move-result-object v8

    .line 40
    invoke-virtual {v0, v8}, Ljava/security/MessageDigest;->update([B)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/security/MessageDigest;->digest()[B

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    sget-object v8, LGj/d;->a:[I

    .line 51
    .line 52
    array-length v8, v0

    .line 53
    array-length v9, v0

    .line 54
    const/4 v10, 0x0

    .line 55
    invoke-static {v10, v8, v9}, Lbi/c$a;->a(III)V

    .line 56
    .line 57
    .line 58
    if-nez v8, :cond_0

    .line 59
    .line 60
    const-string v0, ""

    .line 61
    .line 62
    return-object v0

    .line 63
    :cond_0
    sget-object v9, LGj/d;->b:[I

    .line 64
    .line 65
    iget-boolean v11, v1, LGj/e$a;->g:Z

    .line 66
    .line 67
    const-wide/16 v12, 0x2

    .line 68
    .line 69
    const-string v14, "Failed requirement."

    .line 70
    .line 71
    if-eqz v11, :cond_8

    .line 72
    .line 73
    iget-boolean v1, v1, LGj/e$a;->h:Z

    .line 74
    .line 75
    if-eqz v1, :cond_5

    .line 76
    .line 77
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-gt v1, v3, :cond_4

    .line 82
    .line 83
    if-nez v1, :cond_2

    .line 84
    .line 85
    int-to-long v1, v8

    .line 86
    mul-long/2addr v1, v12

    .line 87
    invoke-static {v1, v2}, LGj/d;->a(J)I

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    new-array v1, v1, [C

    .line 92
    .line 93
    move v2, v10

    .line 94
    :goto_0
    if-ge v10, v8, :cond_1

    .line 95
    .line 96
    invoke-static {v0, v10, v9, v1, v2}, LGj/d;->c([BI[I[CI)I

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    add-int/lit8 v10, v10, 0x1

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_1
    new-instance v0, Ljava/lang/String;

    .line 104
    .line 105
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>([C)V

    .line 106
    .line 107
    .line 108
    return-object v0

    .line 109
    :cond_2
    const-wide/16 v1, 0x3

    .line 110
    .line 111
    int-to-long v6, v8

    .line 112
    mul-long/2addr v6, v1

    .line 113
    const-wide/16 v1, 0x1

    .line 114
    .line 115
    sub-long/2addr v6, v1

    .line 116
    invoke-static {v6, v7}, LGj/d;->a(J)I

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    new-array v1, v1, [C

    .line 121
    .line 122
    invoke-virtual {v5, v10}, Ljava/lang/String;->charAt(I)C

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    invoke-static {v0, v10, v9, v1, v10}, LGj/d;->c([BI[I[CI)I

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    :goto_1
    if-ge v3, v8, :cond_3

    .line 131
    .line 132
    add-int/lit8 v5, v4, 0x1

    .line 133
    .line 134
    aput-char v2, v1, v4

    .line 135
    .line 136
    invoke-static {v0, v3, v9, v1, v5}, LGj/d;->c([BI[I[CI)I

    .line 137
    .line 138
    .line 139
    move-result v4

    .line 140
    add-int/lit8 v3, v3, 0x1

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_3
    new-instance v0, Ljava/lang/String;

    .line 144
    .line 145
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>([C)V

    .line 146
    .line 147
    .line 148
    return-object v0

    .line 149
    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 150
    .line 151
    invoke-direct {v0, v14}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    throw v0

    .line 155
    :cond_5
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 156
    .line 157
    .line 158
    move-result v1

    .line 159
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 160
    .line 161
    .line 162
    move-result v2

    .line 163
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 164
    .line 165
    .line 166
    move-result v4

    .line 167
    if-lez v8, :cond_7

    .line 168
    .line 169
    int-to-long v14, v2

    .line 170
    add-long/2addr v14, v12

    .line 171
    int-to-long v11, v4

    .line 172
    add-long/2addr v14, v11

    .line 173
    int-to-long v1, v1

    .line 174
    add-long/2addr v14, v1

    .line 175
    int-to-long v11, v8

    .line 176
    mul-long/2addr v11, v14

    .line 177
    sub-long/2addr v11, v1

    .line 178
    invoke-static {v11, v12}, LGj/d;->a(J)I

    .line 179
    .line 180
    .line 181
    move-result v1

    .line 182
    new-array v1, v1, [C

    .line 183
    .line 184
    invoke-static {v6, v1, v10}, LGj/d;->f(Ljava/lang/String;[CI)I

    .line 185
    .line 186
    .line 187
    move-result v2

    .line 188
    invoke-static {v0, v10, v9, v1, v2}, LGj/d;->c([BI[I[CI)I

    .line 189
    .line 190
    .line 191
    move-result v2

    .line 192
    invoke-static {v7, v1, v2}, LGj/d;->f(Ljava/lang/String;[CI)I

    .line 193
    .line 194
    .line 195
    move-result v2

    .line 196
    :goto_2
    if-ge v3, v8, :cond_6

    .line 197
    .line 198
    invoke-static {v5, v1, v2}, LGj/d;->f(Ljava/lang/String;[CI)I

    .line 199
    .line 200
    .line 201
    move-result v2

    .line 202
    invoke-static {v6, v1, v2}, LGj/d;->f(Ljava/lang/String;[CI)I

    .line 203
    .line 204
    .line 205
    move-result v2

    .line 206
    invoke-static {v0, v3, v9, v1, v2}, LGj/d;->c([BI[I[CI)I

    .line 207
    .line 208
    .line 209
    move-result v2

    .line 210
    invoke-static {v7, v1, v2}, LGj/d;->f(Ljava/lang/String;[CI)I

    .line 211
    .line 212
    .line 213
    move-result v2

    .line 214
    add-int/lit8 v3, v3, 0x1

    .line 215
    .line 216
    goto :goto_2

    .line 217
    :cond_6
    new-instance v0, Ljava/lang/String;

    .line 218
    .line 219
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>([C)V

    .line 220
    .line 221
    .line 222
    return-object v0

    .line 223
    :cond_7
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 224
    .line 225
    invoke-direct {v0, v14}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    throw v0

    .line 229
    :cond_8
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 230
    .line 231
    .line 232
    move-result v1

    .line 233
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 234
    .line 235
    .line 236
    move-result v11

    .line 237
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 238
    .line 239
    .line 240
    move-result v15

    .line 241
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 242
    .line 243
    .line 244
    move-result v10

    .line 245
    if-lez v8, :cond_f

    .line 246
    .line 247
    add-int/lit8 v14, v8, -0x1

    .line 248
    .line 249
    move-wide/from16 v16, v12

    .line 250
    .line 251
    div-int v12, v14, v2

    .line 252
    .line 253
    add-int/lit8 v13, v2, -0x1

    .line 254
    .line 255
    div-int/2addr v13, v3

    .line 256
    rem-int v18, v8, v2

    .line 257
    .line 258
    if-nez v18, :cond_9

    .line 259
    .line 260
    move/from16 v18, v2

    .line 261
    .line 262
    :cond_9
    add-int/lit8 v18, v18, -0x1

    .line 263
    .line 264
    div-int/lit8 v18, v18, 0x1

    .line 265
    .line 266
    mul-int/2addr v13, v12

    .line 267
    add-int v13, v13, v18

    .line 268
    .line 269
    sub-int/2addr v14, v12

    .line 270
    sub-int/2addr v14, v13

    .line 271
    move-object/from16 v18, v4

    .line 272
    .line 273
    int-to-long v3, v12

    .line 274
    int-to-long v12, v13

    .line 275
    move-wide/from16 v20, v3

    .line 276
    .line 277
    int-to-long v3, v1

    .line 278
    mul-long/2addr v12, v3

    .line 279
    add-long v12, v12, v20

    .line 280
    .line 281
    int-to-long v3, v14

    .line 282
    move-wide/from16 v20, v3

    .line 283
    .line 284
    int-to-long v3, v11

    .line 285
    mul-long v3, v3, v20

    .line 286
    .line 287
    add-long/2addr v3, v12

    .line 288
    int-to-long v11, v8

    .line 289
    int-to-long v13, v15

    .line 290
    add-long v13, v13, v16

    .line 291
    .line 292
    move-wide v15, v3

    .line 293
    int-to-long v3, v10

    .line 294
    add-long/2addr v13, v3

    .line 295
    mul-long/2addr v13, v11

    .line 296
    add-long/2addr v13, v15

    .line 297
    invoke-static {v13, v14}, LGj/d;->a(J)I

    .line 298
    .line 299
    .line 300
    move-result v1

    .line 301
    new-array v3, v1, [C

    .line 302
    .line 303
    const/4 v4, 0x0

    .line 304
    const/4 v10, 0x0

    .line 305
    const/4 v11, 0x0

    .line 306
    const/4 v12, 0x0

    .line 307
    :goto_3
    if-ge v4, v8, :cond_d

    .line 308
    .line 309
    if-ne v11, v2, :cond_a

    .line 310
    .line 311
    add-int/lit8 v11, v10, 0x1

    .line 312
    .line 313
    const/16 v12, 0xa

    .line 314
    .line 315
    aput-char v12, v3, v10

    .line 316
    .line 317
    move v10, v11

    .line 318
    move-object/from16 v13, v18

    .line 319
    .line 320
    const/4 v11, 0x0

    .line 321
    :goto_4
    const/4 v12, 0x0

    .line 322
    goto :goto_5

    .line 323
    :cond_a
    const/4 v13, 0x1

    .line 324
    if-ne v12, v13, :cond_b

    .line 325
    .line 326
    move-object/from16 v13, v18

    .line 327
    .line 328
    invoke-static {v13, v3, v10}, LGj/d;->f(Ljava/lang/String;[CI)I

    .line 329
    .line 330
    .line 331
    move-result v10

    .line 332
    goto :goto_4

    .line 333
    :cond_b
    move-object/from16 v13, v18

    .line 334
    .line 335
    :goto_5
    if-eqz v12, :cond_c

    .line 336
    .line 337
    invoke-static {v5, v3, v10}, LGj/d;->f(Ljava/lang/String;[CI)I

    .line 338
    .line 339
    .line 340
    move-result v10

    .line 341
    :cond_c
    invoke-static {v6, v3, v10}, LGj/d;->f(Ljava/lang/String;[CI)I

    .line 342
    .line 343
    .line 344
    move-result v10

    .line 345
    invoke-static {v0, v4, v9, v3, v10}, LGj/d;->c([BI[I[CI)I

    .line 346
    .line 347
    .line 348
    move-result v10

    .line 349
    invoke-static {v7, v3, v10}, LGj/d;->f(Ljava/lang/String;[CI)I

    .line 350
    .line 351
    .line 352
    move-result v10

    .line 353
    add-int/lit8 v12, v12, 0x1

    .line 354
    .line 355
    const/16 v19, 0x1

    .line 356
    .line 357
    add-int/lit8 v11, v11, 0x1

    .line 358
    .line 359
    add-int/lit8 v4, v4, 0x1

    .line 360
    .line 361
    move-object/from16 v18, v13

    .line 362
    .line 363
    goto :goto_3

    .line 364
    :cond_d
    if-ne v10, v1, :cond_e

    .line 365
    .line 366
    new-instance v0, Ljava/lang/String;

    .line 367
    .line 368
    invoke-direct {v0, v3}, Ljava/lang/String;-><init>([C)V

    .line 369
    .line 370
    .line 371
    return-object v0

    .line 372
    :cond_e
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 373
    .line 374
    const-string v1, "Check failed."

    .line 375
    .line 376
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 377
    .line 378
    .line 379
    throw v0

    .line 380
    :cond_f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 381
    .line 382
    invoke-direct {v0, v14}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 383
    .line 384
    .line 385
    throw v0
.end method


# virtual methods
.method public final getKNOWN_APPLE_APPS()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/device/AMSStableIdentifier;->access$getKNOWN_APPLE_APPS$delegate$cp()Lai/k;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/util/Map;

    .line 10
    .line 11
    return-object p0
.end method

.method public final verifyPackageSignature(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "packageName"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "expectedHashes"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const/high16 v0, 0x8000000

    .line 21
    .line 22
    invoke-virtual {p1, p2, v0}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object p1, p1, Landroid/content/pm/PackageInfo;->signingInfo:Landroid/content/pm/SigningInfo;

    .line 27
    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/content/pm/SigningInfo;->hasMultipleSigners()Z

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    if-eqz p2, :cond_0

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/content/pm/SigningInfo;->getApkContentsSigners()[Landroid/content/pm/Signature;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {p1}, Landroid/content/pm/SigningInfo;->getSigningCertificateHistory()[Landroid/content/pm/Signature;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/4 p1, 0x0

    .line 47
    :goto_0
    if-eqz p1, :cond_4

    .line 48
    .line 49
    array-length p2, p1

    .line 50
    if-nez p2, :cond_2

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    invoke-static {p1}, LD1/c;->s([Ljava/lang/Object;)Lkotlin/jvm/internal/b;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    :cond_3
    invoke-virtual {p1}, Lkotlin/jvm/internal/b;->hasNext()Z

    .line 58
    .line 59
    .line 60
    move-result p2

    .line 61
    if-eqz p2, :cond_4

    .line 62
    .line 63
    invoke-virtual {p1}, Lkotlin/jvm/internal/b;->next()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    check-cast p2, Landroid/content/pm/Signature;

    .line 68
    .line 69
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    invoke-direct {p0, p2}, Lcom/apple/mediaservices/amskit/device/AMSStableIdentifier$Companion;->getSignatureHash(Landroid/content/pm/Signature;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    invoke-interface {p3, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result p2
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 80
    if-eqz p2, :cond_3

    .line 81
    .line 82
    const/4 p0, 0x1

    .line 83
    return p0

    .line 84
    :catch_0
    :cond_4
    :goto_1
    const/4 p0, 0x0

    .line 85
    return p0
.end method
