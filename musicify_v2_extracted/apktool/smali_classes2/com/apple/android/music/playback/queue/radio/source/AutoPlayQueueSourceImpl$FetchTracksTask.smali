.class public final Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$FetchTracksTask;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;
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
        "Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$FetchTracksTask;",
        "Ljava/lang/Runnable;",
        "<init>",
        "(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)V",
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
.field final synthetic this$0:Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$FetchTracksTask;->this$0:Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;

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
    invoke-static {}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    const-class v0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$FetchTracksTask;

    .line 5
    .line 6
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 7
    .line 8
    invoke-virtual {v1, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$FetchTracksTask;->this$0:Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;

    .line 13
    .line 14
    monitor-enter v0

    .line 15
    :try_start_0
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getConfigInformationProvider$p(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-interface {v2}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getReasonType()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/4 v3, 0x1

    .line 24
    if-eq v2, v3, :cond_1

    .line 25
    .line 26
    const/4 v4, 0x3

    .line 27
    if-eq v2, v4, :cond_0

    .line 28
    .line 29
    const/4 v4, 0x6

    .line 30
    if-eq v2, v4, :cond_1

    .line 31
    .line 32
    invoke-static {}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    const/4 v2, -0x1

    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p0

    .line 38
    goto/16 :goto_b

    .line 39
    .line 40
    :cond_0
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getConfigInformationProvider$p(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-interface {v2}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getNumTracksToFetch()I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getConfigInformationProvider$p(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-interface {v2}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getMinTracksToMaintain()I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    :goto_0
    const/4 v4, 0x0

    .line 58
    const/4 v5, 0x0

    .line 59
    move v6, v4

    .line 60
    move-object v7, v5

    .line 61
    :goto_1
    if-ge v4, v2, :cond_9

    .line 62
    .line 63
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getConfigInformationProvider$p(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 64
    .line 65
    .line 66
    move-result-object v8

    .line 67
    invoke-interface {v8}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getMaxRetryCount()I

    .line 68
    .line 69
    .line 70
    move-result v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 71
    if-ge v6, v8, :cond_9

    .line 72
    .line 73
    :try_start_1
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getConfigInformationProvider$p(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    invoke-interface {v7}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getReasonType()I

    .line 78
    .line 79
    .line 80
    move-result v7

    .line 81
    sub-int v8, v2, v4

    .line 82
    .line 83
    invoke-virtual {v1, v7, v8}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->fetchTracks(II)Ljava/util/List;

    .line 84
    .line 85
    .line 86
    move-result-object v7

    .line 87
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 88
    .line 89
    .line 90
    move-result v8

    .line 91
    add-int/2addr v4, v8

    .line 92
    invoke-static {}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 96
    .line 97
    .line 98
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    invoke-interface {v8}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStationHash()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v8

    .line 106
    if-eqz v8, :cond_3

    .line 107
    .line 108
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 109
    .line 110
    .line 111
    move-result v8

    .line 112
    if-nez v8, :cond_2

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_2
    invoke-static {}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 119
    .line 120
    .line 121
    move-result-object v8

    .line 122
    invoke-interface {v8}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStationHash()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getListeners$p(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)Ljava/util/Set;

    .line 126
    .line 127
    .line 128
    move-result-object v8

    .line 129
    check-cast v8, Ljava/lang/Iterable;

    .line 130
    .line 131
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 132
    .line 133
    .line 134
    move-result-object v8

    .line 135
    :goto_2
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 136
    .line 137
    .line 138
    move-result v9

    .line 139
    if-eqz v9, :cond_3

    .line 140
    .line 141
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v9

    .line 145
    check-cast v9, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;

    .line 146
    .line 147
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 148
    .line 149
    .line 150
    move-result-object v10

    .line 151
    invoke-interface {v10}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStationHash()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v10

    .line 155
    invoke-interface {v9, v10}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;->onStationHashChanged(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    goto :goto_2

    .line 159
    :catch_0
    move-exception v6

    .line 160
    goto/16 :goto_8

    .line 161
    .line 162
    :catch_1
    move-exception v7

    .line 163
    goto/16 :goto_9

    .line 164
    .line 165
    :cond_3
    :goto_3
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 166
    .line 167
    .line 168
    move-result-object v8

    .line 169
    invoke-interface {v8}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStationId()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v8

    .line 173
    if-eqz v8, :cond_5

    .line 174
    .line 175
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 176
    .line 177
    .line 178
    move-result v8

    .line 179
    if-nez v8, :cond_4

    .line 180
    .line 181
    goto :goto_5

    .line 182
    :cond_4
    invoke-static {}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 186
    .line 187
    .line 188
    move-result-object v8

    .line 189
    invoke-interface {v8}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStationId()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getListeners$p(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)Ljava/util/Set;

    .line 193
    .line 194
    .line 195
    move-result-object v8

    .line 196
    check-cast v8, Ljava/lang/Iterable;

    .line 197
    .line 198
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 199
    .line 200
    .line 201
    move-result-object v8

    .line 202
    :goto_4
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 203
    .line 204
    .line 205
    move-result v9

    .line 206
    if-eqz v9, :cond_5

    .line 207
    .line 208
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v9

    .line 212
    check-cast v9, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;

    .line 213
    .line 214
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 215
    .line 216
    .line 217
    move-result-object v10

    .line 218
    invoke-interface {v10}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStationId()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v10

    .line 222
    invoke-interface {v9, v10}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;->onStationIdChanged(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    goto :goto_4

    .line 226
    :cond_5
    :goto_5
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 227
    .line 228
    .line 229
    move-result-object v8

    .line 230
    invoke-interface {v8}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getTrackInfoById()Ljava/util/Map;

    .line 231
    .line 232
    .line 233
    move-result-object v8

    .line 234
    invoke-interface {v8}, Ljava/util/Map;->isEmpty()Z

    .line 235
    .line 236
    .line 237
    move-result v8

    .line 238
    if-nez v8, :cond_6

    .line 239
    .line 240
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getListeners$p(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)Ljava/util/Set;

    .line 241
    .line 242
    .line 243
    move-result-object v8

    .line 244
    check-cast v8, Ljava/lang/Iterable;

    .line 245
    .line 246
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 247
    .line 248
    .line 249
    move-result-object v8

    .line 250
    :goto_6
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 251
    .line 252
    .line 253
    move-result v9

    .line 254
    if-eqz v9, :cond_6

    .line 255
    .line 256
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v9

    .line 260
    check-cast v9, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;

    .line 261
    .line 262
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 263
    .line 264
    .line 265
    move-result-object v10

    .line 266
    invoke-interface {v10}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getTrackInfoById()Ljava/util/Map;

    .line 267
    .line 268
    .line 269
    move-result-object v10

    .line 270
    invoke-interface {v9, v10}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;->onStationTrackInfoChanged(Ljava/util/Map;)V

    .line 271
    .line 272
    .line 273
    goto :goto_6

    .line 274
    :cond_6
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 275
    .line 276
    .line 277
    move-result-object v8

    .line 278
    invoke-interface {v8}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStreamItem()Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 279
    .line 280
    .line 281
    move-result-object v8

    .line 282
    if-eqz v8, :cond_7

    .line 283
    .line 284
    invoke-static {}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 288
    .line 289
    .line 290
    move-result-object v8

    .line 291
    invoke-interface {v8}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStreamItem()Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 292
    .line 293
    .line 294
    move-result-object v8

    .line 295
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getListeners$p(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)Ljava/util/Set;

    .line 299
    .line 300
    .line 301
    move-result-object v8

    .line 302
    check-cast v8, Ljava/lang/Iterable;

    .line 303
    .line 304
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 305
    .line 306
    .line 307
    move-result-object v8

    .line 308
    :goto_7
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 309
    .line 310
    .line 311
    move-result v9

    .line 312
    if-eqz v9, :cond_7

    .line 313
    .line 314
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object v9

    .line 318
    check-cast v9, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;

    .line 319
    .line 320
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 321
    .line 322
    .line 323
    move-result-object v10

    .line 324
    invoke-interface {v10}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStreamItem()Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 325
    .line 326
    .line 327
    move-result-object v10

    .line 328
    invoke-interface {v9, v10}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;->onRadioStreamItemChanged(Lcom/apple/android/music/playback/model/RadioMediaItem;)V

    .line 329
    .line 330
    .line 331
    goto :goto_7

    .line 332
    :cond_7
    move-object v8, v7

    .line 333
    check-cast v8, Ljava/util/Collection;

    .line 334
    .line 335
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 336
    .line 337
    .line 338
    move-result v8

    .line 339
    if-nez v8, :cond_8

    .line 340
    .line 341
    invoke-static {v1, v7}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$notifySourceUpdate(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;Ljava/util/List;)V
    :try_end_1
    .catch Lcom/apple/android/music/playback/model/ErrorConditionException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lcom/apple/android/music/playback/model/HTTPErrorException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 342
    .line 343
    .line 344
    :cond_8
    move-object v7, v5

    .line 345
    goto :goto_a

    .line 346
    :goto_8
    :try_start_2
    invoke-static {}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    invoke-static {v6}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getConfigInformationProvider$p(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 353
    .line 354
    .line 355
    move-result-object v7

    .line 356
    invoke-interface {v7}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getMaxRetryCount()I

    .line 357
    .line 358
    .line 359
    move-result v7

    .line 360
    move v11, v7

    .line 361
    move-object v7, v6

    .line 362
    move v6, v11

    .line 363
    goto :goto_a

    .line 364
    :goto_9
    invoke-static {}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    invoke-static {v7}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    :goto_a
    add-int/2addr v6, v3

    .line 371
    goto/16 :goto_1

    .line 372
    .line 373
    :cond_9
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 374
    .line 375
    monitor-exit v0

    .line 376
    if-eqz v7, :cond_a

    .line 377
    .line 378
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$FetchTracksTask;->this$0:Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;

    .line 379
    .line 380
    invoke-static {v0, v7}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$notifySourceError(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;Ljava/lang/Exception;)V

    .line 381
    .line 382
    .line 383
    :cond_a
    if-lt v4, v2, :cond_b

    .line 384
    .line 385
    invoke-static {}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$FetchTracksTask;->this$0:Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;

    .line 389
    .line 390
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 391
    .line 392
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->access$notifySourceUpdate(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;Ljava/util/List;)V

    .line 393
    .line 394
    .line 395
    :cond_b
    return-void

    .line 396
    :goto_b
    monitor-exit v0

    .line 397
    throw p0
.end method
