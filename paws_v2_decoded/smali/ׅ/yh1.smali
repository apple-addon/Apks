.class public final Lׅ/yh1;
.super Lׅ/ie1;
.source "_"

# interfaces
.implements Lׅ/ig1;
.implements Lׅ/df1;
.implements Lׅ/pg1;


# static fields
.field public static final synthetic С:I


# instance fields
.field public final C:Ljava/lang/String;

.field public final O:Lׅ/dd1;

.field public o:[Lׅ/ai1;

.field public final о:Lׅ/zh1;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lׅ/bf1;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1}, Lׅ/je1;-><init>(Lׅ/bf1;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/dd1;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lׅ/sh1;-><init>(Lׅ/ph1;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/yh1;->O:Lׅ/dd1;

    .line 10
    .line 11
    new-instance v0, Lׅ/zh1;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    const-string v2, "search_history"

    .line 15
    .line 16
    invoke-direct {v0, p1, v1, v2}, Lׅ/zh1;-><init>(Lׅ/bf1;ZLjava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lׅ/yh1;->о:Lׅ/zh1;

    .line 20
    .line 21
    const-string p1, "search"

    .line 22
    .line 23
    iput-object p1, p0, Lׅ/yh1;->C:Ljava/lang/String;

    .line 24
    .line 25
    return-void
.end method

.method public static x1(Landroid/database/sqlite/SQLiteDatabase;Lׅ/ye1;)Landroid/net/Uri$Builder;
    .locals 7

    .line 1
    iget-object v0, p1, Lׅ/ye1;->В:Lׅ/hf1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-interface {v0}, Lׅ/hf1;->h0()[Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/4 v3, 0x1

    .line 12
    invoke-static {p0, v0, p1, v2, v3}, Lׅ/ya0;->х(Landroid/database/sqlite/SQLiteDatabase;Lׅ/hf1;Lׅ/ye1;[Ljava/lang/String;I)Landroid/database/Cursor;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_2

    .line 17
    .line 18
    invoke-interface {p0}, Landroid/database/Cursor;->moveToNext()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 26
    .line 27
    .line 28
    move-result-wide v2

    .line 29
    const-wide/16 v4, 0x0

    .line 30
    .line 31
    cmp-long v6, v2, v4

    .line 32
    .line 33
    if-eqz v6, :cond_1

    .line 34
    .line 35
    invoke-interface {v0, p1, p0, v2, v3}, Lׅ/hf1;->V(Lׅ/ye1;Landroid/database/Cursor;J)Landroid/net/Uri$Builder;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    :cond_1
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    .line 40
    .line 41
    .line 42
    :cond_2
    :goto_0
    return-object v1
.end method


# virtual methods
.method public final A()[I
    .locals 1

    .line 1
    const/16 v0, 0x12

    .line 2
    .line 3
    new-array v0, v0, [I

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    return-object v0

    .line 9
    :array_0
    .array-data 4
        0x7f08038a
        -0x3
        0x0
        0x7f080389
        -0x2
        0x0
        0x7f08038f
        -0x1
        0x0
        0x7f08038b
        0x0
        0x0
        0x7f080397
        0x1
        0x0
        0x7f080388
        0x2
        0x0
    .end array-data
.end method

.method public final A0(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/in1;)Landroid/database/Cursor;
    .locals 6

    .line 1
    move-object v3, p3

    .line 2
    check-cast v3, Lׅ/y12;

    .line 3
    .line 4
    const/4 p3, -0x1

    .line 5
    iput p3, v3, Lׅ/y12;->с:I

    .line 6
    .line 7
    new-instance v5, Lׅ/xh1;

    .line 8
    .line 9
    invoke-direct {v5, v3}, Lׅ/xh1;-><init>(Lׅ/y12;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lׅ/yh1;->о:Lׅ/zh1;

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    move-object v1, p1

    .line 16
    move-object v2, p2

    .line 17
    invoke-virtual/range {v0 .. v5}, Lׅ/zh1;->B(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;Lׅ/in1;ZLׅ/xh1;)Landroid/database/Cursor;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public final C()I
    .locals 1

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    return v0
.end method

.method public final D0(Lcom/maxmpz/audioplayer/rest/RestProvider;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;[Ljava/lang/String;I)Landroid/database/Cursor;
    .locals 18

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    iget-object v4, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 4
    .line 5
    iget-object v0, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 6
    .line 7
    array-length v1, v4

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    :goto_0
    move-object/from16 v12, p0

    .line 11
    .line 12
    :catchall_0
    :cond_0
    :goto_1
    const/16 p2, 0x0

    .line 13
    .line 14
    goto/16 :goto_10

    .line 15
    .line 16
    :cond_1
    array-length v1, v4

    .line 17
    const-string v2, "entity_paths"

    .line 18
    .line 19
    const/4 v11, 0x1

    .line 20
    if-le v1, v11, :cond_2

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_2

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    move-object/from16 v12, p0

    .line 34
    .line 35
    iget-object v13, v12, Lׅ/ge;->B:Lׅ/bf1;

    .line 36
    .line 37
    const/4 v14, 0x0

    .line 38
    if-eqz v1, :cond_7

    .line 39
    .line 40
    :try_start_0
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getParcelableArray(Ljava/lang/String;)[Landroid/os/Parcelable;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    const-string v2, "counts"

    .line 45
    .line 46
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getIntArray(Ljava/lang/String;)[I

    .line 47
    .line 48
    .line 49
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    if-eqz v1, :cond_0

    .line 51
    .line 52
    array-length v3, v1

    .line 53
    if-nez v3, :cond_3

    .line 54
    .line 55
    :goto_2
    goto :goto_1

    .line 56
    :cond_3
    if-eqz v2, :cond_0

    .line 57
    .line 58
    array-length v3, v2

    .line 59
    array-length v5, v1

    .line 60
    if-eq v3, v5, :cond_4

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_4
    const-string v3, "ste"

    .line 64
    .line 65
    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    if-eqz v0, :cond_5

    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-nez v3, :cond_6

    .line 76
    .line 77
    :cond_5
    const/4 v0, 0x0

    .line 78
    :cond_6
    move-object v15, v0

    .line 79
    :goto_3
    move-object v0, v1

    .line 80
    move-object/from16 v16, v2

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_7
    array-length v0, v4

    .line 84
    if-ne v0, v11, :cond_0

    .line 85
    .line 86
    new-array v1, v11, [Landroid/os/Parcelable;

    .line 87
    .line 88
    invoke-virtual {v13}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {v0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    aput-object v0, v1, v14

    .line 97
    .line 98
    new-array v2, v11, [I

    .line 99
    .line 100
    aput v11, v2, v14

    .line 101
    .line 102
    const/4 v15, 0x0

    .line 103
    goto :goto_3

    .line 104
    :goto_4
    new-instance v1, Ljava/util/ArrayList;

    .line 105
    .line 106
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 107
    .line 108
    .line 109
    if-gtz p4, :cond_8

    .line 110
    .line 111
    const v2, 0x7fffffff

    .line 112
    .line 113
    .line 114
    goto :goto_5

    .line 115
    :cond_8
    move/from16 v2, p4

    .line 116
    .line 117
    :goto_5
    array-length v3, v0

    .line 118
    move v8, v2

    .line 119
    const/4 v2, 0x0

    .line 120
    const/4 v5, 0x0

    .line 121
    :goto_6
    if-ge v2, v3, :cond_14

    .line 122
    .line 123
    aget-object v6, v0, v2

    .line 124
    .line 125
    instance-of v7, v6, Landroid/net/Uri;

    .line 126
    .line 127
    if-nez v7, :cond_a

    .line 128
    .line 129
    :cond_9
    :goto_7
    move-object/from16 v17, v0

    .line 130
    .line 131
    move-object v10, v1

    .line 132
    move v14, v2

    .line 133
    move v11, v3

    .line 134
    const/16 p2, 0x0

    .line 135
    .line 136
    goto/16 :goto_e

    .line 137
    .line 138
    :cond_a
    move-object v7, v6

    .line 139
    aget v6, v16, v2

    .line 140
    .line 141
    if-lez v6, :cond_9

    .line 142
    .line 143
    check-cast v7, Landroid/net/Uri;

    .line 144
    .line 145
    invoke-virtual {v13, v7}, Lׅ/bf1;->у(Landroid/net/Uri;)Lׅ/rg1;

    .line 146
    .line 147
    .line 148
    move-result-object v7

    .line 149
    instance-of v9, v7, Lׅ/ai1;

    .line 150
    .line 151
    if-nez v9, :cond_b

    .line 152
    .line 153
    goto :goto_7

    .line 154
    :cond_b
    invoke-interface {v7, v14}, Lׅ/rg1;->К(Z)Lׅ/rg1;

    .line 155
    .line 156
    .line 157
    move-result-object v9

    .line 158
    const/16 p2, 0x0

    .line 159
    .line 160
    instance-of v10, v7, Lׅ/qf1;

    .line 161
    .line 162
    if-nez v10, :cond_c

    .line 163
    .line 164
    const/4 v10, 0x0

    .line 165
    goto :goto_8

    .line 166
    :cond_c
    move v10, v6

    .line 167
    :goto_8
    instance-of v11, v9, Lׅ/cg1;

    .line 168
    .line 169
    if-eqz v11, :cond_12

    .line 170
    .line 171
    if-eqz v15, :cond_d

    .line 172
    .line 173
    const/4 v11, 0x1

    .line 174
    goto :goto_9

    .line 175
    :cond_d
    const/4 v11, 0x0

    .line 176
    :goto_9
    if-eqz v11, :cond_e

    .line 177
    .line 178
    iget-object v14, v13, Lׅ/bf1;->A:Landroid/net/Uri;

    .line 179
    .line 180
    invoke-virtual {v14}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 181
    .line 182
    .line 183
    move-result-object v14

    .line 184
    invoke-virtual {v14, v15}, Landroid/net/Uri$Builder;->encodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 185
    .line 186
    .line 187
    move-result-object v14

    .line 188
    invoke-virtual {v14}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 189
    .line 190
    .line 191
    move-result-object v14

    .line 192
    :goto_a
    move-object/from16 v17, v0

    .line 193
    .line 194
    const/4 v0, 0x0

    .line 195
    goto :goto_b

    .line 196
    :cond_e
    invoke-interface {v7}, Lׅ/ae1;->z0()Landroid/net/Uri;

    .line 197
    .line 198
    .line 199
    move-result-object v14

    .line 200
    goto :goto_a

    .line 201
    :goto_b
    invoke-interface {v7, v0, v14}, Lׅ/rg1;->k0(ZLandroid/net/Uri;)Landroid/net/Uri;

    .line 202
    .line 203
    .line 204
    move-result-object v7

    .line 205
    if-nez v11, :cond_f

    .line 206
    .line 207
    instance-of v0, v9, Lׅ/he1;

    .line 208
    .line 209
    if-eqz v0, :cond_f

    .line 210
    .line 211
    const/4 v0, 0x1

    .line 212
    goto :goto_c

    .line 213
    :cond_f
    const/4 v0, 0x0

    .line 214
    :goto_c
    check-cast v9, Lׅ/cg1;

    .line 215
    .line 216
    move-object v11, v9

    .line 217
    move v9, v0

    .line 218
    move-object v0, v11

    .line 219
    move v14, v2

    .line 220
    move v11, v3

    .line 221
    move-object v2, v7

    .line 222
    move v7, v10

    .line 223
    move-object/from16 v3, p3

    .line 224
    .line 225
    move-object v10, v1

    .line 226
    move-object/from16 v1, p1

    .line 227
    .line 228
    invoke-interface/range {v0 .. v9}, Lׅ/cg1;->В(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;[Ljava/lang/String;[JIIIIZ)Landroid/database/Cursor;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    if-eqz v0, :cond_13

    .line 233
    .line 234
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 235
    .line 236
    .line 237
    move-result v1

    .line 238
    if-lez v8, :cond_10

    .line 239
    .line 240
    sub-int/2addr v8, v1

    .line 241
    :cond_10
    if-lez v1, :cond_11

    .line 242
    .line 243
    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    goto :goto_d

    .line 247
    :cond_11
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 248
    .line 249
    .line 250
    :goto_d
    add-int/2addr v5, v6

    .line 251
    if-gtz v8, :cond_13

    .line 252
    .line 253
    goto :goto_f

    .line 254
    :cond_12
    move-object/from16 v17, v0

    .line 255
    .line 256
    move-object v10, v1

    .line 257
    move v14, v2

    .line 258
    move v11, v3

    .line 259
    :cond_13
    :goto_e
    add-int/lit8 v2, v14, 0x1

    .line 260
    .line 261
    move-object v1, v10

    .line 262
    move v3, v11

    .line 263
    move-object/from16 v0, v17

    .line 264
    .line 265
    const/4 v11, 0x1

    .line 266
    const/4 v14, 0x0

    .line 267
    goto/16 :goto_6

    .line 268
    .line 269
    :cond_14
    move-object v10, v1

    .line 270
    const/16 p2, 0x0

    .line 271
    .line 272
    :goto_f
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    .line 273
    .line 274
    .line 275
    move-result v0

    .line 276
    if-eqz v0, :cond_15

    .line 277
    .line 278
    goto :goto_10

    .line 279
    :cond_15
    new-instance v0, Landroid/database/MergeCursor;

    .line 280
    .line 281
    const/4 v1, 0x0

    .line 282
    new-array v1, v1, [Landroid/database/Cursor;

    .line 283
    .line 284
    invoke-virtual {v10, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v1

    .line 288
    check-cast v1, [Landroid/database/Cursor;

    .line 289
    .line 290
    invoke-direct {v0, v1}, Landroid/database/MergeCursor;-><init>([Landroid/database/Cursor;)V

    .line 291
    .line 292
    .line 293
    return-object v0

    .line 294
    :goto_10
    return-object p2
.end method

.method public final E([ILcom/maxmpz/audioplayer/rest/library/UriAndIds;Z)V
    .locals 0

    .line 1
    const/4 p2, 0x0

    .line 2
    const p3, 0x7f130008

    .line 3
    .line 4
    .line 5
    aput p3, p1, p2

    .line 6
    .line 7
    const/4 p2, 0x1

    .line 8
    const p3, 0x7f13001d

    .line 9
    .line 10
    .line 11
    aput p3, p1, p2

    .line 12
    .line 13
    return-void
.end method

.method public final E0()I
    .locals 1

    .line 1
    const v0, 0x7f08093b

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final F(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->a1:Lׅ/ci0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/zf0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final F0(Ljava/lang/String;)Lׅ/ph1;
    .locals 1

    .line 1
    const-string v0, "massops"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lׅ/yh1;->O:Lׅ/dd1;

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return-object p1
.end method

.method public final I(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final P(Landroid/net/Uri;)J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public final Q0(Landroid/net/Uri;Lׅ/ls0;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 9

    .line 1
    const/4 v7, 0x1

    .line 2
    const/4 v8, 0x0

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v4, 0x0

    .line 6
    const/4 v6, 0x0

    .line 7
    move-object v0, p2

    .line 8
    move-object v5, p3

    .line 9
    move-object v3, p4

    .line 10
    invoke-static/range {v0 .. v8}, Lׅ/yn1;->h(Lׅ/ls0;Ljava/lang/StringBuilder;Ljava/lang/String;Lׅ/cf1;Ljava/lang/String;Ljava/util/ArrayList;[Ljava/lang/String;ZZ)V

    .line 11
    .line 12
    .line 13
    sget-object p1, Lׅ/je1;->K:[Ljava/lang/String;

    .line 14
    .line 15
    return-object p1
.end method

.method public final X(I)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final X0(Landroid/net/Uri;Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public final Z()I
    .locals 1

    .line 1
    const v0, 0x7f0100de

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final b()I
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    return v0
.end method

.method public final c1()Lׅ/rg1;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final d0(Landroid/net/Uri;[JIIILjava/lang/StringBuilder;Ljava/lang/StringBuilder;Z)Z
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "search"

    .line 2
    .line 3
    return-object v0
.end method

.method public final i0()Lׅ/rg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()I
    .locals 1

    .line 1
    const/16 v0, 0x2bc

    .line 2
    .line 3
    return v0
.end method

.method public final k0(ZLandroid/net/Uri;)Landroid/net/Uri;
    .locals 0

    .line 1
    invoke-virtual {p2}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string p2, "massops"

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final n()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/yh1;->C:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n1(Lcom/maxmpz/audioplayer/rest/library/UriAndIds;)Z
    .locals 8

    .line 1
    iget-object v0, p1, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    if-ne v1, v3, :cond_5

    .line 7
    .line 8
    aget-wide v4, v0, v2

    .line 9
    .line 10
    const-wide/16 v0, 0x0

    .line 11
    .line 12
    cmp-long v6, v4, v0

    .line 13
    .line 14
    if-lez v6, :cond_5

    .line 15
    .line 16
    iget-object p1, p1, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 17
    .line 18
    :try_start_0
    const-string v0, "entity_paths"

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelableArray(Ljava/lang/String;)[Landroid/os/Parcelable;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v1, "counts"

    .line 25
    .line 26
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getIntArray(Ljava/lang/String;)[I

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-eqz v0, :cond_5

    .line 31
    .line 32
    array-length v1, v0

    .line 33
    if-nez v1, :cond_0

    .line 34
    .line 35
    goto :goto_3

    .line 36
    :cond_0
    if-eqz p1, :cond_5

    .line 37
    .line 38
    array-length v1, p1

    .line 39
    array-length v4, v0

    .line 40
    if-ne v1, v4, :cond_5

    .line 41
    .line 42
    array-length v1, p1

    .line 43
    const/4 v4, -0x2

    .line 44
    const/4 v5, 0x0

    .line 45
    const/4 v6, -0x2

    .line 46
    :goto_0
    if-ge v5, v1, :cond_4

    .line 47
    .line 48
    aget v7, p1, v5

    .line 49
    .line 50
    if-le v7, v3, :cond_1

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_1
    if-ne v7, v3, :cond_3

    .line 54
    .line 55
    if-ne v6, v4, :cond_2

    .line 56
    .line 57
    move v6, v5

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    const/4 v4, -0x1

    .line 60
    goto :goto_2

    .line 61
    :cond_3
    :goto_1
    add-int/lit8 v5, v5, 0x1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_4
    move v4, v6

    .line 65
    :goto_2
    if-ltz v4, :cond_5

    .line 66
    .line 67
    aget-object p1, v0, v4

    .line 68
    .line 69
    instance-of v0, p1, Landroid/net/Uri;

    .line 70
    .line 71
    if-eqz v0, :cond_5

    .line 72
    .line 73
    iget-object v0, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 74
    .line 75
    check-cast p1, Landroid/net/Uri;

    .line 76
    .line 77
    invoke-virtual {v0, p1}, Lׅ/bf1;->у(Landroid/net/Uri;)Lׅ/rg1;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    instance-of p1, p1, Lׅ/ie1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    .line 83
    if-eqz p1, :cond_5

    .line 84
    .line 85
    return v3

    .line 86
    :catchall_0
    :cond_5
    :goto_3
    return v2
.end method

.method public final o0(Lcom/maxmpz/audioplayer/rest/RestProvider;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;)Lׅ/dx;
    .locals 16

    .line 1
    move-object/from16 v7, p2

    .line 2
    .line 3
    iget-object v3, v7, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 4
    .line 5
    iget-object v0, v7, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 6
    .line 7
    array-length v1, v3

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    goto/16 :goto_5

    .line 11
    .line 12
    :cond_0
    const-string v1, "entity_paths"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getParcelableArray(Ljava/lang/String;)[Landroid/os/Parcelable;

    .line 15
    .line 16
    .line 17
    move-result-object v9

    .line 18
    if-eqz v9, :cond_a

    .line 19
    .line 20
    array-length v1, v9

    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    goto/16 :goto_5

    .line 24
    .line 25
    :cond_1
    const-string v1, "counts"

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getIntArray(Ljava/lang/String;)[I

    .line 28
    .line 29
    .line 30
    move-result-object v10

    .line 31
    if-eqz v10, :cond_a

    .line 32
    .line 33
    array-length v0, v10

    .line 34
    array-length v1, v9

    .line 35
    if-eq v0, v1, :cond_2

    .line 36
    .line 37
    goto/16 :goto_5

    .line 38
    .line 39
    :cond_2
    new-instance v11, Lׅ/dx;

    .line 40
    .line 41
    array-length v0, v3

    .line 42
    const/4 v12, 0x1

    .line 43
    invoke-direct {v11, v0, v12}, Lׅ/dx;-><init>(IZ)V

    .line 44
    .line 45
    .line 46
    array-length v13, v9

    .line 47
    const/4 v14, 0x0

    .line 48
    const/4 v4, 0x0

    .line 49
    const/4 v15, 0x0

    .line 50
    :goto_0
    if-ge v15, v13, :cond_9

    .line 51
    .line 52
    aget-object v0, v9, v15

    .line 53
    .line 54
    instance-of v1, v0, Landroid/net/Uri;

    .line 55
    .line 56
    if-nez v1, :cond_3

    .line 57
    .line 58
    goto/16 :goto_4

    .line 59
    .line 60
    :cond_3
    check-cast v0, Landroid/net/Uri;

    .line 61
    .line 62
    aget v5, v10, v15

    .line 63
    .line 64
    if-lez v5, :cond_8

    .line 65
    .line 66
    move-object/from16 v1, p0

    .line 67
    .line 68
    iget-object v2, v1, Lׅ/ge;->B:Lׅ/bf1;

    .line 69
    .line 70
    invoke-virtual {v2, v0}, Lׅ/bf1;->у(Landroid/net/Uri;)Lׅ/rg1;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    instance-of v2, v0, Lׅ/ai1;

    .line 75
    .line 76
    if-nez v2, :cond_4

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_4
    invoke-interface {v0, v12}, Lׅ/rg1;->К(Z)Lׅ/rg1;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    instance-of v6, v0, Lׅ/qf1;

    .line 84
    .line 85
    if-nez v6, :cond_5

    .line 86
    .line 87
    const/4 v6, 0x0

    .line 88
    goto :goto_1

    .line 89
    :cond_5
    move v6, v5

    .line 90
    :goto_1
    instance-of v8, v2, Lׅ/cg1;

    .line 91
    .line 92
    if-eqz v8, :cond_7

    .line 93
    .line 94
    invoke-interface {v0}, Lׅ/ae1;->z0()Landroid/net/Uri;

    .line 95
    .line 96
    .line 97
    move-result-object v8

    .line 98
    invoke-interface {v0, v12, v8}, Lׅ/rg1;->k0(ZLandroid/net/Uri;)Landroid/net/Uri;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    move-object v8, v2

    .line 103
    move-object v2, v0

    .line 104
    :try_start_0
    move-object v0, v8

    .line 105
    check-cast v0, Lׅ/cg1;

    .line 106
    .line 107
    sget-object v12, Lׅ/a20;->О:Lׅ/mt1;

    .line 108
    .line 109
    iget-boolean v12, v12, Lׅ/hh;->А:Z
    :try_end_0
    .catch Lׅ/x20; {:try_start_0 .. :try_end_0} :catch_1

    .line 110
    .line 111
    move v1, v12

    .line 112
    move-object v12, v8

    .line 113
    move v8, v1

    .line 114
    move-object/from16 v1, p1

    .line 115
    .line 116
    :try_start_1
    invoke-interface/range {v0 .. v8}, Lׅ/cg1;->Н(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;[JIIILcom/maxmpz/audioplayer/rest/library/UriAndIds;Z)Lׅ/dx;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    if-eqz v0, :cond_7

    .line 121
    .line 122
    instance-of v1, v12, Lׅ/qg1;

    .line 123
    .line 124
    if-nez v1, :cond_7

    .line 125
    .line 126
    instance-of v1, v12, Lׅ/nf1;

    .line 127
    .line 128
    if-nez v1, :cond_7

    .line 129
    .line 130
    iget v1, v0, Lׅ/dx;->A:I

    .line 131
    .line 132
    iget-object v0, v0, Lׅ/dx;->B:[J

    .line 133
    .line 134
    invoke-virtual {v11, v0, v14, v1}, Lׅ/dx;->B([JII)V
    :try_end_1
    .catch Lׅ/x20; {:try_start_1 .. :try_end_1} :catch_0

    .line 135
    .line 136
    .line 137
    goto :goto_3

    .line 138
    :catch_0
    move-exception v0

    .line 139
    goto :goto_2

    .line 140
    :catch_1
    move-exception v0

    .line 141
    move-object v12, v8

    .line 142
    :goto_2
    instance-of v1, v12, Lׅ/qg1;

    .line 143
    .line 144
    if-nez v1, :cond_6

    .line 145
    .line 146
    instance-of v1, v12, Lׅ/nf1;

    .line 147
    .line 148
    if-nez v1, :cond_6

    .line 149
    .line 150
    iget-object v1, v0, Lׅ/ad;->A:Lׅ/dx;

    .line 151
    .line 152
    iget v2, v1, Lׅ/dx;->A:I

    .line 153
    .line 154
    iget-object v1, v1, Lׅ/dx;->B:[J

    .line 155
    .line 156
    invoke-virtual {v11, v1, v14, v2}, Lׅ/dx;->B([JII)V

    .line 157
    .line 158
    .line 159
    :cond_6
    new-instance v1, Lׅ/x20;

    .line 160
    .line 161
    iget-object v0, v0, Lׅ/v20;->B:Ljava/lang/String;

    .line 162
    .line 163
    invoke-direct {v1, v11, v0}, Lׅ/ad;-><init>(Lׅ/dx;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    throw v1

    .line 167
    :cond_7
    :goto_3
    add-int/2addr v4, v5

    .line 168
    :cond_8
    :goto_4
    add-int/lit8 v15, v15, 0x1

    .line 169
    .line 170
    move-object/from16 v7, p2

    .line 171
    .line 172
    const/4 v12, 0x1

    .line 173
    goto :goto_0

    .line 174
    :cond_9
    return-object v11

    .line 175
    :cond_a
    :goto_5
    const/4 v0, 0x0

    .line 176
    return-object v0
.end method

.method public final p0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->a1:Lׅ/ci0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public final r()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final u([I)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, -0x3

    .line 3
    aput v1, p1, v0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    const/4 v1, 0x2

    .line 7
    aput v1, p1, v0

    .line 8
    .line 9
    return-void
.end method

.method public final v1(I)[Lׅ/ai1;
    .locals 7

    .line 1
    invoke-virtual {p0}, Lׅ/yh1;->w1()[Lׅ/ai1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x1

    .line 7
    shl-int v1, v2, v1

    .line 8
    .line 9
    sub-int/2addr v1, v2

    .line 10
    and-int/2addr v1, p1

    .line 11
    invoke-static {v1}, Ljava/lang/Integer;->bitCount(I)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    new-array v1, v1, [Lׅ/ai1;

    .line 16
    .line 17
    array-length v3, v0

    .line 18
    const/4 v4, 0x0

    .line 19
    const/4 v5, 0x0

    .line 20
    :goto_0
    if-ge v4, v3, :cond_1

    .line 21
    .line 22
    shl-int v6, v2, v4

    .line 23
    .line 24
    and-int/2addr v6, p1

    .line 25
    if-eqz v6, :cond_0

    .line 26
    .line 27
    aget-object v6, v0, v4

    .line 28
    .line 29
    aput-object v6, v1, v5

    .line 30
    .line 31
    add-int/lit8 v5, v5, 0x1

    .line 32
    .line 33
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-static {v1}, Lkotlin/collections/ArraysKt;->C([Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    check-cast v1, [Lׅ/ai1;

    .line 40
    .line 41
    return-object v1
.end method

.method public final w(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/yh1;->о:Lׅ/zh1;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lׅ/zh1;->А(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final w0(Landroid/net/Uri;)Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    iget-object p1, p1, Lׅ/bf1;->A:Landroid/net/Uri;

    .line 4
    .line 5
    return-object p1
.end method

.method public final w1()[Lׅ/ai1;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/yh1;->o:[Lׅ/ai1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0xa

    .line 6
    .line 7
    new-array v0, v0, [Lׅ/ai1;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    iget-object v2, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 11
    .line 12
    invoke-virtual {v2}, Lׅ/bf1;->getAlbums()Lׅ/hd1;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    aput-object v3, v0, v1

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-virtual {v2}, Lׅ/bf1;->getArtists()Lׅ/od1;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    aput-object v3, v0, v1

    .line 24
    .line 25
    const/4 v1, 0x2

    .line 26
    invoke-virtual {v2}, Lׅ/bf1;->getAlbumArtists()Lׅ/ad1;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    aput-object v3, v0, v1

    .line 31
    .line 32
    const/4 v1, 0x3

    .line 33
    invoke-virtual {v2}, Lׅ/bf1;->getFolders()Lׅ/ne1;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    aput-object v3, v0, v1

    .line 38
    .line 39
    const/4 v1, 0x4

    .line 40
    invoke-virtual {v2}, Lׅ/bf1;->getGenres()Lׅ/ue1;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    aput-object v3, v0, v1

    .line 45
    .line 46
    const/4 v1, 0x5

    .line 47
    invoke-virtual {v2}, Lׅ/bf1;->getYears()Lׅ/ki1;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    aput-object v3, v0, v1

    .line 52
    .line 53
    const/4 v1, 0x6

    .line 54
    invoke-virtual {v2}, Lׅ/bf1;->getComposers()Lׅ/wd1;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    aput-object v3, v0, v1

    .line 59
    .line 60
    const/4 v1, 0x7

    .line 61
    invoke-virtual {v2}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    aput-object v3, v0, v1

    .line 66
    .line 67
    const/16 v1, 0x8

    .line 68
    .line 69
    invoke-virtual {v2}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    aput-object v3, v0, v1

    .line 74
    .line 75
    const/16 v1, 0x9

    .line 76
    .line 77
    invoke-virtual {v2}, Lׅ/bf1;->getStreamFiles()Lׅ/gi1;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    aput-object v2, v0, v1

    .line 82
    .line 83
    iput-object v0, p0, Lׅ/yh1;->o:[Lׅ/ai1;

    .line 84
    .line 85
    :cond_0
    return-object v0
.end method

.method public final y(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Z)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/yh1;->о:Lׅ/zh1;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lׅ/zh1;->В(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Z)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final z()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final К(Z)Lׅ/rg1;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final Х(Lׅ/ul0;Lׅ/ii1;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p1, p0, p2}, Lׅ/ul0;->a(Lׅ/ie1;Ljava/lang/Object;)Lׅ/ii1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final о(Landroid/net/Uri;)Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    iget-object p1, p1, Lׅ/bf1;->A:Landroid/net/Uri;

    .line 4
    .line 5
    return-object p1
.end method

.method public final х(Landroid/net/Uri;)J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method
