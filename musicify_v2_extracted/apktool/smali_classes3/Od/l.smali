.class public final synthetic LOd/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LOd/m$a;
.implements LC3/o;
.implements Landroidx/car/app/utils/RemoteUtils$b;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LOd/l;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, LOd/l;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LOd/l;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, LR3/z;

    .line 2
    .line 3
    iget-object v0, p0, LOd/l;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LR3/z$a;

    .line 6
    .line 7
    iget v1, v0, LR3/z$a;->a:I

    .line 8
    .line 9
    iget-object v2, p0, LOd/l;->b:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, LR3/q;

    .line 12
    .line 13
    iget-object p0, p0, LOd/l;->c:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p0, LR3/t;

    .line 16
    .line 17
    iget-object v0, v0, LR3/z$a;->b:LR3/v$b;

    .line 18
    .line 19
    invoke-interface {p1, v1, v0, v2, p0}, LR3/z;->i(ILR3/v$b;LR3/q;LR3/t;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Landroid/database/Cursor;

    .line 2
    .line 3
    iget-object v0, p0, LOd/l;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LOd/m;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    iget-object v2, p0, LOd/l;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, Ljava/util/HashMap;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    if-eqz v1, :cond_8

    .line 20
    .line 21
    invoke-interface {p1, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const/4 v3, 0x1

    .line 26
    invoke-interface {p1, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    sget-object v4, LKd/c$a;->REASON_UNKNOWN:LKd/c$a;

    .line 31
    .line 32
    invoke-virtual {v4}, LKd/c$a;->getNumber()I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    if-ne v3, v5, :cond_0

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_0
    sget-object v5, LKd/c$a;->MESSAGE_TOO_OLD:LKd/c$a;

    .line 40
    .line 41
    invoke-virtual {v5}, LKd/c$a;->getNumber()I

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    if-ne v3, v6, :cond_1

    .line 46
    .line 47
    :goto_1
    move-object v4, v5

    .line 48
    goto :goto_2

    .line 49
    :cond_1
    sget-object v5, LKd/c$a;->CACHE_FULL:LKd/c$a;

    .line 50
    .line 51
    invoke-virtual {v5}, LKd/c$a;->getNumber()I

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    if-ne v3, v6, :cond_2

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    sget-object v5, LKd/c$a;->PAYLOAD_TOO_BIG:LKd/c$a;

    .line 59
    .line 60
    invoke-virtual {v5}, LKd/c$a;->getNumber()I

    .line 61
    .line 62
    .line 63
    move-result v6

    .line 64
    if-ne v3, v6, :cond_3

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_3
    sget-object v5, LKd/c$a;->MAX_RETRIES_REACHED:LKd/c$a;

    .line 68
    .line 69
    invoke-virtual {v5}, LKd/c$a;->getNumber()I

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    if-ne v3, v6, :cond_4

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_4
    sget-object v5, LKd/c$a;->INVALID_PAYLOD:LKd/c$a;

    .line 77
    .line 78
    invoke-virtual {v5}, LKd/c$a;->getNumber()I

    .line 79
    .line 80
    .line 81
    move-result v6

    .line 82
    if-ne v3, v6, :cond_5

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_5
    sget-object v5, LKd/c$a;->SERVER_ERROR:LKd/c$a;

    .line 86
    .line 87
    invoke-virtual {v5}, LKd/c$a;->getNumber()I

    .line 88
    .line 89
    .line 90
    move-result v6

    .line 91
    if-ne v3, v6, :cond_6

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_6
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    const-string v5, "SQLiteEventStore"

    .line 99
    .line 100
    const-string v6, "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN"

    .line 101
    .line 102
    invoke-static {v5, v6, v3}, LLd/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    :goto_2
    const/4 v3, 0x2

    .line 106
    invoke-interface {p1, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 107
    .line 108
    .line 109
    move-result-wide v5

    .line 110
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    if-nez v3, :cond_7

    .line 115
    .line 116
    new-instance v3, Ljava/util/ArrayList;

    .line 117
    .line 118
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    :cond_7
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    check-cast v1, Ljava/util/List;

    .line 129
    .line 130
    new-instance v2, LKd/c;

    .line 131
    .line 132
    invoke-direct {v2, v5, v6, v4}, LKd/c;-><init>(JLKd/c$a;)V

    .line 133
    .line 134
    .line 135
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    goto/16 :goto_0

    .line 139
    .line 140
    :cond_8
    invoke-virtual {v2}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    iget-object v2, p0, LOd/l;->c:Ljava/lang/Object;

    .line 153
    .line 154
    check-cast v2, LKd/a$a;

    .line 155
    .line 156
    if-eqz v1, :cond_9

    .line 157
    .line 158
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    check-cast v1, Ljava/util/Map$Entry;

    .line 163
    .line 164
    sget v4, LKd/d;->c:I

    .line 165
    .line 166
    new-instance v4, Ljava/util/ArrayList;

    .line 167
    .line 168
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 169
    .line 170
    .line 171
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v4

    .line 175
    check-cast v4, Ljava/lang/String;

    .line 176
    .line 177
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    check-cast v1, Ljava/util/List;

    .line 182
    .line 183
    new-instance v5, LKd/d;

    .line 184
    .line 185
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-direct {v5, v4, v1}, LKd/d;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 190
    .line 191
    .line 192
    iget-object v1, v2, LKd/a$a;->b:Ljava/util/ArrayList;

    .line 193
    .line 194
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    goto :goto_3

    .line 198
    :cond_9
    iget-object p0, v0, LOd/m;->b:LQd/a;

    .line 199
    .line 200
    invoke-interface {p0}, LQd/a;->b()J

    .line 201
    .line 202
    .line 203
    move-result-wide p0

    .line 204
    invoke-virtual {v0}, LOd/m;->i()Landroid/database/sqlite/SQLiteDatabase;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 209
    .line 210
    .line 211
    :try_start_0
    new-array v4, v3, [Ljava/lang/String;

    .line 212
    .line 213
    const-string v5, "SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1"

    .line 214
    .line 215
    invoke-virtual {v1, v5, v4}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 216
    .line 217
    .line 218
    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 219
    :try_start_1
    invoke-interface {v4}, Landroid/database/Cursor;->moveToNext()Z

    .line 220
    .line 221
    .line 222
    invoke-interface {v4, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 223
    .line 224
    .line 225
    move-result-wide v5

    .line 226
    new-instance v3, LKd/f;

    .line 227
    .line 228
    invoke-direct {v3, v5, v6, p0, p1}, LKd/f;-><init>(JJ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 229
    .line 230
    .line 231
    :try_start_2
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 235
    .line 236
    .line 237
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 238
    .line 239
    .line 240
    iput-object v3, v2, LKd/a$a;->a:LKd/f;

    .line 241
    .line 242
    invoke-virtual {v0}, LOd/m;->i()Landroid/database/sqlite/SQLiteDatabase;

    .line 243
    .line 244
    .line 245
    move-result-object p0

    .line 246
    const-string p1, "PRAGMA page_count"

    .line 247
    .line 248
    invoke-virtual {p0, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 249
    .line 250
    .line 251
    move-result-object p0

    .line 252
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 253
    .line 254
    .line 255
    move-result-wide p0

    .line 256
    invoke-virtual {v0}, LOd/m;->i()Landroid/database/sqlite/SQLiteDatabase;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    const-string v3, "PRAGMA page_size"

    .line 261
    .line 262
    invoke-virtual {v1, v3}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 267
    .line 268
    .line 269
    move-result-wide v3

    .line 270
    mul-long/2addr v3, p0

    .line 271
    sget-object p0, LOd/e;->a:LOd/a;

    .line 272
    .line 273
    iget-wide p0, p0, LOd/a;->b:J

    .line 274
    .line 275
    new-instance v1, LKd/e;

    .line 276
    .line 277
    invoke-direct {v1, v3, v4, p0, p1}, LKd/e;-><init>(JJ)V

    .line 278
    .line 279
    .line 280
    new-instance p0, LKd/b;

    .line 281
    .line 282
    invoke-direct {p0, v1}, LKd/b;-><init>(LKd/e;)V

    .line 283
    .line 284
    .line 285
    iput-object p0, v2, LKd/a$a;->c:LKd/b;

    .line 286
    .line 287
    iget-object p0, v0, LOd/m;->e:LZh/a;

    .line 288
    .line 289
    invoke-interface {p0}, LZh/a;->get()Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object p0

    .line 293
    check-cast p0, Ljava/lang/String;

    .line 294
    .line 295
    iput-object p0, v2, LKd/a$a;->d:Ljava/lang/String;

    .line 296
    .line 297
    new-instance p0, LKd/a;

    .line 298
    .line 299
    iget-object p1, v2, LKd/a$a;->a:LKd/f;

    .line 300
    .line 301
    iget-object v0, v2, LKd/a$a;->b:Ljava/util/ArrayList;

    .line 302
    .line 303
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    iget-object v1, v2, LKd/a$a;->c:LKd/b;

    .line 308
    .line 309
    iget-object v2, v2, LKd/a$a;->d:Ljava/lang/String;

    .line 310
    .line 311
    invoke-direct {p0, p1, v0, v1, v2}, LKd/a;-><init>(LKd/f;Ljava/util/List;LKd/b;Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    return-object p0

    .line 315
    :catchall_0
    move-exception p0

    .line 316
    goto :goto_4

    .line 317
    :catchall_1
    move-exception p0

    .line 318
    :try_start_3
    invoke-interface {v4}, Landroid/database/Cursor;->close()V

    .line 319
    .line 320
    .line 321
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 322
    :goto_4
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 323
    .line 324
    .line 325
    throw p0
.end method

.method public call()Ljava/lang/Object;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LOd/l;->a:Ljava/lang/Object;

    .line 3
    .line 4
    check-cast v1, Landroidx/car/app/IOnDoneCallback;

    .line 5
    .line 6
    iget-object v2, p0, LOd/l;->b:Ljava/lang/Object;

    .line 7
    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    move-object v3, v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    :try_start_0
    new-instance v3, LA/a;

    .line 13
    .line 14
    invoke-direct {v3, v2}, LA/a;-><init>(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    :goto_0
    invoke-interface {v1, v3}, Landroidx/car/app/IOnDoneCallback;->onSuccess(LA/a;)V
    :try_end_0
    .catch LA/f; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    return-object v0

    .line 21
    :catch_0
    move-exception v2

    .line 22
    iget-object p0, p0, LOd/l;->c:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {v1, v2, p0}, Landroidx/car/app/utils/RemoteUtils;->e(Landroidx/car/app/IOnDoneCallback;Ljava/lang/Exception;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method
