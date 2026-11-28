.class public final Lcom/apple/android/music/player/B0;
.super Lcom/apple/android/music/player/F0;
.source "MusicApp"


# static fields
.field public static final synthetic b:I


# instance fields
.field public a:J


# virtual methods
.method public final a(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V
    .locals 0

    .line 1
    invoke-interface {p1, p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->removeListener(Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;)V

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->addListener(Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final b(Lcom/apple/android/music/playback/model/PlayerQueueItem;)V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-wide v1, p0, Lcom/apple/android/music/player/B0;->a:J

    .line 3
    .line 4
    const-wide/16 v3, 0x0

    .line 5
    .line 6
    cmp-long v1, v1, v3

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v1, v0

    .line 13
    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 14
    .line 15
    .line 16
    move-result-wide v5

    .line 17
    iget-wide v7, p0, Lcom/apple/android/music/player/B0;->a:J

    .line 18
    .line 19
    sub-long/2addr v5, v7

    .line 20
    if-eqz v1, :cond_8

    .line 21
    .line 22
    const-wide/16 v1, 0x1388

    .line 23
    .line 24
    cmp-long p0, v5, v1

    .line 25
    .line 26
    if-lez p0, :cond_8

    .line 27
    .line 28
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPersistentId()J

    .line 33
    .line 34
    .line 35
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isLiveRadio()Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    if-nez p0, :cond_7

    .line 44
    .line 45
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 46
    .line 47
    .line 48
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPersistentId()J

    .line 53
    .line 54
    .line 55
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    const/4 v1, 0x0

    .line 60
    if-nez p0, :cond_1

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_1
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPersistentId()J

    .line 68
    .line 69
    .line 70
    move-result-wide v5

    .line 71
    cmp-long p0, v5, v3

    .line 72
    .line 73
    if-lez p0, :cond_2

    .line 74
    .line 75
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 76
    .line 77
    sget-object v1, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 78
    .line 79
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPersistentId()J

    .line 84
    .line 85
    .line 86
    move-result-wide v2

    .line 87
    new-instance v4, LM6/d;

    .line 88
    .line 89
    invoke-direct {v4, p0, v1, v2, v3}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 90
    .line 91
    .line 92
    :goto_1
    move-object v1, v4

    .line 93
    goto :goto_2

    .line 94
    :cond_2
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    if-eqz p0, :cond_3

    .line 103
    .line 104
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 113
    .line 114
    .line 115
    move-result p0

    .line 116
    if-lez p0, :cond_3

    .line 117
    .line 118
    :try_start_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 127
    .line 128
    .line 129
    move-result-wide v1
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 130
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 131
    .line 132
    sget-object v3, LM6/d$b;->ID_TYPE_SUBSCRIPTION_STORE_ID:LM6/d$b;

    .line 133
    .line 134
    new-instance v4, LM6/d;

    .line 135
    .line 136
    invoke-direct {v4, p0, v3, v1, v2}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 137
    .line 138
    .line 139
    goto :goto_1

    .line 140
    :catch_0
    :cond_3
    :goto_2
    if-nez v1, :cond_4

    .line 141
    .line 142
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPersistentId()J

    .line 147
    .line 148
    .line 149
    goto/16 :goto_4

    .line 150
    .line 151
    :cond_4
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    if-nez p0, :cond_5

    .line 156
    .line 157
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPersistentId()J

    .line 162
    .line 163
    .line 164
    goto/16 :goto_4

    .line 165
    .line 166
    :cond_5
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 171
    .line 172
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 173
    .line 174
    .line 175
    move-result p1

    .line 176
    if-nez p1, :cond_6

    .line 177
    .line 178
    new-instance p1, LA6/b;

    .line 179
    .line 180
    new-instance v1, Ljava/lang/StringBuilder;

    .line 181
    .line 182
    const-string v2, "addItemToHistoryPlaylist error, state = "

    .line 183
    .line 184
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 188
    .line 189
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    goto :goto_3

    .line 204
    :cond_6
    iget-object p1, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 205
    .line 206
    new-instance v2, LI6/b;

    .line 207
    .line 208
    iget-object v3, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 209
    .line 210
    iget-object v3, v3, LE5/b;->a:Ljava/lang/Object;

    .line 211
    .line 212
    check-cast v3, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 213
    .line 214
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 215
    .line 216
    .line 217
    move-result v3

    .line 218
    const-string v4, "b"

    .line 219
    .line 220
    invoke-direct {v2, v3, v4, p0}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 221
    .line 222
    .line 223
    iput-object p1, v2, LI6/b;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 224
    .line 225
    iput-object v1, v2, LI6/b;->g:LM6/d;

    .line 226
    .line 227
    sget-object p1, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 228
    .line 229
    sget-object v1, LWh/a;->a:LOh/o;

    .line 230
    .line 231
    new-instance v1, LOh/d;

    .line 232
    .line 233
    invoke-direct {v1, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v2, v1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 237
    .line 238
    .line 239
    move-result-object p1

    .line 240
    new-instance v1, LG6/i;

    .line 241
    .line 242
    iget-object v3, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 243
    .line 244
    invoke-direct {v1, v2, v3}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 245
    .line 246
    .line 247
    new-instance v4, LMh/f;

    .line 248
    .line 249
    invoke-direct {v4, p1, v1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 250
    .line 251
    .line 252
    new-instance p1, LG6/h;

    .line 253
    .line 254
    invoke-direct {p1, v2, v3}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 255
    .line 256
    .line 257
    new-instance v1, LMh/d;

    .line 258
    .line 259
    invoke-direct {v1, v4, p1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 260
    .line 261
    .line 262
    new-instance p1, LG6/j;

    .line 263
    .line 264
    invoke-direct {p1, v2, v3}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 265
    .line 266
    .line 267
    new-instance v2, LMh/g;

    .line 268
    .line 269
    invoke-direct {v2, v1, p1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 270
    .line 271
    .line 272
    new-instance p1, LA6/g;

    .line 273
    .line 274
    invoke-direct {p1, p0, v0}, LA6/g;-><init>(Ljava/lang/Object;I)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v2, p1}, Lzh/m;->f(LDh/g;)LMh/i;

    .line 278
    .line 279
    .line 280
    move-result-object p0

    .line 281
    :goto_3
    new-instance p1, Lcom/apple/android/music/player/A0;

    .line 282
    .line 283
    invoke-direct {p1, v0}, LSh/b;-><init>(I)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {p0, p1}, Lzh/m;->b(Lzh/o;)V

    .line 287
    .line 288
    .line 289
    :cond_7
    :goto_4
    return-void

    .line 290
    :cond_8
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 291
    .line 292
    .line 293
    move-result-object p0

    .line 294
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPersistentId()J

    .line 295
    .line 296
    .line 297
    return-void
.end method

.method public final onCurrentItemChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Lcom/apple/android/music/player/B0;->b(Lcom/apple/android/music/playback/model/PlayerQueueItem;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 7
    .line 8
    .line 9
    move-result-wide p1

    .line 10
    iput-wide p1, p0, Lcom/apple/android/music/player/B0;->a:J

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final onItemEnded(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;J)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/apple/android/music/player/B0;->b(Lcom/apple/android/music/playback/model/PlayerQueueItem;)V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 5
    .line 6
    .line 7
    move-result-wide p1

    .line 8
    iput-wide p1, p0, Lcom/apple/android/music/player/B0;->a:J

    .line 9
    .line 10
    return-void
.end method

.method public final onPlaybackStateChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;II)V
    .locals 0

    .line 1
    const/4 p2, 0x1

    .line 2
    if-ne p3, p2, :cond_0

    .line 3
    .line 4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 5
    .line 6
    .line 7
    move-result-wide p1

    .line 8
    iput-wide p1, p0, Lcom/apple/android/music/player/B0;->a:J

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/B0;->b(Lcom/apple/android/music/playback/model/PlayerQueueItem;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    const-wide/16 p1, 0x0

    .line 21
    .line 22
    iput-wide p1, p0, Lcom/apple/android/music/player/B0;->a:J

    .line 23
    .line 24
    return-void
.end method
