.class public final Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$FetchTracksTask;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;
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
        "Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$FetchTracksTask;",
        "Ljava/lang/Runnable;",
        "<init>",
        "(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)V",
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
.field final synthetic this$0:Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$FetchTracksTask;->this$0:Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;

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
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$FetchTracksTask;->this$0:Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getTAG$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    const-class v0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$FetchTracksTask;

    .line 7
    .line 8
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$FetchTracksTask;->this$0:Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;

    .line 15
    .line 16
    monitor-enter v0

    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    move-object v4, v3

    .line 20
    :goto_0
    :try_start_0
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getConfigInformation$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    invoke-interface {v5}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->shouldFetchMoreTracks()Z

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    if-eqz v5, :cond_7

    .line 29
    .line 30
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getConfigInformation$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    invoke-interface {v5}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getMaxRetryCount()I

    .line 35
    .line 36
    .line 37
    move-result v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    if-ge v2, v5, :cond_7

    .line 39
    .line 40
    :try_start_1
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getConfigInformation$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-interface {v4}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getReasonType()I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    invoke-virtual {v1, v4}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->fetchTracks(I)Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getTAG$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 56
    .line 57
    .line 58
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    invoke-interface {v5}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStationHash()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    if-eqz v5, :cond_1

    .line 67
    .line 68
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    if-nez v5, :cond_0

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_0
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getTAG$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    invoke-interface {v5}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStationHash()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getListeners$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Ljava/util/Set;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    check-cast v5, Ljava/lang/Iterable;

    .line 90
    .line 91
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 96
    .line 97
    .line 98
    move-result v6

    .line 99
    if-eqz v6, :cond_1

    .line 100
    .line 101
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v6

    .line 105
    check-cast v6, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;

    .line 106
    .line 107
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 108
    .line 109
    .line 110
    move-result-object v7

    .line 111
    invoke-interface {v7}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStationHash()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    invoke-interface {v6, v7}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;->onStationHashChanged(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    goto :goto_1

    .line 119
    :catchall_0
    move-exception p0

    .line 120
    goto/16 :goto_a

    .line 121
    .line 122
    :catch_0
    move-exception v2

    .line 123
    goto/16 :goto_7

    .line 124
    .line 125
    :catch_1
    move-exception v4

    .line 126
    goto/16 :goto_8

    .line 127
    .line 128
    :cond_1
    :goto_2
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    invoke-interface {v5}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStationId()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    if-eqz v5, :cond_3

    .line 137
    .line 138
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 139
    .line 140
    .line 141
    move-result v5

    .line 142
    if-nez v5, :cond_2

    .line 143
    .line 144
    goto :goto_4

    .line 145
    :cond_2
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getTAG$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 149
    .line 150
    .line 151
    move-result-object v5

    .line 152
    invoke-interface {v5}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStationId()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getListeners$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Ljava/util/Set;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    check-cast v5, Ljava/lang/Iterable;

    .line 160
    .line 161
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 162
    .line 163
    .line 164
    move-result-object v5

    .line 165
    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 166
    .line 167
    .line 168
    move-result v6

    .line 169
    if-eqz v6, :cond_3

    .line 170
    .line 171
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v6

    .line 175
    check-cast v6, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;

    .line 176
    .line 177
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 178
    .line 179
    .line 180
    move-result-object v7

    .line 181
    invoke-interface {v7}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStationId()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v7

    .line 185
    invoke-interface {v6, v7}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;->onStationIdChanged(Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    goto :goto_3

    .line 189
    :cond_3
    :goto_4
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 190
    .line 191
    .line 192
    move-result-object v5

    .line 193
    invoke-interface {v5}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getTrackInfoById()Ljava/util/Map;

    .line 194
    .line 195
    .line 196
    move-result-object v5

    .line 197
    invoke-interface {v5}, Ljava/util/Map;->isEmpty()Z

    .line 198
    .line 199
    .line 200
    move-result v5

    .line 201
    if-nez v5, :cond_4

    .line 202
    .line 203
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getListeners$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Ljava/util/Set;

    .line 204
    .line 205
    .line 206
    move-result-object v5

    .line 207
    check-cast v5, Ljava/lang/Iterable;

    .line 208
    .line 209
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 210
    .line 211
    .line 212
    move-result-object v5

    .line 213
    :goto_5
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 214
    .line 215
    .line 216
    move-result v6

    .line 217
    if-eqz v6, :cond_4

    .line 218
    .line 219
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v6

    .line 223
    check-cast v6, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;

    .line 224
    .line 225
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 226
    .line 227
    .line 228
    move-result-object v7

    .line 229
    invoke-interface {v7}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getTrackInfoById()Ljava/util/Map;

    .line 230
    .line 231
    .line 232
    move-result-object v7

    .line 233
    invoke-interface {v6, v7}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;->onStationTrackInfoChanged(Ljava/util/Map;)V

    .line 234
    .line 235
    .line 236
    goto :goto_5

    .line 237
    :cond_4
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 238
    .line 239
    .line 240
    move-result-object v5

    .line 241
    invoke-interface {v5}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStreamItem()Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 242
    .line 243
    .line 244
    move-result-object v5

    .line 245
    if-eqz v5, :cond_5

    .line 246
    .line 247
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getTAG$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 251
    .line 252
    .line 253
    move-result-object v5

    .line 254
    invoke-interface {v5}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStreamItem()Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 255
    .line 256
    .line 257
    move-result-object v5

    .line 258
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getListeners$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Ljava/util/Set;

    .line 262
    .line 263
    .line 264
    move-result-object v5

    .line 265
    check-cast v5, Ljava/lang/Iterable;

    .line 266
    .line 267
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 268
    .line 269
    .line 270
    move-result-object v5

    .line 271
    :goto_6
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 272
    .line 273
    .line 274
    move-result v6

    .line 275
    if-eqz v6, :cond_5

    .line 276
    .line 277
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v6

    .line 281
    check-cast v6, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;

    .line 282
    .line 283
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 284
    .line 285
    .line 286
    move-result-object v7

    .line 287
    invoke-interface {v7}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->getStreamItem()Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 288
    .line 289
    .line 290
    move-result-object v7

    .line 291
    invoke-interface {v6, v7}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;->onRadioStreamItemChanged(Lcom/apple/android/music/playback/model/RadioMediaItem;)V

    .line 292
    .line 293
    .line 294
    goto :goto_6

    .line 295
    :cond_5
    move-object v5, v4

    .line 296
    check-cast v5, Ljava/util/Collection;

    .line 297
    .line 298
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 299
    .line 300
    .line 301
    move-result v5

    .line 302
    if-nez v5, :cond_6

    .line 303
    .line 304
    invoke-static {v1, v4}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$notifySourceUpdate(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;Ljava/util/List;)V
    :try_end_1
    .catch Lcom/apple/android/music/playback/model/ErrorConditionException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lcom/apple/android/music/playback/model/HTTPErrorException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 305
    .line 306
    .line 307
    :cond_6
    move-object v4, v3

    .line 308
    goto :goto_9

    .line 309
    :goto_7
    :try_start_2
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getTAG$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    invoke-static {v2}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getConfigInformation$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 316
    .line 317
    .line 318
    move-result-object v4

    .line 319
    invoke-interface {v4}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getMaxRetryCount()I

    .line 320
    .line 321
    .line 322
    move-result v4

    .line 323
    move v8, v4

    .line 324
    move-object v4, v2

    .line 325
    move v2, v8

    .line 326
    goto :goto_9

    .line 327
    :goto_8
    invoke-static {v1}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getTAG$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    invoke-static {v4}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    :goto_9
    add-int/lit8 v2, v2, 0x1

    .line 334
    .line 335
    goto/16 :goto_0

    .line 336
    .line 337
    :cond_7
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 338
    .line 339
    monitor-exit v0

    .line 340
    if-eqz v4, :cond_8

    .line 341
    .line 342
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$FetchTracksTask;->this$0:Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;

    .line 343
    .line 344
    invoke-static {v0, v4}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$notifySourceError(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;Ljava/lang/Exception;)V

    .line 345
    .line 346
    .line 347
    :cond_8
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$FetchTracksTask;->this$0:Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;

    .line 348
    .line 349
    invoke-static {v0}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getConfigInformation$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->shouldFetchMoreTracks()Z

    .line 354
    .line 355
    .line 356
    move-result v0

    .line 357
    if-nez v0, :cond_9

    .line 358
    .line 359
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$FetchTracksTask;->this$0:Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;

    .line 360
    .line 361
    invoke-static {v0}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$getTAG$p(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$FetchTracksTask;->this$0:Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;

    .line 365
    .line 366
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 367
    .line 368
    invoke-static {p0, v0}, Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;->access$notifySourceUpdate(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;Ljava/util/List;)V

    .line 369
    .line 370
    .line 371
    :cond_9
    return-void

    .line 372
    :goto_a
    monitor-exit v0

    .line 373
    throw p0
.end method
