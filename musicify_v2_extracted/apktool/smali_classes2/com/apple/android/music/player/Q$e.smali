.class public final Lcom/apple/android/music/player/Q$e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/Q;->onCurrentItemChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.player.MediaPlaybackManager$onCurrentItemChanged$1"
    f = "MediaPlaybackManager.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/playback/model/PlayerQueueItem;

.field public final synthetic b:Lcom/apple/android/music/playback/model/PlayerQueueItem;

.field public final synthetic c:Lcom/apple/android/music/player/Q;

.field public final synthetic d:Lcom/apple/android/music/playback/controller/MediaPlayerController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/model/PlayerQueueItem;Lcom/apple/android/music/playback/model/PlayerQueueItem;Lcom/apple/android/music/player/Q;Lcom/apple/android/music/playback/controller/MediaPlayerController;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            "Lcom/apple/android/music/player/Q;",
            "Lcom/apple/android/music/playback/controller/MediaPlayerController;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/Q$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/Q$e;->a:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/Q$e;->b:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/Q$e;->c:Lcom/apple/android/music/player/Q;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/player/Q$e;->d:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/player/Q$e;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/player/Q$e;->c:Lcom/apple/android/music/player/Q;

    .line 4
    .line 5
    iget-object v4, p0, Lcom/apple/android/music/player/Q$e;->d:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/player/Q$e;->a:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/player/Q$e;->b:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/player/Q$e;-><init>(Lcom/apple/android/music/playback/model/PlayerQueueItem;Lcom/apple/android/music/playback/model/PlayerQueueItem;Lcom/apple/android/music/player/Q;Lcom/apple/android/music/playback/controller/MediaPlayerController;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/Q$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/Q$e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/Q$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/player/Q$e;->a:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/Q$e;->b:Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    :cond_1
    if-eqz p1, :cond_2

    .line 33
    .line 34
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 35
    .line 36
    .line 37
    move-result-wide v1

    .line 38
    new-instance v3, Ljava/lang/Long;

    .line 39
    .line 40
    invoke-direct {v3, v1, v2}, Ljava/lang/Long;-><init>(J)V

    .line 41
    .line 42
    .line 43
    :cond_2
    if-eqz v0, :cond_3

    .line 44
    .line 45
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 46
    .line 47
    .line 48
    move-result-wide v1

    .line 49
    new-instance v3, Ljava/lang/Long;

    .line 50
    .line 51
    invoke-direct {v3, v1, v2}, Ljava/lang/Long;-><init>(J)V

    .line 52
    .line 53
    .line 54
    :cond_3
    iget-object v7, p0, Lcom/apple/android/music/player/Q$e;->c:Lcom/apple/android/music/player/Q;

    .line 55
    .line 56
    iget-object v1, v7, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 57
    .line 58
    new-instance v2, Landroid/os/Bundle;

    .line 59
    .line 60
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1, v2}, Lcom/apple/android/music/player/m0;->j(Landroid/os/Bundle;)V

    .line 64
    .line 65
    .line 66
    sget-object v1, Lz3/W;->d:Lz3/W;

    .line 67
    .line 68
    iput-object v1, v7, Lcom/apple/android/music/player/Q;->e:Lz3/W;

    .line 69
    .line 70
    const/4 v1, 0x0

    .line 71
    if-eqz v0, :cond_16

    .line 72
    .line 73
    sget-object v2, Lcom/apple/android/music/player/P;->a:Lcom/apple/android/music/player/P;

    .line 74
    .line 75
    iget-object p0, p0, Lcom/apple/android/music/player/Q$e;->d:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 76
    .line 77
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    .line 79
    .line 80
    invoke-static {p0, v0}, Lcom/apple/android/music/player/P;->e(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;)Lz3/w;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    const/4 v2, 0x0

    .line 85
    if-eqz p0, :cond_4

    .line 86
    .line 87
    iget-object v3, p0, Lz3/w;->d:Lz3/y;

    .line 88
    .line 89
    if-eqz v3, :cond_4

    .line 90
    .line 91
    iget-object v3, v3, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_4
    move-object v3, v2

    .line 95
    :goto_0
    if-eqz p0, :cond_5

    .line 96
    .line 97
    invoke-virtual {p0}, Lz3/w;->hashCode()I

    .line 98
    .line 99
    .line 100
    :cond_5
    const/16 v4, -0x3e7

    .line 101
    .line 102
    if-eqz p0, :cond_6

    .line 103
    .line 104
    iget-object v5, p0, Lz3/w;->d:Lz3/y;

    .line 105
    .line 106
    if-eqz v5, :cond_6

    .line 107
    .line 108
    iget-object v5, v5, Lz3/y;->J:Landroid/os/Bundle;

    .line 109
    .line 110
    if-eqz v5, :cond_6

    .line 111
    .line 112
    const-string v6, "com.apple.android.music.playback.metadata.LIKE_STATE"

    .line 113
    .line 114
    invoke-virtual {v5, v6, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 115
    .line 116
    .line 117
    move-result v5

    .line 118
    new-instance v6, Ljava/lang/Integer;

    .line 119
    .line 120
    invoke-direct {v6, v5}, Ljava/lang/Integer;-><init>(I)V

    .line 121
    .line 122
    .line 123
    :cond_6
    if-eqz p0, :cond_7

    .line 124
    .line 125
    iget-object v5, p0, Lz3/w;->d:Lz3/y;

    .line 126
    .line 127
    if-eqz v5, :cond_7

    .line 128
    .line 129
    iget-object v5, v5, Lz3/y;->J:Landroid/os/Bundle;

    .line 130
    .line 131
    if-eqz v5, :cond_7

    .line 132
    .line 133
    const-string v6, "com.apple.android.music.playback.metadata.IN_LIBRARY"

    .line 134
    .line 135
    invoke-virtual {v5, v6, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 136
    .line 137
    .line 138
    move-result v4

    .line 139
    new-instance v5, Ljava/lang/Integer;

    .line 140
    .line 141
    invoke-direct {v5, v4}, Ljava/lang/Integer;-><init>(I)V

    .line 142
    .line 143
    .line 144
    :cond_7
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    if-eqz p0, :cond_16

    .line 148
    .line 149
    invoke-virtual {v7, p0, v1}, Lcom/apple/android/music/player/Q;->P(Lz3/w;I)V

    .line 150
    .line 151
    .line 152
    iget-object p0, v7, Lcom/apple/android/music/player/Q;->j:Lz3/w;

    .line 153
    .line 154
    if-eqz p0, :cond_8

    .line 155
    .line 156
    iget-object p0, p0, Lz3/w;->d:Lz3/y;

    .line 157
    .line 158
    if-eqz p0, :cond_8

    .line 159
    .line 160
    iget-object p0, p0, Lz3/y;->J:Landroid/os/Bundle;

    .line 161
    .line 162
    goto :goto_1

    .line 163
    :cond_8
    move-object p0, v2

    .line 164
    :goto_1
    if-eqz p0, :cond_9

    .line 165
    .line 166
    const-string v3, "com.apple.android.music.playback.metadata.PERSISTENT_ID"

    .line 167
    .line 168
    invoke-virtual {p0, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 169
    .line 170
    .line 171
    move-result-wide v3

    .line 172
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 173
    .line 174
    .line 175
    move-result-object v3

    .line 176
    goto :goto_2

    .line 177
    :cond_9
    move-object v3, v2

    .line 178
    :goto_2
    if-eqz p0, :cond_a

    .line 179
    .line 180
    const-string v4, "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_ID"

    .line 181
    .line 182
    invoke-virtual {p0, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    goto :goto_3

    .line 187
    :cond_a
    move-object v4, v2

    .line 188
    :goto_3
    if-eqz p0, :cond_14

    .line 189
    .line 190
    const-wide/16 v5, 0x0

    .line 191
    .line 192
    if-nez v3, :cond_c

    .line 193
    .line 194
    :cond_b
    move-wide v8, v5

    .line 195
    goto :goto_4

    .line 196
    :cond_c
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 197
    .line 198
    .line 199
    move-result-wide v8

    .line 200
    cmp-long p0, v8, v5

    .line 201
    .line 202
    if-nez p0, :cond_b

    .line 203
    .line 204
    if-nez v4, :cond_b

    .line 205
    .line 206
    goto :goto_a

    .line 207
    :goto_4
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 208
    .line 209
    .line 210
    move-result-object v5

    .line 211
    if-nez v5, :cond_d

    .line 212
    .line 213
    goto :goto_a

    .line 214
    :cond_d
    if-nez v3, :cond_e

    .line 215
    .line 216
    goto :goto_5

    .line 217
    :cond_e
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 218
    .line 219
    .line 220
    move-result-wide v10

    .line 221
    cmp-long p0, v10, v8

    .line 222
    .line 223
    if-eqz p0, :cond_f

    .line 224
    .line 225
    :goto_5
    move-object p0, v3

    .line 226
    goto :goto_6

    .line 227
    :cond_f
    if-eqz v4, :cond_10

    .line 228
    .line 229
    invoke-static {v4}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 230
    .line 231
    .line 232
    move-result-wide v10

    .line 233
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 234
    .line 235
    .line 236
    move-result-object p0

    .line 237
    goto :goto_6

    .line 238
    :cond_10
    move-object p0, v2

    .line 239
    :goto_6
    if-nez p0, :cond_11

    .line 240
    .line 241
    goto :goto_a

    .line 242
    :cond_11
    if-nez v3, :cond_12

    .line 243
    .line 244
    goto :goto_7

    .line 245
    :cond_12
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 246
    .line 247
    .line 248
    move-result-wide v3

    .line 249
    cmp-long v3, v3, v8

    .line 250
    .line 251
    if-eqz v3, :cond_13

    .line 252
    .line 253
    :goto_7
    sget-object v3, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 254
    .line 255
    :goto_8
    move-object v8, v3

    .line 256
    goto :goto_9

    .line 257
    :cond_13
    sget-object v3, LM6/d$b;->ID_TYPE_SUBSCRIPTION_STORE_ID:LM6/d$b;

    .line 258
    .line 259
    goto :goto_8

    .line 260
    :goto_9
    sget-object v3, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 261
    .line 262
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 263
    .line 264
    .line 265
    move-result-wide v9

    .line 266
    new-instance v6, LM6/d;

    .line 267
    .line 268
    invoke-direct {v6, v3, v8, v9, v10}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 269
    .line 270
    .line 271
    move-object v3, v5

    .line 272
    check-cast v3, Lcom/apple/android/medialibrary/library/a;

    .line 273
    .line 274
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 275
    .line 276
    .line 277
    move-result v3

    .line 278
    if-eqz v3, :cond_14

    .line 279
    .line 280
    new-instance v4, Lcom/apple/android/music/player/T;

    .line 281
    .line 282
    const/4 v10, 0x0

    .line 283
    move-object v9, p0

    .line 284
    invoke-direct/range {v4 .. v10}, Lcom/apple/android/music/player/T;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary;LM6/d;Lcom/apple/android/music/player/Q;LM6/d$b;Ljava/lang/Long;Lkotlin/coroutines/Continuation;)V

    .line 285
    .line 286
    .line 287
    const/4 p0, 0x3

    .line 288
    iget-object v3, v7, Lcom/apple/android/music/player/Q;->i:LUj/d;

    .line 289
    .line 290
    invoke-static {v3, v2, v2, v4, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 291
    .line 292
    .line 293
    :cond_14
    :goto_a
    if-eqz p1, :cond_15

    .line 294
    .line 295
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 296
    .line 297
    .line 298
    move-result-wide v2

    .line 299
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 300
    .line 301
    .line 302
    move-result-wide v4

    .line 303
    cmp-long p0, v2, v4

    .line 304
    .line 305
    if-nez p0, :cond_15

    .line 306
    .line 307
    goto :goto_b

    .line 308
    :cond_15
    iget-object p0, v7, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 309
    .line 310
    invoke-virtual {p0}, Lcom/apple/android/music/player/m0;->g()V

    .line 311
    .line 312
    .line 313
    :cond_16
    :goto_b
    sget-object p0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 314
    .line 315
    new-instance v2, LJ4/A1$a;

    .line 316
    .line 317
    const/4 v3, 0x1

    .line 318
    invoke-direct {v2, p0, v3, v1, v1}, LJ4/A1$a;-><init>(Landroid/os/Bundle;ZZZ)V

    .line 319
    .line 320
    .line 321
    if-nez v0, :cond_17

    .line 322
    .line 323
    if-eqz p1, :cond_18

    .line 324
    .line 325
    :cond_17
    move v1, v3

    .line 326
    :cond_18
    iget-object p0, v7, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 327
    .line 328
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->b:LJ4/A1$b;

    .line 329
    .line 330
    if-eqz p0, :cond_19

    .line 331
    .line 332
    invoke-virtual {p0, v1, v2}, LJ4/A1$b;->f(ILJ4/A1$a;)V

    .line 333
    .line 334
    .line 335
    :cond_19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 336
    .line 337
    return-object p0
.end method
