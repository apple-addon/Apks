.class public final Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;
.super Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation


# instance fields
.field private sourceItem:Lcom/apple/android/music/model/CollectionItemView;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public build()Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;->sourceItem:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;-><init>(Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;I)V

    .line 9
    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    instance-of v2, v0, Lcom/apple/android/music/model/PlaybackItem;

    .line 13
    .line 14
    if-eqz v2, :cond_3

    .line 15
    .line 16
    check-cast v0, Lcom/apple/android/music/model/PlaybackItem;

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-super {p0, v2}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->isPlaybackItem(Z)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 20
    .line 21
    .line 22
    invoke-interface {v0}, Lcom/apple/android/music/model/PlaybackItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-super {p0, v2}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->stationId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;->sourceItem:Lcom/apple/android/music/model/CollectionItemView;

    .line 33
    .line 34
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-super {p0, v2}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->stationId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 39
    .line 40
    .line 41
    :goto_0
    invoke-interface {v0}, Lcom/apple/android/music/model/PlaybackItem;->getContainerId()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    if-nez v2, :cond_2

    .line 46
    .line 47
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionId()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-super {p0, v2}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->containerId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_2
    invoke-interface {v0}, Lcom/apple/android/music/model/PlaybackItem;->getContainerId()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-super {p0, v2}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->containerId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 60
    .line 61
    .line 62
    :goto_1
    invoke-interface {v0}, Lcom/apple/android/music/model/PlaybackItem;->getCollectionName()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-super {p0, v0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->title(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 67
    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_3
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-super {p0, v0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->stationId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;->sourceItem:Lcom/apple/android/music/model/CollectionItemView;

    .line 78
    .line 79
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-super {p0, v0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->title(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 84
    .line 85
    .line 86
    :goto_2
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;->sourceItem:Lcom/apple/android/music/model/CollectionItemView;

    .line 87
    .line 88
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    const/16 v2, 0x9

    .line 93
    .line 94
    const/4 v3, 0x3

    .line 95
    if-ne v0, v2, :cond_4

    .line 96
    .line 97
    invoke-super {p0, v3}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->containerType(I)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 98
    .line 99
    .line 100
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;->sourceItem:Lcom/apple/android/music/model/CollectionItemView;

    .line 101
    .line 102
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-super {p0, v0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->itemUrl(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 107
    .line 108
    .line 109
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;->sourceItem:Lcom/apple/android/music/model/CollectionItemView;

    .line 110
    .line 111
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-super {p0, v0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->imageUrl(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 116
    .line 117
    .line 118
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;->sourceItem:Lcom/apple/android/music/model/CollectionItemView;

    .line 119
    .line 120
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getStationProviderName()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-super {p0, v0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->stationProviderName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 125
    .line 126
    .line 127
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;->sourceItem:Lcom/apple/android/music/model/CollectionItemView;

    .line 128
    .line 129
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getRecommendationId()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-super {p0, v0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->recommendationId(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 134
    .line 135
    .line 136
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;->sourceItem:Lcom/apple/android/music/model/CollectionItemView;

    .line 137
    .line 138
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getIsMediaKindVideo()Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    invoke-super {p0, v0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->isMediaKindVideo(Z)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 143
    .line 144
    .line 145
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;->sourceItem:Lcom/apple/android/music/model/CollectionItemView;

    .line 146
    .line 147
    instance-of v2, v0, Lcom/apple/android/music/model/RadioStation;

    .line 148
    .line 149
    if-eqz v2, :cond_5

    .line 150
    .line 151
    check-cast v0, Lcom/apple/android/music/model/RadioStation;

    .line 152
    .line 153
    invoke-virtual {v0}, Lcom/apple/android/music/model/RadioStation;->isLiveRadio()Z

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    invoke-super {p0, v0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->isLiveRadio(Z)Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;

    .line 158
    .line 159
    .line 160
    :cond_5
    iget v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->containerType:I

    .line 161
    .line 162
    if-eq v0, v3, :cond_6

    .line 163
    .line 164
    iget-boolean v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->continuePlayback:Z

    .line 165
    .line 166
    if-eqz v0, :cond_6

    .line 167
    .line 168
    iget-boolean v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->isPlaybackItem:Z

    .line 169
    .line 170
    if-eqz v0, :cond_6

    .line 171
    .line 172
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;->sourceItem:Lcom/apple/android/music/model/CollectionItemView;

    .line 173
    .line 174
    check-cast v0, Lcom/apple/android/music/model/PlaybackItem;

    .line 175
    .line 176
    invoke-static {v0}, Lcom/apple/android/music/playback/model/StoreMediaItemConverter;->fromPlaybackItem(Lcom/apple/android/music/model/PlaybackItem;)Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;->sourceMediaItem:Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 181
    .line 182
    :cond_6
    new-instance v0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;

    .line 183
    .line 184
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider;-><init>(Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;I)V

    .line 185
    .line 186
    .line 187
    return-object v0
.end method

.method public sourceItem(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueItemProvider$Builder;->sourceItem:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    return-object p0
.end method
