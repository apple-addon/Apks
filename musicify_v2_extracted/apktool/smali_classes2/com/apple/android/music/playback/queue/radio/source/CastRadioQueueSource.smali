.class public final Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;
.implements Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0008\u0007\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u0000 +2\u00020\u00012\u00020\u0002:\u0001+B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u0008\u0010\u0012\u001a\u00020\u000fH\u0016J\u0008\u0010\u0013\u001a\u00020\u000bH\u0016J\u0008\u0010\u0014\u001a\u00020\u0015H\u0016J\u0008\u0010\u0016\u001a\u00020\u000fH\u0016J)\u0010\u0017\u001a\u00020\u000f2\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0010\u0010\u001a\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u001bH\u0016\u00a2\u0006\u0002\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u000f2\u0010\u0010\u001a\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u001bH\u0016\u00a2\u0006\u0002\u0010\u001eJ\u0008\u0010\u001f\u001a\u00020\u000fH\u0016J\u0008\u0010 \u001a\u00020\u000fH\u0016J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020#H\u0016J\u0008\u0010$\u001a\u00020\u000fH\u0016J\u0010\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u000bH\u0016J\u0010\u0010\'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020)H\u0002J\u001f\u0010*\u001a\u00020\u000f2\u0010\u0010\u001a\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u001bH\u0002\u00a2\u0006\u0002\u0010\u001eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000c\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006,"
    }
    d2 = {
        "Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;",
        "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;",
        "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;",
        "remoteQueueLoader",
        "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;",
        "<init>",
        "(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;)V",
        "listeners",
        "",
        "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;",
        "isInitialLoad",
        "",
        "filterAutoplay",
        "allowDuplicateItems",
        "addListener",
        "",
        "listener",
        "removeListener",
        "fetchItemsIfNeeded",
        "getDuplicatesAllowed",
        "getSourceType",
        "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;",
        "release",
        "onRemoteQueueLoadComplete",
        "container",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "queueItems",
        "",
        "(Lcom/apple/android/music/model/CollectionItemView;[Lcom/apple/android/music/model/CollectionItemView;)V",
        "onRemoteQueueItemsInserted",
        "([Lcom/apple/android/music/model/CollectionItemView;)V",
        "onRemoteQueueLoadFailed",
        "onRemoteQueueWasCleared",
        "onRemoteQueueDeviceSessionId",
        "deviceSessionId",
        "",
        "onAutoplayItemsInserted",
        "onContinuousPlaybackChanged",
        "enabled",
        "handleRadioStreamChanged",
        "radioStation",
        "Lcom/apple/android/music/model/RadioStation;",
        "handleRemoteQueueItems",
        "Companion",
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
.field public static final $stable:I

.field public static final Companion:Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource$Companion;

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private allowDuplicateItems:Z

.field private filterAutoplay:Z

.field private isInitialLoad:Z

.field private final listeners:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;",
            ">;"
        }
    .end annotation
.end field

.field private final remoteQueueLoader:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->Companion:Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource$Companion;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->$stable:I

    .line 12
    .line 13
    const-string v0, "CastRadioQueueSource"

    .line 14
    .line 15
    sput-object v0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->TAG:Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;)V
    .locals 1

    .line 1
    const-string v0, "remoteQueueLoader"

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
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->remoteQueueLoader:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 10
    .line 11
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->listeners:Ljava/util/Set;

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->isInitialLoad:Z

    .line 20
    .line 21
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->allowDuplicateItems:Z

    .line 22
    .line 23
    invoke-virtual {p1, p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->addListener(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public static final synthetic access$getRemoteQueueLoader$p(Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;)Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->remoteQueueLoader:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 2
    .line 3
    return-object p0
.end method

.method private final handleRadioStreamChanged(Lcom/apple/android/music/model/RadioStation;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/model/RadioMediaItem;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/UtilsKt;->convertToPlaybackRadioStation(Lcom/apple/android/music/model/RadioStation;)Lcom/apple/android/music/playback/model/PlayerRadioStation;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Lcom/apple/android/music/playback/model/RadioMediaItem;-><init>(Lcom/apple/android/music/playback/model/PlayerRadioStation;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;->HLS:Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/model/RadioMediaItem;->setStreamType(Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->listeners:Ljava/util/Set;

    .line 16
    .line 17
    check-cast p0, Ljava/lang/Iterable;

    .line 18
    .line 19
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;

    .line 34
    .line 35
    invoke-interface {p1, v0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;->onRadioStreamItemChanged(Lcom/apple/android/music/playback/model/RadioMediaItem;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    return-void
.end method

.method private final handleRemoteQueueItems([Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 5

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    new-instance v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    array-length v1, p1

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v1, :cond_1

    .line 11
    .line 12
    aget-object v3, p1, v2

    .line 13
    .line 14
    instance-of v4, v3, Lcom/apple/android/music/model/PlaybackItem;

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    invoke-interface {v0, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    new-instance p1, Ljava/util/ArrayList;

    .line 25
    .line 26
    const/16 v1, 0xa

    .line 27
    .line 28
    invoke-static {v0, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    invoke-direct {p1, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    check-cast v1, Lcom/apple/android/music/model/PlaybackItem;

    .line 50
    .line 51
    invoke-static {v1}, Lcom/apple/android/music/playback/model/StoreMediaItemConverter;->fromPlaybackItem(Lcom/apple/android/music/model/PlaybackItem;)Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-interface {p1, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_2
    invoke-static {p1}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    goto :goto_2

    .line 64
    :cond_3
    sget-object p1, Lbi/x;->a:Lbi/x;

    .line 65
    .line 66
    :goto_2
    iget-boolean v0, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->filterAutoplay:Z

    .line 67
    .line 68
    if-eqz v0, :cond_6

    .line 69
    .line 70
    check-cast p1, Ljava/lang/Iterable;

    .line 71
    .line 72
    new-instance v0, Ljava/util/ArrayList;

    .line 73
    .line 74
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    :cond_4
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_5

    .line 86
    .line 87
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    move-object v2, v1

    .line 92
    check-cast v2, Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 93
    .line 94
    invoke-virtual {v2}, Lcom/apple/android/music/playback/model/StoreMediaItem;->isFromContinuousPlayback()Z

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    if-eqz v2, :cond_4

    .line 99
    .line 100
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_5
    move-object p1, v0

    .line 105
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->listeners:Ljava/util/Set;

    .line 106
    .line 107
    check-cast v0, Ljava/lang/Iterable;

    .line 108
    .line 109
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    if-eqz v1, :cond_7

    .line 118
    .line 119
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    check-cast v1, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;

    .line 124
    .line 125
    invoke-interface {v1, p1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;->onItemsFetched(Ljava/util/List;)V

    .line 126
    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_7
    iget-boolean p1, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->allowDuplicateItems:Z

    .line 130
    .line 131
    if-nez p1, :cond_8

    .line 132
    .line 133
    const/4 p1, 0x1

    .line 134
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->allowDuplicateItems:Z

    .line 135
    .line 136
    :cond_8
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
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->listeners:Ljava/util/Set;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public fetchItemsIfNeeded()V
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-boolean v1, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->isInitialLoad:Z

    .line 3
    .line 4
    if-eqz v1, :cond_9

    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->remoteQueueLoader:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->loadState()Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    sget-object v2, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;->LOAD_COMPLETE:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$State;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    if-ne v1, v2, :cond_0

    .line 16
    .line 17
    move v1, v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v1, v3

    .line 20
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->remoteQueueLoader:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 21
    .line 22
    invoke-virtual {v2}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->container()Lcom/apple/android/music/model/CollectionItemView;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    const/16 v4, 0x9

    .line 33
    .line 34
    if-ne v2, v4, :cond_1

    .line 35
    .line 36
    move v2, v0

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move v2, v3

    .line 39
    :goto_1
    iget-object v4, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->remoteQueueLoader:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 40
    .line 41
    invoke-virtual {v4}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->queueItems()[Lcom/apple/android/music/model/CollectionItemView;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    const/4 v5, 0x0

    .line 46
    if-eqz v4, :cond_4

    .line 47
    .line 48
    array-length v6, v4

    .line 49
    move v7, v3

    .line 50
    :goto_2
    if-ge v7, v6, :cond_3

    .line 51
    .line 52
    aget-object v8, v4, v7

    .line 53
    .line 54
    instance-of v9, v8, Lcom/apple/android/music/model/PlaybackItem;

    .line 55
    .line 56
    if-eqz v9, :cond_2

    .line 57
    .line 58
    check-cast v8, Lcom/apple/android/music/model/PlaybackItem;

    .line 59
    .line 60
    invoke-interface {v8}, Lcom/apple/android/music/model/PlaybackItem;->isContinuousPlayback()Z

    .line 61
    .line 62
    .line 63
    move-result v8

    .line 64
    if-eqz v8, :cond_2

    .line 65
    .line 66
    move v4, v0

    .line 67
    goto :goto_3

    .line 68
    :cond_2
    add-int/2addr v7, v0

    .line 69
    goto :goto_2

    .line 70
    :cond_3
    move v4, v3

    .line 71
    :goto_3
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    goto :goto_4

    .line 76
    :cond_4
    move-object v4, v5

    .line 77
    :goto_4
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 78
    .line 79
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v7

    .line 83
    iput-boolean v7, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->filterAutoplay:Z

    .line 84
    .line 85
    if-eqz v1, :cond_8

    .line 86
    .line 87
    if-nez v2, :cond_5

    .line 88
    .line 89
    invoke-static {v4, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-eqz v1, :cond_8

    .line 94
    .line 95
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->remoteQueueLoader:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 96
    .line 97
    invoke-virtual {v1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->container()Lcom/apple/android/music/model/CollectionItemView;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    instance-of v2, v1, Lcom/apple/android/music/model/RadioStation;

    .line 102
    .line 103
    if-eqz v2, :cond_6

    .line 104
    .line 105
    move-object v5, v1

    .line 106
    check-cast v5, Lcom/apple/android/music/model/RadioStation;

    .line 107
    .line 108
    :cond_6
    if-eqz v5, :cond_7

    .line 109
    .line 110
    invoke-virtual {v5}, Lcom/apple/android/music/model/RadioStation;->isLiveRadio()Z

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    if-ne v1, v0, :cond_7

    .line 115
    .line 116
    invoke-direct {p0, v5}, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->handleRadioStreamChanged(Lcom/apple/android/music/model/RadioStation;)V

    .line 117
    .line 118
    .line 119
    goto :goto_5

    .line 120
    :cond_7
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->remoteQueueLoader:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 121
    .line 122
    invoke-virtual {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->queueItems()[Lcom/apple/android/music/model/CollectionItemView;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->handleRemoteQueueItems([Lcom/apple/android/music/model/CollectionItemView;)V

    .line 127
    .line 128
    .line 129
    :goto_5
    iput-boolean v3, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->isInitialLoad:Z

    .line 130
    .line 131
    return-void

    .line 132
    :cond_8
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 133
    .line 134
    sget-object v0, LUj/q;->a:LOj/e;

    .line 135
    .line 136
    new-instance v1, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource$fetchItemsIfNeeded$1;

    .line 137
    .line 138
    invoke-direct {v1, p0, v5}, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource$fetchItemsIfNeeded$1;-><init>(Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;Lkotlin/coroutines/Continuation;)V

    .line 139
    .line 140
    .line 141
    invoke-static {v0, v1}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    :cond_9
    return-void
.end method

.method public getDuplicatesAllowed()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->allowDuplicateItems:Z

    .line 2
    .line 3
    return p0
.end method

.method public getSourceType()Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;->CAST:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;

    .line 2
    .line 3
    return-object p0
.end method

.method public onAutoplayItemsInserted()V
    .locals 0

    .line 1
    return-void
.end method

.method public onContinuousPlaybackChanged(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->allowDuplicateItems:Z

    .line 5
    .line 6
    :cond_0
    return-void
.end method

.method public onRemoteQueueDeviceSessionId(Ljava/lang/String;)V
    .locals 0

    .line 1
    const-string p0, "deviceSessionId"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onRemoteQueueItemsInserted([Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->isInitialLoad:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->handleRemoteQueueItems([Lcom/apple/android/music/model/CollectionItemView;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onRemoteQueueLoadComplete(Lcom/apple/android/music/model/CollectionItemView;[Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 4
    .line 5
    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->isInitialLoad:Z

    .line 8
    .line 9
    if-eqz p1, :cond_3

    .line 10
    .line 11
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/16 v1, 0x9

    .line 16
    .line 17
    if-ne v0, v1, :cond_3

    .line 18
    .line 19
    instance-of v0, p1, Lcom/apple/android/music/model/RadioStation;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    check-cast p1, Lcom/apple/android/music/model/RadioStation;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 p1, 0x0

    .line 27
    :goto_0
    if-eqz p1, :cond_2

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/model/RadioStation;->isLiveRadio()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const/4 v1, 0x1

    .line 34
    if-ne v0, v1, :cond_2

    .line 35
    .line 36
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->handleRadioStreamChanged(Lcom/apple/android/music/model/RadioStation;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_2
    invoke-direct {p0, p2}, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->handleRemoteQueueItems([Lcom/apple/android/music/model/CollectionItemView;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_3
    if-eqz p1, :cond_4

    .line 45
    .line 46
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 47
    .line 48
    .line 49
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->remoteQueueLoader:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 50
    .line 51
    invoke-virtual {p1, p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->removeListener(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public onRemoteQueueLoadFailed()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->remoteQueueLoader:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->removeListener(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->listeners:Ljava/util/Set;

    .line 7
    .line 8
    check-cast p0, Ljava/lang/Iterable;

    .line 9
    .line 10
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;

    .line 25
    .line 26
    new-instance v1, Ljava/io/IOException;

    .line 27
    .line 28
    const-string v2, "Remote Queue load failed"

    .line 29
    .line 30
    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;->onSourceError(Ljava/lang/Exception;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    return-void
.end method

.method public onRemoteQueueWasCleared()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->remoteQueueLoader:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->removeListener(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public release()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->remoteQueueLoader:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;->removeListener(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;)V

    .line 4
    .line 5
    .line 6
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
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;->listeners:Ljava/util/Set;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method
