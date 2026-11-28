.class public final Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$Companion;,
        Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u0000 -2\u00020\u0001:\u0002.-B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J/\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ-\u0010\u0015\u001a\u00020\u0014\"\u0004\u0008\u0000\u0010\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00028\u0000H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001bJ%\u0010!\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0019\u00a2\u0006\u0004\u0008!\u0010\"J%\u0010%\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00082\u0006\u0010$\u001a\u00020\u0008\u00a2\u0006\u0004\u0008%\u0010&J1\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010(\u001a\u00020\'2\u0006\u0010#\u001a\u00020\u0008\u00a2\u0006\u0004\u0008*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010,\u00a8\u0006/"
    }
    d2 = {
        "Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;",
        "",
        "",
        "androidID",
        "<init>",
        "(Ljava/lang/String;)V",
        "Lcom/apple/android/music/playback/queue/PlaybackQueueManager;",
        "playbackQueueManager",
        "",
        "queueSize",
        "queueStartIndex",
        "",
        "Lbe/n;",
        "createItems",
        "(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;II)Ljava/util/List;",
        "T",
        "Lorg/json/JSONObject;",
        "customData",
        "key",
        "value",
        "",
        "addCustomData",
        "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V",
        "Lcom/apple/android/music/playback/model/PlayerMediaItem;",
        "item",
        "",
        "isVideo",
        "(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z",
        "isLive",
        "",
        "startPlaybackPosition",
        "playWhenReady",
        "Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;",
        "createMediaQueueItems",
        "(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;JZ)Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;",
        "index",
        "count",
        "createMediaQueueItemsFromIndex",
        "(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;II)Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;",
        "Lcom/apple/android/music/playback/reporting/PlayActivityEvent;",
        "playActivityEvent",
        "Lcom/google/android/gms/cast/MediaInfo;",
        "getItemMediaInfo",
        "(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/reporting/PlayActivityEvent;I)Lcom/google/android/gms/cast/MediaInfo;",
        "Ljava/lang/String;",
        "Companion",
        "MediaQueueItems",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x0

.field private static final ANDROID_ID:Ljava/lang/String; = "ANDROID_ID"

.field private static final AUDIO_MP4:Ljava/lang/String; = "audio/mp4"

.field private static final BASE_TYPE_AUDIO:Ljava/lang/String; = "audio"

.field private static final BASE_TYPE_VIDEO:Ljava/lang/String; = "video"

.field private static final CLOUD_ALBUM_ID_KEY:Ljava/lang/String; = "cloud-album-id"

.field private static final CONTAINER_FEATURE_NAME_KEY:Ljava/lang/String; = "containerFeatureName"

.field private static final CONTAINER_PLAYLIST_VERSION_HASH_KEY:Ljava/lang/String; = "containerPlaylistVersionHash"

.field public static final Companion:Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$Companion;

.field private static final ITEM_DATA_CLOUD_ID_KEY:Ljava/lang/String; = "cloud-id"

.field private static final ITEM_DATA_CONTAINER_ID_KEY:Ljava/lang/String; = "containerId"

.field private static final ITEM_DATA_CONTAINER_TYPE_KEY:Ljava/lang/String; = "containerType"

.field private static final ITEM_DATA_ID_KEY:Ljava/lang/String; = "itemId"

.field private static final ITEM_DATA_IS_EXPLICIT_KEY:Ljava/lang/String; = "isExplicit"

.field private static final ITEM_DATA_IS_PLAYABLE:Ljava/lang/String; = "isPlayable"

.field private static final ITEM_DATA_STORE_ID_KEY:Ljava/lang/String; = "purchased-adam-id"

.field private static final ITEM_DATA_SUBSCRIPTION_ID_KEY:Ljava/lang/String; = "subscription-adam-id"

.field private static final ITEM_DATA_TYPE_KEY:Ljava/lang/String; = "itemType"

.field private static final LOCAL_QUEUE_ITEM_ID:Ljava/lang/String; = "localQueueItemId"

.field private static final LOCAL_QUEUE_ITEM_INDEX:Ljava/lang/String; = "localQueueItemIndex"

.field private static final LOCAL_QUEUE_UUID:Ljava/lang/String; = "localQueueUUID"

.field private static final MAX_NUM_OF_ITEMS:I = 0x64

.field private static final MAX_PREVIOUS_ITEMS:I = 0xa

.field private static final RADIO_STATION_HASH_KEY:Ljava/lang/String; = "station-hash"

.field private static final RADIO_STATION_ID_KEY:Ljava/lang/String; = "radio-station-id"

.field private static final RECOMMENDATION_ID_KEY:Ljava/lang/String; = "reco-data"

.field private static final TAG:Ljava/lang/String; = "CastQueueItemsFactory"

.field private static final VIDEO_MP4:Ljava/lang/String; = "video/mp4"


# instance fields
.field private final androidID:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->Companion:Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "androidID"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->androidID:Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method

.method private final addCustomData(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/json/JSONObject;",
            "Ljava/lang/String;",
            "TT;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p1, p2, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catch_0
    move-exception p0

    .line 6
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private final createItems(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;II)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueManager;",
            "II)",
            "Ljava/util/List<",
            "Lbe/n;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-gtz p2, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemCount()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-lt p3, v1, :cond_1

    .line 10
    .line 11
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemCount()I

    .line 12
    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getQueueUUID()Ljava/util/UUID;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const/4 v2, 0x0

    .line 29
    :goto_0
    if-ge v2, p2, :cond_3

    .line 30
    .line 31
    add-int v3, v2, p3

    .line 32
    .line 33
    invoke-interface {p1, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    if-eqz v4, :cond_2

    .line 38
    .line 39
    new-instance v5, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 40
    .line 41
    invoke-direct {v5}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const/4 v6, 0x1

    .line 45
    invoke-virtual {v5, v6}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 46
    .line 47
    .line 48
    invoke-interface {p1, v5, v2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V

    .line 49
    .line 50
    .line 51
    invoke-interface {v4}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    invoke-virtual {v5}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->build()Lcom/apple/android/music/playback/reporting/PlayActivityEvent;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    const-string v7, "build(...)"

    .line 60
    .line 61
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, p1, v6, v5, v3}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->getItemMediaInfo(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/reporting/PlayActivityEvent;I)Lcom/google/android/gms/cast/MediaInfo;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    invoke-interface {v4}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 69
    .line 70
    .line 71
    move-result-wide v6

    .line 72
    const/16 v8, 0x10

    .line 73
    .line 74
    invoke-static {v8}, LGj/a;->h(I)V

    .line 75
    .line 76
    .line 77
    invoke-static {v6, v7, v8}, Ljava/lang/Long;->toString(JI)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    const-string v7, "toString(...)"

    .line 82
    .line 83
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    if-eqz v5, :cond_2

    .line 87
    .line 88
    new-instance v6, Lorg/json/JSONObject;

    .line 89
    .line 90
    invoke-direct {v6}, Lorg/json/JSONObject;-><init>()V

    .line 91
    .line 92
    .line 93
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    const-string v7, "localQueueItemIndex"

    .line 98
    .line 99
    invoke-direct {p0, v6, v7, v3}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->addCustomData(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    invoke-interface {v4}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 103
    .line 104
    .line 105
    move-result-wide v3

    .line 106
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    const-string v4, "localQueueItemId"

    .line 111
    .line 112
    invoke-direct {p0, v6, v4, v3}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->addCustomData(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    const-string v3, "localQueueUUID"

    .line 116
    .line 117
    invoke-direct {p0, v6, v3, v1}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->addCustomData(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    const-string v3, "ANDROID_ID"

    .line 121
    .line 122
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->androidID:Ljava/lang/String;

    .line 123
    .line 124
    invoke-direct {p0, v6, v3, v4}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->addCustomData(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    new-instance v3, Lbe/n$a;

    .line 128
    .line 129
    invoke-direct {v3, v5}, Lbe/n$a;-><init>(Lcom/google/android/gms/cast/MediaInfo;)V

    .line 130
    .line 131
    .line 132
    iget-object v4, v3, Lbe/n$a;->a:Lbe/n;

    .line 133
    .line 134
    iget-object v4, v4, Lbe/n;->k:Lbe/n$b;

    .line 135
    .line 136
    iget-object v4, v4, Lbe/n$b;->a:Lbe/n;

    .line 137
    .line 138
    iput-object v6, v4, Lbe/n;->j:Lorg/json/JSONObject;

    .line 139
    .line 140
    invoke-virtual {v3}, Lbe/n$a;->a()Lbe/n;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_3
    return-object v0
.end method

.method private final isLive(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z
    .locals 0

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isLiveRadio()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final isVideo(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z
    .locals 0

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 p1, 0x3

    .line 6
    if-eq p0, p1, :cond_1

    .line 7
    .line 8
    const/4 p1, 0x2

    .line 9
    if-eq p0, p1, :cond_1

    .line 10
    .line 11
    const/4 p1, 0x7

    .line 12
    if-eq p0, p1, :cond_1

    .line 13
    .line 14
    const/4 p1, 0x4

    .line 15
    if-eq p0, p1, :cond_1

    .line 16
    .line 17
    const/4 p1, 0x6

    .line 18
    if-ne p0, p1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    return p0

    .line 23
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 24
    return p0
.end method


# virtual methods
.method public final createMediaQueueItems(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;JZ)Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;
    .locals 8

    .line 1
    const-string v0, "playbackQueueManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemCount()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemCount()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    const/16 v3, 0x64

    .line 19
    .line 20
    if-le v2, v3, :cond_1

    .line 21
    .line 22
    add-int/lit8 v1, v1, -0xa

    .line 23
    .line 24
    int-to-double v0, v1

    .line 25
    const-wide/16 v4, 0x0

    .line 26
    .line 27
    invoke-static {v0, v1, v4, v5}, Ljava/lang/Math;->max(DD)D

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    double-to-int v0, v0

    .line 32
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getUpcomingItems()Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    add-int/lit8 v1, v1, 0xb

    .line 41
    .line 42
    if-le v1, v3, :cond_0

    .line 43
    .line 44
    move v1, v3

    .line 45
    :cond_0
    move v4, v0

    .line 46
    move v0, v1

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    const/4 v1, 0x0

    .line 49
    move v4, v1

    .line 50
    :goto_0
    new-instance v1, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;

    .line 51
    .line 52
    invoke-direct {p0, p1, v0, v4}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->createItems(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;II)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    move-object v2, p1

    .line 57
    move-wide v5, p2

    .line 58
    move v7, p4

    .line 59
    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Ljava/util/List;IJZ)V

    .line 60
    .line 61
    .line 62
    return-object v1
.end method

.method public final createMediaQueueItemsFromIndex(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;II)Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;
    .locals 8

    .line 1
    const-string v0, "playbackQueueManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemCount()I

    .line 7
    .line 8
    .line 9
    new-instance v3, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getQueueUUID()Ljava/util/UUID;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    add-int/2addr p3, p2

    .line 23
    move v1, p2

    .line 24
    :goto_0
    if-ge v1, p3, :cond_2

    .line 25
    .line 26
    invoke-interface {p1, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    if-nez v2, :cond_0

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_0
    new-instance v4, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 34
    .line 35
    invoke-direct {v4}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const/4 v5, 0x1

    .line 39
    invoke-virtual {v4, v5}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 40
    .line 41
    .line 42
    invoke-interface {p1, v4, v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V

    .line 43
    .line 44
    .line 45
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    invoke-virtual {v4}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->build()Lcom/apple/android/music/playback/reporting/PlayActivityEvent;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    const-string v6, "build(...)"

    .line 54
    .line 55
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, p1, v5, v4, v1}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->getItemMediaInfo(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/reporting/PlayActivityEvent;I)Lcom/google/android/gms/cast/MediaInfo;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    if-nez v4, :cond_1

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 66
    .line 67
    .line 68
    move-result-wide v5

    .line 69
    const/16 v7, 0x10

    .line 70
    .line 71
    invoke-static {v7}, LGj/a;->h(I)V

    .line 72
    .line 73
    .line 74
    invoke-static {v5, v6, v7}, Ljava/lang/Long;->toString(JI)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    const-string v6, "toString(...)"

    .line 79
    .line 80
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    new-instance v5, Lorg/json/JSONObject;

    .line 84
    .line 85
    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    .line 86
    .line 87
    .line 88
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object v6

    .line 92
    const-string v7, "localQueueItemIndex"

    .line 93
    .line 94
    invoke-direct {p0, v5, v7, v6}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->addCustomData(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 98
    .line 99
    .line 100
    move-result-wide v6

    .line 101
    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    const-string v6, "localQueueItemId"

    .line 106
    .line 107
    invoke-direct {p0, v5, v6, v2}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->addCustomData(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    const-string v2, "localQueueUUID"

    .line 111
    .line 112
    invoke-direct {p0, v5, v2, v0}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->addCustomData(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    const-string v2, "ANDROID_ID"

    .line 116
    .line 117
    iget-object v6, p0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->androidID:Ljava/lang/String;

    .line 118
    .line 119
    invoke-direct {p0, v5, v2, v6}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->addCustomData(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    new-instance v2, Lbe/n$a;

    .line 123
    .line 124
    invoke-direct {v2, v4}, Lbe/n$a;-><init>(Lcom/google/android/gms/cast/MediaInfo;)V

    .line 125
    .line 126
    .line 127
    iget-object v4, v2, Lbe/n$a;->a:Lbe/n;

    .line 128
    .line 129
    iget-object v4, v4, Lbe/n;->k:Lbe/n$b;

    .line 130
    .line 131
    iget-object v4, v4, Lbe/n$b;->a:Lbe/n;

    .line 132
    .line 133
    iput-object v5, v4, Lbe/n;->j:Lorg/json/JSONObject;

    .line 134
    .line 135
    invoke-virtual {v2}, Lbe/n$a;->a()Lbe/n;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_2
    new-instance v1, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;

    .line 146
    .line 147
    const-wide/16 v5, -0x1

    .line 148
    .line 149
    const/4 v7, 0x0

    .line 150
    move-object v2, p1

    .line 151
    move v4, p2

    .line 152
    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Ljava/util/List;IJZ)V

    .line 153
    .line 154
    .line 155
    return-object v1
.end method

.method public final getItemMediaInfo(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/reporting/PlayActivityEvent;I)Lcom/google/android/gms/cast/MediaInfo;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p4

    .line 8
    .line 9
    const-string v4, "playbackQueueManager"

    .line 10
    .line 11
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v4, "playActivityEvent"

    .line 15
    .line 16
    move-object/from16 v5, p3

    .line 17
    .line 18
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    goto/16 :goto_a

    .line 24
    .line 25
    :cond_0
    new-instance v4, Lbe/k;

    .line 26
    .line 27
    const/4 v6, 0x3

    .line 28
    invoke-direct {v4, v6}, Lbe/k;-><init>(I)V

    .line 29
    .line 30
    .line 31
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getCloudLibraryUniversalId()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    const-string v7, ""

    .line 36
    .line 37
    if-eqz v6, :cond_3

    .line 38
    .line 39
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    if-nez v6, :cond_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getCloudLibraryUniversalId()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    const-string v8, "0"

    .line 51
    .line 52
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    if-nez v6, :cond_3

    .line 57
    .line 58
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getCloudLibraryUniversalId()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    if-nez v6, :cond_2

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    move-object v7, v6

    .line 66
    goto :goto_1

    .line 67
    :cond_3
    :goto_0
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    if-nez v6, :cond_2

    .line 72
    .line 73
    :goto_1
    const-string v6, "itemId"

    .line 74
    .line 75
    invoke-virtual {v4, v6, v7}, Lbe/k;->a0(Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 79
    .line 80
    .line 81
    move-result v6

    .line 82
    invoke-static {v6}, Lcom/apple/android/music/playback/util/PlaybackUtil;->mediaItemTypeString(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    const-string v8, "itemType"

    .line 87
    .line 88
    invoke-virtual {v4, v8, v6}, Lbe/k;->a0(Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    const-string v6, "containerId"

    .line 92
    .line 93
    invoke-interface {v1, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerStoreIdAtIndex(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v8

    .line 97
    invoke-virtual {v4, v6, v8}, Lbe/k;->a0(Ljava/lang/String;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-interface {v1, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerTypeAtIndex(I)I

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    invoke-static {v1}, Lcom/apple/android/music/playback/util/PlaybackUtil;->mediaContainerTypeString(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    const-string v3, "containerType"

    .line 109
    .line 110
    invoke-virtual {v4, v3, v1}, Lbe/k;->a0(Ljava/lang/String;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isExplicitContent()Z

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    const-string v3, "isExplicit"

    .line 118
    .line 119
    const/4 v6, 0x2

    .line 120
    invoke-static {v6, v3}, Lbe/k;->b0(ILjava/lang/String;)V

    .line 121
    .line 122
    .line 123
    iget-object v8, v4, Lbe/k;->b:Landroid/os/Bundle;

    .line 124
    .line 125
    invoke-virtual {v8, v3, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 126
    .line 127
    .line 128
    invoke-direct {v0, v2}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->isLive(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    if-eqz v1, :cond_4

    .line 133
    .line 134
    move v1, v6

    .line 135
    goto :goto_2

    .line 136
    :cond_4
    const/4 v1, 0x1

    .line 137
    :goto_2
    const-wide/16 v8, 0x0

    .line 138
    .line 139
    if-eq v1, v6, :cond_b

    .line 140
    .line 141
    invoke-virtual {v5}, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->getItemPurchaseId()J

    .line 142
    .line 143
    .line 144
    move-result-wide v10

    .line 145
    cmp-long v3, v10, v8

    .line 146
    .line 147
    if-eqz v3, :cond_5

    .line 148
    .line 149
    const-string v3, "purchased-adam-id"

    .line 150
    .line 151
    invoke-static {v10, v11}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v10

    .line 155
    invoke-virtual {v4, v3, v10}, Lbe/k;->a0(Ljava/lang/String;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    :cond_5
    invoke-virtual {v5}, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->getItemSubscriptionId()J

    .line 159
    .line 160
    .line 161
    move-result-wide v10

    .line 162
    cmp-long v3, v10, v8

    .line 163
    .line 164
    if-eqz v3, :cond_6

    .line 165
    .line 166
    const-string v3, "subscription-adam-id"

    .line 167
    .line 168
    invoke-static {v10, v11}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v10

    .line 172
    invoke-virtual {v4, v3, v10}, Lbe/k;->a0(Ljava/lang/String;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    :cond_6
    invoke-virtual {v5}, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->getItemCloudId()J

    .line 176
    .line 177
    .line 178
    move-result-wide v10

    .line 179
    cmp-long v3, v10, v8

    .line 180
    .line 181
    if-eqz v3, :cond_7

    .line 182
    .line 183
    const-string v3, "cloud-id"

    .line 184
    .line 185
    invoke-static {v10, v11}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v10

    .line 189
    invoke-virtual {v4, v3, v10}, Lbe/k;->a0(Ljava/lang/String;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    :cond_7
    invoke-virtual {v5}, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->getContainerCloudAlbumId()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    if-eqz v3, :cond_9

    .line 197
    .line 198
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 199
    .line 200
    .line 201
    move-result v10

    .line 202
    if-nez v10, :cond_8

    .line 203
    .line 204
    goto :goto_3

    .line 205
    :cond_8
    const-string v10, "cloud-album-id"

    .line 206
    .line 207
    invoke-virtual {v4, v10, v3}, Lbe/k;->a0(Ljava/lang/String;Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    :cond_9
    :goto_3
    invoke-virtual {v5}, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->getPlaylistVersionHash()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v3

    .line 214
    if-eqz v3, :cond_b

    .line 215
    .line 216
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 217
    .line 218
    .line 219
    move-result v10

    .line 220
    if-nez v10, :cond_a

    .line 221
    .line 222
    goto :goto_4

    .line 223
    :cond_a
    const-string v10, "containerPlaylistVersionHash"

    .line 224
    .line 225
    invoke-virtual {v4, v10, v3}, Lbe/k;->a0(Ljava/lang/String;Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    :cond_b
    :goto_4
    invoke-virtual {v5}, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->getFeatureName()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v3

    .line 232
    if-eqz v3, :cond_d

    .line 233
    .line 234
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 235
    .line 236
    .line 237
    move-result v10

    .line 238
    if-nez v10, :cond_c

    .line 239
    .line 240
    goto :goto_5

    .line 241
    :cond_c
    const-string v10, "containerFeatureName"

    .line 242
    .line 243
    invoke-virtual {v4, v10, v3}, Lbe/k;->a0(Ljava/lang/String;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    :cond_d
    :goto_5
    invoke-virtual {v5}, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->getStationId()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v3

    .line 250
    if-eqz v3, :cond_f

    .line 251
    .line 252
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 253
    .line 254
    .line 255
    move-result v10

    .line 256
    if-nez v10, :cond_e

    .line 257
    .line 258
    goto :goto_6

    .line 259
    :cond_e
    const-string v10, "radio-station-id"

    .line 260
    .line 261
    invoke-virtual {v4, v10, v3}, Lbe/k;->a0(Ljava/lang/String;Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    :cond_f
    :goto_6
    invoke-virtual {v5}, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->getStationHash()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v3

    .line 268
    if-eqz v3, :cond_11

    .line 269
    .line 270
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 271
    .line 272
    .line 273
    move-result v10

    .line 274
    if-nez v10, :cond_10

    .line 275
    .line 276
    goto :goto_7

    .line 277
    :cond_10
    const-string v10, "station-hash"

    .line 278
    .line 279
    invoke-virtual {v4, v10, v3}, Lbe/k;->a0(Ljava/lang/String;Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    :cond_11
    :goto_7
    invoke-virtual {v5}, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->getRecommendationId()Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v3

    .line 286
    if-eqz v3, :cond_13

    .line 287
    .line 288
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 289
    .line 290
    .line 291
    move-result v5

    .line 292
    if-nez v5, :cond_12

    .line 293
    .line 294
    goto :goto_8

    .line 295
    :cond_12
    const-string v5, "reco-data"

    .line 296
    .line 297
    invoke-virtual {v4, v5, v3}, Lbe/k;->a0(Ljava/lang/String;Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    :cond_13
    :goto_8
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getDuration()J

    .line 301
    .line 302
    .line 303
    move-result-wide v10

    .line 304
    cmp-long v3, v10, v8

    .line 305
    .line 306
    const-wide/16 v12, -0x1

    .line 307
    .line 308
    if-gez v3, :cond_14

    .line 309
    .line 310
    move-wide v10, v12

    .line 311
    :cond_14
    invoke-direct {v0, v2}, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory;->isVideo(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z

    .line 312
    .line 313
    .line 314
    move-result v0

    .line 315
    if-eqz v0, :cond_15

    .line 316
    .line 317
    const-string v0, "video/mp4"

    .line 318
    .line 319
    goto :goto_9

    .line 320
    :cond_15
    const-string v0, "audio/mp4"

    .line 321
    .line 322
    :goto_9
    if-ne v1, v6, :cond_18

    .line 323
    .line 324
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getUrl()Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v3

    .line 328
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getUrl()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    if-eqz v3, :cond_17

    .line 332
    .line 333
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 334
    .line 335
    .line 336
    move-result v5

    .line 337
    if-nez v5, :cond_16

    .line 338
    .line 339
    goto :goto_a

    .line 340
    :cond_16
    new-instance v5, Lcom/google/android/gms/cast/MediaInfo$a;

    .line 341
    .line 342
    invoke-direct {v5, v3}, Lcom/google/android/gms/cast/MediaInfo$a;-><init>(Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getUrl()Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v2

    .line 349
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 350
    .line 351
    .line 352
    iput-object v2, v5, Lcom/google/android/gms/cast/MediaInfo$a;->f:Ljava/lang/String;

    .line 353
    .line 354
    goto :goto_b

    .line 355
    :cond_17
    :goto_a
    const/4 v0, 0x0

    .line 356
    return-object v0

    .line 357
    :cond_18
    new-instance v5, Lcom/google/android/gms/cast/MediaInfo$a;

    .line 358
    .line 359
    invoke-direct {v5, v7}, Lcom/google/android/gms/cast/MediaInfo$a;-><init>(Ljava/lang/String;)V

    .line 360
    .line 361
    .line 362
    :goto_b
    iput-object v0, v5, Lcom/google/android/gms/cast/MediaInfo$a;->c:Ljava/lang/String;

    .line 363
    .line 364
    const/4 v0, -0x1

    .line 365
    if-lt v1, v0, :cond_1b

    .line 366
    .line 367
    if-gt v1, v6, :cond_1b

    .line 368
    .line 369
    iput v1, v5, Lcom/google/android/gms/cast/MediaInfo$a;->b:I

    .line 370
    .line 371
    cmp-long v0, v10, v8

    .line 372
    .line 373
    if-gez v0, :cond_1a

    .line 374
    .line 375
    cmp-long v0, v10, v12

    .line 376
    .line 377
    if-nez v0, :cond_19

    .line 378
    .line 379
    goto :goto_c

    .line 380
    :cond_19
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 381
    .line 382
    const-string v1, "Invalid stream duration"

    .line 383
    .line 384
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 385
    .line 386
    .line 387
    throw v0

    .line 388
    :cond_1a
    :goto_c
    iput-wide v10, v5, Lcom/google/android/gms/cast/MediaInfo$a;->e:J

    .line 389
    .line 390
    iput-object v4, v5, Lcom/google/android/gms/cast/MediaInfo$a;->d:Lbe/k;

    .line 391
    .line 392
    new-instance v2, Lcom/google/android/gms/cast/MediaInfo;

    .line 393
    .line 394
    iget v4, v5, Lcom/google/android/gms/cast/MediaInfo$a;->b:I

    .line 395
    .line 396
    iget-object v0, v5, Lcom/google/android/gms/cast/MediaInfo$a;->c:Ljava/lang/String;

    .line 397
    .line 398
    iget-object v6, v5, Lcom/google/android/gms/cast/MediaInfo$a;->d:Lbe/k;

    .line 399
    .line 400
    iget-wide v7, v5, Lcom/google/android/gms/cast/MediaInfo$a;->e:J

    .line 401
    .line 402
    iget-object v14, v5, Lcom/google/android/gms/cast/MediaInfo$a;->f:Ljava/lang/String;

    .line 403
    .line 404
    iget-object v3, v5, Lcom/google/android/gms/cast/MediaInfo$a;->a:Ljava/lang/String;

    .line 405
    .line 406
    const/16 v20, 0x0

    .line 407
    .line 408
    const/16 v21, 0x0

    .line 409
    .line 410
    const/4 v9, 0x0

    .line 411
    const/4 v10, 0x0

    .line 412
    const/4 v11, 0x0

    .line 413
    const/4 v12, 0x0

    .line 414
    const/4 v13, 0x0

    .line 415
    const/4 v15, 0x0

    .line 416
    const-wide/16 v16, -0x1

    .line 417
    .line 418
    const/16 v18, 0x0

    .line 419
    .line 420
    const/16 v19, 0x0

    .line 421
    .line 422
    move-object v5, v0

    .line 423
    invoke-direct/range {v2 .. v21}, Lcom/google/android/gms/cast/MediaInfo;-><init>(Ljava/lang/String;ILjava/lang/String;Lbe/k;JLjava/util/ArrayList;Lbe/r;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;Lbe/s;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    return-object v2

    .line 427
    :cond_1b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 428
    .line 429
    const-string v1, "invalid stream type"

    .line 430
    .line 431
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 432
    .line 433
    .line 434
    throw v0
.end method
