.class final Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueTimeline;
.super Lcom/google/android/exoplayer2/Timeline;
.source "MusicApp"


# instance fields
.field private final playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

.field private final timelines:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Long;",
            "Lcom/google/android/exoplayer2/Timeline;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueManager;",
            "Ljava/util/Map<",
            "Ljava/lang/Long;",
            "Lcom/google/android/exoplayer2/Timeline;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/google/android/exoplayer2/Timeline;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueTimeline;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueTimeline;->timelines:Ljava/util/Map;

    .line 7
    .line 8
    return-void
.end method

.method private getId(Ljava/lang/Object;)J
    .locals 0

    .line 1
    :try_start_0
    check-cast p1, Ljava/lang/Long;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 4
    .line 5
    .line 6
    move-result-wide p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-wide p0

    .line 8
    :catch_0
    const-wide/16 p0, -0x1

    .line 9
    .line 10
    return-wide p0
.end method


# virtual methods
.method public getIndexOfPeriod(Ljava/lang/Object;)I
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueTimeline;->getId(Ljava/lang/Object;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueTimeline;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 6
    .line 7
    invoke-interface {p1, v0, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->timelineIndexOfId(J)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueTimeline;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueTimeline;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 20
    .line 21
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->isItemAtIndexPlayable(I)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-nez p0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return p1

    .line 29
    :cond_1
    :goto_0
    const/4 p0, -0x1

    .line 30
    return p0
.end method

.method public getNextWindowIndex(IIZ)I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueTimeline;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->nextPlaybackIndexForIndex(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/4 p1, -0x1

    .line 8
    if-ne p0, p1, :cond_0

    .line 9
    .line 10
    return p1

    .line 11
    :cond_0
    return p0
.end method

.method public getPeriod(ILcom/google/android/exoplayer2/Timeline$Period;Z)Lcom/google/android/exoplayer2/Timeline$Period;
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueTimeline;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueTimeline;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 8
    .line 9
    invoke-interface {v1, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getIdAtIndex(I)J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueTimeline;->timelines:Ljava/util/Map;

    .line 14
    .line 15
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Lcom/google/android/exoplayer2/Timeline;

    .line 24
    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-virtual {p0, v1, p2, p3}, Lcom/google/android/exoplayer2/Timeline;->getPeriod(ILcom/google/android/exoplayer2/Timeline$Period;Z)Lcom/google/android/exoplayer2/Timeline$Period;

    .line 29
    .line 30
    .line 31
    :cond_0
    if-eqz v0, :cond_4

    .line 32
    .line 33
    if-eqz p3, :cond_1

    .line 34
    .line 35
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 36
    .line 37
    .line 38
    move-result-wide v1

    .line 39
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 40
    .line 41
    .line 42
    move-result-object p3

    .line 43
    :goto_0
    move-object v2, p3

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    const/4 p3, 0x0

    .line 46
    goto :goto_0

    .line 47
    :goto_1
    if-eqz p0, :cond_2

    .line 48
    .line 49
    invoke-virtual {p2}, Lcom/google/android/exoplayer2/Timeline$Period;->getDurationUs()J

    .line 50
    .line 51
    .line 52
    move-result-wide v0

    .line 53
    :goto_2
    move-wide v5, v0

    .line 54
    goto :goto_3

    .line 55
    :cond_2
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 56
    .line 57
    .line 58
    move-result-object p3

    .line 59
    invoke-static {p3}, Lcom/apple/android/music/playback/util/MetadataUtil;->itemDurationUs(Lcom/apple/android/music/playback/model/PlayerMediaItem;)J

    .line 60
    .line 61
    .line 62
    move-result-wide v0

    .line 63
    goto :goto_2

    .line 64
    :goto_3
    if-eqz p0, :cond_3

    .line 65
    .line 66
    invoke-virtual {p2}, Lcom/google/android/exoplayer2/Timeline$Period;->getPositionInWindowUs()J

    .line 67
    .line 68
    .line 69
    move-result-wide v0

    .line 70
    :goto_4
    move-wide v7, v0

    .line 71
    goto :goto_5

    .line 72
    :cond_3
    const-wide/16 v0, 0x0

    .line 73
    .line 74
    goto :goto_4

    .line 75
    :goto_5
    move-object v3, v2

    .line 76
    move v4, p1

    .line 77
    move-object v1, p2

    .line 78
    invoke-virtual/range {v1 .. v8}, Lcom/google/android/exoplayer2/Timeline$Period;->set(Ljava/lang/Object;Ljava/lang/Object;IJJ)Lcom/google/android/exoplayer2/Timeline$Period;

    .line 79
    .line 80
    .line 81
    goto :goto_6

    .line 82
    :cond_4
    move v4, p1

    .line 83
    move-object v1, p2

    .line 84
    if-eqz p3, :cond_5

    .line 85
    .line 86
    const-wide/16 p0, -0x1

    .line 87
    .line 88
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    iput-object p0, v1, Lcom/google/android/exoplayer2/Timeline$Period;->id:Ljava/lang/Object;

    .line 93
    .line 94
    :cond_5
    :goto_6
    iput v4, v1, Lcom/google/android/exoplayer2/Timeline$Period;->windowIndex:I

    .line 95
    .line 96
    return-object v1
.end method

.method public getPeriodCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueTimeline;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemCount()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getPreviousWindowIndex(IIZ)I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueTimeline;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->previousPlaybackIndexForIndex(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/4 p1, -0x1

    .line 8
    if-ne p0, p1, :cond_0

    .line 9
    .line 10
    return p1

    .line 11
    :cond_0
    return p0
.end method

.method public getUidOfPeriod(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getWindow(ILcom/google/android/exoplayer2/Timeline$Window;J)Lcom/google/android/exoplayer2/Timeline$Window;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v15, p1

    .line 4
    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    iget-object v2, v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueTimeline;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 8
    .line 9
    invoke-interface {v2, v15}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    iget-object v3, v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueTimeline;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 14
    .line 15
    invoke-interface {v3, v15}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getIdAtIndex(I)J

    .line 16
    .line 17
    .line 18
    move-result-wide v3

    .line 19
    iget-object v0, v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueTimeline;->timelines:Ljava/util/Map;

    .line 20
    .line 21
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lcom/google/android/exoplayer2/Timeline;

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    move-wide/from16 v4, p3

    .line 35
    .line 36
    invoke-virtual {v0, v3, v1, v4, v5}, Lcom/google/android/exoplayer2/Timeline;->getWindow(ILcom/google/android/exoplayer2/Timeline$Window;J)Lcom/google/android/exoplayer2/Timeline$Window;

    .line 37
    .line 38
    .line 39
    :cond_0
    if-eqz v2, :cond_d

    .line 40
    .line 41
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-static {v4}, Lcom/apple/android/music/playback/util/MetadataUtil;->itemDurationUs(Lcom/apple/android/music/playback/model/PlayerMediaItem;)J

    .line 46
    .line 47
    .line 48
    move-result-wide v4

    .line 49
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 50
    .line 51
    .line 52
    move-result-wide v6

    .line 53
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    const/4 v6, 0x0

    .line 58
    if-eqz v0, :cond_1

    .line 59
    .line 60
    iget-object v7, v1, Lcom/google/android/exoplayer2/Timeline$Window;->tag:Ljava/lang/Object;

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    move-object v7, v6

    .line 64
    :goto_0
    if-eqz v0, :cond_2

    .line 65
    .line 66
    iget-object v6, v1, Lcom/google/android/exoplayer2/Timeline$Window;->manifest:Ljava/lang/Object;

    .line 67
    .line 68
    :cond_2
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    if-eqz v0, :cond_3

    .line 74
    .line 75
    iget-wide v10, v1, Lcom/google/android/exoplayer2/Timeline$Window;->durationUs:J

    .line 76
    .line 77
    cmp-long v12, v10, v8

    .line 78
    .line 79
    if-eqz v12, :cond_3

    .line 80
    .line 81
    move-wide v13, v10

    .line 82
    goto :goto_1

    .line 83
    :cond_3
    move-wide v13, v4

    .line 84
    :goto_1
    const/4 v10, 0x1

    .line 85
    if-eqz v0, :cond_6

    .line 86
    .line 87
    iget-boolean v4, v1, Lcom/google/android/exoplayer2/Timeline$Window;->isDynamic:Z

    .line 88
    .line 89
    if-nez v4, :cond_5

    .line 90
    .line 91
    cmp-long v4, v13, v8

    .line 92
    .line 93
    if-nez v4, :cond_4

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_4
    move-wide v4, v8

    .line 97
    move v9, v3

    .line 98
    goto :goto_3

    .line 99
    :cond_5
    :goto_2
    move-wide v4, v8

    .line 100
    move v9, v10

    .line 101
    goto :goto_3

    .line 102
    :cond_6
    cmp-long v4, v4, v8

    .line 103
    .line 104
    if-nez v4, :cond_4

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :goto_3
    if-eqz v0, :cond_7

    .line 108
    .line 109
    iget-boolean v8, v1, Lcom/google/android/exoplayer2/Timeline$Window;->isSeekable:Z

    .line 110
    .line 111
    goto :goto_4

    .line 112
    :cond_7
    cmp-long v8, v13, v4

    .line 113
    .line 114
    if-eqz v8, :cond_8

    .line 115
    .line 116
    move v8, v10

    .line 117
    goto :goto_4

    .line 118
    :cond_8
    move v8, v3

    .line 119
    :goto_4
    if-eqz v0, :cond_a

    .line 120
    .line 121
    iget-boolean v3, v1, Lcom/google/android/exoplayer2/Timeline$Window;->isLive:Z

    .line 122
    .line 123
    :cond_9
    move v10, v3

    .line 124
    goto :goto_5

    .line 125
    :cond_a
    cmp-long v11, v13, v4

    .line 126
    .line 127
    if-nez v11, :cond_9

    .line 128
    .line 129
    :goto_5
    const-wide/16 v11, 0x0

    .line 130
    .line 131
    if-eqz v0, :cond_b

    .line 132
    .line 133
    move-wide/from16 p3, v4

    .line 134
    .line 135
    iget-wide v4, v1, Lcom/google/android/exoplayer2/Timeline$Window;->defaultPositionUs:J

    .line 136
    .line 137
    cmp-long v3, v4, p3

    .line 138
    .line 139
    if-eqz v3, :cond_b

    .line 140
    .line 141
    goto :goto_6

    .line 142
    :cond_b
    move-wide v4, v11

    .line 143
    :goto_6
    if-eqz v0, :cond_c

    .line 144
    .line 145
    iget-wide v11, v1, Lcom/google/android/exoplayer2/Timeline$Window;->positionInFirstPeriodUs:J

    .line 146
    .line 147
    :cond_c
    move-wide/from16 v17, v11

    .line 148
    .line 149
    move-wide v11, v4

    .line 150
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    move-object v1, v2

    .line 156
    move-object v3, v6

    .line 157
    move-object v2, v7

    .line 158
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    move/from16 v16, p1

    .line 164
    .line 165
    move-object/from16 v0, p2

    .line 166
    .line 167
    invoke-virtual/range {v0 .. v18}, Lcom/google/android/exoplayer2/Timeline$Window;->set(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJZZZJJIIJ)Lcom/google/android/exoplayer2/Timeline$Window;

    .line 168
    .line 169
    .line 170
    :cond_d
    return-object p2
.end method

.method public getWindowCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlaybackQueueTimeline;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemCount()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
