.class public final Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;
.super Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;,
        Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$UpdateDatabaseTask;
    }
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;",
            ">;"
        }
    .end annotation
.end field

.field private static final TAG:Ljava/lang/String; = "StorePlaybackQueue"

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field private volatile containerId:Ljava/lang/String;

.field private volatile containerType:I

.field private isExplicitAllowed:Ljava/lang/Boolean;

.field private volatile itemCursor:Landroid/database/Cursor;

.field private volatile items:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;"
        }
    .end annotation
.end field

.field private subscriptionItemIds:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;-><init>()V

    const/4 v0, 0x0

    .line 4
    iput v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->containerType:I

    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->containerId:Ljava/lang/String;

    .line 6
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->isExplicitAllowed:Ljava/lang/Boolean;

    return-void
.end method

.method private constructor <init>(Landroid/os/Parcel;)V
    .locals 1

    .line 21
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;-><init>(Landroid/os/Parcel;)V

    const/4 v0, 0x0

    .line 22
    iput v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->containerType:I

    const/4 v0, 0x0

    .line 23
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->containerId:Ljava/lang/String;

    .line 24
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->isExplicitAllowed:Ljava/lang/Boolean;

    .line 25
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    .line 26
    new-array v0, v0, [Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->subscriptionItemIds:[Ljava/lang/String;

    .line 27
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->readStringArray([Ljava/lang/String;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;-><init>(Landroid/os/Parcel;)V

    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;)V
    .locals 1

    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;-><init>()V

    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->containerType:I

    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->containerId:Ljava/lang/String;

    .line 10
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->isExplicitAllowed:Ljava/lang/Boolean;

    .line 11
    iget-object v0, p1, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->subscriptionItemIds:[Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->subscriptionItemIds:[Ljava/lang/String;

    .line 12
    iget v0, p1, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->shuffleMode:I

    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->shuffleMode:I

    .line 13
    iget v0, p1, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->globalShuffleMode:I

    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->globalShuffleMode:I

    .line 14
    iget v0, p1, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->startItemIndex:I

    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->startItemIndex:I

    .line 15
    iget-object v0, p1, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->playActivityFeatureName:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playActivityFeatureName:Ljava/lang/String;

    .line 16
    iget-object v0, p1, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->recommendationId:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->recommendationId:Ljava/lang/String;

    .line 17
    iget-object v0, p1, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->playlistVersionHash:Ljava/lang/String;

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playlistVersionHash:Ljava/lang/String;

    .line 18
    iget v0, p1, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->insertionNotificationMode:I

    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->insertionNotificationMode:I

    .line 19
    iget-boolean v0, p1, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->isMirroringRemoteQueue:Z

    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->isMirroringRemoteQueue:Z

    .line 20
    iget-object p1, p1, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;->isExplicitAllowed:Ljava/lang/Boolean;

    iput-object p1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->isExplicitAllowed:Ljava/lang/Boolean;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;-><init>(Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$Builder;)V

    return-void
.end method

.method private filterExplicitItems(Ljava/util/List;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Llb/a;->m()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_2

    .line 25
    .line 26
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 31
    .line 32
    invoke-virtual {v2}, Lcom/apple/android/music/playback/model/StoreMediaItem;->isPlayableContent()Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_0

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->isExplicitAllowed()Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-nez v3, :cond_1

    .line 43
    .line 44
    invoke-virtual {v2}, Lcom/apple/android/music/playback/model/StoreMediaItem;->isExplicitContent()Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 59
    .line 60
    .line 61
    return-object v0

    .line 62
    :cond_3
    return-object p1
.end method

.method private hasInvalidValues([Ljava/lang/String;)Z
    .locals 3

    .line 1
    array-length p0, p1

    .line 2
    const/4 v0, 0x0

    .line 3
    move v1, v0

    .line 4
    :goto_0
    if-ge v1, p0, :cond_1

    .line 5
    .line 6
    aget-object v2, p1, v1

    .line 7
    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    return v0
.end method


# virtual methods
.method public getContainerPersistentId()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public getContainerStoreId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->containerId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getContainerType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->containerType:I

    .line 2
    .line 3
    return p0
.end method

.method public getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerMediaItem;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 7
    .line 8
    invoke-interface {v0}, Landroid/database/Cursor;->isClosed()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    if-ltz p1, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 17
    .line 18
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-ge p1, v0, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 25
    .line 26
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 30
    .line 31
    invoke-static {p1}, Lcom/apple/android/music/playback/model/StoreMediaItemMapper;->fromCursor(Landroid/database/Cursor;)Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 32
    .line 33
    .line 34
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    return-object p1

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    goto :goto_3

    .line 39
    :catch_0
    move-exception p1

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    :try_start_2
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->items:Ljava/util/List;

    .line 42
    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    if-ltz p1, :cond_1

    .line 46
    .line 47
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->items:Ljava/util/List;

    .line 48
    .line 49
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-ge p1, v0, :cond_1

    .line 54
    .line 55
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->items:Ljava/util/List;

    .line 56
    .line 57
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    check-cast p1, Lcom/apple/android/music/playback/model/PlayerMediaItem;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 62
    .line 63
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 64
    return-object p1

    .line 65
    :cond_1
    :try_start_4
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 66
    .line 67
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 71
    .line 72
    if-nez p1, :cond_2

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 76
    .line 77
    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    .line 78
    .line 79
    .line 80
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->items:Ljava/util/List;

    .line 81
    .line 82
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->items:Ljava/util/List;

    .line 86
    .line 87
    if-nez p1, :cond_3

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->items:Ljava/util/List;

    .line 91
    .line 92
    invoke-interface {p1}, Ljava/util/List;->size()I
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 93
    .line 94
    .line 95
    goto :goto_2

    .line 96
    :goto_1
    :try_start_5
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    :goto_2
    monitor-exit p0

    .line 100
    const/4 p0, 0x0

    .line 101
    return-object p0

    .line 102
    :goto_3
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 103
    throw p1
.end method

.method public getItemCount()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 7
    .line 8
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 9
    .line 10
    .line 11
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    return v0

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    goto :goto_1

    .line 16
    :catch_0
    move-exception v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    :try_start_2
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->items:Ljava/util/List;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->items:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 25
    .line 26
    .line 27
    move-result v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 28
    :try_start_3
    monitor-exit p0

    .line 29
    return v0

    .line 30
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    :cond_1
    monitor-exit p0

    .line 34
    const/4 p0, 0x0

    .line 35
    return p0

    .line 36
    :goto_1
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 37
    throw v0
.end method

.method public isCollaborative()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isEditable()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->isDynamic()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    xor-int/lit8 p0, p0, 0x1

    .line 6
    .line 7
    return p0
.end method

.method public isExplicitAllowed()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->isExplicitAllowed:Ljava/lang/Boolean;

    .line 2
    .line 3
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-static {p0, v0}, Ljava/util/Objects;->requireNonNullElse(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public listenForEntityChangeNotifications()V
    .locals 0

    .line 1
    return-void
.end method

.method public populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V
    .locals 3

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    if-eqz p2, :cond_2

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->getContainerStoreId()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget v1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->containerType:I

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    if-eq v1, v2, :cond_0

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerAdamId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {p1, v0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistGlobalId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playlistVersionHash:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistVersionHash(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 35
    .line 36
    .line 37
    :cond_1
    :goto_0
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    if-eqz p0, :cond_2

    .line 42
    .line 43
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 44
    .line 45
    .line 46
    move-result-wide v0

    .line 47
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemSubscriptionId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 48
    .line 49
    .line 50
    :cond_2
    return-void
.end method

.method public prepareInternal()V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->subscriptionItemIds:[Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_a

    .line 4
    .line 5
    array-length v1, v0

    .line 6
    if-eqz v1, :cond_a

    .line 7
    .line 8
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->hasInvalidValues([Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_a

    .line 13
    .line 14
    new-instance v0, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 17
    .line 18
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;->queryItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)Landroid/database/Cursor;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 32
    .line 33
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_8

    .line 38
    .line 39
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 40
    .line 41
    const/4 v1, 0x0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 45
    .line 46
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 47
    .line 48
    .line 49
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 50
    .line 51
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 52
    .line 53
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->canMakeNetworkRequestWithCurrentConditions()Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_9

    .line 58
    .line 59
    const/4 v0, 0x1

    .line 60
    :try_start_0
    iget-object v2, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->subscriptionItemIds:[Ljava/lang/String;

    .line 61
    .line 62
    const-string v3, "play"

    .line 63
    .line 64
    invoke-static {v2, v3}, Lcom/apple/android/music/playback/queue/LookupHelper;->lookupItemsBlocking([Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-interface {v2}, Ljava/util/Map;->size()I

    .line 69
    .line 70
    .line 71
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-nez v3, :cond_7

    .line 76
    .line 77
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->subscriptionItemIds:[Ljava/lang/String;

    .line 78
    .line 79
    array-length v4, v3

    .line 80
    const/4 v5, 0x0

    .line 81
    if-ne v4, v0, :cond_3

    .line 82
    .line 83
    aget-object v1, v3, v5

    .line 84
    .line 85
    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    check-cast v1, Lcom/apple/android/music/playback/model/StoreMediaItemContainer;

    .line 90
    .line 91
    if-eqz v1, :cond_2

    .line 92
    .line 93
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/StoreMediaItemContainer;->getType()I

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    iput v2, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->containerType:I

    .line 98
    .line 99
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/StoreMediaItemContainer;->getId()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    iput-object v2, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->containerId:Ljava/lang/String;

    .line 104
    .line 105
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/StoreMediaItemContainer;->getItems()Ljava/util/List;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->filterExplicitItems(Ljava/util/List;)Ljava/util/List;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->items:Ljava/util/List;

    .line 114
    .line 115
    goto :goto_1

    .line 116
    :catch_0
    move-exception v1

    .line 117
    goto :goto_2

    .line 118
    :cond_2
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 119
    .line 120
    const-string v2, "prepareInternal() container cannot be null"

    .line 121
    .line 122
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    throw v1

    .line 126
    :cond_3
    iput v5, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->containerType:I

    .line 127
    .line 128
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->containerId:Ljava/lang/String;

    .line 129
    .line 130
    new-instance v1, Ljava/util/ArrayList;

    .line 131
    .line 132
    iget-object v3, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->subscriptionItemIds:[Ljava/lang/String;

    .line 133
    .line 134
    array-length v3, v3

    .line 135
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 136
    .line 137
    .line 138
    iput-object v1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->items:Ljava/util/List;

    .line 139
    .line 140
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->subscriptionItemIds:[Ljava/lang/String;

    .line 141
    .line 142
    array-length v3, v1

    .line 143
    move v4, v5

    .line 144
    :goto_0
    if-ge v4, v3, :cond_5

    .line 145
    .line 146
    aget-object v6, v1, v4

    .line 147
    .line 148
    invoke-interface {v2, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v6

    .line 152
    check-cast v6, Lcom/apple/android/music/playback/model/StoreMediaItemContainer;

    .line 153
    .line 154
    if-eqz v6, :cond_4

    .line 155
    .line 156
    iget-object v7, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->items:Ljava/util/List;

    .line 157
    .line 158
    invoke-virtual {v6}, Lcom/apple/android/music/playback/model/StoreMediaItemContainer;->getItems()Ljava/util/List;

    .line 159
    .line 160
    .line 161
    move-result-object v6

    .line 162
    invoke-direct {p0, v6}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->filterExplicitItems(Ljava/util/List;)Ljava/util/List;

    .line 163
    .line 164
    .line 165
    move-result-object v6

    .line 166
    invoke-interface {v7, v6}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 167
    .line 168
    .line 169
    :cond_4
    add-int/lit8 v4, v4, 0x1

    .line 170
    .line 171
    goto :goto_0

    .line 172
    :cond_5
    :goto_1
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->items:Ljava/util/List;

    .line 173
    .line 174
    if-eqz v1, :cond_6

    .line 175
    .line 176
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->items:Ljava/util/List;

    .line 177
    .line 178
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 179
    .line 180
    .line 181
    move-result v1

    .line 182
    if-nez v1, :cond_6

    .line 183
    .line 184
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->backgroundExecutorService:Ljava/util/concurrent/ExecutorService;

    .line 185
    .line 186
    new-instance v2, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$UpdateDatabaseTask;

    .line 187
    .line 188
    invoke-direct {v2, p0, v5}, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider$UpdateDatabaseTask;-><init>(Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;I)V

    .line 189
    .line 190
    .line 191
    invoke-interface {v1, v2}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 192
    .line 193
    .line 194
    :cond_6
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 195
    .line 196
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 197
    .line 198
    .line 199
    return-void

    .line 200
    :cond_7
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 201
    .line 202
    const-string v2, "prepareInternal() containersById is empty"

    .line 203
    .line 204
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    throw v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 208
    :goto_2
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 212
    .line 213
    invoke-virtual {p0, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 214
    .line 215
    .line 216
    :cond_8
    return-void

    .line 217
    :cond_9
    new-instance p0, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;

    .line 218
    .line 219
    const-string v0, "Network is unreachable with current settings"

    .line 220
    .line 221
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;-><init>(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    throw p0

    .line 225
    :cond_a
    new-instance p0, Ljava/io/IOException;

    .line 226
    .line 227
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 228
    .line 229
    const-string v1, "Subscription item ids cannot be empty"

    .line 230
    .line 231
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 235
    .line 236
    .line 237
    throw p0
.end method

.method public readExternal(Ljava/io/ObjectInput;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/ClassNotFoundException;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->readExternal(Ljava/io/ObjectInput;)V

    .line 2
    .line 3
    .line 4
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, [Ljava/lang/String;

    .line 9
    .line 10
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->subscriptionItemIds:[Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method

.method public release(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->release(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 9
    .line 10
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 15
    .line 16
    :cond_0
    if-eqz p1, :cond_1

    .line 17
    .line 18
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 19
    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    new-instance v0, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;

    .line 23
    .line 24
    invoke-direct {v0, p1}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;->deleteItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->subscriptionItemIds:[Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->startItemIndex:I

    .line 8
    .line 9
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    filled-new-array {v0, p0}, [Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string v0, "StorePlaybackQueueItemProvider{id(s) = %s, startItemIndex = %d}"

    .line 18
    .line 19
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public updateDatabase()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->items:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->items:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    new-instance v0, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 16
    .line 17
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;-><init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->items:Ljava/util/List;

    .line 21
    .line 22
    invoke-virtual {v0, p0, v1}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;->insertItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Ljava/util/List;)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    monitor-enter p0

    .line 29
    :try_start_0
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;->queryItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)Landroid/database/Cursor;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 34
    .line 35
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->itemCursor:Landroid/database/Cursor;

    .line 36
    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    const/4 v0, 0x0

    .line 40
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->items:Ljava/util/List;

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception v0

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    :goto_0
    monitor-exit p0

    .line 46
    return-void

    .line 47
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    throw v0

    .line 49
    :cond_1
    return-void
.end method

.method public writeExternal(Ljava/io/ObjectOutput;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->writeExternal(Ljava/io/ObjectOutput;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->subscriptionItemIds:[Ljava/lang/String;

    .line 5
    .line 6
    invoke-interface {p1, p0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->writeToParcel(Landroid/os/Parcel;I)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->subscriptionItemIds:[Ljava/lang/String;

    .line 5
    .line 6
    array-length p2, p2

    .line 7
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/StorePlaybackQueueItemProvider;->subscriptionItemIds:[Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeStringArray([Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
