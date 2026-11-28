.class public final Lcom/apple/android/music/storeapi/stores/migrators/UserProfileStoreMigrator;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0018\u0010\u0008\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\u0008\u0012\u0004\u0012\u00020\n`\u000bH\u0007R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/stores/migrators/UserProfileStoreMigrator;",
        "",
        "<init>",
        "()V",
        "TAG",
        "",
        "kotlin.jvm.PlatformType",
        "Ljava/lang/String;",
        "convert",
        "Ljava/util/ArrayList;",
        "Lcom/apple/android/music/storeapi/model/UserProfile;",
        "Lkotlin/collections/ArrayList;",
        "StoreApi_musicRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final TAG:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "UserProfileStoreMigrator"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/storeapi/stores/migrators/UserProfileStoreMigrator;->TAG:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final convert()Ljava/util/ArrayList;
    .locals 22
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "Range"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/storeapi/model/UserProfile;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Llb/a;->a()LCk/b0;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v1, v1, LCk/b0;->a:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v1, Landroid/content/Context;

    .line 17
    .line 18
    invoke-virtual {v1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    new-instance v2, Ljava/io/File;

    .line 23
    .line 24
    const-string v3, "/mpl_db/accounts.sqlitedb"

    .line 25
    .line 26
    invoke-direct {v2, v1, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_0

    .line 37
    .line 38
    goto/16 :goto_25

    .line 39
    .line 40
    :cond_0
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    const/4 v2, 0x0

    .line 45
    const/4 v3, 0x1

    .line 46
    invoke-static {v1, v2, v3}, Landroid/database/sqlite/SQLiteDatabase;->openDatabase(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase$CursorFactory;I)Landroid/database/sqlite/SQLiteDatabase;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    const-string v4, "SELECT * FROM profile;"

    .line 51
    .line 52
    invoke-virtual {v1, v4, v2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    const-string v4, "rawQuery(...)"

    .line 57
    .line 58
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-interface {v1}, Landroid/database/Cursor;->getCount()I

    .line 62
    .line 63
    .line 64
    :cond_1
    :goto_0
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-eqz v4, :cond_16

    .line 69
    .line 70
    :try_start_0
    const-string v4, "entityId"

    .line 71
    .line 72
    invoke-interface {v1, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    invoke-interface {v1, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 77
    .line 78
    .line 79
    move-result-wide v4

    .line 80
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 81
    .line 82
    .line 83
    move-result-object v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 84
    goto :goto_1

    .line 85
    :catch_0
    move-object v4, v2

    .line 86
    :goto_1
    if-eqz v4, :cond_1

    .line 87
    .line 88
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 89
    .line 90
    .line 91
    move-result-wide v4

    .line 92
    :try_start_1
    const-string v6, "entityType"

    .line 93
    .line 94
    invoke-interface {v1, v6}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 95
    .line 96
    .line 97
    move-result v6

    .line 98
    invoke-interface {v1, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v6
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 102
    goto :goto_2

    .line 103
    :catch_1
    move-object v6, v2

    .line 104
    :goto_2
    :try_start_2
    const-string v7, "name"

    .line 105
    .line 106
    invoke-interface {v1, v7}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 107
    .line 108
    .line 109
    move-result v7

    .line 110
    invoke-interface {v1, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v7
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 114
    goto :goto_3

    .line 115
    :catch_2
    move-object v7, v2

    .line 116
    :goto_3
    :try_start_3
    const-string v8, "handle"

    .line 117
    .line 118
    invoke-interface {v1, v8}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 119
    .line 120
    .line 121
    move-result v8

    .line 122
    invoke-interface {v1, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v8
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 126
    goto :goto_4

    .line 127
    :catch_3
    move-object v8, v2

    .line 128
    :goto_4
    :try_start_4
    const-string v9, "bio"

    .line 129
    .line 130
    invoke-interface {v1, v9}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 131
    .line 132
    .line 133
    move-result v9

    .line 134
    invoke-interface {v1, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    .line 135
    .line 136
    .line 137
    :catch_4
    :try_start_5
    const-string v9, "profileImage"

    .line 138
    .line 139
    invoke-interface {v1, v9}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 140
    .line 141
    .line 142
    move-result v9

    .line 143
    invoke-interface {v1, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v9
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_5

    .line 147
    goto :goto_5

    .line 148
    :catch_5
    move-object v9, v2

    .line 149
    :goto_5
    :try_start_6
    const-string v10, "backgroundImage"

    .line 150
    .line 151
    invoke-interface {v1, v10}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 152
    .line 153
    .line 154
    move-result v10

    .line 155
    invoke-interface {v1, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v10
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_6

    .line 159
    goto :goto_6

    .line 160
    :catch_6
    move-object v10, v2

    .line 161
    :goto_6
    :try_start_7
    const-string v11, "isVerified"

    .line 162
    .line 163
    invoke-interface {v1, v11}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 164
    .line 165
    .line 166
    move-result v11

    .line 167
    invoke-interface {v1, v11}, Landroid/database/Cursor;->getInt(I)I

    .line 168
    .line 169
    .line 170
    move-result v11

    .line 171
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 172
    .line 173
    .line 174
    move-result-object v11
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_7

    .line 175
    goto :goto_7

    .line 176
    :catch_7
    move-object v11, v2

    .line 177
    :goto_7
    if-eqz v11, :cond_2

    .line 178
    .line 179
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 180
    .line 181
    .line 182
    move-result v11

    .line 183
    goto :goto_8

    .line 184
    :cond_2
    const/4 v11, 0x0

    .line 185
    :goto_8
    :try_start_8
    const-string v13, "isFollowable"

    .line 186
    .line 187
    invoke-interface {v1, v13}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 188
    .line 189
    .line 190
    move-result v13

    .line 191
    invoke-interface {v1, v13}, Landroid/database/Cursor;->getInt(I)I

    .line 192
    .line 193
    .line 194
    move-result v13

    .line 195
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 196
    .line 197
    .line 198
    move-result-object v13
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_8

    .line 199
    goto :goto_9

    .line 200
    :catch_8
    move-object v13, v2

    .line 201
    :goto_9
    if-eqz v13, :cond_3

    .line 202
    .line 203
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 204
    .line 205
    .line 206
    move-result v13

    .line 207
    goto :goto_a

    .line 208
    :cond_3
    const/4 v13, 0x0

    .line 209
    :goto_a
    :try_start_9
    const-string v14, "autoFollowEnable"

    .line 210
    .line 211
    invoke-interface {v1, v14}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 212
    .line 213
    .line 214
    move-result v14

    .line 215
    invoke-interface {v1, v14}, Landroid/database/Cursor;->getInt(I)I

    .line 216
    .line 217
    .line 218
    move-result v14

    .line 219
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 220
    .line 221
    .line 222
    move-result-object v14
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_9

    .line 223
    goto :goto_b

    .line 224
    :catch_9
    move-object v14, v2

    .line 225
    :goto_b
    if-eqz v14, :cond_4

    .line 226
    .line 227
    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    .line 228
    .line 229
    .line 230
    move-result v14

    .line 231
    goto :goto_c

    .line 232
    :cond_4
    const/4 v14, 0x0

    .line 233
    :goto_c
    :try_start_a
    const-string v15, "isPrivate"

    .line 234
    .line 235
    invoke-interface {v1, v15}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 236
    .line 237
    .line 238
    move-result v15

    .line 239
    invoke-interface {v1, v15}, Landroid/database/Cursor;->getInt(I)I

    .line 240
    .line 241
    .line 242
    move-result v15

    .line 243
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 244
    .line 245
    .line 246
    move-result-object v15
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_a

    .line 247
    goto :goto_d

    .line 248
    :catch_a
    move-object v15, v2

    .line 249
    :goto_d
    if-eqz v15, :cond_5

    .line 250
    .line 251
    invoke-virtual {v15}, Ljava/lang/Integer;->intValue()I

    .line 252
    .line 253
    .line 254
    move-result v15

    .line 255
    goto :goto_e

    .line 256
    :cond_5
    const/4 v15, 0x0

    .line 257
    :goto_e
    :try_start_b
    const-string v2, "isOnBoarded"

    .line 258
    .line 259
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 260
    .line 261
    .line 262
    move-result v2

    .line 263
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 264
    .line 265
    .line 266
    move-result v2

    .line 267
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 268
    .line 269
    .line 270
    move-result-object v2
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_b

    .line 271
    goto :goto_f

    .line 272
    :catch_b
    const/4 v2, 0x0

    .line 273
    :goto_f
    if-eqz v2, :cond_6

    .line 274
    .line 275
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 276
    .line 277
    .line 278
    move-result v2

    .line 279
    goto :goto_10

    .line 280
    :cond_6
    const/4 v2, 0x0

    .line 281
    :goto_10
    :try_start_c
    const-string v3, "isDiscoverableByContact"

    .line 282
    .line 283
    invoke-interface {v1, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 284
    .line 285
    .line 286
    move-result v3

    .line 287
    invoke-interface {v1, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 288
    .line 289
    .line 290
    move-result v3

    .line 291
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 292
    .line 293
    .line 294
    move-result-object v3
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_c

    .line 295
    goto :goto_11

    .line 296
    :catch_c
    const/4 v3, 0x0

    .line 297
    :goto_11
    if-eqz v3, :cond_7

    .line 298
    .line 299
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 300
    .line 301
    .line 302
    move-result v3

    .line 303
    goto :goto_12

    .line 304
    :cond_7
    const/4 v3, 0x0

    .line 305
    :goto_12
    :try_start_d
    const-string v12, "socialProfileId"

    .line 306
    .line 307
    invoke-interface {v1, v12}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 308
    .line 309
    .line 310
    move-result v12

    .line 311
    invoke-interface {v1, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v12
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_d

    .line 315
    goto :goto_13

    .line 316
    :catch_d
    const/4 v12, 0x0

    .line 317
    :goto_13
    if-nez v12, :cond_8

    .line 318
    .line 319
    const-string v12, ""

    .line 320
    .line 321
    :cond_8
    move/from16 v16, v2

    .line 322
    .line 323
    :try_start_e
    const-string v2, "isOnboardingBlocked"

    .line 324
    .line 325
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 326
    .line 327
    .line 328
    move-result v2

    .line 329
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 330
    .line 331
    .line 332
    move-result v2

    .line 333
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 334
    .line 335
    .line 336
    move-result-object v2
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_e

    .line 337
    goto :goto_14

    .line 338
    :catch_e
    const/4 v2, 0x0

    .line 339
    :goto_14
    if-eqz v2, :cond_9

    .line 340
    .line 341
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 342
    .line 343
    .line 344
    move-result v2

    .line 345
    move/from16 v17, v2

    .line 346
    .line 347
    goto :goto_15

    .line 348
    :cond_9
    const/16 v17, 0x0

    .line 349
    .line 350
    :goto_15
    :try_start_f
    const-string v2, "isContactsCheckAllowed"

    .line 351
    .line 352
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 353
    .line 354
    .line 355
    move-result v2

    .line 356
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 357
    .line 358
    .line 359
    move-result v2

    .line 360
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 361
    .line 362
    .line 363
    move-result-object v2
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_f

    .line 364
    goto :goto_16

    .line 365
    :catch_f
    const/4 v2, 0x0

    .line 366
    :goto_16
    if-eqz v2, :cond_a

    .line 367
    .line 368
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 369
    .line 370
    .line 371
    move-result v2

    .line 372
    move/from16 v18, v2

    .line 373
    .line 374
    goto :goto_17

    .line 375
    :cond_a
    const/16 v18, 0x0

    .line 376
    .line 377
    :goto_17
    :try_start_10
    const-string v2, "discoverabilityConsentVersion"

    .line 378
    .line 379
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 380
    .line 381
    .line 382
    move-result v2

    .line 383
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 384
    .line 385
    .line 386
    move-result-wide v19

    .line 387
    invoke-static/range {v19 .. v20}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 388
    .line 389
    .line 390
    move-result-object v2
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_10

    .line 391
    goto :goto_18

    .line 392
    :catch_10
    const/4 v2, 0x0

    .line 393
    :goto_18
    if-eqz v2, :cond_b

    .line 394
    .line 395
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 396
    .line 397
    .line 398
    move-result-wide v19

    .line 399
    :goto_19
    move-object/from16 v21, v1

    .line 400
    .line 401
    move-wide/from16 v1, v19

    .line 402
    .line 403
    move/from16 v19, v3

    .line 404
    .line 405
    goto :goto_1a

    .line 406
    :cond_b
    const-wide/16 v19, 0x0

    .line 407
    .line 408
    goto :goto_19

    .line 409
    :goto_1a
    new-instance v3, Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 410
    .line 411
    invoke-direct {v3}, Lcom/apple/android/music/storeapi/model/UserProfile;-><init>()V

    .line 412
    .line 413
    .line 414
    invoke-virtual {v3, v4, v5}, Lcom/apple/android/music/storeapi/model/UserProfile;->setProfileDSID(J)V

    .line 415
    .line 416
    .line 417
    invoke-virtual {v3, v6}, Lcom/apple/android/music/storeapi/model/UserProfile;->setEntityType(Ljava/lang/String;)V

    .line 418
    .line 419
    .line 420
    invoke-virtual {v3, v7}, Lcom/apple/android/music/storeapi/model/UserProfile;->setName(Ljava/lang/String;)V

    .line 421
    .line 422
    .line 423
    invoke-virtual {v3, v8}, Lcom/apple/android/music/storeapi/model/UserProfile;->setHandle(Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    if-eqz v9, :cond_c

    .line 427
    .line 428
    sget-object v4, Lcom/apple/android/music/storeapi/model/UserProfileImage;->Companion:Lcom/apple/android/music/storeapi/model/UserProfileImage$Companion;

    .line 429
    .line 430
    invoke-virtual {v4, v9}, Lcom/apple/android/music/storeapi/model/UserProfileImage$Companion;->from(Ljava/lang/String;)Lcom/apple/android/music/storeapi/model/UserProfileImage;

    .line 431
    .line 432
    .line 433
    move-result-object v4

    .line 434
    goto :goto_1b

    .line 435
    :cond_c
    const/4 v4, 0x0

    .line 436
    :goto_1b
    invoke-virtual {v3, v4}, Lcom/apple/android/music/storeapi/model/UserProfile;->setProfileImage(Lcom/apple/android/music/storeapi/model/UserProfileImage;)V

    .line 437
    .line 438
    .line 439
    if-eqz v10, :cond_d

    .line 440
    .line 441
    sget-object v4, Lcom/apple/android/music/storeapi/model/UserProfileImage;->Companion:Lcom/apple/android/music/storeapi/model/UserProfileImage$Companion;

    .line 442
    .line 443
    invoke-virtual {v4, v10}, Lcom/apple/android/music/storeapi/model/UserProfileImage$Companion;->from(Ljava/lang/String;)Lcom/apple/android/music/storeapi/model/UserProfileImage;

    .line 444
    .line 445
    .line 446
    move-result-object v4

    .line 447
    goto :goto_1c

    .line 448
    :cond_d
    const/4 v4, 0x0

    .line 449
    :goto_1c
    invoke-virtual {v3, v4}, Lcom/apple/android/music/storeapi/model/UserProfile;->setBackgroundImage(Lcom/apple/android/music/storeapi/model/UserProfileImage;)V

    .line 450
    .line 451
    .line 452
    if-eqz v11, :cond_e

    .line 453
    .line 454
    const/4 v4, 0x1

    .line 455
    goto :goto_1d

    .line 456
    :cond_e
    const/4 v4, 0x0

    .line 457
    :goto_1d
    invoke-virtual {v3, v4}, Lcom/apple/android/music/storeapi/model/UserProfile;->setVerified(Z)V

    .line 458
    .line 459
    .line 460
    if-eqz v13, :cond_f

    .line 461
    .line 462
    const/4 v4, 0x1

    .line 463
    goto :goto_1e

    .line 464
    :cond_f
    const/4 v4, 0x0

    .line 465
    :goto_1e
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 466
    .line 467
    .line 468
    move-result-object v4

    .line 469
    invoke-virtual {v3, v4}, Lcom/apple/android/music/storeapi/model/UserProfile;->setFollowable(Ljava/lang/Boolean;)V

    .line 470
    .line 471
    .line 472
    if-eqz v14, :cond_10

    .line 473
    .line 474
    const/4 v4, 0x1

    .line 475
    goto :goto_1f

    .line 476
    :cond_10
    const/4 v4, 0x0

    .line 477
    :goto_1f
    invoke-virtual {v3, v4}, Lcom/apple/android/music/storeapi/model/UserProfile;->setAutoFollowEnabled(Z)V

    .line 478
    .line 479
    .line 480
    if-eqz v15, :cond_11

    .line 481
    .line 482
    const/4 v4, 0x1

    .line 483
    goto :goto_20

    .line 484
    :cond_11
    const/4 v4, 0x0

    .line 485
    :goto_20
    invoke-virtual {v3, v4}, Lcom/apple/android/music/storeapi/model/UserProfile;->setPrivate(Z)V

    .line 486
    .line 487
    .line 488
    if-eqz v16, :cond_12

    .line 489
    .line 490
    const/4 v4, 0x1

    .line 491
    goto :goto_21

    .line 492
    :cond_12
    const/4 v4, 0x0

    .line 493
    :goto_21
    invoke-virtual {v3, v4}, Lcom/apple/android/music/storeapi/model/UserProfile;->setOnBoarded(Z)V

    .line 494
    .line 495
    .line 496
    if-eqz v19, :cond_13

    .line 497
    .line 498
    const/4 v4, 0x1

    .line 499
    goto :goto_22

    .line 500
    :cond_13
    const/4 v4, 0x0

    .line 501
    :goto_22
    invoke-virtual {v3, v4}, Lcom/apple/android/music/storeapi/model/UserProfile;->setDiscoverableByContact(Z)V

    .line 502
    .line 503
    .line 504
    invoke-virtual {v3, v12}, Lcom/apple/android/music/storeapi/model/UserProfile;->setSocialProfileId(Ljava/lang/String;)V

    .line 505
    .line 506
    .line 507
    if-eqz v17, :cond_14

    .line 508
    .line 509
    const/4 v4, 0x1

    .line 510
    goto :goto_23

    .line 511
    :cond_14
    const/4 v4, 0x0

    .line 512
    :goto_23
    invoke-virtual {v3, v4}, Lcom/apple/android/music/storeapi/model/UserProfile;->setOnboardingBlocked(Z)V

    .line 513
    .line 514
    .line 515
    if-eqz v18, :cond_15

    .line 516
    .line 517
    const/4 v12, 0x1

    .line 518
    goto :goto_24

    .line 519
    :cond_15
    const/4 v12, 0x0

    .line 520
    :goto_24
    invoke-virtual {v3, v12}, Lcom/apple/android/music/storeapi/model/UserProfile;->setContactsCheckAllowed(Z)V

    .line 521
    .line 522
    .line 523
    invoke-virtual {v3, v1, v2}, Lcom/apple/android/music/storeapi/model/UserProfile;->setDiscoverabilityConsentVersion(J)V

    .line 524
    .line 525
    .line 526
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 527
    .line 528
    .line 529
    move-object/from16 v1, v21

    .line 530
    .line 531
    const/4 v2, 0x0

    .line 532
    const/4 v3, 0x1

    .line 533
    goto/16 :goto_0

    .line 534
    .line 535
    :cond_16
    :goto_25
    return-object v0
.end method
