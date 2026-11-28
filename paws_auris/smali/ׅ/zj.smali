.class public final Lׅ/zj;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public final A:Landroid/database/sqlite/SQLiteDatabase;

.field public final B:Landroid/content/Context;

.field public final H:Ljava/util/HashMap;

.field public final K:Landroid/database/sqlite/SQLiteStatement;

.field public final O:Lׅ/y00;

.field public final P:Ljava/util/regex/Matcher;

.field public final X:J

.field public final p:Lׅ/y00;

.field public final x:Ljava/lang/Object;

.field public final y:Landroid/database/sqlite/SQLiteStatement;

.field public final О:Lׅ/y00;

.field public final Р:Lׅ/cy1;

.field public final р:Lׅ/y00;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;J)V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    move-object/from16 v0, p1

    .line 9
    .line 10
    iput-object v0, v1, Lׅ/zj;->B:Landroid/content/Context;

    .line 11
    .line 12
    iput-object v2, v1, Lׅ/zj;->A:Landroid/database/sqlite/SQLiteDatabase;

    .line 13
    .line 14
    move-wide/from16 v3, p3

    .line 15
    .line 16
    iput-wide v3, v1, Lׅ/zj;->X:J

    .line 17
    .line 18
    new-instance v0, Ljava/lang/Object;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, v1, Lׅ/zj;->x:Ljava/lang/Object;

    .line 24
    .line 25
    const-string v0, "^(the|an|a)\\s+"

    .line 26
    .line 27
    const/4 v3, 0x2

    .line 28
    invoke-static {v0, v3}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 29
    .line 30
    .line 31
    move-result-object v6

    .line 32
    const-string v0, "SELECT IFNULL((SELECT _id FROM albums WHERE album=? COLLATE NOCASE AND albums.album_artist_id=?), 0)"

    .line 33
    .line 34
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, v1, Lׅ/zj;->y:Landroid/database/sqlite/SQLiteStatement;

    .line 39
    .line 40
    const-string v0, "INSERT INTO albums (album, created_at, album_sort, album_artist_id, shuffle_order) VALUES (?, ?, ?, ?, ABS(MAX(-9223372036854775807, RANDOM())))"

    .line 41
    .line 42
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, v1, Lׅ/zj;->K:Landroid/database/sqlite/SQLiteStatement;

    .line 47
    .line 48
    new-instance v0, Ljava/util/HashMap;

    .line 49
    .line 50
    const/16 v3, 0x3e8

    .line 51
    .line 52
    invoke-direct {v0, v3}, Ljava/util/HashMap;-><init>(I)V

    .line 53
    .line 54
    .line 55
    iput-object v0, v1, Lׅ/zj;->H:Ljava/util/HashMap;

    .line 56
    .line 57
    new-instance v0, Lׅ/cy1;

    .line 58
    .line 59
    const-wide/16 v3, 0x0

    .line 60
    .line 61
    const/4 v5, 0x0

    .line 62
    invoke-direct {v0, v5, v3, v4}, Lׅ/cy1;-><init>(Ljava/lang/String;J)V

    .line 63
    .line 64
    .line 65
    iput-object v0, v1, Lׅ/zj;->Р:Lׅ/cy1;

    .line 66
    .line 67
    const-string v0, ""

    .line 68
    .line 69
    invoke-virtual {v6, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    iput-object v0, v1, Lׅ/zj;->P:Ljava/util/regex/Matcher;

    .line 74
    .line 75
    const-string v0, "SELECT IFNULL((SELECT _id FROM artists WHERE artist=? COLLATE NOCASE), 0)"

    .line 76
    .line 77
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 78
    .line 79
    .line 80
    move-result-object v8

    .line 81
    const-string v0, "INSERT INTO artists (artist, created_at, artist_sort, is_unsplit, shuffle_order) VALUES (?, ?, ?, ?, ABS(MAX(-9223372036854775807, RANDOM())))"

    .line 82
    .line 83
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 84
    .line 85
    .line 86
    move-result-object v9

    .line 87
    const-string v0, "UPDATE artists SET is_unsplit=? WHERE artists._id=? AND is_unsplit IS NOT ?"

    .line 88
    .line 89
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 90
    .line 91
    .line 92
    move-result-object v10

    .line 93
    const-string v0, "SELECT IFNULL((SELECT _id FROM album_artists WHERE album_artist=? COLLATE NOCASE), 0)"

    .line 94
    .line 95
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    const-string v3, "INSERT INTO album_artists (album_artist, created_at, album_artist_sort, is_unsplit, shuffle_order) VALUES (?, ?, ?, ?, ABS(MAX(-9223372036854775807, RANDOM())))"

    .line 100
    .line 101
    invoke-virtual {v2, v3}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    const-string v4, "UPDATE album_artists SET is_unsplit=? WHERE album_artists._id=? AND is_unsplit IS NOT ?"

    .line 106
    .line 107
    invoke-virtual {v2, v4}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 108
    .line 109
    .line 110
    move-result-object v11

    .line 111
    const-string v4, "SELECT ifnull((SELECT _id FROM composers WHERE composer=? COLLATE NOCASE), 0)"

    .line 112
    .line 113
    invoke-virtual {v2, v4}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 114
    .line 115
    .line 116
    move-result-object v12

    .line 117
    const-string v4, "INSERT INTO composers (composer, created_at, composer_sort, is_unsplit, shuffle_order) VALUES (?, ?, ?, ?, ABS(MAX(-9223372036854775807, RANDOM())))"

    .line 118
    .line 119
    invoke-virtual {v2, v4}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 120
    .line 121
    .line 122
    move-result-object v13

    .line 123
    const-string v4, "UPDATE composers SET is_unsplit=? WHERE composers._id=? AND is_unsplit IS NOT ?"

    .line 124
    .line 125
    invoke-virtual {v2, v4}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 126
    .line 127
    .line 128
    move-result-object v14

    .line 129
    const-string v4, "SELECT ifnull((SELECT _id FROM genres WHERE genre=? COLLATE NOCASE), 0)"

    .line 130
    .line 131
    invoke-virtual {v2, v4}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 132
    .line 133
    .line 134
    move-result-object v19

    .line 135
    const-string v4, "INSERT INTO genres (genre, created_at, shuffle_order) VALUES (?, ?, ABS(MAX(-9223372036854775807, RANDOM())))"

    .line 136
    .line 137
    invoke-virtual {v2, v4}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 138
    .line 139
    .line 140
    move-result-object v20

    .line 141
    new-instance v15, Lׅ/lw0;

    .line 142
    .line 143
    sget-object v4, Lׅ/b40;->W0:Lׅ/dv1;

    .line 144
    .line 145
    iget-object v4, v4, Lׅ/fy1;->А:Ljava/lang/String;

    .line 146
    .line 147
    const-string v7, ";\u001f//"

    .line 148
    .line 149
    invoke-direct {v15, v4, v7, v5}, Lׅ/lw0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    new-instance v4, Lׅ/lw0;

    .line 153
    .line 154
    sget-object v7, Lׅ/b40;->X0:Lׅ/dv1;

    .line 155
    .line 156
    iget-object v7, v7, Lׅ/fy1;->А:Ljava/lang/String;

    .line 157
    .line 158
    move-object/from16 p1, v0

    .line 159
    .line 160
    sget-object v0, Lׅ/b40;->Z0:Lׅ/dv1;

    .line 161
    .line 162
    iget-object v0, v0, Lׅ/fy1;->А:Ljava/lang/String;

    .line 163
    .line 164
    invoke-direct {v4, v7, v5, v0}, Lׅ/lw0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    new-instance v0, Lׅ/lw0;

    .line 168
    .line 169
    sget-object v7, Lׅ/b40;->Y0:Lׅ/dv1;

    .line 170
    .line 171
    iget-object v7, v7, Lׅ/fy1;->А:Ljava/lang/String;

    .line 172
    .line 173
    invoke-direct {v0, v7, v5, v5}, Lׅ/lw0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    new-instance v5, Lׅ/lw0;

    .line 177
    .line 178
    invoke-direct {v5, v4}, Lׅ/lw0;-><init>(Lׅ/lw0;)V

    .line 179
    .line 180
    .line 181
    move-object v7, v5

    .line 182
    move-object v5, v4

    .line 183
    new-instance v4, Lׅ/y00;

    .line 184
    .line 185
    move-object/from16 v16, v7

    .line 186
    .line 187
    const/16 v7, 0x3e8

    .line 188
    .line 189
    invoke-direct/range {v4 .. v10}, Lׅ/y00;-><init>(Lׅ/lw0;Ljava/util/regex/Pattern;ILandroid/database/sqlite/SQLiteStatement;Landroid/database/sqlite/SQLiteStatement;Landroid/database/sqlite/SQLiteStatement;)V

    .line 190
    .line 191
    .line 192
    iput-object v4, v1, Lׅ/zj;->р:Lׅ/y00;

    .line 193
    .line 194
    new-instance v4, Lׅ/y00;

    .line 195
    .line 196
    move-object/from16 v8, p1

    .line 197
    .line 198
    move-object v9, v3

    .line 199
    move-object v10, v11

    .line 200
    move-object/from16 v5, v16

    .line 201
    .line 202
    invoke-direct/range {v4 .. v10}, Lׅ/y00;-><init>(Lׅ/lw0;Ljava/util/regex/Pattern;ILandroid/database/sqlite/SQLiteStatement;Landroid/database/sqlite/SQLiteStatement;Landroid/database/sqlite/SQLiteStatement;)V

    .line 203
    .line 204
    .line 205
    iput-object v4, v1, Lׅ/zj;->p:Lׅ/y00;

    .line 206
    .line 207
    new-instance v4, Lׅ/y00;

    .line 208
    .line 209
    move-object v5, v0

    .line 210
    move-object v8, v12

    .line 211
    move-object v9, v13

    .line 212
    move-object v10, v14

    .line 213
    invoke-direct/range {v4 .. v10}, Lׅ/y00;-><init>(Lׅ/lw0;Ljava/util/regex/Pattern;ILandroid/database/sqlite/SQLiteStatement;Landroid/database/sqlite/SQLiteStatement;Landroid/database/sqlite/SQLiteStatement;)V

    .line 214
    .line 215
    .line 216
    iput-object v4, v1, Lׅ/zj;->О:Lׅ/y00;

    .line 217
    .line 218
    move-object/from16 v16, v15

    .line 219
    .line 220
    new-instance v15, Lׅ/y00;

    .line 221
    .line 222
    const/16 v18, 0x1f4

    .line 223
    .line 224
    const/16 v21, 0x0

    .line 225
    .line 226
    const/16 v17, 0x0

    .line 227
    .line 228
    invoke-direct/range {v15 .. v21}, Lׅ/y00;-><init>(Lׅ/lw0;Ljava/util/regex/Pattern;ILandroid/database/sqlite/SQLiteStatement;Landroid/database/sqlite/SQLiteStatement;Landroid/database/sqlite/SQLiteStatement;)V

    .line 229
    .line 230
    .line 231
    iput-object v15, v1, Lׅ/zj;->O:Lׅ/y00;

    .line 232
    .line 233
    :try_start_0
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 234
    .line 235
    .line 236
    const-string v3, "albums"

    .line 237
    .line 238
    const-string v4, "album"

    .line 239
    .line 240
    const-string v5, "album_sort"

    .line 241
    .line 242
    const v6, 0x7f080988

    .line 243
    .line 244
    .line 245
    invoke-virtual/range {v1 .. v6}, Lׅ/zj;->В(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 246
    .line 247
    .line 248
    :try_start_1
    const-string v3, "artists"

    .line 249
    .line 250
    const-string v4, "artist"

    .line 251
    .line 252
    const-string v5, "artist_sort"
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 253
    .line 254
    const v6, 0x7f080989

    .line 255
    .line 256
    .line 257
    move-object/from16 v1, p0

    .line 258
    .line 259
    move-object/from16 v2, p2

    .line 260
    .line 261
    :try_start_2
    invoke-virtual/range {v1 .. v6}, Lׅ/zj;->В(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 262
    .line 263
    .line 264
    :try_start_3
    const-string v3, "album_artists"

    .line 265
    .line 266
    const-string v4, "album_artist"

    .line 267
    .line 268
    const-string v5, "album_artist_sort"
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 269
    .line 270
    const v6, 0x7f080989

    .line 271
    .line 272
    .line 273
    move-object/from16 v1, p0

    .line 274
    .line 275
    move-object/from16 v2, p2

    .line 276
    .line 277
    :try_start_4
    invoke-virtual/range {v1 .. v6}, Lׅ/zj;->В(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 278
    .line 279
    .line 280
    :try_start_5
    const-string v3, "genres"

    .line 281
    .line 282
    const-string v4, "genre"
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 283
    .line 284
    const/4 v5, 0x0

    .line 285
    const v6, 0x7f08098b

    .line 286
    .line 287
    .line 288
    move-object/from16 v1, p0

    .line 289
    .line 290
    move-object/from16 v2, p2

    .line 291
    .line 292
    :try_start_6
    invoke-virtual/range {v1 .. v6}, Lׅ/zj;->В(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 293
    .line 294
    .line 295
    :try_start_7
    const-string v3, "composers"

    .line 296
    .line 297
    const-string v4, "composer"

    .line 298
    .line 299
    const-string v5, "composer_sort"
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 300
    .line 301
    const v6, 0x7f08098a

    .line 302
    .line 303
    .line 304
    move-object/from16 v1, p0

    .line 305
    .line 306
    move-object/from16 v2, p2

    .line 307
    .line 308
    :try_start_8
    invoke-virtual/range {v1 .. v6}, Lׅ/zj;->В(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 309
    .line 310
    .line 311
    invoke-virtual/range {p2 .. p2}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 312
    .line 313
    .line 314
    invoke-virtual/range {p2 .. p2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 315
    .line 316
    .line 317
    return-void

    .line 318
    :catchall_0
    move-exception v0

    .line 319
    goto :goto_0

    .line 320
    :catchall_1
    move-exception v0

    .line 321
    move-object/from16 v1, p0

    .line 322
    .line 323
    :goto_0
    iget-object v2, v1, Lׅ/zj;->A:Landroid/database/sqlite/SQLiteDatabase;

    .line 324
    .line 325
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 326
    .line 327
    .line 328
    throw v0
.end method


# virtual methods
.method public final A(Lׅ/y00;Ljava/lang/String;Lׅ/yj;)J
    .locals 8

    .line 1
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 2
    .line 3
    invoke-virtual {p2, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p1, Lׅ/y00;->H:Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Ljava/lang/Long;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 18
    .line 19
    .line 20
    move-result-wide p1

    .line 21
    return-wide p1

    .line 22
    :cond_0
    iget-object v2, p1, Lׅ/y00;->A:Landroid/database/sqlite/SQLiteStatement;

    .line 23
    .line 24
    iget-object v3, p1, Lׅ/y00;->X:Landroid/database/sqlite/SQLiteStatement;

    .line 25
    .line 26
    iget-object v4, p1, Lׅ/y00;->x:Landroid/database/sqlite/SQLiteStatement;

    .line 27
    .line 28
    iget-object v6, p1, Lׅ/y00;->K:Ljava/util/regex/Matcher;

    .line 29
    .line 30
    move-object v1, p0

    .line 31
    move-object v5, p2

    .line 32
    move-object v7, p3

    .line 33
    invoke-virtual/range {v1 .. v7}, Lׅ/zj;->х(Landroid/database/sqlite/SQLiteStatement;Landroid/database/sqlite/SQLiteStatement;Landroid/database/sqlite/SQLiteStatement;Ljava/lang/String;Ljava/util/regex/Matcher;Lׅ/yj;)J

    .line 34
    .line 35
    .line 36
    move-result-wide p2

    .line 37
    iget-object p1, p1, Lׅ/y00;->H:Ljava/util/HashMap;

    .line 38
    .line 39
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    return-wide p2
.end method

.method public final B(Ljava/lang/String;J)J
    .locals 11

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_1

    .line 8
    .line 9
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lׅ/zj;->x:Ljava/lang/Object;

    .line 16
    .line 17
    monitor-enter v1

    .line 18
    :try_start_0
    iget-object v2, p0, Lׅ/zj;->Р:Lׅ/cy1;

    .line 19
    .line 20
    iput-object v0, v2, Lׅ/cy1;->В:Ljava/lang/String;

    .line 21
    .line 22
    iput-wide p2, v2, Lׅ/cy1;->B:J

    .line 23
    .line 24
    iget-object v3, p0, Lׅ/zj;->H:Ljava/util/HashMap;

    .line 25
    .line 26
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Ljava/lang/Long;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 31
    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    :try_start_1
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 35
    .line 36
    .line 37
    move-result-wide p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    move-object v4, p0

    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception v0

    .line 41
    move-object p1, v0

    .line 42
    move-object v4, p0

    .line 43
    goto :goto_2

    .line 44
    :cond_0
    :try_start_2
    iget-object v2, p0, Lׅ/zj;->y:Landroid/database/sqlite/SQLiteStatement;

    .line 45
    .line 46
    const/4 v3, 0x2

    .line 47
    invoke-virtual {v2, v3, p2, p3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 48
    .line 49
    .line 50
    iget-object v2, p0, Lׅ/zj;->K:Landroid/database/sqlite/SQLiteStatement;

    .line 51
    .line 52
    const/4 v3, 0x4

    .line 53
    invoke-virtual {v2, v3, p2, p3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 54
    .line 55
    .line 56
    iget-object v5, p0, Lׅ/zj;->y:Landroid/database/sqlite/SQLiteStatement;

    .line 57
    .line 58
    iget-object v6, p0, Lׅ/zj;->K:Landroid/database/sqlite/SQLiteStatement;

    .line 59
    .line 60
    iget-object v9, p0, Lׅ/zj;->P:Ljava/util/regex/Matcher;

    .line 61
    .line 62
    sget-object v10, Lׅ/yj;->B:Lׅ/yj;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 63
    .line 64
    const/4 v7, 0x0

    .line 65
    move-object v4, p0

    .line 66
    move-object v8, p1

    .line 67
    :try_start_3
    invoke-virtual/range {v4 .. v10}, Lׅ/zj;->х(Landroid/database/sqlite/SQLiteStatement;Landroid/database/sqlite/SQLiteStatement;Landroid/database/sqlite/SQLiteStatement;Ljava/lang/String;Ljava/util/regex/Matcher;Lׅ/yj;)J

    .line 68
    .line 69
    .line 70
    move-result-wide v2

    .line 71
    iget-object p1, v4, Lׅ/zj;->H:Ljava/util/HashMap;

    .line 72
    .line 73
    new-instance v5, Lׅ/cy1;

    .line 74
    .line 75
    invoke-direct {v5, v0, p2, p3}, Lׅ/cy1;-><init>(Ljava/lang/String;J)V

    .line 76
    .line 77
    .line 78
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-virtual {p1, v5, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 83
    .line 84
    .line 85
    move-wide p1, v2

    .line 86
    :goto_0
    monitor-exit v1

    .line 87
    return-wide p1

    .line 88
    :catchall_1
    move-exception v0

    .line 89
    :goto_1
    move-object p1, v0

    .line 90
    goto :goto_2

    .line 91
    :catchall_2
    move-exception v0

    .line 92
    move-object v4, p0

    .line 93
    goto :goto_1

    .line 94
    :goto_2
    monitor-exit v1

    .line 95
    throw p1

    .line 96
    :cond_1
    move-object v4, p0

    .line 97
    const-wide/16 p1, 0x3e8

    .line 98
    .line 99
    return-wide p1
.end method

.method public final close()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/zj;->x:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/zj;->y:Landroid/database/sqlite/SQLiteStatement;

    .line 5
    .line 6
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lׅ/zj;->K:Landroid/database/sqlite/SQLiteStatement;

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteClosable;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 12
    .line 13
    .line 14
    monitor-exit v0

    .line 15
    iget-object v0, p0, Lׅ/zj;->р:Lׅ/y00;

    .line 16
    .line 17
    monitor-enter v0

    .line 18
    :try_start_1
    iget-object v1, p0, Lׅ/zj;->р:Lׅ/y00;

    .line 19
    .line 20
    invoke-virtual {v1}, Lׅ/y00;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 21
    .line 22
    .line 23
    monitor-exit v0

    .line 24
    iget-object v0, p0, Lׅ/zj;->p:Lׅ/y00;

    .line 25
    .line 26
    monitor-enter v0

    .line 27
    :try_start_2
    iget-object v1, p0, Lׅ/zj;->p:Lׅ/y00;

    .line 28
    .line 29
    invoke-virtual {v1}, Lׅ/y00;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 30
    .line 31
    .line 32
    monitor-exit v0

    .line 33
    iget-object v0, p0, Lׅ/zj;->O:Lׅ/y00;

    .line 34
    .line 35
    monitor-enter v0

    .line 36
    :try_start_3
    iget-object v1, p0, Lׅ/zj;->O:Lׅ/y00;

    .line 37
    .line 38
    invoke-virtual {v1}, Lׅ/y00;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 39
    .line 40
    .line 41
    monitor-exit v0

    .line 42
    iget-object v0, p0, Lׅ/zj;->О:Lׅ/y00;

    .line 43
    .line 44
    monitor-enter v0

    .line 45
    :try_start_4
    iget-object v1, p0, Lׅ/zj;->О:Lׅ/y00;

    .line 46
    .line 47
    invoke-virtual {v1}, Lׅ/y00;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 48
    .line 49
    .line 50
    monitor-exit v0

    .line 51
    return-void

    .line 52
    :catchall_0
    move-exception v1

    .line 53
    monitor-exit v0

    .line 54
    throw v1

    .line 55
    :catchall_1
    move-exception v1

    .line 56
    monitor-exit v0

    .line 57
    throw v1

    .line 58
    :catchall_2
    move-exception v1

    .line 59
    monitor-exit v0

    .line 60
    throw v1

    .line 61
    :catchall_3
    move-exception v1

    .line 62
    monitor-exit v0

    .line 63
    throw v1

    .line 64
    :catchall_4
    move-exception v1

    .line 65
    monitor-exit v0

    .line 66
    throw v1
.end method

.method public final А(Ljava/lang/String;Lׅ/y00;Lׅ/qy;)J
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    iget-object v4, v2, Lׅ/y00;->x:Landroid/database/sqlite/SQLiteStatement;

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v6, 0x1

    .line 13
    if-eqz v4, :cond_0

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v4, 0x0

    .line 18
    :goto_0
    if-eqz v3, :cond_1

    .line 19
    .line 20
    iput v5, v3, Lׅ/qy;->A:I

    .line 21
    .line 22
    :cond_1
    const/4 v7, 0x2

    .line 23
    if-eqz v4, :cond_2

    .line 24
    .line 25
    const/4 v8, 0x2

    .line 26
    goto :goto_1

    .line 27
    :cond_2
    const/4 v8, 0x1

    .line 28
    :goto_1
    if-eqz v0, :cond_14

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 31
    .line 32
    .line 33
    move-result v11

    .line 34
    if-lez v11, :cond_14

    .line 35
    .line 36
    monitor-enter p2

    .line 37
    :try_start_0
    iget-object v11, v2, Lׅ/y00;->B:Lׅ/lw0;

    .line 38
    .line 39
    iget-object v12, v2, Lׅ/y00;->y:Lׅ/oy;

    .line 40
    .line 41
    if-eqz v3, :cond_c

    .line 42
    .line 43
    if-eqz v12, :cond_c

    .line 44
    .line 45
    invoke-virtual {v11, v0, v12}, Lׅ/lw0;->Х(Ljava/lang/String;Lׅ/oy;)Z

    .line 46
    .line 47
    .line 48
    move-result v11

    .line 49
    if-eqz v11, :cond_c

    .line 50
    .line 51
    iget v11, v12, Lׅ/oy;->A:I

    .line 52
    .line 53
    if-lt v11, v8, :cond_c

    .line 54
    .line 55
    const/4 v14, 0x0

    .line 56
    const/4 v15, 0x0

    .line 57
    :goto_2
    if-ge v14, v11, :cond_b

    .line 58
    .line 59
    iget-object v5, v12, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v5, [Ljava/lang/String;

    .line 62
    .line 63
    aget-object v5, v5, v14

    .line 64
    .line 65
    if-eqz v5, :cond_9

    .line 66
    .line 67
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 68
    .line 69
    .line 70
    move-result v16

    .line 71
    add-int/lit8 v16, v16, -0x1

    .line 72
    .line 73
    move/from16 v6, v16

    .line 74
    .line 75
    const/4 v13, 0x0

    .line 76
    const/16 v16, 0x0

    .line 77
    .line 78
    const/16 v17, 0x0

    .line 79
    .line 80
    :goto_3
    if-gt v13, v6, :cond_8

    .line 81
    .line 82
    if-nez v17, :cond_3

    .line 83
    .line 84
    move v9, v13

    .line 85
    :goto_4
    const-wide/16 v18, 0x3e8

    .line 86
    .line 87
    goto :goto_5

    .line 88
    :cond_3
    move v9, v6

    .line 89
    goto :goto_4

    .line 90
    :goto_5
    invoke-virtual {v5, v9}, Ljava/lang/String;->charAt(I)C

    .line 91
    .line 92
    .line 93
    move-result v9

    .line 94
    const/16 v10, 0x20

    .line 95
    .line 96
    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->compare(II)I

    .line 97
    .line 98
    .line 99
    move-result v9

    .line 100
    if-gtz v9, :cond_4

    .line 101
    .line 102
    const/4 v9, 0x1

    .line 103
    goto :goto_6

    .line 104
    :cond_4
    const/4 v9, 0x0

    .line 105
    :goto_6
    if-nez v17, :cond_6

    .line 106
    .line 107
    if-nez v9, :cond_5

    .line 108
    .line 109
    const/16 v17, 0x1

    .line 110
    .line 111
    goto :goto_3

    .line 112
    :cond_5
    add-int/lit8 v13, v13, 0x1

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_6
    if-nez v9, :cond_7

    .line 116
    .line 117
    goto :goto_7

    .line 118
    :cond_7
    add-int/lit8 v6, v6, -0x1

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :catchall_0
    move-exception v0

    .line 122
    goto/16 :goto_e

    .line 123
    .line 124
    :cond_8
    const-wide/16 v18, 0x3e8

    .line 125
    .line 126
    :goto_7
    add-int/lit8 v6, v6, 0x1

    .line 127
    .line 128
    invoke-virtual {v5, v13, v6}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 137
    .line 138
    .line 139
    move-result v5

    .line 140
    if-lez v5, :cond_a

    .line 141
    .line 142
    add-int/lit8 v15, v15, 0x1

    .line 143
    .line 144
    goto :goto_8

    .line 145
    :cond_9
    const/16 v16, 0x0

    .line 146
    .line 147
    const-wide/16 v18, 0x3e8

    .line 148
    .line 149
    :cond_a
    iget-object v5, v12, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 150
    .line 151
    check-cast v5, [Ljava/lang/String;

    .line 152
    .line 153
    aput-object v16, v5, v14

    .line 154
    .line 155
    :goto_8
    add-int/lit8 v14, v14, 0x1

    .line 156
    .line 157
    const/4 v5, 0x0

    .line 158
    const/4 v6, 0x1

    .line 159
    goto :goto_2

    .line 160
    :cond_b
    const/16 v16, 0x0

    .line 161
    .line 162
    const-wide/16 v18, 0x3e8

    .line 163
    .line 164
    if-lt v15, v8, :cond_d

    .line 165
    .line 166
    goto :goto_9

    .line 167
    :cond_c
    const/16 v16, 0x0

    .line 168
    .line 169
    const-wide/16 v18, 0x3e8

    .line 170
    .line 171
    :cond_d
    move-object/from16 v12, v16

    .line 172
    .line 173
    :goto_9
    if-eqz v4, :cond_f

    .line 174
    .line 175
    if-eqz v12, :cond_e

    .line 176
    .line 177
    iget v5, v12, Lׅ/oy;->A:I

    .line 178
    .line 179
    if-lt v5, v7, :cond_e

    .line 180
    .line 181
    sget-object v5, Lׅ/yj;->X:Lׅ/yj;

    .line 182
    .line 183
    goto :goto_a

    .line 184
    :cond_e
    sget-object v5, Lׅ/yj;->A:Lׅ/yj;

    .line 185
    .line 186
    :goto_a
    invoke-virtual {v1, v2, v0, v5}, Lׅ/zj;->A(Lׅ/y00;Ljava/lang/String;Lׅ/yj;)J

    .line 187
    .line 188
    .line 189
    move-result-wide v5

    .line 190
    if-eqz v3, :cond_10

    .line 191
    .line 192
    invoke-virtual {v3, v5, v6}, Lׅ/qy;->В(J)V

    .line 193
    .line 194
    .line 195
    goto :goto_b

    .line 196
    :cond_f
    move-wide/from16 v5, v18

    .line 197
    .line 198
    :cond_10
    :goto_b
    if-eqz v12, :cond_13

    .line 199
    .line 200
    if-eqz v3, :cond_13

    .line 201
    .line 202
    iget v0, v12, Lׅ/oy;->A:I

    .line 203
    .line 204
    const/4 v7, 0x0

    .line 205
    :goto_c
    if-ge v7, v0, :cond_13

    .line 206
    .line 207
    iget-object v8, v12, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 208
    .line 209
    check-cast v8, [Ljava/lang/String;

    .line 210
    .line 211
    aget-object v8, v8, v7

    .line 212
    .line 213
    if-eqz v8, :cond_12

    .line 214
    .line 215
    if-eqz v4, :cond_11

    .line 216
    .line 217
    sget-object v9, Lׅ/yj;->A:Lׅ/yj;

    .line 218
    .line 219
    goto :goto_d

    .line 220
    :cond_11
    sget-object v9, Lׅ/yj;->B:Lׅ/yj;

    .line 221
    .line 222
    :goto_d
    invoke-virtual {v1, v2, v8, v9}, Lׅ/zj;->A(Lׅ/y00;Ljava/lang/String;Lׅ/yj;)J

    .line 223
    .line 224
    .line 225
    move-result-wide v8

    .line 226
    cmp-long v10, v8, v18

    .line 227
    .line 228
    if-eqz v10, :cond_12

    .line 229
    .line 230
    invoke-virtual {v3, v8, v9}, Lׅ/qy;->В(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 231
    .line 232
    .line 233
    :cond_12
    add-int/lit8 v7, v7, 0x1

    .line 234
    .line 235
    goto :goto_c

    .line 236
    :cond_13
    monitor-exit p2

    .line 237
    goto :goto_f

    .line 238
    :goto_e
    monitor-exit p2

    .line 239
    throw v0

    .line 240
    :cond_14
    const-wide/16 v18, 0x3e8

    .line 241
    .line 242
    move-wide/from16 v5, v18

    .line 243
    .line 244
    :goto_f
    if-eqz v3, :cond_15

    .line 245
    .line 246
    iget v0, v3, Lׅ/qy;->A:I

    .line 247
    .line 248
    if-nez v0, :cond_15

    .line 249
    .line 250
    move-wide/from16 v7, v18

    .line 251
    .line 252
    invoke-virtual {v3, v7, v8}, Lׅ/qy;->В(J)V

    .line 253
    .line 254
    .line 255
    :cond_15
    return-wide v5
.end method

.method public final В(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 6

    .line 1
    const-wide/16 v0, 0x3e8

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    filled-new-array {v2}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v3, p0, Lׅ/zj;->B:Landroid/content/Context;

    .line 12
    .line 13
    invoke-virtual {v3, p5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p5

    .line 17
    new-instance v3, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    const-string v4, "SELECT "

    .line 20
    .line 21
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v4, " FROM "

    .line 28
    .line 29
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v4, " WHERE _id=?"

    .line 36
    .line 37
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {p1, v3, v2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    const/4 v4, 0x2

    .line 49
    if-eqz v3, :cond_3

    .line 50
    .line 51
    :try_start_0
    invoke-interface {v3}, Landroid/database/Cursor;->moveToFirst()Z

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    if-eqz v5, :cond_2

    .line 56
    .line 57
    const/4 v0, 0x0

    .line 58
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-static {v0, p5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-nez v0, :cond_1

    .line 67
    .line 68
    new-instance v0, Landroid/content/ContentValues;

    .line 69
    .line 70
    invoke-direct {v0, v4}, Landroid/content/ContentValues;-><init>(I)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, p3, p5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    if-eqz p4, :cond_0

    .line 77
    .line 78
    invoke-virtual {v0, p4, p5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :catchall_0
    move-exception p1

    .line 83
    goto :goto_1

    .line 84
    :cond_0
    :goto_0
    const-string p3, "_id=?"

    .line 85
    .line 86
    invoke-virtual {p1, p2, v0, p3, v2}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    .line 88
    .line 89
    :cond_1
    invoke-interface {v3}, Ljava/io/Closeable;->close()V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_2
    invoke-interface {v3}, Ljava/io/Closeable;->close()V

    .line 94
    .line 95
    .line 96
    goto :goto_2

    .line 97
    :goto_1
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 98
    :catchall_1
    move-exception p2

    .line 99
    invoke-static {v3, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 100
    .line 101
    .line 102
    throw p2

    .line 103
    :cond_3
    :goto_2
    new-instance v2, Landroid/content/ContentValues;

    .line 104
    .line 105
    invoke-direct {v2, v4}, Landroid/content/ContentValues;-><init>(I)V

    .line 106
    .line 107
    .line 108
    const-string v3, "_id"

    .line 109
    .line 110
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {v2, v3, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v2, p3, p5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    if-eqz p4, :cond_4

    .line 121
    .line 122
    invoke-virtual {v2, p4, p5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    :cond_4
    iget-wide p3, p0, Lׅ/zj;->X:J

    .line 126
    .line 127
    invoke-static {p3, p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 128
    .line 129
    .line 130
    move-result-object p3

    .line 131
    const-string p4, "created_at"

    .line 132
    .line 133
    invoke-virtual {v2, p4, p3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 134
    .line 135
    .line 136
    const/4 p3, 0x0

    .line 137
    invoke-virtual {p1, p2, p3, v2}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 138
    .line 139
    .line 140
    return-void
.end method

.method public final х(Landroid/database/sqlite/SQLiteStatement;Landroid/database/sqlite/SQLiteStatement;Landroid/database/sqlite/SQLiteStatement;Ljava/lang/String;Ljava/util/regex/Matcher;Lׅ/yj;)J
    .locals 19

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    move-object/from16 v3, p5

    .line 8
    .line 9
    move-object/from16 v4, p6

    .line 10
    .line 11
    const/4 v5, 0x1

    .line 12
    move-object/from16 v6, p1

    .line 13
    .line 14
    invoke-virtual {v6, v5, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 18
    .line 19
    .line 20
    move-result-wide v6

    .line 21
    sget-object v8, Lׅ/yj;->X:Lׅ/yj;

    .line 22
    .line 23
    sget-object v9, Lׅ/yj;->B:Lׅ/yj;

    .line 24
    .line 25
    const-string v10, "CategoryBatchCache"

    .line 26
    .line 27
    const/4 v11, 0x3

    .line 28
    const/4 v12, 0x2

    .line 29
    const-wide/16 v13, 0x1

    .line 30
    .line 31
    const-string v15, ""

    .line 32
    .line 33
    const-wide/16 v16, 0x0

    .line 34
    .line 35
    cmp-long v18, v6, v16

    .line 36
    .line 37
    if-eqz v18, :cond_2

    .line 38
    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    if-eq v4, v9, :cond_1

    .line 42
    .line 43
    if-ne v4, v8, :cond_0

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    move-wide/from16 v13, v16

    .line 47
    .line 48
    :goto_0
    :try_start_0
    invoke-virtual {v1, v5, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, v12, v6, v7}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1, v11, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I
    :try_end_0
    .catch Landroid/database/SQLException; {:try_start_0 .. :try_end_0} :catch_0

    .line 58
    .line 59
    .line 60
    return-wide v6

    .line 61
    :catch_0
    move-exception v0

    .line 62
    invoke-static {v10, v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 63
    .line 64
    .line 65
    :cond_1
    return-wide v6

    .line 66
    :cond_2
    invoke-virtual {v0, v5, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 67
    .line 68
    .line 69
    move-object/from16 v1, p0

    .line 70
    .line 71
    iget-wide v5, v1, Lׅ/zj;->X:J

    .line 72
    .line 73
    invoke-virtual {v0, v12, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 74
    .line 75
    .line 76
    if-eqz v3, :cond_3

    .line 77
    .line 78
    invoke-virtual {v3, v2}, Ljava/util/regex/Matcher;->reset(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-virtual {v2, v15}, Ljava/util/regex/Matcher;->replaceFirst(Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v0, v11, v2}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 87
    .line 88
    .line 89
    const/4 v11, 0x4

    .line 90
    :cond_3
    if-eq v4, v9, :cond_5

    .line 91
    .line 92
    if-ne v4, v8, :cond_4

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_4
    move-wide/from16 v13, v16

    .line 96
    .line 97
    :goto_1
    invoke-virtual {v0, v11, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 98
    .line 99
    .line 100
    :cond_5
    :try_start_1
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 101
    .line 102
    .line 103
    move-result-wide v2
    :try_end_1
    .catch Landroid/database/SQLException; {:try_start_1 .. :try_end_1} :catch_1

    .line 104
    return-wide v2

    .line 105
    :catch_1
    move-exception v0

    .line 106
    invoke-static {v10, v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 107
    .line 108
    .line 109
    const-wide/16 v2, 0x3e8

    .line 110
    .line 111
    return-wide v2
.end method
