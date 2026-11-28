.class public final synthetic LG8/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:LG8/x;

.field public final synthetic b:Lcom/apple/android/music/model/BaseContentItem;


# direct methods
.method public synthetic constructor <init>(LG8/x;Lcom/apple/android/music/model/BaseContentItem;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG8/q;->a:LG8/x;

    .line 5
    .line 6
    iput-object p2, p0, LG8/q;->b:Lcom/apple/android/music/model/BaseContentItem;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LG8/q;->a:LG8/x;

    .line 4
    .line 5
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->isOpen()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_4

    .line 14
    .line 15
    iget-object p0, p0, LG8/q;->b:Lcom/apple/android/music/model/BaseContentItem;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    const/16 v4, 0x1b

    .line 22
    .line 23
    if-eq v3, v4, :cond_0

    .line 24
    .line 25
    const/16 v4, 0x1e

    .line 26
    .line 27
    if-eq v3, v4, :cond_0

    .line 28
    .line 29
    const/16 v4, 0x24

    .line 30
    .line 31
    if-eq v3, v4, :cond_0

    .line 32
    .line 33
    iget-object v4, v2, LG8/x;->b:Ljava/util/concurrent/ExecutorService;

    .line 34
    .line 35
    packed-switch v3, :pswitch_data_0

    .line 36
    .line 37
    .line 38
    goto/16 :goto_0

    .line 39
    .line 40
    :pswitch_0
    new-instance v3, LG8/r;

    .line 41
    .line 42
    invoke-direct {v3, v2, v1}, LG8/r;-><init>(Ljava/lang/Object;I)V

    .line 43
    .line 44
    .line 45
    new-instance v5, LEa/m;

    .line 46
    .line 47
    invoke-direct {v5, v2, v0}, LEa/m;-><init>(Ljava/lang/Object;I)V

    .line 48
    .line 49
    .line 50
    new-instance v2, LN6/f$a;

    .line 51
    .line 52
    invoke-direct {v2}, LN6/f$a;-><init>()V

    .line 53
    .line 54
    .line 55
    iput-boolean v0, v2, LN6/f$a;->n:Z

    .line 56
    .line 57
    iput-boolean v1, v2, LN6/h$a;->f:Z

    .line 58
    .line 59
    sget-object v0, LN6/g$a;->None:LN6/g$a;

    .line 60
    .line 61
    iput-object v0, v2, LN6/h$a;->c:LN6/g$a;

    .line 62
    .line 63
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-eqz v0, :cond_5

    .line 68
    .line 69
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbumArtist:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 70
    .line 71
    sget-object v6, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 74
    .line 75
    .line 76
    move-result-wide v7

    .line 77
    new-instance p0, LM6/d;

    .line 78
    .line 79
    invoke-direct {p0, v1, v6, v7, v8}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 80
    .line 81
    .line 82
    new-instance v1, LN6/f;

    .line 83
    .line 84
    invoke-direct {v1, v2}, LN6/f;-><init>(LN6/f$a;)V

    .line 85
    .line 86
    .line 87
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 88
    .line 89
    invoke-virtual {v0, p0, v1}, Lcom/apple/android/medialibrary/library/a;->k(LM6/d;LN6/g;)Lzh/m;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    sget-object v0, LWh/a;->a:LOh/o;

    .line 94
    .line 95
    new-instance v0, LOh/d;

    .line 96
    .line 97
    invoke-direct {v0, v4}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, v0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    invoke-virtual {p0, v3, v5}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 105
    .line 106
    .line 107
    goto/16 :goto_0

    .line 108
    .line 109
    :pswitch_1
    new-instance v3, LG8/s;

    .line 110
    .line 111
    invoke-direct {v3, v2, v1}, LG8/s;-><init>(Ljava/lang/Object;I)V

    .line 112
    .line 113
    .line 114
    new-instance v5, LG8/t;

    .line 115
    .line 116
    invoke-direct {v5, v2, v1}, LG8/t;-><init>(Ljava/lang/Object;I)V

    .line 117
    .line 118
    .line 119
    new-instance v2, LN6/f$a;

    .line 120
    .line 121
    invoke-direct {v2}, LN6/f$a;-><init>()V

    .line 122
    .line 123
    .line 124
    iput-boolean v0, v2, LN6/f$a;->n:Z

    .line 125
    .line 126
    iput-boolean v1, v2, LN6/h$a;->f:Z

    .line 127
    .line 128
    sget-object v0, LN6/g$a;->None:LN6/g$a;

    .line 129
    .line 130
    iput-object v0, v2, LN6/h$a;->c:LN6/g$a;

    .line 131
    .line 132
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    if-eqz v0, :cond_5

    .line 137
    .line 138
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 139
    .line 140
    sget-object v6, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 141
    .line 142
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 143
    .line 144
    .line 145
    move-result-wide v7

    .line 146
    new-instance p0, LM6/d;

    .line 147
    .line 148
    invoke-direct {p0, v1, v6, v7, v8}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 149
    .line 150
    .line 151
    new-instance v1, LN6/f;

    .line 152
    .line 153
    invoke-direct {v1, v2}, LN6/f;-><init>(LN6/f$a;)V

    .line 154
    .line 155
    .line 156
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 157
    .line 158
    invoke-virtual {v0, p0, v1}, Lcom/apple/android/medialibrary/library/a;->e(LM6/d;LN6/g;)Lzh/m;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    sget-object v0, LWh/a;->a:LOh/o;

    .line 163
    .line 164
    new-instance v0, LOh/d;

    .line 165
    .line 166
    invoke-direct {v0, v4}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p0, v0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    invoke-virtual {p0, v3, v5}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 174
    .line 175
    .line 176
    goto/16 :goto_0

    .line 177
    .line 178
    :pswitch_2
    new-instance v3, LG8/v;

    .line 179
    .line 180
    invoke-direct {v3, v2}, LG8/v;-><init>(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    new-instance v5, LG8/w;

    .line 184
    .line 185
    invoke-direct {v5, v2, v1}, LG8/w;-><init>(Ljava/lang/Object;I)V

    .line 186
    .line 187
    .line 188
    new-instance v2, LN6/f$a;

    .line 189
    .line 190
    invoke-direct {v2}, LN6/f$a;-><init>()V

    .line 191
    .line 192
    .line 193
    iput-boolean v0, v2, LN6/f$a;->n:Z

    .line 194
    .line 195
    iput-boolean v1, v2, LN6/h$a;->f:Z

    .line 196
    .line 197
    sget-object v0, LN6/g$a;->None:LN6/g$a;

    .line 198
    .line 199
    iput-object v0, v2, LN6/h$a;->c:LN6/g$a;

    .line 200
    .line 201
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    if-eqz v0, :cond_5

    .line 206
    .line 207
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbum:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 208
    .line 209
    sget-object v6, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 210
    .line 211
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 212
    .line 213
    .line 214
    move-result-wide v7

    .line 215
    new-instance p0, LM6/d;

    .line 216
    .line 217
    invoke-direct {p0, v1, v6, v7, v8}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 218
    .line 219
    .line 220
    new-instance v1, LN6/f;

    .line 221
    .line 222
    invoke-direct {v1, v2}, LN6/f;-><init>(LN6/f$a;)V

    .line 223
    .line 224
    .line 225
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 226
    .line 227
    invoke-virtual {v0, p0, v1}, Lcom/apple/android/medialibrary/library/a;->d(LM6/d;LN6/g;)Lzh/m;

    .line 228
    .line 229
    .line 230
    move-result-object p0

    .line 231
    sget-object v0, LWh/a;->a:LOh/o;

    .line 232
    .line 233
    new-instance v0, LOh/d;

    .line 234
    .line 235
    invoke-direct {v0, v4}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {p0, v0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 239
    .line 240
    .line 241
    move-result-object p0

    .line 242
    invoke-virtual {p0, v3, v5}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 243
    .line 244
    .line 245
    goto :goto_0

    .line 246
    :cond_0
    :pswitch_3
    const-string v1, "downloadable_item"

    .line 247
    .line 248
    invoke-virtual {v2, p0, v1}, LG8/x;->t(Lcom/apple/android/music/model/BaseContentItem;Ljava/lang/String;)LG8/A;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    sget-object v3, LG8/A;->NONE:LG8/A;

    .line 253
    .line 254
    if-eq v1, v3, :cond_3

    .line 255
    .line 256
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 261
    .line 262
    .line 263
    move-result-wide v3

    .line 264
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 265
    .line 266
    .line 267
    move-result-object v3

    .line 268
    filled-new-array {v3}, [Ljava/lang/Long;

    .line 269
    .line 270
    .line 271
    move-result-object v3

    .line 272
    const-string v4, "DELETE FROM downloadable_item WHERE downloadable_item.persistent_id = ?"

    .line 273
    .line 274
    invoke-virtual {v1, v4, v3}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 278
    .line 279
    .line 280
    move-result-object v1

    .line 281
    invoke-virtual {v2, v1, v0}, LG8/x;->v(Landroid/database/sqlite/SQLiteDatabase;Z)Z

    .line 282
    .line 283
    .line 284
    instance-of v0, p0, LH8/b;

    .line 285
    .line 286
    if-eqz v0, :cond_1

    .line 287
    .line 288
    check-cast p0, LH8/b;

    .line 289
    .line 290
    invoke-virtual {v2, p0}, LG8/x;->o(LH8/b;)V

    .line 291
    .line 292
    .line 293
    goto :goto_0

    .line 294
    :cond_1
    instance-of v0, p0, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 295
    .line 296
    if-eqz v0, :cond_2

    .line 297
    .line 298
    check-cast p0, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 299
    .line 300
    invoke-static {p0}, LG/b;->h(Lcom/apple/android/music/model/BasePlaybackItem;)LH8/b;

    .line 301
    .line 302
    .line 303
    move-result-object p0

    .line 304
    invoke-virtual {v2, p0}, LG8/x;->o(LH8/b;)V

    .line 305
    .line 306
    .line 307
    goto :goto_0

    .line 308
    :cond_2
    const-string p0, "removeFromQueue() ERROR contentItem is not a DownloadQueueItem"

    .line 309
    .line 310
    invoke-virtual {v2, p0}, LG8/x;->k(Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    goto :goto_0

    .line 314
    :cond_3
    const-string p0, "removeFromQueue() ERROR item is not in the queue anymore"

    .line 315
    .line 316
    invoke-virtual {v2, p0}, LG8/x;->k(Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    goto :goto_0

    .line 320
    :cond_4
    const-string p0, "removeFromQueue() ERROR writableDatabase is not OPEN"

    .line 321
    .line 322
    invoke-virtual {v2, p0}, LG8/x;->k(Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    :cond_5
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 326
    .line 327
    return-object p0

    .line 328
    nop

    .line 329
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_2
        :pswitch_0
    .end packed-switch
.end method
