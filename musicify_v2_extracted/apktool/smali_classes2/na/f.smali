.class public final Lna/f;
.super Landroidx/room/x;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/pushclient/ChannelDatabase_Impl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/pushclient/ChannelDatabase_Impl;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lna/f;->a:Lcom/apple/android/music/pushclient/ChannelDatabase_Impl;

    .line 2
    .line 3
    const-string p1, "56546d9a9b5d52dcbfd17bc6b2fc083d"

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    const-string v1, "1915644011ed8ac1143f9ba028397784"

    .line 7
    .line 8
    invoke-direct {p0, v0, v1, p1}, Landroidx/room/x;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final createAllTables(Lo5/a;)V
    .locals 0

    .line 1
    const-string p0, "connection"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "CREATE TABLE IF NOT EXISTS `channel_subscriptions` (`environment` TEXT NOT NULL, `appId` TEXT NOT NULL, `channelId` TEXT NOT NULL, `replayCount` INTEGER, PRIMARY KEY(`environment`, `appId`, `channelId`))"

    .line 7
    .line 8
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "CREATE TABLE IF NOT EXISTS `channel_checkpoints` (`environment` TEXT NOT NULL, `appId` TEXT NOT NULL, `channelId` TEXT NOT NULL, `checkpoint` INTEGER NOT NULL, PRIMARY KEY(`environment`, `appId`, `channelId`))"

    .line 12
    .line 13
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "CREATE TABLE IF NOT EXISTS `channel_sequence` (`environment` TEXT NOT NULL, `sequenceNumber` INTEGER NOT NULL, PRIMARY KEY(`environment`))"

    .line 17
    .line 18
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 19
    .line 20
    .line 21
    const-string p0, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"

    .line 22
    .line 23
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 24
    .line 25
    .line 26
    const-string p0, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'1915644011ed8ac1143f9ba028397784\')"

    .line 27
    .line 28
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final dropAllTables(Lo5/a;)V
    .locals 0

    .line 1
    const-string p0, "connection"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "DROP TABLE IF EXISTS `channel_subscriptions`"

    .line 7
    .line 8
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "DROP TABLE IF EXISTS `channel_checkpoints`"

    .line 12
    .line 13
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "DROP TABLE IF EXISTS `channel_sequence`"

    .line 17
    .line 18
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final onCreate(Lo5/a;)V
    .locals 0

    .line 1
    const-string p0, "connection"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onOpen(Lo5/a;)V
    .locals 1

    .line 1
    const-string v0, "connection"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lna/f;->a:Lcom/apple/android/music/pushclient/ChannelDatabase_Impl;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Landroidx/room/w;->internalInitInvalidationTracker(Lo5/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onPostMigrate(Lo5/a;)V
    .locals 0

    .line 1
    const-string p0, "connection"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onPreMigrate(Lo5/a;)V
    .locals 0

    .line 1
    const-string p0, "connection"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lue/a;->g(Lo5/a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onValidateSchema(Lo5/a;)Landroidx/room/x$a;
    .locals 19

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "connection"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance v2, Lj5/j$a;

    .line 14
    .line 15
    const/4 v7, 0x1

    .line 16
    const/4 v3, 0x1

    .line 17
    const-string v4, "environment"

    .line 18
    .line 19
    const-string v5, "TEXT"

    .line 20
    .line 21
    const/4 v6, 0x0

    .line 22
    const/4 v8, 0x1

    .line 23
    invoke-direct/range {v2 .. v8}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 24
    .line 25
    .line 26
    const-string v3, "environment"

    .line 27
    .line 28
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    new-instance v4, Lj5/j$a;

    .line 32
    .line 33
    const/4 v9, 0x1

    .line 34
    const/4 v5, 0x2

    .line 35
    const-string v6, "appId"

    .line 36
    .line 37
    const-string v7, "TEXT"

    .line 38
    .line 39
    const/4 v8, 0x0

    .line 40
    const/4 v10, 0x1

    .line 41
    invoke-direct/range {v4 .. v10}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 42
    .line 43
    .line 44
    const-string v2, "appId"

    .line 45
    .line 46
    invoke-interface {v1, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    new-instance v5, Lj5/j$a;

    .line 50
    .line 51
    const/4 v6, 0x3

    .line 52
    const-string v7, "channelId"

    .line 53
    .line 54
    const-string v8, "TEXT"

    .line 55
    .line 56
    const/4 v9, 0x0

    .line 57
    const/4 v11, 0x1

    .line 58
    invoke-direct/range {v5 .. v11}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 59
    .line 60
    .line 61
    const-string v4, "channelId"

    .line 62
    .line 63
    invoke-interface {v1, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    new-instance v6, Lj5/j$a;

    .line 67
    .line 68
    const/4 v11, 0x0

    .line 69
    const/4 v7, 0x0

    .line 70
    const-string v8, "replayCount"

    .line 71
    .line 72
    const-string v9, "INTEGER"

    .line 73
    .line 74
    const/4 v10, 0x0

    .line 75
    const/4 v12, 0x1

    .line 76
    invoke-direct/range {v6 .. v12}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 77
    .line 78
    .line 79
    const-string v5, "replayCount"

    .line 80
    .line 81
    invoke-interface {v1, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    new-instance v5, Ljava/util/LinkedHashSet;

    .line 85
    .line 86
    invoke-direct {v5}, Ljava/util/LinkedHashSet;-><init>()V

    .line 87
    .line 88
    .line 89
    new-instance v6, Ljava/util/LinkedHashSet;

    .line 90
    .line 91
    invoke-direct {v6}, Ljava/util/LinkedHashSet;-><init>()V

    .line 92
    .line 93
    .line 94
    new-instance v7, Lj5/j;

    .line 95
    .line 96
    const-string v8, "channel_subscriptions"

    .line 97
    .line 98
    invoke-direct {v7, v8, v1, v5, v6}, Lj5/j;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/AbstractSet;Ljava/util/AbstractSet;)V

    .line 99
    .line 100
    .line 101
    invoke-static {v8, v0}, Lj5/j$b;->a(Ljava/lang/String;Lo5/a;)Lj5/j;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {v7, v1}, Lj5/j;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v5

    .line 109
    const-string v6, "\n Found:\n"

    .line 110
    .line 111
    const/4 v8, 0x0

    .line 112
    if-nez v5, :cond_0

    .line 113
    .line 114
    new-instance v0, Landroidx/room/x$a;

    .line 115
    .line 116
    new-instance v2, Ljava/lang/StringBuilder;

    .line 117
    .line 118
    const-string v3, "channel_subscriptions(com.apple.android.music.pushclient.ChannelSubscriptionEntity).\n Expected:\n"

    .line 119
    .line 120
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-direct {v0, v8, v1}, Landroidx/room/x$a;-><init>(ZLjava/lang/String;)V

    .line 137
    .line 138
    .line 139
    return-object v0

    .line 140
    :cond_0
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 141
    .line 142
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 143
    .line 144
    .line 145
    new-instance v9, Lj5/j$a;

    .line 146
    .line 147
    const/4 v14, 0x1

    .line 148
    const/4 v10, 0x1

    .line 149
    const-string v11, "environment"

    .line 150
    .line 151
    const-string v12, "TEXT"

    .line 152
    .line 153
    const/4 v13, 0x0

    .line 154
    const/4 v15, 0x1

    .line 155
    invoke-direct/range {v9 .. v15}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 156
    .line 157
    .line 158
    invoke-interface {v1, v3, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    new-instance v10, Lj5/j$a;

    .line 162
    .line 163
    const/4 v11, 0x2

    .line 164
    const-string v12, "appId"

    .line 165
    .line 166
    const-string v13, "TEXT"

    .line 167
    .line 168
    const/4 v14, 0x0

    .line 169
    const/16 v16, 0x1

    .line 170
    .line 171
    invoke-direct/range {v10 .. v16}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 172
    .line 173
    .line 174
    invoke-interface {v1, v2, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    new-instance v11, Lj5/j$a;

    .line 178
    .line 179
    const/4 v12, 0x3

    .line 180
    const-string v13, "channelId"

    .line 181
    .line 182
    const-string v14, "TEXT"

    .line 183
    .line 184
    const/4 v15, 0x0

    .line 185
    const/16 v17, 0x1

    .line 186
    .line 187
    invoke-direct/range {v11 .. v17}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 188
    .line 189
    .line 190
    invoke-interface {v1, v4, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    new-instance v12, Lj5/j$a;

    .line 194
    .line 195
    const/4 v13, 0x0

    .line 196
    const-string v14, "checkpoint"

    .line 197
    .line 198
    const-string v15, "INTEGER"

    .line 199
    .line 200
    const/16 v16, 0x0

    .line 201
    .line 202
    const/16 v18, 0x1

    .line 203
    .line 204
    invoke-direct/range {v12 .. v18}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 205
    .line 206
    .line 207
    const-string v2, "checkpoint"

    .line 208
    .line 209
    invoke-interface {v1, v2, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 213
    .line 214
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 215
    .line 216
    .line 217
    new-instance v4, Ljava/util/LinkedHashSet;

    .line 218
    .line 219
    invoke-direct {v4}, Ljava/util/LinkedHashSet;-><init>()V

    .line 220
    .line 221
    .line 222
    new-instance v5, Lj5/j;

    .line 223
    .line 224
    const-string v7, "channel_checkpoints"

    .line 225
    .line 226
    invoke-direct {v5, v7, v1, v2, v4}, Lj5/j;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/AbstractSet;Ljava/util/AbstractSet;)V

    .line 227
    .line 228
    .line 229
    invoke-static {v7, v0}, Lj5/j$b;->a(Ljava/lang/String;Lo5/a;)Lj5/j;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    invoke-virtual {v5, v1}, Lj5/j;->equals(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result v2

    .line 237
    if-nez v2, :cond_1

    .line 238
    .line 239
    new-instance v0, Landroidx/room/x$a;

    .line 240
    .line 241
    new-instance v2, Ljava/lang/StringBuilder;

    .line 242
    .line 243
    const-string v3, "channel_checkpoints(com.apple.android.music.pushclient.ChannelCheckpointEntity).\n Expected:\n"

    .line 244
    .line 245
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 249
    .line 250
    .line 251
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 252
    .line 253
    .line 254
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 255
    .line 256
    .line 257
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    invoke-direct {v0, v8, v1}, Landroidx/room/x$a;-><init>(ZLjava/lang/String;)V

    .line 262
    .line 263
    .line 264
    return-object v0

    .line 265
    :cond_1
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 266
    .line 267
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 268
    .line 269
    .line 270
    new-instance v9, Lj5/j$a;

    .line 271
    .line 272
    const/4 v14, 0x1

    .line 273
    const/4 v10, 0x1

    .line 274
    const-string v11, "environment"

    .line 275
    .line 276
    const-string v12, "TEXT"

    .line 277
    .line 278
    const/4 v13, 0x0

    .line 279
    const/4 v15, 0x1

    .line 280
    invoke-direct/range {v9 .. v15}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 281
    .line 282
    .line 283
    invoke-interface {v1, v3, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    new-instance v10, Lj5/j$a;

    .line 287
    .line 288
    const/4 v11, 0x0

    .line 289
    const-string v12, "sequenceNumber"

    .line 290
    .line 291
    const-string v13, "INTEGER"

    .line 292
    .line 293
    const/4 v14, 0x0

    .line 294
    const/16 v16, 0x1

    .line 295
    .line 296
    invoke-direct/range {v10 .. v16}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 297
    .line 298
    .line 299
    const-string v2, "sequenceNumber"

    .line 300
    .line 301
    invoke-interface {v1, v2, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 305
    .line 306
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 307
    .line 308
    .line 309
    new-instance v3, Ljava/util/LinkedHashSet;

    .line 310
    .line 311
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    .line 312
    .line 313
    .line 314
    new-instance v4, Lj5/j;

    .line 315
    .line 316
    const-string v5, "channel_sequence"

    .line 317
    .line 318
    invoke-direct {v4, v5, v1, v2, v3}, Lj5/j;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/AbstractSet;Ljava/util/AbstractSet;)V

    .line 319
    .line 320
    .line 321
    invoke-static {v5, v0}, Lj5/j$b;->a(Ljava/lang/String;Lo5/a;)Lj5/j;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    invoke-virtual {v4, v0}, Lj5/j;->equals(Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result v1

    .line 329
    if-nez v1, :cond_2

    .line 330
    .line 331
    new-instance v1, Landroidx/room/x$a;

    .line 332
    .line 333
    new-instance v2, Ljava/lang/StringBuilder;

    .line 334
    .line 335
    const-string v3, "channel_sequence(com.apple.android.music.pushclient.ChannelSequenceEntity).\n Expected:\n"

    .line 336
    .line 337
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 338
    .line 339
    .line 340
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 341
    .line 342
    .line 343
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 344
    .line 345
    .line 346
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 347
    .line 348
    .line 349
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    invoke-direct {v1, v8, v0}, Landroidx/room/x$a;-><init>(ZLjava/lang/String;)V

    .line 354
    .line 355
    .line 356
    return-object v1

    .line 357
    :cond_2
    new-instance v0, Landroidx/room/x$a;

    .line 358
    .line 359
    const/4 v1, 0x1

    .line 360
    const/4 v2, 0x0

    .line 361
    invoke-direct {v0, v1, v2}, Landroidx/room/x$a;-><init>(ZLjava/lang/String;)V

    .line 362
    .line 363
    .line 364
    return-object v0
.end method
