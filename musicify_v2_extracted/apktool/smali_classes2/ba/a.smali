.class public final Lba/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lba/a$a;
    }
.end annotation


# direct methods
.method public static final a(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;)I
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getUserInfoData()Lcom/google/protobuf/h;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    invoke-static {}, Ljava/nio/charset/Charset;->defaultCharset()Ljava/nio/charset/Charset;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    invoke-virtual {v2, v3}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-static {v2}, Lcom/apple/android/music/utils/B0;->q(Ljava/lang/String;)Ljava/util/LinkedHashMap;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const/4 v3, 0x0

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    const-string v4, "raTy"

    .line 23
    .line 24
    invoke-virtual {v2, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    if-nez v4, :cond_1

    .line 29
    .line 30
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    goto :goto_0

    .line 35
    :catch_0
    move v4, v1

    .line 36
    goto :goto_4

    .line 37
    :cond_0
    move-object v4, v3

    .line 38
    :cond_1
    :goto_0
    instance-of v5, v4, Ljava/lang/Double;

    .line 39
    .line 40
    if-eqz v5, :cond_2

    .line 41
    .line 42
    check-cast v4, Ljava/lang/Double;

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    move-object v4, v3

    .line 46
    :goto_1
    if-eqz v4, :cond_3

    .line 47
    .line 48
    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    .line 49
    .line 50
    .line 51
    move-result-wide v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    double-to-int v4, v4

    .line 53
    goto :goto_2

    .line 54
    :cond_3
    move v4, v1

    .line 55
    :goto_2
    if-eqz v2, :cond_4

    .line 56
    .line 57
    :try_start_1
    const-string v5, "raSty"

    .line 58
    .line 59
    invoke-virtual {v2, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    if-nez v2, :cond_5

    .line 64
    .line 65
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    goto :goto_3

    .line 70
    :cond_4
    move-object v2, v3

    .line 71
    :cond_5
    :goto_3
    instance-of v5, v2, Ljava/lang/Double;

    .line 72
    .line 73
    if-eqz v5, :cond_6

    .line 74
    .line 75
    move-object v3, v2

    .line 76
    check-cast v3, Ljava/lang/Double;

    .line 77
    .line 78
    :cond_6
    if-eqz v3, :cond_7

    .line 79
    .line 80
    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    .line 81
    .line 82
    .line 83
    move-result-wide v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 84
    double-to-int v1, v1

    .line 85
    :catch_1
    :cond_7
    :goto_4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getMediaType()I

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getRadioStationName()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getIsAlwaysLive()Z

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getRadioStationName()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    const-string v3, "getRadioStationName(...)"

    .line 99
    .line 100
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    if-lez v2, :cond_8

    .line 108
    .line 109
    const/16 p0, 0x9

    .line 110
    .line 111
    goto :goto_6

    .line 112
    :cond_8
    const/4 v2, 0x4

    .line 113
    if-ne v4, v2, :cond_9

    .line 114
    .line 115
    if-ne v1, v0, :cond_9

    .line 116
    .line 117
    const/16 p0, 0x1b

    .line 118
    .line 119
    goto :goto_6

    .line 120
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;->getMediaType()I

    .line 121
    .line 122
    .line 123
    move-result p0

    .line 124
    packed-switch p0, :pswitch_data_0

    .line 125
    .line 126
    .line 127
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->UNKNOWN:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 128
    .line 129
    goto :goto_5

    .line 130
    :pswitch_0
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->UNKNOWN:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 131
    .line 132
    goto :goto_5

    .line 133
    :pswitch_1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->SEASON:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 134
    .line 135
    goto :goto_5

    .line 136
    :pswitch_2
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->ARTIST:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 137
    .line 138
    goto :goto_5

    .line 139
    :pswitch_3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->RADIO_STATION:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 140
    .line 141
    goto :goto_5

    .line 142
    :pswitch_4
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->PLAYLIST:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 143
    .line 144
    goto :goto_5

    .line 145
    :pswitch_5
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->ALBUM:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 146
    .line 147
    goto :goto_5

    .line 148
    :pswitch_6
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;->UNKNOWN:Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;

    .line 149
    .line 150
    :goto_5
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 151
    .line 152
    .line 153
    move-result p0

    .line 154
    :goto_6
    return p0

    .line 155
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final b(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;IILBa/c0;)Ljava/util/ArrayList;
    .locals 6

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "shouldInclude"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    :goto_0
    if-ge p1, p2, :cond_6

    .line 17
    .line 18
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    goto :goto_3

    .line 25
    :cond_0
    invoke-virtual {p3, v1}, LBa/c0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Ljava/lang/Boolean;

    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_1

    .line 36
    .line 37
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 38
    .line 39
    .line 40
    goto :goto_3

    .line 41
    :cond_1
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    invoke-static {v2}, LGj/v;->r(Ljava/lang/String;)Ljava/lang/Long;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    if-nez v2, :cond_4

    .line 56
    .line 57
    :cond_2
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    if-eqz v2, :cond_3

    .line 66
    .line 67
    invoke-static {v2}, LGj/v;->r(Ljava/lang/String;)Ljava/lang/Long;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    goto :goto_1

    .line 72
    :cond_3
    const/4 v2, 0x0

    .line 73
    :cond_4
    :goto_1
    if-eqz v2, :cond_5

    .line 74
    .line 75
    new-instance v3, Lsa/a;

    .line 76
    .line 77
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 78
    .line 79
    .line 80
    move-result-wide v4

    .line 81
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    packed-switch v1, :pswitch_data_0

    .line 90
    .line 91
    .line 92
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/Item$MediaType;->UNKNOWN:Lcom/apple/android/music/remoteclient/generated/Item$MediaType;

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :pswitch_0
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/Item$MediaType;->MUSIC_VIDEO:Lcom/apple/android/music/remoteclient/generated/Item$MediaType;

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :pswitch_1
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/Item$MediaType;->MUSIC_VIDEO:Lcom/apple/android/music/remoteclient/generated/Item$MediaType;

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :pswitch_2
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/Item$MediaType;->SONG:Lcom/apple/android/music/remoteclient/generated/Item$MediaType;

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :pswitch_3
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/Item$MediaType;->TV_EPISODE:Lcom/apple/android/music/remoteclient/generated/Item$MediaType;

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :pswitch_4
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/Item$MediaType;->MOVIE:Lcom/apple/android/music/remoteclient/generated/Item$MediaType;

    .line 108
    .line 109
    goto :goto_2

    .line 110
    :pswitch_5
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/Item$MediaType;->MUSIC_VIDEO:Lcom/apple/android/music/remoteclient/generated/Item$MediaType;

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :pswitch_6
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/Item$MediaType;->SONG:Lcom/apple/android/music/remoteclient/generated/Item$MediaType;

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :pswitch_7
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/Item$MediaType;->UNKNOWN:Lcom/apple/android/music/remoteclient/generated/Item$MediaType;

    .line 117
    .line 118
    :goto_2
    invoke-direct {v3, v4, v5, v1}, Lsa/a;-><init>(JLcom/apple/android/music/remoteclient/generated/Item$MediaType;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    :cond_5
    :goto_3
    add-int/lit8 p1, p1, 0x1

    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_6
    return-object v0

    .line 128
    nop

    .line 129
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final c(I)I
    .locals 3

    .line 1
    sget v0, Lcom/apple/android/music/common/u0;->a:I

    .line 2
    .line 3
    const/4 v0, 0x3

    .line 4
    if-eq p0, v0, :cond_4

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    if-eq p0, v1, :cond_3

    .line 8
    .line 9
    const/4 v2, 0x6

    .line 10
    if-eq p0, v2, :cond_2

    .line 11
    .line 12
    const/16 v1, 0x9

    .line 13
    .line 14
    if-eq p0, v1, :cond_1

    .line 15
    .line 16
    const/16 v0, 0x1b

    .line 17
    .line 18
    if-eq p0, v0, :cond_0

    .line 19
    .line 20
    const/4 p0, 0x0

    .line 21
    return p0

    .line 22
    :cond_0
    const/4 p0, 0x5

    .line 23
    return p0

    .line 24
    :cond_1
    return v0

    .line 25
    :cond_2
    return v1

    .line 26
    :cond_3
    const/4 p0, 0x2

    .line 27
    return p0

    .line 28
    :cond_4
    const/4 p0, 0x1

    .line 29
    return p0
.end method

.method public static final d(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;)I
    .locals 4

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lba/a$a;->b:[I

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    aget p0, v0, p0

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eq p0, v0, :cond_2

    .line 17
    .line 18
    const/4 v2, 0x2

    .line 19
    if-eq p0, v2, :cond_2

    .line 20
    .line 21
    const/4 v3, 0x3

    .line 22
    if-eq p0, v3, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    if-eq p0, v0, :cond_0

    .line 26
    .line 27
    return v1

    .line 28
    :cond_0
    return v2

    .line 29
    :cond_1
    return v0

    .line 30
    :cond_2
    return v1
.end method

.method public static final e(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)I
    .locals 3

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lba/a$a;->c:[I

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    aget p0, v0, p0

    .line 13
    .line 14
    const/4 v0, -0x1

    .line 15
    const/4 v1, 0x1

    .line 16
    if-eq p0, v1, :cond_2

    .line 17
    .line 18
    const/4 v2, 0x2

    .line 19
    if-eq p0, v2, :cond_1

    .line 20
    .line 21
    const/4 v2, 0x3

    .line 22
    if-eq p0, v2, :cond_0

    .line 23
    .line 24
    return v0

    .line 25
    :cond_0
    return v1

    .line 26
    :cond_1
    const/4 p0, 0x0

    .line 27
    return p0

    .line 28
    :cond_2
    return v0
.end method

.method public static final f(Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;)I
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lba/a$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    aget p0, v0, p0

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    packed-switch p0, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    return v0

    .line 19
    :pswitch_0
    const/4 p0, 0x3

    .line 20
    return p0

    .line 21
    :pswitch_1
    return v0

    .line 22
    :pswitch_2
    const/4 p0, 0x2

    .line 23
    return p0

    .line 24
    :pswitch_3
    const/4 p0, 0x1

    .line 25
    return p0

    .line 26
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
