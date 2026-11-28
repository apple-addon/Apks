.class public final Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider;
.super Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider$Builder;,
        Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider$CREATOR;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u0000 &2\u00020\u0001:\u0002%&B\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B\u0011\u0008\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0002\u0010\u0006B\u0011\u0008\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0002\u0010\tJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0008\u0010\u0016\u001a\u00020\u0013H\u0014J\u0008\u0010\u0017\u001a\u00020\u0013H\u0014J\u0008\u0010\u0018\u001a\u00020\u0019H\u0014J\u0008\u0010\u001a\u001a\u00020\u0015H\u0016J\u0008\u0010\u001b\u001a\u00020\u000bH\u0016J\u0008\u0010\u001c\u001a\u00020\u0015H\u0016J\u0008\u0010\u001d\u001a\u00020\u0019H\u0016J\u0010\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J\u0018\u0010 \u001a\u00020\u00132\u000e\u0008\u0001\u0010!\u001a\u0008\u0012\u0004\u0012\u00020#0\"H\u0016J\u000e\u0010$\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\"H\u0002R$\u0010\n\u001a\n \u000c*\u0004\u0018\u00010\u000b0\u000bX\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\u0008\r\u0010\u000e\"\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\'"
    }
    d2 = {
        "Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider;",
        "Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;",
        "<init>",
        "()V",
        "builder",
        "Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider$Builder;",
        "(Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider$Builder;)V",
        "parcel",
        "Landroid/os/Parcel;",
        "(Landroid/os/Parcel;)V",
        "TAG",
        "",
        "kotlin.jvm.PlatformType",
        "getTAG",
        "()Ljava/lang/String;",
        "setTAG",
        "(Ljava/lang/String;)V",
        "Ljava/lang/String;",
        "setId",
        "",
        "id",
        "",
        "prepareInternal",
        "listenForEntityChangeNotifications",
        "isFromContinuousPlayback",
        "",
        "getInitialReasonType",
        "toString",
        "getContainerType",
        "isEditable",
        "canAddToPlaybackQueue",
        "insertionType",
        "onItemsFetched",
        "items",
        "",
        "Lcom/apple/android/music/playback/model/StoreMediaItem;",
        "getAllItemIds",
        "Builder",
        "CREATOR",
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
.field public static final CREATOR:Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider$CREATOR;


# instance fields
.field private TAG:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider$CREATOR;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider$CREATOR;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider;->CREATOR:Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider$CREATOR;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;-><init>()V

    .line 2
    const-string v0, "AutoPlayPlaybackQueueItemProvider"

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider;->TAG:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 1

    const-string v0, "parcel"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;-><init>(Landroid/os/Parcel;)V

    .line 6
    const-string p1, "AutoPlayPlaybackQueueItemProvider"

    iput-object p1, p0, Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider;->TAG:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider$Builder;)V
    .locals 1

    const-string v0, "builder"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;-><init>(Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;)V

    .line 4
    const-string p1, "AutoPlayPlaybackQueueItemProvider"

    iput-object p1, p0, Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider;->TAG:Ljava/lang/String;

    return-void
.end method

.method private final getAllItemIds()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;

    .line 3
    .line 4
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 5
    .line 6
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;->queryItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)Landroid/database/Cursor;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-static {v2, v1}, Lui/j;->n(II)Lui/f;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    new-instance v2, Ljava/util/ArrayList;

    .line 23
    .line 24
    const/16 v3, 0xa

    .line 25
    .line 26
    invoke-static {v1, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_0

    .line 42
    .line 43
    move-object v3, v1

    .line 44
    check-cast v3, Lbi/D;

    .line 45
    .line 46
    invoke-virtual {v3}, Lbi/D;->a()I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    invoke-interface {v0, v3}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 51
    .line 52
    .line 53
    invoke-static {v0}, Lcom/apple/android/music/playback/model/StoreMediaItemMapper;->fromCursor(Landroid/database/Cursor;)Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    const/4 v4, 0x1

    .line 58
    invoke-virtual {v3, v4}, Lcom/apple/android/music/playback/model/StoreMediaItem;->setIsFromContinuousPlayback(Z)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v3}, Lcom/apple/android/music/playback/model/StoreMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :catchall_0
    move-exception v0

    .line 70
    goto :goto_1

    .line 71
    :cond_0
    invoke-interface {v0}, Landroid/database/Cursor;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    .line 73
    .line 74
    monitor-exit p0

    .line 75
    return-object v2

    .line 76
    :goto_1
    monitor-exit p0

    .line 77
    throw v0
.end method


# virtual methods
.method public canAddToPlaybackQueue(I)Z
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    if-eq p1, v0, :cond_0

    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    if-eq p1, v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x4

    .line 8
    if-eq p1, v0, :cond_0

    .line 9
    .line 10
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->canAddToPlaybackQueue(I)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x1

    .line 16
    return p0
.end method

.method public getContainerType()I
    .locals 0

    .line 1
    const/4 p0, 0x6

    .line 2
    return p0
.end method

.method public getInitialReasonType()I
    .locals 0

    .line 1
    const/4 p0, 0x6

    .line 2
    return p0
.end method

.method public final getTAG()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public isEditable()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public isFromContinuousPlayback()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public listenForEntityChangeNotifications()V
    .locals 1

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    const-string v0, "An operation is not implemented: Not yet implemented"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Lai/o;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public onItemsFetched(Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "items"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->radioQueueSource:Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;->getDuplicatesAllowed()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->onItemsFetched(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider;->getAllItemIds()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    move-object v1, p1

    .line 23
    check-cast v1, Ljava/lang/Iterable;

    .line 24
    .line 25
    new-instance v2, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_2

    .line 39
    .line 40
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    move-object v4, v3

    .line 45
    check-cast v4, Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 46
    .line 47
    invoke-virtual {v4}, Lcom/apple/android/music/playback/model/StoreMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-interface {v0, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    if-nez v4, :cond_1

    .line 56
    .line 57
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    iget v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->removedTracksCount:I

    .line 62
    .line 63
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    sub-int/2addr p1, v1

    .line 72
    sub-int/2addr v0, p1

    .line 73
    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->removedTracksCount:I

    .line 74
    .line 75
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_3

    .line 80
    .line 81
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 82
    .line 83
    const/4 p1, 0x3

    .line 84
    invoke-virtual {p0, p1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_3
    invoke-super {p0, v2}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->onItemsFetched(Ljava/util/List;)V

    .line 89
    .line 90
    .line 91
    return-void
.end method

.method public prepareInternal()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/queue/radio/parser/AutoPlayPlaybackResponseParser;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->responseParser:Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;

    .line 7
    .line 8
    invoke-super {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->prepareInternal()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setId(I)V
    .locals 0

    .line 1
    const p1, 0x7fffffff

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->setId(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final setTAG(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;->getContainerStoreId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->id:I

    .line 6
    .line 7
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    filled-new-array {v0, p0}, [Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const/4 v0, 0x2

    .line 16
    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    const-string v0, "AutoPlayPlaybackQueueItemProvider {id = %s %d}"

    .line 21
    .line 22
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method
