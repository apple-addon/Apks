.class public abstract Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider$PrepareTask;,
        Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider$BaseCancellationContext;
    }
.end annotation


# static fields
.field protected static final MESSAGE_NOTIFY_ERROR:I = 0x2

.field protected static final MESSAGE_NOTIFY_ITEMS_CHANGED:I = 0x3

.field protected static final MESSAGE_NOTIFY_ITEM_METADATA_CHANGED:I = 0x4

.field protected static final MESSAGE_NOTIFY_PREPARED:I = 0x1

.field private static final TAG:Ljava/lang/String; = "BasePlaybackQueueItemProvider"

.field private static final serialVersionUID:J = 0x4L


# instance fields
.field protected backgroundExecutorService:Ljava/util/concurrent/ExecutorService;

.field private cancellationContext:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

.field protected containerTitle:Ljava/lang/String;

.field protected eventHandler:Landroid/os/Handler;

.field protected globalShuffleMode:I

.field protected id:I

.field protected insertionNotificationMode:I

.field protected isMirroringRemoteQueue:Z

.field protected listener:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener;

.field protected playActivityFeatureName:Ljava/lang/String;

.field protected playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

.field protected playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

.field protected playlistVersionHash:Ljava/lang/String;

.field protected recommendationId:Ljava/lang/String;

.field protected removedTracksCount:I

.field protected shuffleMode:I

.field protected startItemIndex:I


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, -0x1

    .line 1
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->isMirroringRemoteQueue:Z

    .line 4
    iput p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->startItemIndex:I

    .line 5
    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->shuffleMode:I

    const/4 p1, -0x1

    .line 6
    iput p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->globalShuffleMode:I

    .line 7
    iput p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->id:I

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 3

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->isMirroringRemoteQueue:Z

    .line 10
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->id:I

    .line 11
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->startItemIndex:I

    .line 12
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->shuffleMode:I

    .line 13
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->globalShuffleMode:I

    .line 14
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playActivityFeatureName:Ljava/lang/String;

    .line 15
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->recommendationId:Ljava/lang/String;

    .line 16
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playlistVersionHash:Ljava/lang/String;

    .line 17
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    move v0, v2

    :cond_0
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->isMirroringRemoteQueue:Z

    .line 18
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->containerTitle:Ljava/lang/String;

    .line 19
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result p1

    iput p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->removedTracksCount:I

    return-void
.end method

.method private static convertContainerType(I)I
    .locals 0

    .line 1
    packed-switch p0, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    return p0

    .line 6
    :pswitch_0
    const/4 p0, 0x5

    .line 7
    return p0

    .line 8
    :pswitch_1
    const/4 p0, 0x4

    .line 9
    return p0

    .line 10
    :pswitch_2
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :pswitch_3
    const/4 p0, 0x2

    .line 13
    return p0

    .line 14
    :pswitch_4
    const/4 p0, 0x3

    .line 15
    return p0

    .line 16
    nop

    .line 17
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_2
    .end packed-switch
.end method

.method public static convertContainerTypeToMediaContainerType(I)I
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    if-eq p0, v0, :cond_1

    .line 3
    .line 4
    const/4 v0, 0x4

    .line 5
    if-eq p0, v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x5

    .line 8
    if-eq p0, v0, :cond_1

    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x2

    .line 13
    return p0

    .line 14
    :cond_1
    const/4 p0, 0x1

    .line 15
    return p0
.end method

.method private static convertItemType(I)I
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    if-eq p0, v0, :cond_2

    .line 3
    .line 4
    const/4 v0, 0x4

    .line 5
    if-eq p0, v0, :cond_1

    .line 6
    .line 7
    const/4 v0, 0x5

    .line 8
    if-eq p0, v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x6

    .line 11
    if-eq p0, v0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/16 p0, 0x8

    .line 16
    .line 17
    return p0

    .line 18
    :cond_1
    const/16 p0, 0xb

    .line 19
    .line 20
    return p0

    .line 21
    :cond_2
    const/16 p0, 0xa

    .line 22
    .line 23
    return p0
.end method

.method private static convertMediaType(I)I
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    if-eq p0, v0, :cond_0

    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    if-eq p0, v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x4

    .line 8
    if-eq p0, v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x6

    .line 11
    if-eq p0, v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x7

    .line 14
    if-eq p0, v0, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x1

    .line 19
    return p0
.end method

.method private isDownloaded(Lcom/apple/android/music/playback/model/PlayerMediaItem;)Z
    .locals 2

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getDownloadMediaAssetUrl()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 p1, 0x0

    .line 6
    if-eqz p0, :cond_4

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {p0}, Lcom/apple/android/music/playback/util/PlaybackUtil;->isFileUri(Landroid/net/Uri;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    return p1

    .line 26
    :cond_1
    new-instance v0, Ljava/io/File;

    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_2

    .line 40
    .line 41
    invoke-virtual {p0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    return p1

    .line 45
    :cond_2
    invoke-virtual {v0}, Ljava/io/File;->canRead()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_3

    .line 50
    .line 51
    invoke-virtual {p0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    return p1

    .line 55
    :cond_3
    const/4 p0, 0x1

    .line 56
    return p0

    .line 57
    :cond_4
    :goto_0
    return p1
.end method


# virtual methods
.method public canAddToPlaybackQueue(I)Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public canSetRadioLikeStateForIndex(I)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public cancellationContext()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->cancellationContext:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider$BaseCancellationContext;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider$BaseCancellationContext;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->cancellationContext:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

    .line 11
    .line 12
    :cond_0
    return-object v0
.end method

.method public createMusicKitError(Lcom/apple/android/music/playback/model/MusicKitError;)Lcom/apple/android/music/playback/model/ErrorConditionException;
    .locals 2

    .line 1
    const/4 p0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    new-instance p1, Lcom/apple/android/music/playback/model/ErrorConditionException;

    .line 5
    .line 6
    const-string v0, "Unknown musicKit Error"

    .line 7
    .line 8
    invoke-direct {p1, v0, p0}, Lcom/apple/android/music/playback/model/ErrorConditionException;-><init>(Ljava/lang/String;I)V

    .line 9
    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MusicKitError;->getErrorType()Lcom/apple/android/music/playback/model/MusicKitErrorType;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MusicKitError;->getTitle()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MusicKitError;->getMessage()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MusicKitError;->getErrorType()Lcom/apple/android/music/playback/model/MusicKitErrorType;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sget-object v1, Lcom/apple/android/music/playback/model/MusicKitErrorType;->INVALID_MUT:Lcom/apple/android/music/playback/model/MusicKitErrorType;

    .line 30
    .line 31
    if-ne v0, v1, :cond_1

    .line 32
    .line 33
    new-instance p0, Lcom/apple/android/music/playback/model/ErrorConditionException;

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MusicKitError;->getMessage()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const/16 v0, 0x7f2

    .line 40
    .line 41
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/model/ErrorConditionException;-><init>(Ljava/lang/String;I)V

    .line 42
    .line 43
    .line 44
    return-object p0

    .line 45
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MusicKitError;->getErrorType()Lcom/apple/android/music/playback/model/MusicKitErrorType;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    sget-object v1, Lcom/apple/android/music/playback/model/MusicKitErrorType;->INVALID_SUBSCRIPTION:Lcom/apple/android/music/playback/model/MusicKitErrorType;

    .line 50
    .line 51
    if-ne v0, v1, :cond_2

    .line 52
    .line 53
    new-instance p0, Lcom/apple/android/music/playback/model/ErrorConditionException;

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MusicKitError;->getMessage()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    const/16 v0, 0xbf7

    .line 60
    .line 61
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/playback/model/ErrorConditionException;-><init>(Ljava/lang/String;I)V

    .line 62
    .line 63
    .line 64
    return-object p0

    .line 65
    :cond_2
    new-instance v0, Lcom/apple/android/music/playback/model/ErrorConditionException;

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MusicKitError;->getMessage()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-direct {v0, p1, p0}, Lcom/apple/android/music/playback/model/ErrorConditionException;-><init>(Ljava/lang/String;I)V

    .line 72
    .line 73
    .line 74
    return-object v0
.end method

.method public describeContents()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public didMoveItem(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public didRemoveItem(I)V
    .locals 0

    .line 1
    iget p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->removedTracksCount:I

    .line 2
    .line 3
    add-int/lit8 p1, p1, 0x1

    .line 4
    .line 5
    iput p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->removedTracksCount:I

    .line 6
    .line 7
    return-void
.end method

.method public getContainerArtworkToken()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getContainerCloudLibraryUniversalId()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getContainerHashId()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getContainerTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->containerTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCurrentIndex()I
    .locals 1

    .line 1
    new-instance p0, Ljava/lang/RuntimeException;

    .line 2
    .line 3
    const-string v0, "Not implemented"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public getFeatureName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playActivityFeatureName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getGlobalShuffleMode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->globalShuffleMode:I

    .line 2
    .line 3
    return p0
.end method

.method public getId()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->id:I

    .line 2
    .line 3
    return p0
.end method

.method public getInsertionNotificationMode()I
    .locals 0

    .line 1
    const/4 p0, 0x2

    .line 2
    return p0
.end method

.method public getRemovedTracksCount()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->removedTracksCount:I

    .line 2
    .line 3
    return p0
.end method

.method public getShuffleMode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->shuffleMode:I

    .line 2
    .line 3
    return p0
.end method

.method public getStartItemIndex()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->startItemIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public handleMessage(Landroid/os/Message;)Z
    .locals 4

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_7

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    if-eq v0, v2, :cond_4

    .line 8
    .line 9
    const/4 v2, 0x3

    .line 10
    if-eq v0, v2, :cond_2

    .line 11
    .line 12
    const/4 v2, 0x4

    .line 13
    if-eq v0, v2, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    return p0

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->listener:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 22
    .line 23
    invoke-interface {v0, p0, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener;->onProviderItemMetadataChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;I)V

    .line 24
    .line 25
    .line 26
    :cond_1
    return v1

    .line 27
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->listener:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener;

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    invoke-static {}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ItemsChangeType;->values()[Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ItemsChangeType;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    iget v3, p1, Landroid/os/Message;->arg1:I

    .line 36
    .line 37
    aget-object v2, v2, v3

    .line 38
    .line 39
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p1, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ProviderItemsUpdate;

    .line 42
    .line 43
    invoke-interface {v0, p0, v2, p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener;->onProviderItemsChanged(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ItemsChangeType;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener$ProviderItemsUpdate;)V

    .line 44
    .line 45
    .line 46
    :cond_3
    return v1

    .line 47
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->listener:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener;

    .line 48
    .line 49
    if-eqz v0, :cond_6

    .line 50
    .line 51
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 52
    .line 53
    instance-of v2, v0, Ljava/io/IOException;

    .line 54
    .line 55
    if-eqz v2, :cond_5

    .line 56
    .line 57
    check-cast v0, Ljava/io/IOException;

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_5
    new-instance v0, Ljava/io/IOException;

    .line 61
    .line 62
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast p1, Ljava/lang/Exception;

    .line 65
    .line 66
    invoke-direct {v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->listener:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener;

    .line 70
    .line 71
    invoke-interface {p1, p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener;->onProviderError(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Ljava/io/IOException;)V

    .line 72
    .line 73
    .line 74
    :cond_6
    return v1

    .line 75
    :cond_7
    iget-object p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->listener:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener;

    .line 76
    .line 77
    if-eqz p1, :cond_8

    .line 78
    .line 79
    invoke-interface {p1, p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener;->onProviderPrepared(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V

    .line 80
    .line 81
    .line 82
    :cond_8
    return v1
.end method

.method public isDynamic()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public isMirroringRemoteQueue()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->isMirroringRemoteQueue:Z

    .line 2
    .line 3
    return p0
.end method

.method public isPartial()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public abstract listenForEntityChangeNotifications()V
.end method

.method public populatePlayActivityEventForIndex(Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;I)V
    .locals 5

    .line 1
    invoke-interface {p0, p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getItemAtIndex(I)Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    if-eqz p2, :cond_4

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playActivityFeatureName:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->featureName(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 10
    .line 11
    .line 12
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getDuration()J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemDuration(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->recommendationId:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->recommendationId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 22
    .line 23
    .line 24
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getContainerType()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iget-object v1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playlistVersionHash:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {p1, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistVersionHash(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 31
    .line 32
    .line 33
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackEndpointType()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    const/4 v2, 0x1

    .line 38
    if-ne v1, v2, :cond_0

    .line 39
    .line 40
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackStoreId()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 45
    .line 46
    .line 47
    move-result-wide v3

    .line 48
    invoke-virtual {p1, v3, v4}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemPurchaseId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 49
    .line 50
    .line 51
    :cond_0
    invoke-static {v0}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->convertContainerType(I)I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    invoke-virtual {p1, v0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 56
    .line 57
    .line 58
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-ne v0, v2, :cond_2

    .line 63
    .line 64
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackEndpointType()I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    const/4 v3, 0x2

    .line 69
    if-ne v1, v3, :cond_2

    .line 70
    .line 71
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    if-eqz v1, :cond_1

    .line 76
    .line 77
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_2

    .line 86
    .line 87
    :cond_1
    const/4 v1, 0x0

    .line 88
    invoke-virtual {p1, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_2
    invoke-static {v0}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->convertItemType(I)I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    invoke-virtual {p1, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 97
    .line 98
    .line 99
    :goto_0
    if-nez v0, :cond_3

    .line 100
    .line 101
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isMediaKindVideo()Z

    .line 102
    .line 103
    .line 104
    move-result p2

    .line 105
    if-eqz p2, :cond_3

    .line 106
    .line 107
    const/4 p2, 0x3

    .line 108
    invoke-static {p2}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->convertMediaType(I)I

    .line 109
    .line 110
    .line 111
    move-result p2

    .line 112
    goto :goto_1

    .line 113
    :cond_3
    invoke-static {v0}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->convertMediaType(I)I

    .line 114
    .line 115
    .line 116
    move-result p2

    .line 117
    :goto_1
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemMediaType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 118
    .line 119
    .line 120
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 121
    .line 122
    invoke-interface {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getShuffleMode()I

    .line 123
    .line 124
    .line 125
    move-result p2

    .line 126
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->setPlayModeForShuffle(I)V

    .line 127
    .line 128
    .line 129
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 130
    .line 131
    invoke-interface {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getRepeatMode()I

    .line 132
    .line 133
    .line 134
    move-result p2

    .line 135
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->setPlayModeForRepeat(I)V

    .line 136
    .line 137
    .line 138
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 139
    .line 140
    invoke-interface {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getContinuousPlaybackMode()I

    .line 141
    .line 142
    .line 143
    move-result p2

    .line 144
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->setPlayModeForContinuousPlayback(I)V

    .line 145
    .line 146
    .line 147
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 148
    .line 149
    invoke-interface {p0, v2}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getPreferredVariant(Z)I

    .line 150
    .line 151
    .line 152
    move-result p0

    .line 153
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->audioVariantIndex(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 154
    .line 155
    .line 156
    :cond_4
    return-void
.end method

.method public prepare(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;Lcom/apple/android/music/playback/player/MediaPlayerContext;Ljava/util/concurrent/ExecutorService;Landroid/os/Handler;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 4
    .line 5
    new-instance p1, Landroid/os/Handler;

    .line 6
    .line 7
    invoke-virtual {p4}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-direct {p1, p2, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->eventHandler:Landroid/os/Handler;

    .line 15
    .line 16
    iput-object p5, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->listener:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener;

    .line 17
    .line 18
    iput-object p3, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->backgroundExecutorService:Ljava/util/concurrent/ExecutorService;

    .line 19
    .line 20
    new-instance p1, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider$PrepareTask;

    .line 21
    .line 22
    invoke-direct {p1, p0}, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider$PrepareTask;-><init>(Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {p3, p1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public abstract prepareInternal()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public readExternal(Ljava/io/ObjectInput;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/ClassNotFoundException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->id:I

    .line 6
    .line 7
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->startItemIndex:I

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->shuffleMode:I

    .line 18
    .line 19
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iput v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->globalShuffleMode:I

    .line 24
    .line 25
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Ljava/lang/String;

    .line 30
    .line 31
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playActivityFeatureName:Ljava/lang/String;

    .line 32
    .line 33
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Ljava/lang/String;

    .line 38
    .line 39
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->recommendationId:Ljava/lang/String;

    .line 40
    .line 41
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Ljava/lang/String;

    .line 46
    .line 47
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playlistVersionHash:Ljava/lang/String;

    .line 48
    .line 49
    invoke-interface {p1}, Ljava/io/DataInput;->readBoolean()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    iput-boolean v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->isMirroringRemoteQueue:Z

    .line 54
    .line 55
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Ljava/lang/String;

    .line 60
    .line 61
    iput-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->containerTitle:Ljava/lang/String;

    .line 62
    .line 63
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    iput p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->removedTracksCount:I

    .line 68
    .line 69
    return-void
.end method

.method public release(Z)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->listener:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$Listener;

    .line 3
    .line 4
    return-void
.end method

.method public setCancellationContext(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->cancellationContext:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;

    .line 2
    .line 3
    return-void
.end method

.method public setCurrentIndex(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public setGlobalShuffleMode(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->globalShuffleMode:I

    .line 2
    .line 3
    return-void
.end method

.method public setId(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->id:I

    .line 2
    .line 3
    return-void
.end method

.method public setRadioLikeStateForIndex(II)V
    .locals 0

    .line 1
    return-void
.end method

.method public setShuffleMode(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->shuffleMode:I

    .line 2
    .line 3
    return-void
.end method

.method public setStartItemIndex(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->startItemIndex:I

    .line 2
    .line 3
    return-void
.end method

.method public updatePlaybackMetadataForIndex(ILjava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/player/metadata/MetadataItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public writeExternal(Ljava/io/ObjectOutput;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->id:I

    .line 2
    .line 3
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->startItemIndex:I

    .line 7
    .line 8
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 9
    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->shuffleMode:I

    .line 12
    .line 13
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 14
    .line 15
    .line 16
    iget v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->globalShuffleMode:I

    .line 17
    .line 18
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playActivityFeatureName:Ljava/lang/String;

    .line 22
    .line 23
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->recommendationId:Ljava/lang/String;

    .line 27
    .line 28
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playlistVersionHash:Ljava/lang/String;

    .line 32
    .line 33
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-boolean v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->isMirroringRemoteQueue:Z

    .line 37
    .line 38
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeBoolean(Z)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->containerTitle:Ljava/lang/String;

    .line 42
    .line 43
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->removedTracksCount:I

    .line 47
    .line 48
    invoke-interface {p1, p0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    iget p2, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->id:I

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 4
    .line 5
    .line 6
    iget p2, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->startItemIndex:I

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 9
    .line 10
    .line 11
    iget p2, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->shuffleMode:I

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 14
    .line 15
    .line 16
    iget p2, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->globalShuffleMode:I

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playActivityFeatureName:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->recommendationId:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->playlistVersionHash:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-boolean p2, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->isMirroringRemoteQueue:Z

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 39
    .line 40
    .line 41
    iget-object p2, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->containerTitle:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget p0, p0, Lcom/apple/android/music/playback/queue/BasePlaybackQueueItemProvider;->removedTracksCount:I

    .line 47
    .line 48
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeInt(I)V

    .line 49
    .line 50
    .line 51
    return-void
.end method
