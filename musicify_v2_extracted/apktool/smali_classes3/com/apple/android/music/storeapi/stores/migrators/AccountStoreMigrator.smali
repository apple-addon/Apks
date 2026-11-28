.class public final Lcom/apple/android/music/storeapi/stores/migrators/AccountStoreMigrator;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0018\u0010\u0008\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\u0008\u0012\u0004\u0012\u00020\n`\u000bH\u0007R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/stores/migrators/AccountStoreMigrator;",
        "",
        "<init>",
        "()V",
        "TAG",
        "",
        "kotlin.jvm.PlatformType",
        "Ljava/lang/String;",
        "convert",
        "Ljava/util/ArrayList;",
        "Lcom/apple/android/music/storeapi/model/Account;",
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
    const-string v0, "AccountStoreMigrator"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/storeapi/stores/migrators/AccountStoreMigrator;->TAG:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final convert()Ljava/util/ArrayList;
    .locals 16
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "Range"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/storeapi/model/Account;",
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
    const-string v4, "SELECT * FROM account;"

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
    if-eqz v4, :cond_d

    .line 69
    .line 70
    :try_start_0
    const-string v4, "active"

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
    if-eqz v4, :cond_2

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
    :cond_2
    move v4, v5

    .line 95
    :goto_2
    :try_start_1
    const-string v6, "creditString"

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
    :try_start_2
    const-string v7, "dsid"

    .line 108
    .line 109
    invoke-interface {v1, v7}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 110
    .line 111
    .line 112
    move-result v7

    .line 113
    invoke-interface {v1, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 114
    .line 115
    .line 116
    move-result-wide v7

    .line 117
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 118
    .line 119
    .line 120
    move-result-object v7
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 121
    goto :goto_4

    .line 122
    :catch_2
    move-object v7, v2

    .line 123
    :goto_4
    if-eqz v7, :cond_1

    .line 124
    .line 125
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 126
    .line 127
    .line 128
    move-result-wide v7

    .line 129
    :try_start_3
    const-string v9, "firstName"

    .line 130
    .line 131
    invoke-interface {v1, v9}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 132
    .line 133
    .line 134
    move-result v9

    .line 135
    invoke-interface {v1, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v9
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 139
    goto :goto_5

    .line 140
    :catch_3
    move-object v9, v2

    .line 141
    :goto_5
    :try_start_4
    const-string v10, "id"

    .line 142
    .line 143
    invoke-interface {v1, v10}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 144
    .line 145
    .line 146
    move-result v10

    .line 147
    invoke-interface {v1, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v10
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    .line 151
    goto :goto_6

    .line 152
    :catch_4
    move-object v10, v2

    .line 153
    :goto_6
    :try_start_5
    const-string v11, "im_can_subscribe"

    .line 154
    .line 155
    invoke-interface {v1, v11}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 156
    .line 157
    .line 158
    move-result v11

    .line 159
    invoke-interface {v1, v11}, Landroid/database/Cursor;->getInt(I)I

    .line 160
    .line 161
    .line 162
    move-result v11

    .line 163
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 164
    .line 165
    .line 166
    move-result-object v11
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_5

    .line 167
    goto :goto_7

    .line 168
    :catch_5
    move-object v11, v2

    .line 169
    :goto_7
    const/4 v12, -0x1

    .line 170
    if-eqz v11, :cond_3

    .line 171
    .line 172
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 173
    .line 174
    .line 175
    move-result v11

    .line 176
    goto :goto_8

    .line 177
    :cond_3
    move v11, v12

    .line 178
    :goto_8
    :try_start_6
    const-string v13, "im_subscribed"

    .line 179
    .line 180
    invoke-interface {v1, v13}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 181
    .line 182
    .line 183
    move-result v13

    .line 184
    invoke-interface {v1, v13}, Landroid/database/Cursor;->getInt(I)I

    .line 185
    .line 186
    .line 187
    move-result v13

    .line 188
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 189
    .line 190
    .line 191
    move-result-object v13
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_6

    .line 192
    goto :goto_9

    .line 193
    :catch_6
    move-object v13, v2

    .line 194
    :goto_9
    if-eqz v13, :cond_4

    .line 195
    .line 196
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 197
    .line 198
    .line 199
    move-result v13

    .line 200
    goto :goto_a

    .line 201
    :cond_4
    move v13, v12

    .line 202
    :goto_a
    :try_start_7
    const-string v14, "im_supported"

    .line 203
    .line 204
    invoke-interface {v1, v14}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 205
    .line 206
    .line 207
    move-result v14

    .line 208
    invoke-interface {v1, v14}, Landroid/database/Cursor;->getInt(I)I

    .line 209
    .line 210
    .line 211
    move-result v14

    .line 212
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 213
    .line 214
    .line 215
    move-result-object v14
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_7

    .line 216
    goto :goto_b

    .line 217
    :catch_7
    move-object v14, v2

    .line 218
    :goto_b
    if-eqz v14, :cond_5

    .line 219
    .line 220
    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    .line 221
    .line 222
    .line 223
    move-result v12

    .line 224
    :cond_5
    :try_start_8
    const-string v14, "lastName"

    .line 225
    .line 226
    invoke-interface {v1, v14}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 227
    .line 228
    .line 229
    move-result v14

    .line 230
    invoke-interface {v1, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v14
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_8

    .line 234
    goto :goto_c

    .line 235
    :catch_8
    move-object v14, v2

    .line 236
    :goto_c
    :try_start_9
    const-string v15, "storeFront"

    .line 237
    .line 238
    invoke-interface {v1, v15}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 239
    .line 240
    .line 241
    move-result v15

    .line 242
    invoke-interface {v1, v15}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v15
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_9

    .line 246
    goto :goto_d

    .line 247
    :catch_9
    move-object v15, v2

    .line 248
    :goto_d
    :try_start_a
    const-string v2, "accountFlags"

    .line 249
    .line 250
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 251
    .line 252
    .line 253
    move-result v2

    .line 254
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v2
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_a

    .line 258
    goto :goto_e

    .line 259
    :catch_a
    const/4 v2, 0x0

    .line 260
    :goto_e
    new-instance v3, Lcom/apple/android/music/storeapi/model/Account;

    .line 261
    .line 262
    invoke-direct {v3}, Lcom/apple/android/music/storeapi/model/Account;-><init>()V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v3, v7, v8}, Lcom/apple/android/music/storeapi/model/Account;->setDsid(J)V

    .line 266
    .line 267
    .line 268
    if-lez v4, :cond_6

    .line 269
    .line 270
    const/4 v5, 0x1

    .line 271
    :cond_6
    invoke-virtual {v3, v5}, Lcom/apple/android/music/storeapi/model/Account;->setActive(Z)V

    .line 272
    .line 273
    .line 274
    const-string v4, ""

    .line 275
    .line 276
    if-nez v6, :cond_7

    .line 277
    .line 278
    move-object v6, v4

    .line 279
    :cond_7
    invoke-virtual {v3, v6}, Lcom/apple/android/music/storeapi/model/Account;->setCreditString(Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    if-nez v9, :cond_8

    .line 283
    .line 284
    move-object v9, v4

    .line 285
    :cond_8
    invoke-virtual {v3, v9}, Lcom/apple/android/music/storeapi/model/Account;->setFirstName(Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    if-nez v14, :cond_9

    .line 289
    .line 290
    move-object v14, v4

    .line 291
    :cond_9
    invoke-virtual {v3, v14}, Lcom/apple/android/music/storeapi/model/Account;->setLastName(Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    if-nez v10, :cond_a

    .line 295
    .line 296
    move-object v10, v4

    .line 297
    :cond_a
    invoke-virtual {v3, v10}, Lcom/apple/android/music/storeapi/model/Account;->setId(Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v3, v11}, Lcom/apple/android/music/storeapi/model/Account;->setImCanSubscribe(I)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v3, v13}, Lcom/apple/android/music/storeapi/model/Account;->setImSubscribed(I)V

    .line 304
    .line 305
    .line 306
    invoke-virtual {v3, v12}, Lcom/apple/android/music/storeapi/model/Account;->setImSupported(I)V

    .line 307
    .line 308
    .line 309
    if-nez v15, :cond_b

    .line 310
    .line 311
    move-object v15, v4

    .line 312
    :cond_b
    invoke-virtual {v3, v15}, Lcom/apple/android/music/storeapi/model/Account;->setStoreFront(Ljava/lang/String;)V

    .line 313
    .line 314
    .line 315
    if-nez v2, :cond_c

    .line 316
    .line 317
    move-object v2, v4

    .line 318
    :cond_c
    invoke-virtual {v3, v2}, Lcom/apple/android/music/storeapi/model/Account;->setAccountFlagsJson(Ljava/lang/String;)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/Account;->toString()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 325
    .line 326
    .line 327
    const/4 v2, 0x0

    .line 328
    const/4 v3, 0x1

    .line 329
    goto/16 :goto_0

    .line 330
    .line 331
    :cond_d
    :goto_f
    return-object v0
.end method
