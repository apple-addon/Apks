.class public final Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$Companion;,
        Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u0000 >2\u00020\u0001:\u0002>?B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000cH\u0016J\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000cH\u0016J\u0008\u0010\u0019\u001a\u00020\u0016H\u0016J\u0008\u0010\u001a\u001a\u00020\u001bH\u0016J\u0008\u0010\u001c\u001a\u00020\u001dH\u0016J\u0008\u0010\u001e\u001a\u00020\u0016H\u0016J\u0012\u0010\u001f\u001a\u00020 2\u0008\u0010!\u001a\u0004\u0018\u00010\"H\u0002J&\u0010#\u001a\u0008\u0012\u0004\u0012\u00020%0$2\u0006\u0010&\u001a\u00020 2\u0008\u0008\u0002\u0010\'\u001a\u00020 H\u0086@\u00a2\u0006\u0002\u0010(J`\u0010)\u001aJ\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020,0+j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020,`-0*j$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020,0+j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020,`-`.2\u0006\u0010&\u001a\u00020 2\u0006\u0010/\u001a\u00020 H\u0002J4\u00100\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020,0+j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020,`-2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u001bH\u0002J>\u00104\u001a\u00020\u00162\"\u00105\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020,0+j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020,`-2\u0006\u00106\u001a\u00020\u00112\u0008\u00107\u001a\u0004\u0018\u00010,H\u0002J\u0016\u00108\u001a\u00020\u00162\u000c\u00109\u001a\u0008\u0012\u0004\u0012\u00020%0$H\u0002J\u0014\u0010:\u001a\u00020\u00162\n\u0010;\u001a\u00060<j\u0002`=H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00060\u000eR\u00020\u0000X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\"\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\u000c\u0012\n\u0012\u0002\u0008\u0003\u0012\u0002\u0008\u00030\u00120\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006@"
    }
    d2 = {
        "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;",
        "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;",
        "configInformation",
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
        "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask;",
        "trackInfoById",
        "",
        "",
        "",
        "playbackQueueManager",
        "Lcom/apple/android/music/playback/queue/PlaybackQueueManager;",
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
        "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "buildMapFromPlayerQueue",
        "Ljava/util/ArrayList;",
        "Ljava/util/HashMap;",
        "",
        "Lkotlin/collections/HashMap;",
        "Lkotlin/collections/ArrayList;",
        "maxQueueSize",
        "mapFromPlayerQueueItem",
        "playerQueueItem",
        "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
        "shouldSendContainerId",
        "setMapKeyForPlayerQueueItemValue",
        "entry",
        "key",
        "value",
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
.field public static final Companion:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$Companion;

.field private static final DEVICE_FORWARDED_HEADER:Ljava/lang/String; = "X-Apple-Device-Forwarded"

.field private static final MIN_ITEMS_TO_MAINTAIN:I = 0x3

.field private static final PRIVATE_LISTENING_HEADER:Ljava/lang/String; = "X-Apple-Private-Listening"

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private final backgroundExecutorService:Ljava/util/concurrent/ExecutorService;

.field private final configInformation:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

.field private final fetchTracksTask:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask;

.field private final listeners:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;",
            ">;"
        }
    .end annotation
.end field

.field private final playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

.field private final responseParser:Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

.field private final trackInfoById:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "**>;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->Companion:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$Companion;

    .line 8
    .line 9
    const-string v0, "RadioQueueSourceImpl"

    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->TAG:Ljava/lang/String;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;Ljava/util/concurrent/ExecutorService;)V
    .locals 1

    .line 1
    const-string v0, "configInformation"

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
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->configInformation:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 20
    .line 21
    iput-object p2, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->responseParser:Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 22
    .line 23
    iput-object p3, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->backgroundExecutorService:Ljava/util/concurrent/ExecutorService;

    .line 24
    .line 25
    new-instance p2, Ljava/util/LinkedHashSet;

    .line 26
    .line 27
    invoke-direct {p2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p2, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->listeners:Ljava/util/Set;

    .line 31
    .line 32
    new-instance p2, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask;

    .line 33
    .line 34
    invoke-direct {p2, p0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask;-><init>(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)V

    .line 35
    .line 36
    .line 37
    iput-object p2, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->fetchTracksTask:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask;

    .line 38
    .line 39
    new-instance p2, Ljava/util/LinkedHashMap;

    .line 40
    .line 41
    invoke-direct {p2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p2, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->trackInfoById:Ljava/util/Map;

    .line 45
    .line 46
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->playbackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 51
    .line 52
    return-void
.end method

.method public static final synthetic access$getConfigInformation$p(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->configInformation:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getListeners$p(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->listeners:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getResponseParser$p(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->responseParser:Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$notifySourceError(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->notifySourceError(Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$notifySourceUpdate(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->notifySourceUpdate(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final buildMapFromPlayerQueue(II)Ljava/util/ArrayList;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/ArrayList<",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->configInformation:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getInitialReasonType()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x6

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    new-instance p0, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 22
    .line 23
    invoke-interface {v1}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getCurrentIndex()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/4 v2, 0x1

    .line 28
    sub-int/2addr p2, v2

    .line 29
    sub-int p2, v1, p2

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    invoke-static {v3, p2}, Ljava/lang/Math;->max(II)I

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    if-gt p2, v1, :cond_5

    .line 37
    .line 38
    :goto_0
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 39
    .line 40
    invoke-interface {v3, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->configInformation:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 45
    .line 46
    invoke-interface {v4}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->playbackQueueManager()Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    invoke-interface {v4, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getFeatureNameAtIndex(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    if-eqz v4, :cond_1

    .line 55
    .line 56
    const-string v5, "library / songs"

    .line 57
    .line 58
    invoke-static {v4, v5, v2}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    goto :goto_1

    .line 67
    :cond_1
    const/4 v4, 0x0

    .line 68
    :goto_1
    new-instance v5, Ljava/util/HashMap;

    .line 69
    .line 70
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 71
    .line 72
    .line 73
    const/4 v6, 0x3

    .line 74
    if-ne p1, v6, :cond_3

    .line 75
    .line 76
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    invoke-interface {v3}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    invoke-interface {v4}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    const-string v6, "getPlaybackStoreId(...)"

    .line 88
    .line 89
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-static {v4}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 93
    .line 94
    .line 95
    move-result-wide v6

    .line 96
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    const-string v6, "id"

    .line 101
    .line 102
    invoke-interface {v5, v6, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    if-ne p2, v1, :cond_2

    .line 106
    .line 107
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 108
    .line 109
    const-string v6, "is-current-track"

    .line 110
    .line 111
    invoke-interface {v5, v6, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    :cond_2
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->trackInfoById:Ljava/util/Map;

    .line 115
    .line 116
    invoke-interface {v3}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 117
    .line 118
    .line 119
    move-result-object v6

    .line 120
    invoke-interface {v6}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    invoke-interface {v4, v6}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v4

    .line 128
    if-eqz v4, :cond_4

    .line 129
    .line 130
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->trackInfoById:Ljava/util/Map;

    .line 131
    .line 132
    invoke-interface {v3}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    invoke-interface {v3}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    check-cast v3, Ljava/util/Map;

    .line 148
    .line 149
    const-string v4, "track-info"

    .line 150
    .line 151
    invoke-interface {v5, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_3
    if-eqz v3, :cond_4

    .line 156
    .line 157
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 158
    .line 159
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v4

    .line 163
    invoke-direct {p0, v3, v4}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->mapFromPlayerQueueItem(Lcom/apple/android/music/playback/model/PlayerQueueItem;Z)Ljava/util/HashMap;

    .line 164
    .line 165
    .line 166
    move-result-object v5

    .line 167
    :cond_4
    :goto_2
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    if-eq p2, v1, :cond_5

    .line 171
    .line 172
    add-int/lit8 p2, p2, 0x1

    .line 173
    .line 174
    goto/16 :goto_0

    .line 175
    .line 176
    :cond_5
    return-object v0
.end method

.method public static synthetic fetchTracks$default(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;IILkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p2, -0x1

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->fetchTracks(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final getRemainingTracksCount(Lcom/apple/android/music/playback/model/PlayerMediaItem;)I
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->configInformation:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getStartItemIndex()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->configInformation:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 8
    .line 9
    invoke-interface {v1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getCurrentIndex()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->configInformation:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 14
    .line 15
    invoke-interface {v2}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getCursor()Landroid/database/Cursor;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->configInformation:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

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

.method private final mapFromPlayerQueueItem(Lcom/apple/android/music/playback/model/PlayerQueueItem;Z)Ljava/util/HashMap;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            "Z)",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAlbumArtistName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const-string v2, "album-artist"

    .line 15
    .line 16
    invoke-direct {p0, v0, v2, v1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->setMapKeyForPlayerQueueItemValue(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getArtistName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v2, "artist-name"

    .line 28
    .line 29
    invoke-direct {p0, v0, v2, v1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->setMapKeyForPlayerQueueItemValue(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getComposerName()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const-string v2, "composer-name"

    .line 41
    .line 42
    invoke-direct {p0, v0, v2, v1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->setMapKeyForPlayerQueueItemValue(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getDuration()J

    .line 50
    .line 51
    .line 52
    move-result-wide v1

    .line 53
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    const-string v2, "duration"

    .line 58
    .line 59
    invoke-direct {p0, v0, v2, v1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->setMapKeyForPlayerQueueItemValue(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getGenreName()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    const-string v2, "genre-name"

    .line 71
    .line 72
    invoke-direct {p0, v0, v2, v1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->setMapKeyForPlayerQueueItemValue(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    const-string v2, "item-id"

    .line 84
    .line 85
    if-nez v1, :cond_0

    .line 86
    .line 87
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    const-string v3, "getPlaybackStoreId(...)"

    .line 96
    .line 97
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 101
    .line 102
    .line 103
    move-result-wide v3

    .line 104
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-direct {p0, v0, v2, v1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->setMapKeyForPlayerQueueItemValue(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 124
    .line 125
    .line 126
    move-result-wide v3

    .line 127
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    invoke-direct {p0, v0, v2, v1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->setMapKeyForPlayerQueueItemValue(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    :goto_0
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    const-string v2, "name"

    .line 143
    .line 144
    invoke-direct {p0, v0, v2, v1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->setMapKeyForPlayerQueueItemValue(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    invoke-static {v1}, Lcom/apple/android/music/playback/util/PlaybackUtil;->mediaItemTypeString(I)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    const-string v2, "kind"

    .line 160
    .line 161
    invoke-direct {p0, v0, v2, v1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->setMapKeyForPlayerQueueItemValue(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    invoke-interface {v1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getStationProviderName()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    const-string v2, "playlist-name"

    .line 173
    .line 174
    invoke-direct {p0, v0, v2, v1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->setMapKeyForPlayerQueueItemValue(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAlbumTrackNumber()I

    .line 182
    .line 183
    .line 184
    move-result p1

    .line 185
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    const-string v1, "track-number"

    .line 190
    .line 191
    invoke-direct {p0, v0, v1, p1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->setMapKeyForPlayerQueueItemValue(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->configInformation:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 195
    .line 196
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getContainerId()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    if-eqz p1, :cond_2

    .line 201
    .line 202
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 203
    .line 204
    .line 205
    move-result v1

    .line 206
    if-nez v1, :cond_1

    .line 207
    .line 208
    goto :goto_1

    .line 209
    :cond_1
    if-eqz p2, :cond_2

    .line 210
    .line 211
    const-string p2, "container-id"

    .line 212
    .line 213
    invoke-direct {p0, v0, p2, p1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->setMapKeyForPlayerQueueItemValue(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/Object;)V

    .line 214
    .line 215
    .line 216
    :cond_2
    :goto_1
    return-object v0
.end method

.method private final notifySourceError(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->listeners:Ljava/util/Set;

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
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->listeners:Ljava/util/Set;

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

.method private final setMapKeyForPlayerQueueItemValue(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    invoke-interface {p1, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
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
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->listeners:Ljava/util/Set;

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
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->backgroundExecutorService:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->fetchTracksTask:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask;

    .line 4
    .line 5
    invoke-interface {v0, p0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final fetchTracks(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    instance-of p2, p3, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$fetchTracks$1;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    move-object p2, p3

    .line 6
    check-cast p2, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$fetchTracks$1;

    .line 7
    .line 8
    iget v0, p2, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$fetchTracks$1;->label:I

    .line 9
    .line 10
    const/high16 v1, -0x80000000

    .line 11
    .line 12
    and-int v2, v0, v1

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    sub-int/2addr v0, v1

    .line 17
    iput v0, p2, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$fetchTracks$1;->label:I

    .line 18
    .line 19
    :goto_0
    move-object v8, p2

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance p2, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$fetchTracks$1;

    .line 22
    .line 23
    invoke-direct {p2, p0, p3}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$fetchTracks$1;-><init>(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p2, v8, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$fetchTracks$1;->result:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v0, v8, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$fetchTracks$1;->label:I

    .line 32
    .line 33
    const/4 v1, 0x1

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    if-ne v0, v1, :cond_1

    .line 37
    .line 38
    iget-object p0, v8, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$fetchTracks$1;->L$1:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lkotlin/jvm/internal/F;

    .line 41
    .line 42
    iget-object p1, v8, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$fetchTracks$1;->L$0:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p1, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;

    .line 45
    .line 46
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    move-object v9, p0

    .line 50
    move-object p0, p1

    .line 51
    goto/16 :goto_5

    .line 52
    .line 53
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->configInformation:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 65
    .line 66
    invoke-interface {p2}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getMediaPlayerContext()Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->configInformation:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 71
    .line 72
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getStationHash()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->configInformation:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 77
    .line 78
    invoke-interface {v2}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getMinTracksToMaintain()I

    .line 79
    .line 80
    .line 81
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->configInformation:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 82
    .line 83
    invoke-interface {v2}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getDeviceForwarded()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v7

    .line 87
    new-instance v9, Lkotlin/jvm/internal/F;

    .line 88
    .line 89
    invoke-direct {v9}, Lkotlin/jvm/internal/F;-><init>()V

    .line 90
    .line 91
    .line 92
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 93
    .line 94
    iput-object v2, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 95
    .line 96
    invoke-interface {p2}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->canMakeNetworkRequestWithCurrentConditions()Z

    .line 97
    .line 98
    .line 99
    move-result p2

    .line 100
    if-nez p2, :cond_3

    .line 101
    .line 102
    iget-object p0, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 103
    .line 104
    return-object p0

    .line 105
    :cond_3
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    const/4 v2, 0x0

    .line 110
    if-eqz p2, :cond_c

    .line 111
    .line 112
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->configInformation:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 113
    .line 114
    invoke-interface {v3}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getStationId()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    if-nez v3, :cond_4

    .line 119
    .line 120
    if-nez v0, :cond_5

    .line 121
    .line 122
    const-string v0, ""

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_4
    move-object v0, v3

    .line 126
    :cond_5
    :goto_2
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    invoke-virtual {v3}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isExplicitContentAllowed()Z

    .line 131
    .line 132
    .line 133
    move-result v5

    .line 134
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/BagConfig;->getRadioBaseUrl()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->configInformation:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 138
    .line 139
    invoke-interface {p2}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->isMatch()Z

    .line 140
    .line 141
    .line 142
    move-result p2

    .line 143
    if-eqz p2, :cond_6

    .line 144
    .line 145
    if-ne p1, v1, :cond_6

    .line 146
    .line 147
    move p2, v2

    .line 148
    move v2, v1

    .line 149
    goto :goto_3

    .line 150
    :cond_6
    move p2, v2

    .line 151
    :goto_3
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->configInformation:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 152
    .line 153
    invoke-interface {v3}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->isContinuePlayback()Z

    .line 154
    .line 155
    .line 156
    move-result v3

    .line 157
    if-eqz v3, :cond_7

    .line 158
    .line 159
    if-ne p1, v1, :cond_7

    .line 160
    .line 161
    move v4, v1

    .line 162
    goto :goto_4

    .line 163
    :cond_7
    move v4, p2

    .line 164
    :goto_4
    if-eqz v7, :cond_8

    .line 165
    .line 166
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 167
    .line 168
    .line 169
    move-result p2

    .line 170
    if-nez p2, :cond_9

    .line 171
    .line 172
    :cond_8
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->configInformation:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 173
    .line 174
    invoke-interface {p2}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getInitialReasonType()I

    .line 175
    .line 176
    .line 177
    move-result p2

    .line 178
    const/4 v3, 0x6

    .line 179
    :cond_9
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->configInformation:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 180
    .line 181
    invoke-interface {p2}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getRequestMaxQueueSize()I

    .line 182
    .line 183
    .line 184
    move-result p2

    .line 185
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->buildMapFromPlayerQueue(II)Ljava/util/ArrayList;

    .line 186
    .line 187
    .line 188
    move v3, v1

    .line 189
    move-object v1, v0

    .line 190
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 195
    .line 196
    .line 197
    move-result-object p2

    .line 198
    invoke-virtual {p2}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isPrivateListeningEnabled()Z

    .line 199
    .line 200
    .line 201
    move-result v6

    .line 202
    iput-object p0, v8, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$fetchTracks$1;->L$0:Ljava/lang/Object;

    .line 203
    .line 204
    iput-object v9, v8, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$fetchTracks$1;->L$1:Ljava/lang/Object;

    .line 205
    .line 206
    iput v3, v8, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$fetchTracks$1;->label:I

    .line 207
    .line 208
    move v3, p1

    .line 209
    invoke-static/range {v0 .. v8}, LIb/d;->a(Llb/b;Ljava/lang/String;ZIZZZLjava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object p2

    .line 213
    if-ne p2, p3, :cond_a

    .line 214
    .line 215
    return-object p3

    .line 216
    :cond_a
    :goto_5
    check-cast p2, Lcom/apple/android/music/storeapi/model/responses/radio/RadioGetTracksResponse;

    .line 217
    .line 218
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    const-class p1, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;

    .line 222
    .line 223
    monitor-enter p1

    .line 224
    :try_start_0
    iget-object p3, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->responseParser:Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 225
    .line 226
    invoke-interface {p3, p2}, Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;->parseTracksResponse(Ljava/lang/Object;)Ljava/util/List;

    .line 227
    .line 228
    .line 229
    move-result-object p2

    .line 230
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 231
    .line 232
    .line 233
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->configInformation:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;

    .line 234
    .line 235
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;->getCancellationContext()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

    .line 236
    .line 237
    .line 238
    move-result-object p0

    .line 239
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;->isCanceled()Z

    .line 240
    .line 241
    .line 242
    move-result p0

    .line 243
    if-eqz p0, :cond_b

    .line 244
    .line 245
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 246
    .line 247
    .line 248
    iget-object p0, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 249
    .line 250
    monitor-exit p1

    .line 251
    return-object p0

    .line 252
    :catchall_0
    move-exception v0

    .line 253
    move-object p0, v0

    .line 254
    goto :goto_6

    .line 255
    :cond_b
    :try_start_1
    iput-object p2, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 256
    .line 257
    new-instance p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$fetchTracks$2$1;

    .line 258
    .line 259
    const/4 p3, 0x0

    .line 260
    invoke-direct {p0, p2, p3}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$fetchTracks$2$1;-><init>(Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    .line 261
    .line 262
    .line 263
    invoke-static {p0}, LNj/g;->e(Loi/p;)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 267
    .line 268
    monitor-exit p1

    .line 269
    iget-object p0, v9, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 270
    .line 271
    return-object p0

    .line 272
    :goto_6
    monitor-exit p1

    .line 273
    throw p0

    .line 274
    :cond_c
    move v3, v1

    .line 275
    move p2, v2

    .line 276
    new-instance p0, Lcom/apple/android/music/playback/model/ErrorConditionException;

    .line 277
    .line 278
    const-string p1, "Error fetching tracks - invalid request context or store configuration"

    .line 279
    .line 280
    invoke-direct {p0, p1, p2, v3}, Lcom/apple/android/music/playback/model/ErrorConditionException;-><init>(Ljava/lang/String;IZ)V

    .line 281
    .line 282
    .line 283
    throw p0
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
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;->listeners:Ljava/util/Set;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method
