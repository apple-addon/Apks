.class public final Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$Companion;,
        Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$FetchTracksTask;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u0000 .2\u00020\u0001:\u0002./B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000cH\u0016J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000cH\u0016J\u0008\u0010\u0013\u001a\u00020\u0010H\u0016J\u0008\u0010\u0014\u001a\u00020\u0015H\u0016J\u0008\u0010\u0016\u001a\u00020\u0017H\u0016J\u0008\u0010\u0018\u001a\u00020\u0010H\u0016J\u0012\u0010\u0019\u001a\u00020\u001a2\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\u001e\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010 \u001a\u00020\u001a2\u0008\u0008\u0002\u0010!\u001a\u00020\u001aJ\n\u0010\"\u001a\u0004\u0018\u00010#H\u0002J\u001c\u0010$\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&0%2\u0006\u0010\'\u001a\u00020\u001cH\u0002J\u0016\u0010(\u001a\u00020\u00102\u000c\u0010)\u001a\u0008\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\u0014\u0010*\u001a\u00020\u00102\n\u0010+\u001a\u00060,j\u0002`-H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00060\u000eR\u00020\u0000X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00060"
    }
    d2 = {
        "Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;",
        "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;",
        "configInformationProvider",
        "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;",
        "responseParser",
        "Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;",
        "backgroundExecutorService",
        "Ljava/util/concurrent/ExecutorService;",
        "<init>",
        "(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;Ljava/util/concurrent/ExecutorService;)V",
        "listeners",
        "",
        "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;",
        "fetchTracksTask",
        "Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$FetchTracksTask;",
        "addListener",
        "",
        "listener",
        "removeListener",
        "fetchItemsIfNeeded",
        "getDuplicatesAllowed",
        "",
        "getSourceType",
        "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;",
        "release",
        "getRemainingTracksCount",
        "",
        "currentMediaItem",
        "Lcom/apple/android/music/playback/model/PlayerMediaItem;",
        "fetchTracks",
        "",
        "Lcom/apple/android/music/playback/model/StoreMediaItem;",
        "reasonType",
        "numItemsToFetch",
        "buildAutoplayRequestFromQueue",
        "Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;",
        "getDataFromItem",
        "Lkotlin/Pair;",
        "",
        "mediaItem",
        "notifySourceUpdate",
        "items",
        "notifySourceError",
        "e",
        "Ljava/lang/Exception;",
        "Lkotlin/Exception;",
        "Companion",
        "FetchTracksTask",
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


# static fields
.field public static final Companion:Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$Companion;

.field private static final MAX_AUTO_PLAY_REQUEST_BODY_DATA:I = 0xa

.field private static final MAX_AUTO_PLAY_RESPONSE_LIMIT:I = 0xa

.field private static final MIN_ITEMS_TO_MAINTAIN:I = 0x3

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private final backgroundExecutorService:Ljava/util/concurrent/ExecutorService;

.field private final configInformationProvider:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

.field private final fetchTracksTask:Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$FetchTracksTask;

.field private final listeners:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;",
            ">;"
        }
    .end annotation
.end field

.field private final responseParser:Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->Companion:Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$Companion;

    .line 8
    .line 9
    const-string v0, "AutoPlayQueueSourceImpl"

    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->TAG:Ljava/lang/String;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;Ljava/util/concurrent/ExecutorService;)V
    .locals 1

    .line 1
    const-string v0, "configInformationProvider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "responseParser"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "backgroundExecutorService"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->configInformationProvider:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 20
    .line 21
    iput-object p2, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->responseParser:Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 22
    .line 23
    iput-object p3, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->backgroundExecutorService:Ljava/util/concurrent/ExecutorService;

    .line 24
    .line 25
    new-instance p1, Ljava/util/LinkedHashSet;

    .line 26
    .line 27
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->listeners:Ljava/util/Set;

    .line 31
    .line 32
    new-instance p1, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$FetchTracksTask;

    .line 33
    .line 34
    invoke-direct {p1, p0}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$FetchTracksTask;-><init>(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->fetchTracksTask:Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$FetchTracksTask;

    .line 38
    .line 39
    return-void
.end method

.method public static final synthetic access$getConfigInformationProvider$p(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->configInformationProvider:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getListeners$p(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->listeners:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->responseParser:Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$notifySourceError(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->notifySourceError(Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$notifySourceUpdate(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->notifySourceUpdate(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final buildAutoplayRequestFromQueue()Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;
    .locals 14

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->configInformationProvider:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->playbackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemCount()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    add-int/lit8 v2, v1, -0x1

    .line 12
    .line 13
    add-int/lit8 v1, v1, -0xa

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-static {v3, v1}, Ljava/lang/Math;->max(II)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/4 v4, 0x0

    .line 21
    if-gt v1, v2, :cond_b

    .line 22
    .line 23
    move-object v5, v4

    .line 24
    :goto_0
    invoke-interface {v0, v2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    invoke-interface {v0, v2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerTypeAtIndex(I)I

    .line 29
    .line 30
    .line 31
    move-result v7

    .line 32
    invoke-interface {v0, v2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerPersistentIdAtIndex(I)J

    .line 33
    .line 34
    .line 35
    move-result-wide v8

    .line 36
    invoke-interface {v0, v2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerStoreIdAtIndex(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v10

    .line 40
    invoke-interface {v0, v2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContainerCloudLibraryUniversalId(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v11

    .line 44
    const-wide/16 v12, 0x0

    .line 45
    .line 46
    cmp-long v8, v8, v12

    .line 47
    .line 48
    const/4 v9, 0x1

    .line 49
    if-eqz v8, :cond_1

    .line 50
    .line 51
    if-eqz v11, :cond_1

    .line 52
    .line 53
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 54
    .line 55
    .line 56
    move-result v8

    .line 57
    if-nez v8, :cond_0

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_0
    move v8, v9

    .line 61
    goto :goto_2

    .line 62
    :cond_1
    :goto_1
    move v8, v3

    .line 63
    :goto_2
    const/4 v12, 0x2

    .line 64
    if-eq v7, v9, :cond_3

    .line 65
    .line 66
    if-eq v7, v12, :cond_2

    .line 67
    .line 68
    move-object v7, v4

    .line 69
    goto :goto_3

    .line 70
    :cond_2
    const-string v7, "playlists"

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_3
    const-string v7, "albums"

    .line 74
    .line 75
    :goto_3
    if-eqz v7, :cond_5

    .line 76
    .line 77
    if-eqz v8, :cond_4

    .line 78
    .line 79
    const-string v9, "library-"

    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_4
    const-string v9, ""

    .line 83
    .line 84
    :goto_4
    invoke-virtual {v9, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v7

    .line 88
    goto :goto_5

    .line 89
    :cond_5
    move-object v7, v4

    .line 90
    :goto_5
    if-eqz v8, :cond_6

    .line 91
    .line 92
    move-object v10, v11

    .line 93
    :cond_6
    if-eqz v6, :cond_9

    .line 94
    .line 95
    invoke-interface {v6}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    if-eqz v6, :cond_9

    .line 100
    .line 101
    invoke-direct {p0, v6}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->getDataFromItem(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Lkotlin/Pair;

    .line 102
    .line 103
    .line 104
    move-result-object v8

    .line 105
    invoke-virtual {v8}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v9

    .line 109
    check-cast v9, Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {v8}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v8

    .line 115
    check-cast v8, Ljava/lang/String;

    .line 116
    .line 117
    if-eqz v5, :cond_7

    .line 118
    .line 119
    invoke-virtual {v5, v9, v8, v10, v7}, Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;->addData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    goto :goto_6

    .line 123
    :cond_7
    invoke-interface {v6}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 124
    .line 125
    .line 126
    move-result v6

    .line 127
    if-ne v6, v12, :cond_8

    .line 128
    .line 129
    goto :goto_6

    .line 130
    :cond_8
    new-instance v5, Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;

    .line 131
    .line 132
    invoke-direct {v5, v9, v8, v10, v7}, Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    :cond_9
    :goto_6
    if-eq v2, v1, :cond_a

    .line 136
    .line 137
    add-int/lit8 v2, v2, -0x1

    .line 138
    .line 139
    goto :goto_0

    .line 140
    :cond_a
    return-object v5

    .line 141
    :cond_b
    return-object v4
.end method

.method public static synthetic fetchTracks$default(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;IIILjava/lang/Object;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p2, -0x1

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->fetchTracks(II)Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final getDataFromItem(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Lkotlin/Pair;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/model/PlayerMediaItem;",
            ")",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 v0, 0x2

    .line 6
    if-ne p0, v0, :cond_0

    .line 7
    .line 8
    new-instance p0, Lkotlin/Pair;

    .line 9
    .line 10
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const-string v0, "music-videos"

    .line 15
    .line 16
    invoke-direct {p0, p1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->inLibrary()Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_2

    .line 25
    .line 26
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getCloudLibraryUniversalId()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    new-instance p1, Lkotlin/Pair;

    .line 33
    .line 34
    const-string v0, "library-songs"

    .line 35
    .line 36
    invoke-direct {p1, p0, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    return-object p1

    .line 40
    :cond_1
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    :cond_2
    new-instance p0, Lkotlin/Pair;

    .line 44
    .line 45
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const-string v0, "songs"

    .line 50
    .line 51
    invoke-direct {p0, p1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    return-object p0
.end method

.method private final getRemainingTracksCount(Lcom/apple/android/music/playback/model/PlayerMediaItem;)I
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->configInformationProvider:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getStartItemIndex()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->configInformationProvider:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 8
    .line 9
    invoke-interface {v1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getCurrentIndex()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->configInformationProvider:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 14
    .line 15
    invoke-interface {v2}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getCursor()Landroid/database/Cursor;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->configInformationProvider:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 20
    .line 21
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getRemovedTracksCount()I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    const/4 v3, -0x1

    .line 26
    const/4 v4, 0x0

    .line 27
    if-ne v0, v3, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    sub-int/2addr v1, v0

    .line 31
    invoke-static {v4, v1}, Ljava/lang/Math;->max(II)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    :goto_0
    if-eqz p1, :cond_1

    .line 36
    .line 37
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isFromContinuousPlayback()Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    add-int/lit8 v1, v1, 0x1

    .line 44
    .line 45
    :cond_1
    if-eqz v2, :cond_2

    .line 46
    .line 47
    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    :cond_2
    sub-int/2addr v4, v1

    .line 52
    sub-int/2addr v4, p0

    .line 53
    if-eqz v2, :cond_3

    .line 54
    .line 55
    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    goto :goto_1

    .line 64
    :cond_3
    const-string p0, "NULL"

    .line 65
    .line 66
    :goto_1
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    return v4
.end method

.method private final notifySourceError(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->listeners:Ljava/util/Set;

    .line 2
    .line 3
    check-cast p0, Ljava/lang/Iterable;

    .line 4
    .line 5
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;

    .line 20
    .line 21
    invoke-interface {v0, p1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;->onSourceError(Ljava/lang/Exception;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void
.end method

.method private final notifySourceUpdate(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->listeners:Ljava/util/Set;

    .line 2
    .line 3
    check-cast p0, Ljava/lang/Iterable;

    .line 4
    .line 5
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;

    .line 20
    .line 21
    invoke-interface {v0, p1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;->onItemsFetched(Ljava/util/List;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void
.end method


# virtual methods
.method public addListener(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->listeners:Ljava/util/Set;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public fetchItemsIfNeeded()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->backgroundExecutorService:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->fetchTracksTask:Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$FetchTracksTask;

    .line 4
    .line 5
    invoke-interface {v0, p0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final fetchTracks(II)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->configInformationProvider:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getMediaPlayerContext()Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->configInformationProvider:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 8
    .line 9
    invoke-interface {v1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getMinTracksToMaintain()I

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->configInformationProvider:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 13
    .line 14
    invoke-interface {v1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getDeviceForwarded()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 19
    .line 20
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->canMakeNetworkRequestWithCurrentConditions()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-nez v3, :cond_0

    .line 25
    .line 26
    goto/16 :goto_5

    .line 27
    .line 28
    :cond_0
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v3, "getApplicationContext(...)"

    .line 33
    .line 34
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->configInformationProvider:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 38
    .line 39
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->playbackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    invoke-interface {v0, v3}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    new-instance v3, Lkotlin/jvm/internal/D;

    .line 52
    .line 53
    invoke-direct {v3}, Lkotlin/jvm/internal/D;-><init>()V

    .line 54
    .line 55
    .line 56
    const/4 v4, -0x1

    .line 57
    iput v4, v3, Lkotlin/jvm/internal/D;->a:I

    .line 58
    .line 59
    if-eqz v1, :cond_2

    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    const/4 v1, 0x0

    .line 69
    goto :goto_1

    .line 70
    :cond_2
    :goto_0
    const/4 v1, 0x1

    .line 71
    :goto_1
    const/4 v4, 0x3

    .line 72
    const/4 v5, 0x6

    .line 73
    const/4 v6, 0x0

    .line 74
    if-eqz v1, :cond_3

    .line 75
    .line 76
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->configInformationProvider:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 77
    .line 78
    invoke-interface {v1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getReasonType()I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-eq v1, v5, :cond_3

    .line 83
    .line 84
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->configInformationProvider:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 85
    .line 86
    invoke-interface {v1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getInitialReasonType()I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-ne v1, v5, :cond_5

    .line 91
    .line 92
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->configInformationProvider:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 93
    .line 94
    invoke-interface {v1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getReasonType()I

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-ne v1, v4, :cond_5

    .line 99
    .line 100
    :cond_3
    if-eqz v0, :cond_4

    .line 101
    .line 102
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    goto :goto_2

    .line 107
    :cond_4
    move-object v0, v6

    .line 108
    :goto_2
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->getRemainingTracksCount(Lcom/apple/android/music/playback/model/PlayerMediaItem;)I

    .line 109
    .line 110
    .line 111
    const/16 v0, 0xa

    .line 112
    .line 113
    invoke-static {v0, p2}, Ljava/lang/Integer;->min(II)I

    .line 114
    .line 115
    .line 116
    move-result p2

    .line 117
    iput p2, v3, Lkotlin/jvm/internal/D;->a:I

    .line 118
    .line 119
    :cond_5
    if-eq p1, v4, :cond_a

    .line 120
    .line 121
    if-eq p1, v5, :cond_6

    .line 122
    .line 123
    goto/16 :goto_5

    .line 124
    .line 125
    :cond_6
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->buildAutoplayRequestFromQueue()Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    if-nez p1, :cond_7

    .line 130
    .line 131
    goto/16 :goto_5

    .line 132
    .line 133
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;->getData()Ljava/util/List;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 138
    .line 139
    .line 140
    new-instance p2, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1;

    .line 141
    .line 142
    invoke-direct {p2, p1, v3, v6}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1;-><init>(Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;Lkotlin/jvm/internal/D;Lkotlin/coroutines/Continuation;)V

    .line 143
    .line 144
    .line 145
    sget-object p1, Lei/f;->a:Lei/f;

    .line 146
    .line 147
    invoke-static {p1, p2}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiAutoPlayResponse;

    .line 152
    .line 153
    const-class p2, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;

    .line 154
    .line 155
    monitor-enter p2

    .line 156
    if-eqz p1, :cond_9

    .line 157
    .line 158
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->responseParser:Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 159
    .line 160
    invoke-interface {v0, p1}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->parseTracksResponse(Ljava/lang/Object;)Ljava/util/List;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->configInformationProvider:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 165
    .line 166
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getCancellationContext()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;->isCanceled()Z

    .line 171
    .line 172
    .line 173
    move-result p0

    .line 174
    if-eqz p0, :cond_8

    .line 175
    .line 176
    invoke-interface {p1}, Ljava/util/List;->size()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 177
    .line 178
    .line 179
    monitor-exit p2

    .line 180
    return-object v2

    .line 181
    :catchall_0
    move-exception p0

    .line 182
    goto :goto_3

    .line 183
    :cond_8
    :try_start_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 184
    .line 185
    move-object v2, p1

    .line 186
    goto :goto_4

    .line 187
    :goto_3
    monitor-exit p2

    .line 188
    throw p0

    .line 189
    :cond_9
    :goto_4
    monitor-exit p2

    .line 190
    return-object v2

    .line 191
    :cond_a
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->configInformationProvider:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 192
    .line 193
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getStationId()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    if-eqz p1, :cond_d

    .line 198
    .line 199
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 200
    .line 201
    .line 202
    move-result p2

    .line 203
    if-nez p2, :cond_b

    .line 204
    .line 205
    goto :goto_5

    .line 206
    :cond_b
    new-instance p2, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$fetchTracks$mediaApiResponse$1;

    .line 207
    .line 208
    invoke-direct {p2, p1, v3, v6}, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$fetchTracks$mediaApiResponse$1;-><init>(Ljava/lang/String;Lkotlin/jvm/internal/D;Lkotlin/coroutines/Continuation;)V

    .line 209
    .line 210
    .line 211
    sget-object p1, Lei/f;->a:Lei/f;

    .line 212
    .line 213
    invoke-static {p1, p2}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 218
    .line 219
    if-eqz p1, :cond_d

    .line 220
    .line 221
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->responseParser:Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 222
    .line 223
    invoke-interface {p2, p1}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->parseTracksResponse(Ljava/lang/Object;)Ljava/util/List;

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->configInformationProvider:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 228
    .line 229
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getCancellationContext()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

    .line 230
    .line 231
    .line 232
    move-result-object p0

    .line 233
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;->isCanceled()Z

    .line 234
    .line 235
    .line 236
    move-result p0

    .line 237
    if-eqz p0, :cond_c

    .line 238
    .line 239
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 240
    .line 241
    .line 242
    return-object v2

    .line 243
    :cond_c
    return-object p1

    .line 244
    :cond_d
    :goto_5
    return-object v2
.end method

.method public getDuplicatesAllowed()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public getSourceType()Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;->LOCAL:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;

    .line 2
    .line 3
    return-object p0
.end method

.method public release()V
    .locals 0

    .line 1
    return-void
.end method

.method public removeListener(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;->listeners:Ljava/util/Set;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method
