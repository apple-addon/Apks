.class public final synthetic LOd/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LOd/m$a;
.implements LC3/o;
.implements LDh/e;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LOd/k;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LOd/k;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LOd/k;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LOd/k;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, LOd/k;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LOd/k;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, LOd/k;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LOd/k;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast p1, Ljava/lang/Throwable;

    .line 13
    .line 14
    sget p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->n0:I

    .line 15
    .line 16
    check-cast v2, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    check-cast v1, LG7/a;

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    const/4 p0, 0x1

    .line 27
    const/4 p1, 0x0

    .line 28
    check-cast v0, Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v2, v0, p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->r0(Ljava/lang/String;ZLjava/util/HashMap;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :pswitch_0
    check-cast p1, LR3/z;

    .line 35
    .line 36
    check-cast v2, LR3/z$a;

    .line 37
    .line 38
    iget p0, v2, LR3/z$a;->a:I

    .line 39
    .line 40
    check-cast v1, LR3/q;

    .line 41
    .line 42
    check-cast v0, LR3/t;

    .line 43
    .line 44
    iget-object v2, v2, LR3/z$a;->b:LR3/v$b;

    .line 45
    .line 46
    invoke-interface {p1, p0, v2, v1, v0}, LR3/z;->m(ILR3/v$b;LR3/q;LR3/t;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    nop

    .line 51
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Landroid/database/Cursor;

    .line 6
    .line 7
    iget-object v2, v0, LOd/k;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, LOd/m;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    :goto_0
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-eqz v3, :cond_c

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-interface {v1, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 22
    .line 23
    .line 24
    move-result-wide v4

    .line 25
    const/4 v6, 0x7

    .line 26
    invoke-interface {v1, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 27
    .line 28
    .line 29
    move-result v6

    .line 30
    const/4 v7, 0x1

    .line 31
    if-eqz v6, :cond_0

    .line 32
    .line 33
    move v6, v7

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    move v6, v3

    .line 36
    :goto_1
    new-instance v8, LHd/j$a;

    .line 37
    .line 38
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    new-instance v9, Ljava/util/HashMap;

    .line 42
    .line 43
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object v9, v8, LHd/j$a;->f:Ljava/util/HashMap;

    .line 47
    .line 48
    invoke-interface {v1, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v7

    .line 52
    if-eqz v7, :cond_b

    .line 53
    .line 54
    iput-object v7, v8, LHd/j$a;->a:Ljava/lang/String;

    .line 55
    .line 56
    const/4 v7, 0x2

    .line 57
    invoke-interface {v1, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 58
    .line 59
    .line 60
    move-result-wide v9

    .line 61
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    iput-object v7, v8, LHd/j$a;->d:Ljava/lang/Long;

    .line 66
    .line 67
    const/4 v7, 0x3

    .line 68
    invoke-interface {v1, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 69
    .line 70
    .line 71
    move-result-wide v9

    .line 72
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    iput-object v7, v8, LHd/j$a;->e:Ljava/lang/Long;

    .line 77
    .line 78
    const/4 v7, 0x4

    .line 79
    if-eqz v6, :cond_2

    .line 80
    .line 81
    new-instance v3, LHd/o;

    .line 82
    .line 83
    invoke-interface {v1, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v6

    .line 87
    if-nez v6, :cond_1

    .line 88
    .line 89
    sget-object v6, LOd/m;->f:LEd/c;

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_1
    new-instance v7, LEd/c;

    .line 93
    .line 94
    invoke-direct {v7, v6}, LEd/c;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    move-object v6, v7

    .line 98
    :goto_2
    const/4 v7, 0x5

    .line 99
    invoke-interface {v1, v7}, Landroid/database/Cursor;->getBlob(I)[B

    .line 100
    .line 101
    .line 102
    move-result-object v7

    .line 103
    invoke-direct {v3, v6, v7}, LHd/o;-><init>(LEd/c;[B)V

    .line 104
    .line 105
    .line 106
    iput-object v3, v8, LHd/j$a;->c:LHd/o;

    .line 107
    .line 108
    goto :goto_6

    .line 109
    :cond_2
    new-instance v6, LHd/o;

    .line 110
    .line 111
    invoke-interface {v1, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    if-nez v7, :cond_3

    .line 116
    .line 117
    sget-object v7, LOd/m;->f:LEd/c;

    .line 118
    .line 119
    goto :goto_3

    .line 120
    :cond_3
    new-instance v9, LEd/c;

    .line 121
    .line 122
    invoke-direct {v9, v7}, LEd/c;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    move-object v7, v9

    .line 126
    :goto_3
    invoke-virtual {v2}, LOd/m;->i()Landroid/database/sqlite/SQLiteDatabase;

    .line 127
    .line 128
    .line 129
    move-result-object v9

    .line 130
    const-string v10, "bytes"

    .line 131
    .line 132
    filled-new-array {v10}, [Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v11

    .line 136
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v10

    .line 140
    filled-new-array {v10}, [Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v13

    .line 144
    const/4 v15, 0x0

    .line 145
    const-string v16, "sequence_num"

    .line 146
    .line 147
    const-string v10, "event_payloads"

    .line 148
    .line 149
    const-string v12, "event_id = ?"

    .line 150
    .line 151
    const/4 v14, 0x0

    .line 152
    invoke-virtual/range {v9 .. v16}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 153
    .line 154
    .line 155
    move-result-object v9

    .line 156
    :try_start_0
    new-instance v10, Ljava/util/ArrayList;

    .line 157
    .line 158
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 159
    .line 160
    .line 161
    move v11, v3

    .line 162
    :goto_4
    invoke-interface {v9}, Landroid/database/Cursor;->moveToNext()Z

    .line 163
    .line 164
    .line 165
    move-result v12

    .line 166
    if-eqz v12, :cond_4

    .line 167
    .line 168
    invoke-interface {v9, v3}, Landroid/database/Cursor;->getBlob(I)[B

    .line 169
    .line 170
    .line 171
    move-result-object v12

    .line 172
    invoke-virtual {v10, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    array-length v12, v12

    .line 176
    add-int/2addr v11, v12

    .line 177
    goto :goto_4

    .line 178
    :cond_4
    new-array v11, v11, [B

    .line 179
    .line 180
    move v12, v3

    .line 181
    move v13, v12

    .line 182
    :goto_5
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 183
    .line 184
    .line 185
    move-result v14

    .line 186
    if-ge v12, v14, :cond_5

    .line 187
    .line 188
    invoke-virtual {v10, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v14

    .line 192
    check-cast v14, [B

    .line 193
    .line 194
    array-length v15, v14

    .line 195
    invoke-static {v14, v3, v11, v13, v15}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 196
    .line 197
    .line 198
    array-length v14, v14
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 199
    add-int/2addr v13, v14

    .line 200
    add-int/lit8 v12, v12, 0x1

    .line 201
    .line 202
    goto :goto_5

    .line 203
    :cond_5
    invoke-interface {v9}, Landroid/database/Cursor;->close()V

    .line 204
    .line 205
    .line 206
    invoke-direct {v6, v7, v11}, LHd/o;-><init>(LEd/c;[B)V

    .line 207
    .line 208
    .line 209
    iput-object v6, v8, LHd/j$a;->c:LHd/o;

    .line 210
    .line 211
    :goto_6
    const/4 v3, 0x6

    .line 212
    invoke-interface {v1, v3}, Landroid/database/Cursor;->isNull(I)Z

    .line 213
    .line 214
    .line 215
    move-result v6

    .line 216
    if-nez v6, :cond_6

    .line 217
    .line 218
    invoke-interface {v1, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 219
    .line 220
    .line 221
    move-result v3

    .line 222
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 223
    .line 224
    .line 225
    move-result-object v3

    .line 226
    iput-object v3, v8, LHd/j$a;->b:Ljava/lang/Integer;

    .line 227
    .line 228
    :cond_6
    const/16 v3, 0x8

    .line 229
    .line 230
    invoke-interface {v1, v3}, Landroid/database/Cursor;->isNull(I)Z

    .line 231
    .line 232
    .line 233
    move-result v6

    .line 234
    if-nez v6, :cond_7

    .line 235
    .line 236
    invoke-interface {v1, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 237
    .line 238
    .line 239
    move-result v3

    .line 240
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 241
    .line 242
    .line 243
    move-result-object v3

    .line 244
    iput-object v3, v8, LHd/j$a;->g:Ljava/lang/Integer;

    .line 245
    .line 246
    :cond_7
    const/16 v3, 0x9

    .line 247
    .line 248
    invoke-interface {v1, v3}, Landroid/database/Cursor;->isNull(I)Z

    .line 249
    .line 250
    .line 251
    move-result v6

    .line 252
    if-nez v6, :cond_8

    .line 253
    .line 254
    invoke-interface {v1, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v3

    .line 258
    iput-object v3, v8, LHd/j$a;->h:Ljava/lang/String;

    .line 259
    .line 260
    :cond_8
    const/16 v3, 0xa

    .line 261
    .line 262
    invoke-interface {v1, v3}, Landroid/database/Cursor;->isNull(I)Z

    .line 263
    .line 264
    .line 265
    move-result v6

    .line 266
    if-nez v6, :cond_9

    .line 267
    .line 268
    invoke-interface {v1, v3}, Landroid/database/Cursor;->getBlob(I)[B

    .line 269
    .line 270
    .line 271
    move-result-object v3

    .line 272
    iput-object v3, v8, LHd/j$a;->i:[B

    .line 273
    .line 274
    :cond_9
    const/16 v3, 0xb

    .line 275
    .line 276
    invoke-interface {v1, v3}, Landroid/database/Cursor;->isNull(I)Z

    .line 277
    .line 278
    .line 279
    move-result v6

    .line 280
    if-nez v6, :cond_a

    .line 281
    .line 282
    invoke-interface {v1, v3}, Landroid/database/Cursor;->getBlob(I)[B

    .line 283
    .line 284
    .line 285
    move-result-object v3

    .line 286
    iput-object v3, v8, LHd/j$a;->j:[B

    .line 287
    .line 288
    :cond_a
    invoke-virtual {v8}, LHd/j$a;->b()LHd/j;

    .line 289
    .line 290
    .line 291
    move-result-object v3

    .line 292
    new-instance v6, LOd/b;

    .line 293
    .line 294
    iget-object v7, v0, LOd/k;->d:Ljava/lang/Object;

    .line 295
    .line 296
    check-cast v7, LHd/l;

    .line 297
    .line 298
    invoke-direct {v6, v4, v5, v7, v3}, LOd/b;-><init>(JLHd/u;LHd/p;)V

    .line 299
    .line 300
    .line 301
    iget-object v3, v0, LOd/k;->c:Ljava/lang/Object;

    .line 302
    .line 303
    check-cast v3, Ljava/util/ArrayList;

    .line 304
    .line 305
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    goto/16 :goto_0

    .line 309
    .line 310
    :catchall_0
    move-exception v0

    .line 311
    invoke-interface {v9}, Landroid/database/Cursor;->close()V

    .line 312
    .line 313
    .line 314
    throw v0

    .line 315
    :cond_b
    new-instance v0, Ljava/lang/NullPointerException;

    .line 316
    .line 317
    const-string v1, "Null transportName"

    .line 318
    .line 319
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    throw v0

    .line 323
    :cond_c
    const/4 v0, 0x0

    .line 324
    return-object v0
.end method
