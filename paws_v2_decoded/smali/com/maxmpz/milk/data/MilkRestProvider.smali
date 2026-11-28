.class public Lcom/maxmpz/milk/data/MilkRestProvider;
.super Landroid/content/ContentProvider;
.source "_"

# interfaces
.implements Lׅ/ut0;


# static fields
.field public static A:Ljava/lang/String;


# instance fields
.field public B:Landroid/database/sqlite/SQLiteOpenHelper;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/content/ContentProvider;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final delete(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final getType(Landroid/net/Uri;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "vnd.android.cursor.item/vnd.maxmpz.milk.row"

    .line 2
    .line 3
    return-object p1
.end method

.method public final getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/milk/data/MilkRestProvider;->B:Landroid/database/sqlite/SQLiteOpenHelper;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final insert(Landroid/net/Uri;Landroid/content/ContentValues;)Landroid/net/Uri;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final onCreate()Z
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/maxmpz/milk/data/MilkRestProvider;->A:Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Lcom/maxmpz/milk/data/MilkRestProvider;->A:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/database/sqlite/SQLiteOpenHelper;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/maxmpz/milk/data/MilkRestProvider;->B:Landroid/database/sqlite/SQLiteOpenHelper;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    sget-object v1, Lcom/maxmpz/milk/data/MilkRestProvider;->A:Ljava/lang/String;

    .line 29
    .line 30
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw v0

    .line 34
    :cond_1
    new-instance v1, Lׅ/vt0;

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    const/4 v3, 0x5

    .line 38
    const-string v4, "milk.db"

    .line 39
    .line 40
    invoke-direct {v1, v0, v4, v2, v3}, Landroid/database/sqlite/SQLiteOpenHelper;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase$CursorFactory;I)V

    .line 41
    .line 42
    .line 43
    iput-object v1, p0, Lcom/maxmpz/milk/data/MilkRestProvider;->B:Landroid/database/sqlite/SQLiteOpenHelper;

    .line 44
    .line 45
    :goto_0
    const/4 v0, 0x1

    .line 46
    return v0
.end method

.method public final query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
    .locals 20

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    move-object/from16 v3, p0

    .line 8
    .line 9
    if-eqz v0, :cond_1b

    .line 10
    .line 11
    iget-object v4, v3, Lcom/maxmpz/milk/data/MilkRestProvider;->B:Landroid/database/sqlite/SQLiteOpenHelper;

    .line 12
    .line 13
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 14
    .line 15
    .line 16
    move-result-object v6

    .line 17
    sget-object v4, Lׅ/es2;->A:Lׅ/es2;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    invoke-static {v4, v5}, Lׅ/cz0;->А(Lׅ/uh1;Ljava/util/List;)Lׅ/ph1;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    instance-of v5, v4, Lׅ/ah1;

    .line 28
    .line 29
    const/4 v7, 0x0

    .line 30
    if-eqz v5, :cond_0

    .line 31
    .line 32
    check-cast v4, Lׅ/ah1;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move-object v4, v7

    .line 36
    :goto_0
    const-string v5, "MilkRestProvider"

    .line 37
    .line 38
    if-nez v4, :cond_1

    .line 39
    .line 40
    new-instance v1, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    const-string v2, "FAIL !entity uri="

    .line 43
    .line 44
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-static {v5, v0}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    return-object v7

    .line 58
    :cond_1
    instance-of v8, v4, Lׅ/ch1;

    .line 59
    .line 60
    if-eqz v8, :cond_2

    .line 61
    .line 62
    check-cast v4, Lׅ/ch1;

    .line 63
    .line 64
    const-string v0, "SELECT milk_preset_containers.type, COUNT(*) FROM milk_preset_containers INNER JOIN milk_presets ON milk_preset_containers._id=milk_presets.parent_id GROUP BY milk_preset_containers.type ORDER BY milk_preset_containers.type"

    .line 65
    .line 66
    invoke-virtual {v6, v0, v7}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    return-object v0

    .line 71
    :cond_2
    const-string v4, "lim"

    .line 72
    .line 73
    invoke-virtual {v0, v4}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    const-string v8, "adv"

    .line 78
    .line 79
    invoke-static {v0, v8}, Lׅ/yy1;->х(Landroid/net/Uri;Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    move-result v8

    .line 83
    const/4 v9, 0x3

    .line 84
    if-ltz v8, :cond_3

    .line 85
    .line 86
    if-gt v8, v9, :cond_3

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_3
    const/4 v8, -0x1

    .line 90
    :goto_1
    if-ne v8, v9, :cond_4

    .line 91
    .line 92
    const-string v8, "shuffle_order"

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_4
    move-object/from16 v8, p5

    .line 96
    .line 97
    :goto_2
    new-array v10, v9, [Ljava/lang/String;

    .line 98
    .line 99
    new-instance v11, Lׅ/ls0;

    .line 100
    .line 101
    const/16 v12, 0x17

    .line 102
    .line 103
    invoke-direct {v11, v12}, Lׅ/ls0;-><init>(I)V

    .line 104
    .line 105
    .line 106
    new-instance v12, Ljava/util/ArrayList;

    .line 107
    .line 108
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 109
    .line 110
    .line 111
    const-string v13, "mflt"

    .line 112
    .line 113
    invoke-virtual {v0, v13}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 118
    .line 119
    .line 120
    move-result v13

    .line 121
    if-nez v13, :cond_5

    .line 122
    .line 123
    new-instance v13, Ljava/lang/StringBuilder;

    .line 124
    .line 125
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 126
    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_5
    move-object v0, v7

    .line 130
    move-object v13, v0

    .line 131
    :goto_3
    const-string v14, "milk_presets INNER JOIN milk_preset_containers ON milk_preset_containers._id=milk_presets.parent_id"

    .line 132
    .line 133
    iput-object v14, v11, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 134
    .line 135
    sget-object v14, Lׅ/bh1;->X:[Ljava/lang/String;

    .line 136
    .line 137
    invoke-static {v0, v14, v13, v12}, Lׅ/i2;->В(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V

    .line 138
    .line 139
    .line 140
    sget-object v0, Lׅ/pl2;->х:Lׅ/wt0;

    .line 141
    .line 142
    invoke-interface {v0}, Lׅ/wt0;->Х()Z

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    const/4 v14, 0x1

    .line 147
    if-eqz v0, :cond_6

    .line 148
    .line 149
    const-string v0, "milk_presets.rating"

    .line 150
    .line 151
    invoke-virtual {v11, v0}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    const-string v0, "!="

    .line 155
    .line 156
    invoke-virtual {v11, v0}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    invoke-static {v14}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-virtual {v11, v0}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    :cond_6
    sget-object v0, Lׅ/pl2;->х:Lׅ/wt0;

    .line 167
    .line 168
    invoke-interface {v0}, Lׅ/wt0;->B()I

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    const/high16 v15, 0x40000000    # 2.0f

    .line 173
    .line 174
    and-int/2addr v15, v0

    .line 175
    const/16 v16, 0x0

    .line 176
    .line 177
    if-eqz v15, :cond_7

    .line 178
    .line 179
    const/4 v15, 0x1

    .line 180
    goto :goto_4

    .line 181
    :cond_7
    const/4 v15, 0x0

    .line 182
    :goto_4
    const v17, -0x40000001    # -1.9999999f

    .line 183
    .line 184
    .line 185
    and-int v0, v0, v17

    .line 186
    .line 187
    move-object/from16 v17, v7

    .line 188
    .line 189
    const/4 v7, 0x2

    .line 190
    const-string v18, "milk_preset_containers.type DESC,milk_presets.name COLLATE NOCASE  DESC,milk_presets.author COLLATE NOCASE  DESC"

    .line 191
    .line 192
    const-string v19, "milk_preset_containers.type,milk_presets.name COLLATE NOCASE ,milk_presets.author COLLATE NOCASE "

    .line 193
    .line 194
    if-eqz v0, :cond_10

    .line 195
    .line 196
    if-eq v0, v14, :cond_e

    .line 197
    .line 198
    if-eq v0, v7, :cond_c

    .line 199
    .line 200
    if-eq v0, v9, :cond_a

    .line 201
    .line 202
    const/4 v9, 0x4

    .line 203
    if-eq v0, v9, :cond_8

    .line 204
    .line 205
    if-nez v15, :cond_11

    .line 206
    .line 207
    :goto_5
    move-object/from16 v18, v19

    .line 208
    .line 209
    goto :goto_6

    .line 210
    :cond_8
    if-nez v15, :cond_9

    .line 211
    .line 212
    const-string v18, "milk_presets.rating DESC,milk_preset_containers.type,milk_presets.name COLLATE NOCASE "

    .line 213
    .line 214
    goto :goto_6

    .line 215
    :cond_9
    const-string v18, "milk_presets.rating,milk_preset_containers.type DESC,milk_presets.name COLLATE NOCASE  DESC"

    .line 216
    .line 217
    goto :goto_6

    .line 218
    :cond_a
    if-nez v15, :cond_b

    .line 219
    .line 220
    const-string v18, "milk_preset_containers.name,milk_presets.name COLLATE NOCASE ,milk_presets.author COLLATE NOCASE "

    .line 221
    .line 222
    goto :goto_6

    .line 223
    :cond_b
    const-string v18, "milk_preset_containers.name DESC,milk_presets.name COLLATE NOCASE  DESC,milk_presets.author COLLATE NOCASE  DESC"

    .line 224
    .line 225
    goto :goto_6

    .line 226
    :cond_c
    if-nez v15, :cond_d

    .line 227
    .line 228
    const-string v18, "milk_presets.author COLLATE NOCASE ,milk_presets.name COLLATE NOCASE "

    .line 229
    .line 230
    goto :goto_6

    .line 231
    :cond_d
    const-string v18, "milk_presets.author COLLATE NOCASE  DESC,milk_presets.name COLLATE NOCASE  DESC"

    .line 232
    .line 233
    goto :goto_6

    .line 234
    :cond_e
    if-nez v15, :cond_f

    .line 235
    .line 236
    const-string v18, "milk_presets.name COLLATE NOCASE ,milk_presets.author COLLATE NOCASE "

    .line 237
    .line 238
    goto :goto_6

    .line 239
    :cond_f
    const-string v18, "milk_presets.name COLLATE NOCASE  DESC,milk_presets.author COLLATE NOCASE  DESC"

    .line 240
    .line 241
    goto :goto_6

    .line 242
    :cond_10
    if-nez v15, :cond_11

    .line 243
    .line 244
    goto :goto_5

    .line 245
    :cond_11
    :goto_6
    aput-object v18, v10, v14

    .line 246
    .line 247
    sget-object v0, Lׅ/bh1;->A:[Ljava/lang/String;

    .line 248
    .line 249
    if-nez v0, :cond_12

    .line 250
    .line 251
    const-string v0, "query() defaultColumn == null"

    .line 252
    .line 253
    invoke-static {v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 254
    .line 255
    .line 256
    return-object v17

    .line 257
    :cond_12
    if-eqz v13, :cond_14

    .line 258
    .line 259
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->length()I

    .line 260
    .line 261
    .line 262
    move-result v5

    .line 263
    if-lez v5, :cond_14

    .line 264
    .line 265
    if-eqz v1, :cond_13

    .line 266
    .line 267
    const-string v5, " AND ("

    .line 268
    .line 269
    invoke-virtual {v13, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 270
    .line 271
    .line 272
    invoke-virtual {v13, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 273
    .line 274
    .line 275
    const/16 v1, 0x29

    .line 276
    .line 277
    invoke-virtual {v13, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    :cond_13
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    :cond_14
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 285
    .line 286
    .line 287
    move-result v5

    .line 288
    if-lez v5, :cond_17

    .line 289
    .line 290
    if-eqz v2, :cond_16

    .line 291
    .line 292
    array-length v5, v2

    .line 293
    const/4 v9, 0x0

    .line 294
    :goto_7
    if-ge v9, v5, :cond_16

    .line 295
    .line 296
    aget-object v13, v2, v9

    .line 297
    .line 298
    if-eqz v13, :cond_15

    .line 299
    .line 300
    invoke-virtual {v12, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    :cond_15
    add-int/lit8 v9, v9, 0x1

    .line 304
    .line 305
    goto :goto_7

    .line 306
    :cond_16
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 307
    .line 308
    .line 309
    move-result v2

    .line 310
    new-array v2, v2, [Ljava/lang/String;

    .line 311
    .line 312
    invoke-virtual {v12, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v2

    .line 316
    check-cast v2, [Ljava/lang/String;

    .line 317
    .line 318
    :cond_17
    move-object v9, v2

    .line 319
    if-nez p2, :cond_18

    .line 320
    .line 321
    goto :goto_8

    .line 322
    :cond_18
    move-object/from16 v0, p2

    .line 323
    .line 324
    :goto_8
    if-nez v8, :cond_19

    .line 325
    .line 326
    aget-object v8, v10, v14

    .line 327
    .line 328
    :cond_19
    if-nez v4, :cond_1a

    .line 329
    .line 330
    aget-object v4, v10, v7

    .line 331
    .line 332
    :cond_1a
    move-object v12, v4

    .line 333
    aget-object v10, v10, v16

    .line 334
    .line 335
    move-object v7, v0

    .line 336
    move-object v5, v11

    .line 337
    move-object v11, v8

    .line 338
    move-object v8, v1

    .line 339
    invoke-static/range {v5 .. v12}, Lׅ/ls0;->G(Lׅ/ls0;Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    return-object v0

    .line 344
    :cond_1b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 345
    .line 346
    const-string v1, "uri"

    .line 347
    .line 348
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    throw v0
.end method

.method public final update(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 6

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    sget-object v0, Lׅ/es2;->A:Lׅ/es2;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, Lׅ/cz0;->А(Lׅ/uh1;Ljava/util/List;)Lׅ/ph1;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    instance-of v1, v0, Lׅ/ah1;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    check-cast v0, Lׅ/ah1;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    if-nez v0, :cond_1

    .line 22
    .line 23
    new-instance p2, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    const-string p3, "FAIL !entity uri="

    .line 26
    .line 27
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const-string p2, "MilkRestProvider"

    .line 38
    .line 39
    invoke-static {p2, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const/4 p1, 0x0

    .line 43
    return p1

    .line 44
    :cond_1
    iget-object p1, p0, Lcom/maxmpz/milk/data/MilkRestProvider;->B:Landroid/database/sqlite/SQLiteOpenHelper;

    .line 45
    .line 46
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    const/4 v0, 0x1

    .line 51
    sget-object v1, Lׅ/bh1;->B:Landroid/net/Uri;

    .line 52
    .line 53
    invoke-static {v0, v1}, Lׅ/yy1;->К(ILandroid/net/Uri;)J

    .line 54
    .line 55
    .line 56
    move-result-wide v0

    .line 57
    const-wide/16 v2, 0x0

    .line 58
    .line 59
    const-string v4, "milk_presets"

    .line 60
    .line 61
    cmp-long v5, v0, v2

    .line 62
    .line 63
    if-eqz v5, :cond_3

    .line 64
    .line 65
    if-nez p3, :cond_2

    .line 66
    .line 67
    const-string p3, ""

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_2
    const-string v2, " AND "

    .line 71
    .line 72
    invoke-virtual {v2, p3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p3

    .line 76
    :goto_1
    const-string v2, "milk_presets._id=?"

    .line 77
    .line 78
    invoke-static {v2, p3}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p3

    .line 82
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-static {v0, p4}, Lׅ/i2;->b(Ljava/lang/String;[Ljava/lang/String;)[Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p4

    .line 90
    invoke-virtual {p1, v4, p2, p3, p4}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    return p1

    .line 95
    :cond_3
    invoke-virtual {p1, v4, p2, p3, p4}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    return p1

    .line 100
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 101
    .line 102
    const-string p2, "uri"

    .line 103
    .line 104
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    throw p1
.end method
