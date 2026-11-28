.class public final Lcom/apple/android/music/storeapi/stores/migrators/CookieStoreMigrator;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0018\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u000c0\u000bj\u0008\u0012\u0004\u0012\u00020\u000c`\rH\u0007R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\u0008\u001a\u00020\tX\u0082D\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/stores/migrators/CookieStoreMigrator;",
        "",
        "<init>",
        "()V",
        "TAG",
        "",
        "kotlin.jvm.PlatformType",
        "Ljava/lang/String;",
        "UnitTimestampToCFTimestampDiffInSeconds",
        "",
        "convert",
        "Ljava/util/ArrayList;",
        "Lcom/apple/android/music/storeapi/model/Cookie;",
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

.field private final UnitTimestampToCFTimestampDiffInSeconds:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "CookieStoreMigrator"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/storeapi/stores/migrators/CookieStoreMigrator;->TAG:Ljava/lang/String;

    .line 7
    .line 8
    const v0, 0x3a4fc880

    .line 9
    .line 10
    .line 11
    iput v0, p0, Lcom/apple/android/music/storeapi/stores/migrators/CookieStoreMigrator;->UnitTimestampToCFTimestampDiffInSeconds:I

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final convert()Ljava/util/ArrayList;
    .locals 20
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "Range"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/storeapi/model/Cookie;",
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
    const-string v3, "/mpl_db/cookies.sqlitedb"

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
    goto/16 :goto_f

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
    const-string v4, "SELECT * FROM cookies;"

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
    :goto_0
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-eqz v4, :cond_c

    .line 69
    .line 70
    :try_start_0
    const-string v4, "discard"

    .line 71
    .line 72
    invoke-interface {v1, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    invoke-interface {v1, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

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
    const/4 v5, 0x0

    .line 87
    if-eqz v4, :cond_1

    .line 88
    .line 89
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    goto :goto_2

    .line 94
    :cond_1
    move v4, v5

    .line 95
    :goto_2
    :try_start_1
    const-string v6, "domain"

    .line 96
    .line 97
    invoke-interface {v1, v6}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    invoke-interface {v1, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v6
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 105
    goto :goto_3

    .line 106
    :catch_1
    move-object v6, v2

    .line 107
    :goto_3
    if-nez v6, :cond_2

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_2
    :try_start_2
    const-string v7, "expire_time"

    .line 111
    .line 112
    invoke-interface {v1, v7}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 113
    .line 114
    .line 115
    move-result v7

    .line 116
    invoke-interface {v1, v7}, Landroid/database/Cursor;->getDouble(I)D

    .line 117
    .line 118
    .line 119
    move-result-wide v7

    .line 120
    invoke-static {v7, v8}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 121
    .line 122
    .line 123
    move-result-object v7
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 124
    goto :goto_4

    .line 125
    :catch_2
    move-object v7, v2

    .line 126
    :goto_4
    if-nez v7, :cond_3

    .line 127
    .line 128
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    :cond_3
    :try_start_3
    const-string v8, "name"

    .line 133
    .line 134
    invoke-interface {v1, v8}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 135
    .line 136
    .line 137
    move-result v8

    .line 138
    invoke-interface {v1, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v8
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 142
    goto :goto_5

    .line 143
    :catch_3
    move-object v8, v2

    .line 144
    :goto_5
    if-nez v8, :cond_4

    .line 145
    .line 146
    goto :goto_0

    .line 147
    :cond_4
    :try_start_4
    const-string v9, "path"

    .line 148
    .line 149
    invoke-interface {v1, v9}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 150
    .line 151
    .line 152
    move-result v9

    .line 153
    invoke-interface {v1, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v9
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    .line 157
    goto :goto_6

    .line 158
    :catch_4
    move-object v9, v2

    .line 159
    :goto_6
    if-nez v9, :cond_5

    .line 160
    .line 161
    goto :goto_0

    .line 162
    :cond_5
    :try_start_5
    const-string v10, "secure"

    .line 163
    .line 164
    invoke-interface {v1, v10}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 165
    .line 166
    .line 167
    move-result v10

    .line 168
    invoke-interface {v1, v10}, Landroid/database/Cursor;->getInt(I)I

    .line 169
    .line 170
    .line 171
    move-result v10

    .line 172
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 173
    .line 174
    .line 175
    move-result-object v10
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_5

    .line 176
    goto :goto_7

    .line 177
    :catch_5
    move-object v10, v2

    .line 178
    :goto_7
    if-nez v10, :cond_6

    .line 179
    .line 180
    const-string v10, "https"

    .line 181
    .line 182
    invoke-static {v6, v10, v3}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 183
    .line 184
    .line 185
    move-result v10

    .line 186
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 187
    .line 188
    .line 189
    move-result-object v10

    .line 190
    :cond_6
    :try_start_6
    const-string v11, "user"

    .line 191
    .line 192
    invoke-interface {v1, v11}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 193
    .line 194
    .line 195
    move-result v11

    .line 196
    invoke-interface {v1, v11}, Landroid/database/Cursor;->getLong(I)J

    .line 197
    .line 198
    .line 199
    move-result-wide v11

    .line 200
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 201
    .line 202
    .line 203
    move-result-object v11
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_6

    .line 204
    goto :goto_8

    .line 205
    :catch_6
    move-object v11, v2

    .line 206
    :goto_8
    if-eqz v11, :cond_7

    .line 207
    .line 208
    invoke-virtual {v11}, Ljava/lang/Long;->longValue()J

    .line 209
    .line 210
    .line 211
    move-result-wide v11

    .line 212
    goto :goto_9

    .line 213
    :cond_7
    const-wide/16 v11, 0x0

    .line 214
    .line 215
    :goto_9
    :try_start_7
    const-string v13, "value"

    .line 216
    .line 217
    invoke-interface {v1, v13}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 218
    .line 219
    .line 220
    move-result v13

    .line 221
    invoke-interface {v1, v13}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v13
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_7

    .line 225
    goto :goto_a

    .line 226
    :catch_7
    move-object v13, v2

    .line 227
    :goto_a
    if-nez v13, :cond_8

    .line 228
    .line 229
    const-string v13, ""

    .line 230
    .line 231
    :cond_8
    :try_start_8
    const-string v14, "version"

    .line 232
    .line 233
    invoke-interface {v1, v14}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 234
    .line 235
    .line 236
    move-result v14

    .line 237
    invoke-interface {v1, v14}, Landroid/database/Cursor;->getInt(I)I

    .line 238
    .line 239
    .line 240
    move-result v14

    .line 241
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 242
    .line 243
    .line 244
    move-result-object v14
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_8

    .line 245
    goto :goto_b

    .line 246
    :catch_8
    move-object v14, v2

    .line 247
    :goto_b
    if-eqz v14, :cond_9

    .line 248
    .line 249
    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    .line 250
    .line 251
    .line 252
    move-result v14

    .line 253
    goto :goto_c

    .line 254
    :cond_9
    move v14, v3

    .line 255
    :goto_c
    new-instance v15, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 256
    .line 257
    invoke-direct {v15}, Lcom/apple/android/music/storeapi/model/Cookie;-><init>()V

    .line 258
    .line 259
    .line 260
    if-eqz v4, :cond_a

    .line 261
    .line 262
    move v4, v3

    .line 263
    goto :goto_d

    .line 264
    :cond_a
    move v4, v5

    .line 265
    :goto_d
    invoke-virtual {v15, v4}, Lcom/apple/android/music/storeapi/model/Cookie;->setDiscard(Z)V

    .line 266
    .line 267
    .line 268
    sget-object v4, Lcom/apple/android/music/storeapi/model/Cookie;->Companion:Lcom/apple/android/music/storeapi/model/Cookie$Companion;

    .line 269
    .line 270
    invoke-virtual {v4, v6}, Lcom/apple/android/music/storeapi/model/Cookie$Companion;->normalizeDomain(Ljava/lang/String;)Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v4

    .line 274
    invoke-virtual {v15, v4}, Lcom/apple/android/music/storeapi/model/Cookie;->setDomain(Ljava/lang/String;)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v7}, Ljava/lang/Number;->longValue()J

    .line 278
    .line 279
    .line 280
    move-result-wide v16

    .line 281
    const-wide v18, 0x7fffffffffffffffL

    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    cmp-long v4, v16, v18

    .line 287
    .line 288
    invoke-virtual {v7}, Ljava/lang/Number;->longValue()J

    .line 289
    .line 290
    .line 291
    move-result-wide v6

    .line 292
    if-nez v4, :cond_b

    .line 293
    .line 294
    move/from16 v17, v3

    .line 295
    .line 296
    goto :goto_e

    .line 297
    :cond_b
    move-object/from16 v4, p0

    .line 298
    .line 299
    iget v2, v4, Lcom/apple/android/music/storeapi/stores/migrators/CookieStoreMigrator;->UnitTimestampToCFTimestampDiffInSeconds:I

    .line 300
    .line 301
    move/from16 v17, v3

    .line 302
    .line 303
    int-to-long v3, v2

    .line 304
    add-long/2addr v6, v3

    .line 305
    :goto_e
    invoke-virtual {v15, v6, v7}, Lcom/apple/android/music/storeapi/model/Cookie;->setExpiration(J)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {v15, v8}, Lcom/apple/android/music/storeapi/model/Cookie;->setName(Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v15, v9}, Lcom/apple/android/music/storeapi/model/Cookie;->setPath(Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 315
    .line 316
    .line 317
    move-result-object v2

    .line 318
    invoke-virtual {v10, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 319
    .line 320
    .line 321
    move-result v2

    .line 322
    xor-int/lit8 v2, v2, 0x1

    .line 323
    .line 324
    invoke-virtual {v15, v2}, Lcom/apple/android/music/storeapi/model/Cookie;->setSecure(Z)V

    .line 325
    .line 326
    .line 327
    invoke-virtual {v15, v11, v12}, Lcom/apple/android/music/storeapi/model/Cookie;->setUserDsid(J)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {v15, v13}, Lcom/apple/android/music/storeapi/model/Cookie;->setValue(Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    invoke-virtual {v15, v14}, Lcom/apple/android/music/storeapi/model/Cookie;->setVersion(I)V

    .line 334
    .line 335
    .line 336
    invoke-virtual {v15}, Lcom/apple/android/music/storeapi/model/Cookie;->toString()Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    invoke-virtual {v0, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 340
    .line 341
    .line 342
    move/from16 v3, v17

    .line 343
    .line 344
    const/4 v2, 0x0

    .line 345
    goto/16 :goto_0

    .line 346
    .line 347
    :cond_c
    :goto_f
    return-object v0
.end method
