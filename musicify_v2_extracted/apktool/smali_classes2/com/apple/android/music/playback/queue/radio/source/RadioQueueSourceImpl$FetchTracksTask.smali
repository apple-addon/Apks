.class public final Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "FetchTracksTask"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\u0008\u0086\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0008\u0010\u0004\u001a\u00020\u0005H\u0016\u00a8\u0006\u0006"
    }
    d2 = {
        "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask;",
        "Ljava/lang/Runnable;",
        "<init>",
        "(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)V",
        "run",
        "",
        "SV_MediaPlayback_fuseRelease"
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
.field final synthetic this$0:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask;->this$0:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 12

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->Companion:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$Companion;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$Companion;->getTAG()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    new-instance v1, Lkotlin/jvm/internal/D;

    .line 7
    .line 8
    invoke-direct {v1}, Lkotlin/jvm/internal/D;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v2, Lkotlin/jvm/internal/D;

    .line 12
    .line 13
    invoke-direct {v2}, Lkotlin/jvm/internal/D;-><init>()V

    .line 14
    .line 15
    .line 16
    const-class v3, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask;

    .line 17
    .line 18
    sget-object v4, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 19
    .line 20
    invoke-virtual {v4, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask;->this$0:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;

    .line 25
    .line 26
    monitor-enter v3

    .line 27
    :try_start_0
    invoke-static {v4}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->access$getConfigInformation$p(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    invoke-interface {v5}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getReasonType()I

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    const/4 v6, 0x1

    .line 36
    if-eq v5, v6, :cond_1

    .line 37
    .line 38
    const/4 v7, 0x3

    .line 39
    if-eq v5, v7, :cond_0

    .line 40
    .line 41
    const/4 v7, 0x6

    .line 42
    if-eq v5, v7, :cond_1

    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$Companion;->getTAG()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    const/4 v0, -0x1

    .line 48
    goto :goto_0

    .line 49
    :catchall_0
    move-exception p0

    .line 50
    goto/16 :goto_b

    .line 51
    .line 52
    :cond_0
    invoke-static {v4}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->access$getConfigInformation$p(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getNumTracksToFetch()I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    goto :goto_0

    .line 61
    :cond_1
    invoke-static {v4}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->access$getConfigInformation$p(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getMinTracksToMaintain()I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    :goto_0
    iput v0, v1, Lkotlin/jvm/internal/D;->a:I

    .line 70
    .line 71
    const/4 v0, 0x0

    .line 72
    const/4 v5, 0x0

    .line 73
    move-object v7, v5

    .line 74
    :goto_1
    invoke-static {v4}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->access$getConfigInformation$p(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 75
    .line 76
    .line 77
    move-result-object v8

    .line 78
    invoke-interface {v8}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->hasStreamItem()Z

    .line 79
    .line 80
    .line 81
    move-result v8

    .line 82
    if-nez v8, :cond_9

    .line 83
    .line 84
    iget v8, v2, Lkotlin/jvm/internal/D;->a:I

    .line 85
    .line 86
    iget v9, v1, Lkotlin/jvm/internal/D;->a:I

    .line 87
    .line 88
    if-ge v8, v9, :cond_9

    .line 89
    .line 90
    invoke-static {v4}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->access$getConfigInformation$p(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 91
    .line 92
    .line 93
    move-result-object v8

    .line 94
    invoke-interface {v8}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getMaxRetryCount()I

    .line 95
    .line 96
    .line 97
    move-result v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 98
    if-ge v0, v8, :cond_9

    .line 99
    .line 100
    :try_start_1
    new-instance v7, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask$run$1$items$1;

    .line 101
    .line 102
    invoke-direct {v7, v4, v1, v2, v5}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask$run$1$items$1;-><init>(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Lkotlin/coroutines/Continuation;)V

    .line 103
    .line 104
    .line 105
    sget-object v8, Lei/f;->a:Lei/f;

    .line 106
    .line 107
    invoke-static {v8, v7}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v7

    .line 111
    check-cast v7, Ljava/util/List;

    .line 112
    .line 113
    iget v8, v2, Lkotlin/jvm/internal/D;->a:I

    .line 114
    .line 115
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 116
    .line 117
    .line 118
    move-result v9

    .line 119
    add-int/2addr v8, v9

    .line 120
    iput v8, v2, Lkotlin/jvm/internal/D;->a:I

    .line 121
    .line 122
    invoke-static {v4}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 123
    .line 124
    .line 125
    move-result-object v8

    .line 126
    invoke-interface {v8}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStationHash()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v8

    .line 130
    if-eqz v8, :cond_3

    .line 131
    .line 132
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 133
    .line 134
    .line 135
    move-result v8

    .line 136
    if-nez v8, :cond_2

    .line 137
    .line 138
    goto :goto_3

    .line 139
    :cond_2
    sget-object v8, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->Companion:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$Companion;

    .line 140
    .line 141
    invoke-virtual {v8}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$Companion;->getTAG()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    invoke-static {v4}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 145
    .line 146
    .line 147
    move-result-object v8

    .line 148
    invoke-interface {v8}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStationHash()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    invoke-static {v4}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->access$getListeners$p(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)Ljava/util/Set;

    .line 152
    .line 153
    .line 154
    move-result-object v8

    .line 155
    check-cast v8, Ljava/lang/Iterable;

    .line 156
    .line 157
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 158
    .line 159
    .line 160
    move-result-object v8

    .line 161
    :goto_2
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 162
    .line 163
    .line 164
    move-result v9

    .line 165
    if-eqz v9, :cond_3

    .line 166
    .line 167
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v9

    .line 171
    check-cast v9, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;

    .line 172
    .line 173
    invoke-static {v4}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 174
    .line 175
    .line 176
    move-result-object v10

    .line 177
    invoke-interface {v10}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStationHash()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v10

    .line 181
    invoke-interface {v9, v10}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;->onStationHashChanged(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    goto :goto_2

    .line 185
    :catch_0
    move-exception v0

    .line 186
    goto/16 :goto_8

    .line 187
    .line 188
    :catch_1
    move-exception v7

    .line 189
    goto/16 :goto_9

    .line 190
    .line 191
    :cond_3
    :goto_3
    invoke-static {v4}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 192
    .line 193
    .line 194
    move-result-object v8

    .line 195
    invoke-interface {v8}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStationId()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v8

    .line 199
    if-eqz v8, :cond_5

    .line 200
    .line 201
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 202
    .line 203
    .line 204
    move-result v8

    .line 205
    if-nez v8, :cond_4

    .line 206
    .line 207
    goto :goto_5

    .line 208
    :cond_4
    sget-object v8, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->Companion:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$Companion;

    .line 209
    .line 210
    invoke-virtual {v8}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$Companion;->getTAG()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    invoke-static {v4}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 214
    .line 215
    .line 216
    move-result-object v8

    .line 217
    invoke-interface {v8}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStationId()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    invoke-static {v4}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->access$getListeners$p(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)Ljava/util/Set;

    .line 221
    .line 222
    .line 223
    move-result-object v8

    .line 224
    check-cast v8, Ljava/lang/Iterable;

    .line 225
    .line 226
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 227
    .line 228
    .line 229
    move-result-object v8

    .line 230
    :goto_4
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 231
    .line 232
    .line 233
    move-result v9

    .line 234
    if-eqz v9, :cond_5

    .line 235
    .line 236
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v9

    .line 240
    check-cast v9, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;

    .line 241
    .line 242
    invoke-static {v4}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 243
    .line 244
    .line 245
    move-result-object v10

    .line 246
    invoke-interface {v10}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStationId()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v10

    .line 250
    invoke-interface {v9, v10}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;->onStationIdChanged(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    goto :goto_4

    .line 254
    :cond_5
    :goto_5
    invoke-static {v4}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 255
    .line 256
    .line 257
    move-result-object v8

    .line 258
    invoke-interface {v8}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getTrackInfoById()Ljava/util/Map;

    .line 259
    .line 260
    .line 261
    move-result-object v8

    .line 262
    invoke-interface {v8}, Ljava/util/Map;->isEmpty()Z

    .line 263
    .line 264
    .line 265
    move-result v8

    .line 266
    if-nez v8, :cond_6

    .line 267
    .line 268
    invoke-static {v4}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->access$getListeners$p(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)Ljava/util/Set;

    .line 269
    .line 270
    .line 271
    move-result-object v8

    .line 272
    check-cast v8, Ljava/lang/Iterable;

    .line 273
    .line 274
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 275
    .line 276
    .line 277
    move-result-object v8

    .line 278
    :goto_6
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 279
    .line 280
    .line 281
    move-result v9

    .line 282
    if-eqz v9, :cond_6

    .line 283
    .line 284
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v9

    .line 288
    check-cast v9, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;

    .line 289
    .line 290
    invoke-static {v4}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 291
    .line 292
    .line 293
    move-result-object v10

    .line 294
    invoke-interface {v10}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getTrackInfoById()Ljava/util/Map;

    .line 295
    .line 296
    .line 297
    move-result-object v10

    .line 298
    invoke-interface {v9, v10}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;->onStationTrackInfoChanged(Ljava/util/Map;)V

    .line 299
    .line 300
    .line 301
    goto :goto_6

    .line 302
    :cond_6
    invoke-static {v4}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 303
    .line 304
    .line 305
    move-result-object v8

    .line 306
    invoke-interface {v8}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStreamItem()Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 307
    .line 308
    .line 309
    move-result-object v8

    .line 310
    if-eqz v8, :cond_7

    .line 311
    .line 312
    sget-object v8, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->Companion:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$Companion;

    .line 313
    .line 314
    invoke-virtual {v8}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$Companion;->getTAG()Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    invoke-static {v4}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 318
    .line 319
    .line 320
    move-result-object v8

    .line 321
    invoke-interface {v8}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStreamItem()Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 322
    .line 323
    .line 324
    move-result-object v8

    .line 325
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    invoke-static {v4}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->access$getListeners$p(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)Ljava/util/Set;

    .line 329
    .line 330
    .line 331
    move-result-object v8

    .line 332
    check-cast v8, Ljava/lang/Iterable;

    .line 333
    .line 334
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 335
    .line 336
    .line 337
    move-result-object v8

    .line 338
    :goto_7
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 339
    .line 340
    .line 341
    move-result v9

    .line 342
    if-eqz v9, :cond_7

    .line 343
    .line 344
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    move-result-object v9

    .line 348
    check-cast v9, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;

    .line 349
    .line 350
    invoke-static {v4}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 351
    .line 352
    .line 353
    move-result-object v10

    .line 354
    invoke-interface {v10}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStreamItem()Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 355
    .line 356
    .line 357
    move-result-object v10

    .line 358
    invoke-interface {v9, v10}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;->onRadioStreamItemChanged(Lcom/apple/android/music/playback/model/RadioMediaItem;)V

    .line 359
    .line 360
    .line 361
    goto :goto_7

    .line 362
    :cond_7
    move-object v8, v7

    .line 363
    check-cast v8, Ljava/util/Collection;

    .line 364
    .line 365
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 366
    .line 367
    .line 368
    move-result v8

    .line 369
    if-nez v8, :cond_8

    .line 370
    .line 371
    invoke-static {v4, v7}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->access$notifySourceUpdate(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;Ljava/util/List;)V
    :try_end_1
    .catch Lcom/apple/android/music/playback/model/ErrorConditionException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lcom/apple/android/music/playback/model/HTTPErrorException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 372
    .line 373
    .line 374
    :cond_8
    move-object v7, v5

    .line 375
    goto :goto_a

    .line 376
    :goto_8
    :try_start_2
    sget-object v7, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->Companion:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$Companion;

    .line 377
    .line 378
    invoke-virtual {v7}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$Companion;->getTAG()Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    invoke-static {v0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    invoke-static {v4}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->access$getConfigInformation$p(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 385
    .line 386
    .line 387
    move-result-object v7

    .line 388
    invoke-interface {v7}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getMaxRetryCount()I

    .line 389
    .line 390
    .line 391
    move-result v7

    .line 392
    move v11, v7

    .line 393
    move-object v7, v0

    .line 394
    move v0, v11

    .line 395
    goto :goto_a

    .line 396
    :goto_9
    sget-object v8, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->Companion:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$Companion;

    .line 397
    .line 398
    invoke-virtual {v8}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$Companion;->getTAG()Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    invoke-static {v7}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 402
    .line 403
    .line 404
    :goto_a
    add-int/2addr v0, v6

    .line 405
    goto/16 :goto_1

    .line 406
    .line 407
    :cond_9
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 408
    .line 409
    monitor-exit v3

    .line 410
    if-eqz v7, :cond_a

    .line 411
    .line 412
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask;->this$0:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;

    .line 413
    .line 414
    invoke-static {v0, v7}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->access$notifySourceError(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;Ljava/lang/Exception;)V

    .line 415
    .line 416
    .line 417
    :cond_a
    iget v0, v2, Lkotlin/jvm/internal/D;->a:I

    .line 418
    .line 419
    iget v1, v1, Lkotlin/jvm/internal/D;->a:I

    .line 420
    .line 421
    if-lt v0, v1, :cond_b

    .line 422
    .line 423
    sget-object v0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->Companion:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$Companion;

    .line 424
    .line 425
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$Companion;->getTAG()Ljava/lang/String;

    .line 426
    .line 427
    .line 428
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask;->this$0:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;

    .line 429
    .line 430
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 431
    .line 432
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->access$notifySourceUpdate(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;Ljava/util/List;)V

    .line 433
    .line 434
    .line 435
    :cond_b
    return-void

    .line 436
    :goto_b
    monitor-exit v3

    .line 437
    throw p0
.end method
