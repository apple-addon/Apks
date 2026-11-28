.class public final synthetic Lcom/apple/android/music/player/U;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

.field public final synthetic b:Lcom/apple/android/music/model/BaseContentItem;

.field public final synthetic c:Lcom/apple/android/music/playback/controller/MediaPlayerController;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;Lcom/apple/android/music/player/Q;Lcom/apple/android/music/model/PlaybackItem;Lcom/apple/android/music/playback/controller/MediaPlayerController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/U;->a:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

    .line 5
    .line 6
    check-cast p3, Lcom/apple/android/music/model/BaseContentItem;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/U;->b:Lcom/apple/android/music/model/BaseContentItem;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/player/U;->c:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    move-object/from16 v2, p2

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Integer;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    iget-object v3, v0, Lcom/apple/android/music/player/U;->a:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

    .line 20
    .line 21
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    invoke-interface {v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;->isCanceled()Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v4, 0x0

    .line 36
    :goto_0
    if-eqz v4, :cond_6

    .line 37
    .line 38
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    if-eqz v4, :cond_1

    .line 43
    .line 44
    goto/16 :goto_3

    .line 45
    .line 46
    :cond_1
    iget-object v4, v0, Lcom/apple/android/music/player/U;->c:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 47
    .line 48
    invoke-interface {v4}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getPlaybackQueueItemCount()I

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    iget-object v0, v0, Lcom/apple/android/music/player/U;->b:Lcom/apple/android/music/model/BaseContentItem;

    .line 53
    .line 54
    invoke-interface {v0}, Lcom/apple/android/music/model/PlaybackItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    if-nez v6, :cond_2

    .line 59
    .line 60
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v6

    .line 64
    :cond_2
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionId()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    if-nez v7, :cond_3

    .line 69
    .line 70
    invoke-interface {v0}, Lcom/apple/android/music/model/PlaybackItem;->getContainerId()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    :cond_3
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v8

    .line 78
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 79
    .line 80
    .line 81
    move-result v9

    .line 82
    const/16 v10, 0x9

    .line 83
    .line 84
    if-ne v9, v10, :cond_4

    .line 85
    .line 86
    const/4 v9, 0x3

    .line 87
    goto :goto_1

    .line 88
    :cond_4
    const/4 v9, 0x0

    .line 89
    :goto_1
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v10

    .line 93
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v12

    .line 97
    invoke-interface {v0}, Lcom/apple/android/music/model/PlaybackItem;->getStationProviderName()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v13

    .line 101
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getRecommendationId()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v14

    .line 105
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getIsMediaKindVideo()Z

    .line 106
    .line 107
    .line 108
    move-result v15

    .line 109
    instance-of v11, v0, Lcom/apple/android/music/model/RadioStation;

    .line 110
    .line 111
    if-eqz v11, :cond_5

    .line 112
    .line 113
    move-object v11, v0

    .line 114
    check-cast v11, Lcom/apple/android/music/model/RadioStation;

    .line 115
    .line 116
    invoke-virtual {v11}, Lcom/apple/android/music/model/RadioStation;->isLiveRadio()Z

    .line 117
    .line 118
    .line 119
    move-result v11

    .line 120
    goto :goto_2

    .line 121
    :cond_5
    const/4 v11, 0x0

    .line 122
    :goto_2
    invoke-static {v0}, Lcom/apple/android/music/playback/model/StoreMediaItemConverter;->fromPlaybackItem(Lcom/apple/android/music/model/PlaybackItem;)Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    move-object/from16 p1, v4

    .line 127
    .line 128
    new-instance v4, Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider$Builder;

    .line 129
    .line 130
    invoke-direct {v4}, Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider$Builder;-><init>()V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v4, v5}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->setStartItemIndex(I)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 134
    .line 135
    .line 136
    const/4 v5, 0x1

    .line 137
    invoke-virtual {v4, v5}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->isPlaybackItem(Z)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v4, v6}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->stationId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v4, v7}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->containerId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v4, v8}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->title(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v4, v9}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->containerType(I)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v4, v10}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->itemUrl(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v4, v12}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->imageUrl(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v4, v13}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->stationProviderName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v4, v14}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->recommendationId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v4, v15}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->isMediaKindVideo(Z)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v4, v11}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->isLiveRadio(Z)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 168
    .line 169
    .line 170
    const-string v5, "now_playing"

    .line 171
    .line 172
    invoke-virtual {v4, v5}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v4, v0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->item(Lcom/apple/android/music/playback/model/StoreMediaItem;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v4}, Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    const-string v4, "null cannot be cast to non-null type com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider"

    .line 183
    .line 184
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    check-cast v0, Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider;

    .line 188
    .line 189
    invoke-virtual {v0, v2}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->setMinItemsToMaintain(I)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->setMaxQueueSizeInRequest(I)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v0, v3}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->setCancellationContext(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;)V

    .line 196
    .line 197
    .line 198
    const/4 v1, 0x2

    .line 199
    move-object/from16 v2, p1

    .line 200
    .line 201
    invoke-interface {v2, v0, v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->addQueueItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V

    .line 202
    .line 203
    .line 204
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 205
    .line 206
    return-object v0

    .line 207
    :cond_6
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 208
    .line 209
    return-object v0
.end method
