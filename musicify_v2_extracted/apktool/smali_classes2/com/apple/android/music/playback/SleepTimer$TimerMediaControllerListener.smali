.class public final Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz3/F$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/SleepTimer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "TimerMediaControllerListener"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0019\n\u0002\u0010\u000e\n\u0002\u0008\u0006\u0008\u0086\u0004\u0018\u00002\u00020\u0001B-\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u001a\u0010\u0007\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0004\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u001f\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008 \u0010!R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0003\u0010\"\u001a\u0004\u0008#\u0010$\"\u0004\u0008%\u0010&R+\u0010\u0007\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\'\u001a\u0004\u0008(\u0010)R\"\u0010*\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008*\u0010+\u001a\u0004\u0008,\u0010-\"\u0004\u0008.\u0010\u001dR\"\u0010/\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008/\u0010+\u001a\u0004\u00080\u0010-\"\u0004\u00081\u0010\u001dR\u0014\u00103\u001a\u0002028\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u00083\u00104R\u0016\u00105\u001a\u00020\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00085\u00106R\u0016\u00107\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00087\u0010+R\u0016\u0010\u001e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010+\u00a8\u00068"
    }
    d2 = {
        "Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;",
        "Lz3/F$c;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "entity",
        "Landroidx/lifecycle/MutableLiveData;",
        "Lkotlin/Pair;",
        "",
        "playerQueueUpdateLiveData",
        "<init>",
        "(Lcom/apple/android/music/playback/SleepTimer;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroidx/lifecycle/MutableLiveData;)V",
        "Lz3/y;",
        "metadata",
        "",
        "isContainerDifferent",
        "(Lz3/y;)Z",
        "populateNumTrackToPlayFromMeta",
        "(Lz3/y;)I",
        "LJ4/x;",
        "mediaBrowser",
        "populateNumTracksInAutoPlay",
        "(LJ4/x;)I",
        "Lz3/M;",
        "timeline",
        "reason",
        "",
        "onTimelineChanged",
        "(Lz3/M;I)V",
        "state",
        "onPlaybackStateChanged",
        "(I)V",
        "repeatMode",
        "onRepeatModeChanged",
        "onMediaMetadataChanged",
        "(Lz3/y;)V",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getEntity",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "setEntity",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "Landroidx/lifecycle/MutableLiveData;",
        "getPlayerQueueUpdateLiveData",
        "()Landroidx/lifecycle/MutableLiveData;",
        "numTracksToPlay",
        "I",
        "getNumTracksToPlay",
        "()I",
        "setNumTracksToPlay",
        "numTracksInAutoPlay",
        "getNumTracksInAutoPlay",
        "setNumTracksInAutoPlay",
        "",
        "TAG",
        "Ljava/lang/String;",
        "isLastTrackPlaying",
        "Z",
        "trackNum",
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


# instance fields
.field private final TAG:Ljava/lang/String;

.field private entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private isLastTrackPlaying:Z

.field private numTracksInAutoPlay:I

.field private numTracksToPlay:I

.field private final playerQueueUpdateLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field

.field private repeatMode:I

.field final synthetic this$0:Lcom/apple/android/music/playback/SleepTimer;

.field private trackNum:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/SleepTimer;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroidx/lifecycle/MutableLiveData;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "playerQueueUpdateLiveData"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->this$0:Lcom/apple/android/music/playback/SleepTimer;

    .line 7
    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 12
    .line 13
    iput-object p3, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->playerQueueUpdateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 14
    .line 15
    const/4 p1, -0x1

    .line 16
    iput p1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->numTracksToPlay:I

    .line 17
    .line 18
    iput p1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->numTracksInAutoPlay:I

    .line 19
    .line 20
    const-string p1, "TimerCallback"

    .line 21
    .line 22
    iput-object p1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->TAG:Ljava/lang/String;

    .line 23
    .line 24
    return-void
.end method

.method private final isContainerDifferent(Lz3/y;)Z
    .locals 5

    .line 1
    iget-object v0, p1, Lz3/y;->J:Landroid/os/Bundle;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const-string v2, "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_PERSISTENT_ID"

    .line 7
    .line 8
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 9
    .line 10
    .line 11
    move-result-wide v2

    .line 12
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v0, v1

    .line 18
    :goto_0
    iget-object p1, p1, Lz3/y;->J:Landroid/os/Bundle;

    .line 19
    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    const-string v2, "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_ID"

    .line 23
    .line 24
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move-object p1, v1

    .line 30
    :goto_1
    iget-object v2, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 31
    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    move-object v2, v1

    .line 40
    :goto_2
    const/4 v3, 0x0

    .line 41
    const/4 v4, 0x1

    .line 42
    if-eqz v2, :cond_3

    .line 43
    .line 44
    iget-object v2, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 45
    .line 46
    if-eqz v2, :cond_3

    .line 47
    .line 48
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    if-eqz v2, :cond_3

    .line 53
    .line 54
    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-ne v0, v4, :cond_3

    .line 59
    .line 60
    return v3

    .line 61
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 62
    .line 63
    if-eqz v0, :cond_4

    .line 64
    .line 65
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    :cond_4
    if-eqz v1, :cond_5

    .line 70
    .line 71
    iget-object p0, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 72
    .line 73
    if-eqz p0, :cond_5

    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    if-eqz p0, :cond_5

    .line 80
    .line 81
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result p0

    .line 85
    if-ne p0, v4, :cond_5

    .line 86
    .line 87
    return v3

    .line 88
    :cond_5
    return v4
.end method

.method private final populateNumTrackToPlayFromMeta(Lz3/y;)I
    .locals 2

    .line 1
    iget-object v0, p1, Lz3/y;->o:Ljava/lang/Integer;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    iput v0, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->trackNum:I

    .line 13
    .line 14
    iget-object p1, p1, Lz3/y;->p:Ljava/lang/Integer;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    :cond_1
    iget p1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->trackNum:I

    .line 23
    .line 24
    iget p0, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->numTracksInAutoPlay:I

    .line 25
    .line 26
    sub-int/2addr v1, p1

    .line 27
    add-int/lit8 p0, p0, -0x1

    .line 28
    .line 29
    sub-int/2addr v1, p0

    .line 30
    return v1
.end method

.method private final populateNumTracksInAutoPlay(LJ4/x;)I
    .locals 6

    .line 1
    invoke-virtual {p1}, LJ4/B;->f()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    add-int/lit8 p0, p0, -0x1

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    move v1, v0

    .line 9
    :goto_0
    const/4 v2, -0x1

    .line 10
    if-ge v2, p0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p1}, LJ4/B;->getCurrentTimeline()Lz3/M;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    const-wide/16 v3, 0x0

    .line 17
    .line 18
    iget-object v5, p1, LJ4/B;->a:Lz3/M$d;

    .line 19
    .line 20
    invoke-virtual {v2, p0, v5, v3, v4}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    iget-object v2, v2, Lz3/M$d;->c:Lz3/w;

    .line 25
    .line 26
    const-string v3, "getMediaItemAt(...)"

    .line 27
    .line 28
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v2, v2, Lz3/w;->d:Lz3/y;

    .line 32
    .line 33
    iget-object v2, v2, Lz3/y;->J:Landroid/os/Bundle;

    .line 34
    .line 35
    if-eqz v2, :cond_0

    .line 36
    .line 37
    const-string v3, "com.apple.android.music.playback.metadata.METADATA_KEY_IS_FROM_CONTINUOUS_PLAYBACK"

    .line 38
    .line 39
    invoke-virtual {v2, v3, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    move v2, v0

    .line 45
    :goto_1
    if-eqz v2, :cond_1

    .line 46
    .line 47
    add-int/lit8 v1, v1, 0x1

    .line 48
    .line 49
    add-int/lit8 p0, p0, -0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    return v1
.end method


# virtual methods
.method public final getEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getNumTracksInAutoPlay()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->numTracksInAutoPlay:I

    .line 2
    .line 3
    return p0
.end method

.method public final getNumTracksToPlay()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->numTracksToPlay:I

    .line 2
    .line 3
    return p0
.end method

.method public final getPlayerQueueUpdateLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->playerQueueUpdateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic onAudioAttributesChanged(Lz3/f;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onAudioSessionIdChanged(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onAvailableCommandsChanged(Lz3/F$a;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onCues(LB3/c;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onCues(Ljava/util/List;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 2
    return-void
.end method

.method public bridge synthetic onDeviceInfoChanged(Lz3/o;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onDeviceVolumeChanged(IZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onEvents(Lz3/F;Lz3/F$b;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onIsLoadingChanged(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onIsPlayingChanged(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onLoadingChanged(Z)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-void
.end method

.method public bridge synthetic onMaxSeekToPreviousPositionChanged(J)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onMediaItemTransition(Lz3/w;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public onMediaMetadataChanged(Lz3/y;)V
    .locals 9

    .line 1
    const-string v0, "metadata"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Lz3/y;->J:Landroid/os/Bundle;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->populateNumTrackToPlayFromMeta(Lz3/y;)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iput v1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->numTracksToPlay:I

    .line 16
    .line 17
    iget-object v1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 18
    .line 19
    const-string v2, "com.apple.android.music.playback.metadata.METADATA_KEY_IS_FROM_CONTINUOUS_PLAYBACK"

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    const/4 v4, 0x0

    .line 23
    const/4 v5, 0x1

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-ne v5, v1, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 34
    .line 35
    if-eqz v1, :cond_4

    .line 36
    .line 37
    const/16 v6, 0x1b

    .line 38
    .line 39
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-ne v6, v1, :cond_4

    .line 44
    .line 45
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->playerQueueUpdateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 46
    .line 47
    new-instance v6, Lkotlin/Pair;

    .line 48
    .line 49
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v8

    .line 57
    invoke-direct {v6, v7, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1, v6}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    iget-object v1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->this$0:Lcom/apple/android/music/playback/SleepTimer;

    .line 64
    .line 65
    invoke-virtual {v1}, Lcom/apple/android/music/playback/SleepTimer;->getMediaBrowser()LJ4/x;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    if-eqz v1, :cond_2

    .line 70
    .line 71
    invoke-virtual {v1}, LJ4/B;->c()Lz3/w;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    if-eqz v1, :cond_2

    .line 76
    .line 77
    iget-object v1, v1, Lz3/w;->a:Ljava/lang/String;

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_2
    move-object v1, v3

    .line 81
    :goto_1
    if-eqz v0, :cond_3

    .line 82
    .line 83
    const-string v6, "com.apple.android.music.playback.metadata.PERSISTENT_ID"

    .line 84
    .line 85
    invoke-virtual {v0, v6}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 86
    .line 87
    .line 88
    move-result-wide v6

    .line 89
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    goto :goto_3

    .line 94
    :cond_3
    move-object v6, v3

    .line 95
    goto :goto_3

    .line 96
    :cond_4
    iget-object v1, p1, Lz3/y;->o:Ljava/lang/Integer;

    .line 97
    .line 98
    if-eqz v1, :cond_5

    .line 99
    .line 100
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    goto :goto_2

    .line 105
    :cond_5
    move v1, v4

    .line 106
    :goto_2
    iput v1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->trackNum:I

    .line 107
    .line 108
    if-eqz v0, :cond_6

    .line 109
    .line 110
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 111
    .line 112
    .line 113
    :cond_6
    iget v1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->numTracksToPlay:I

    .line 114
    .line 115
    iget v6, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->trackNum:I

    .line 116
    .line 117
    if-ltz v1, :cond_7

    .line 118
    .line 119
    if-lez v6, :cond_7

    .line 120
    .line 121
    iget-object v1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->playerQueueUpdateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 122
    .line 123
    new-instance v7, Lkotlin/Pair;

    .line 124
    .line 125
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 126
    .line 127
    .line 128
    move-result-object v6

    .line 129
    iget v8, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->numTracksToPlay:I

    .line 130
    .line 131
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 132
    .line 133
    .line 134
    move-result-object v8

    .line 135
    invoke-direct {v7, v6, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v1, v7}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    :cond_7
    move-object v1, v3

    .line 142
    move-object v6, v1

    .line 143
    :goto_3
    if-eqz v0, :cond_8

    .line 144
    .line 145
    invoke-virtual {v0, v2, v4}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    goto :goto_4

    .line 150
    :cond_8
    move v0, v4

    .line 151
    :goto_4
    if-eqz v0, :cond_c

    .line 152
    .line 153
    iget-object v0, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 154
    .line 155
    if-eqz v0, :cond_9

    .line 156
    .line 157
    const/4 v2, 0x3

    .line 158
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    if-ne v2, v0, :cond_9

    .line 163
    .line 164
    move v0, v5

    .line 165
    goto :goto_5

    .line 166
    :cond_9
    move v0, v4

    .line 167
    :goto_5
    if-nez v0, :cond_b

    .line 168
    .line 169
    iget-object v0, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 170
    .line 171
    if-eqz v0, :cond_a

    .line 172
    .line 173
    const/4 v2, 0x4

    .line 174
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    if-ne v2, v0, :cond_a

    .line 179
    .line 180
    move v0, v5

    .line 181
    goto :goto_6

    .line 182
    :cond_a
    move v0, v4

    .line 183
    :goto_6
    if-eqz v0, :cond_c

    .line 184
    .line 185
    :cond_b
    iget-object p0, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->this$0:Lcom/apple/android/music/playback/SleepTimer;

    .line 186
    .line 187
    invoke-virtual {p0}, Lcom/apple/android/music/playback/SleepTimer;->stopPlayback()V

    .line 188
    .line 189
    .line 190
    return-void

    .line 191
    :cond_c
    iget-object v0, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 192
    .line 193
    if-eqz v0, :cond_d

    .line 194
    .line 195
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    if-ne v0, v5, :cond_d

    .line 200
    .line 201
    move v0, v5

    .line 202
    goto :goto_7

    .line 203
    :cond_d
    move v0, v4

    .line 204
    :goto_7
    if-eqz v0, :cond_16

    .line 205
    .line 206
    iget-boolean p1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->isLastTrackPlaying:Z

    .line 207
    .line 208
    if-eqz p1, :cond_15

    .line 209
    .line 210
    if-eqz v1, :cond_f

    .line 211
    .line 212
    iget-object p1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 213
    .line 214
    if-eqz p1, :cond_e

    .line 215
    .line 216
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    goto :goto_8

    .line 221
    :cond_e
    move-object p1, v3

    .line 222
    :goto_8
    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result p1

    .line 226
    if-nez p1, :cond_11

    .line 227
    .line 228
    :cond_f
    if-eqz v6, :cond_12

    .line 229
    .line 230
    const-wide/16 v0, 0x0

    .line 231
    .line 232
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 233
    .line 234
    .line 235
    move-result-object p1

    .line 236
    invoke-virtual {v6, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result p1

    .line 240
    if-nez p1, :cond_12

    .line 241
    .line 242
    iget-object p1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 243
    .line 244
    if-eqz p1, :cond_10

    .line 245
    .line 246
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 247
    .line 248
    .line 249
    move-result-object v3

    .line 250
    :cond_10
    invoke-virtual {v6, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result p1

    .line 254
    if-eqz p1, :cond_12

    .line 255
    .line 256
    :cond_11
    move v4, v5

    .line 257
    :cond_12
    if-eqz v4, :cond_14

    .line 258
    .line 259
    iget p1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->repeatMode:I

    .line 260
    .line 261
    const/4 v0, 0x2

    .line 262
    if-eq p1, v0, :cond_13

    .line 263
    .line 264
    if-ne p1, v5, :cond_19

    .line 265
    .line 266
    :cond_13
    iget-object p0, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->this$0:Lcom/apple/android/music/playback/SleepTimer;

    .line 267
    .line 268
    invoke-virtual {p0}, Lcom/apple/android/music/playback/SleepTimer;->stopPlayback()V

    .line 269
    .line 270
    .line 271
    return-void

    .line 272
    :cond_14
    iget-object p0, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->this$0:Lcom/apple/android/music/playback/SleepTimer;

    .line 273
    .line 274
    invoke-virtual {p0}, Lcom/apple/android/music/playback/SleepTimer;->stopPlayback()V

    .line 275
    .line 276
    .line 277
    return-void

    .line 278
    :cond_15
    iput-boolean v5, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->isLastTrackPlaying:Z

    .line 279
    .line 280
    return-void

    .line 281
    :cond_16
    iget v0, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->trackNum:I

    .line 282
    .line 283
    if-ne v0, v5, :cond_18

    .line 284
    .line 285
    iget-boolean p1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->isLastTrackPlaying:Z

    .line 286
    .line 287
    if-eqz p1, :cond_17

    .line 288
    .line 289
    iput-boolean v4, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->isLastTrackPlaying:Z

    .line 290
    .line 291
    iget-object p0, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->this$0:Lcom/apple/android/music/playback/SleepTimer;

    .line 292
    .line 293
    invoke-virtual {p0}, Lcom/apple/android/music/playback/SleepTimer;->stopPlayback()V

    .line 294
    .line 295
    .line 296
    return-void

    .line 297
    :cond_17
    iput-boolean v5, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->isLastTrackPlaying:Z

    .line 298
    .line 299
    return-void

    .line 300
    :cond_18
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->isContainerDifferent(Lz3/y;)Z

    .line 301
    .line 302
    .line 303
    move-result v0

    .line 304
    if-eqz v0, :cond_19

    .line 305
    .line 306
    sget-object v0, Lcom/apple/android/music/player/P;->a:Lcom/apple/android/music/player/P;

    .line 307
    .line 308
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 309
    .line 310
    .line 311
    invoke-static {p1}, Lcom/apple/android/music/player/P;->a(Lz3/y;)Lcom/apple/android/music/model/BaseContentItem;

    .line 312
    .line 313
    .line 314
    move-result-object p1

    .line 315
    :try_start_0
    invoke-static {p1}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 316
    .line 317
    .line 318
    move-result-object v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 319
    :catch_0
    if-eqz v3, :cond_19

    .line 320
    .line 321
    iput-object v3, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 322
    .line 323
    :cond_19
    return-void
.end method

.method public bridge synthetic onMetadata(Lz3/z;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onPlayWhenReadyChanged(ZI)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onPlaybackParametersChanged(Lz3/E;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onPlaybackStateChanged(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->isLastTrackPlaying:Z

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->this$0:Lcom/apple/android/music/playback/SleepTimer;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/playback/SleepTimer;->cleanup()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public bridge synthetic onPlaybackSuppressionReasonChanged(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onPlayerError(Lz3/D;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onPlayerErrorChanged(Lz3/D;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onPlayerStateChanged(ZI)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-void
.end method

.method public bridge synthetic onPlaylistMetadataChanged(Lz3/y;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onPositionDiscontinuity(I)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-void
.end method

.method public bridge synthetic onPositionDiscontinuity(Lz3/F$d;Lz3/F$d;I)V
    .locals 0

    .line 2
    return-void
.end method

.method public bridge synthetic onRenderedFirstFrame()V
    .locals 0

    .line 1
    return-void
.end method

.method public onRepeatModeChanged(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->repeatMode:I

    .line 2
    .line 3
    return-void
.end method

.method public bridge synthetic onSeekBackIncrementChanged(J)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onSeekForwardIncrementChanged(J)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onShuffleModeEnabledChanged(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onSkipSilenceEnabledChanged(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onSurfaceSizeChanged(II)V
    .locals 0

    .line 1
    return-void
.end method

.method public onTimelineChanged(Lz3/M;I)V
    .locals 1

    .line 1
    const-string p2, "timeline"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->this$0:Lcom/apple/android/music/playback/SleepTimer;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/playback/SleepTimer;->getMediaBrowser()LJ4/x;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_2

    .line 13
    .line 14
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->populateNumTracksInAutoPlay(LJ4/x;)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    iput p1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->numTracksInAutoPlay:I

    .line 19
    .line 20
    iget-object p1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 21
    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    const/4 p2, 0x1

    .line 25
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-ne p2, p1, :cond_0

    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 33
    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    const/16 p2, 0x1b

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-ne p2, p1, :cond_1

    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    iget p1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->numTracksToPlay:I

    .line 46
    .line 47
    if-ltz p1, :cond_2

    .line 48
    .line 49
    iget-object p1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->playerQueueUpdateLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 50
    .line 51
    new-instance p2, Lkotlin/Pair;

    .line 52
    .line 53
    iget v0, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->trackNum:I

    .line 54
    .line 55
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iget p0, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->numTracksToPlay:I

    .line 60
    .line 61
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-direct {p2, v0, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    :cond_2
    return-void
.end method

.method public bridge synthetic onTrackSelectionParametersChanged(Lz3/P;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onTracksChanged(Lz3/Q;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onVideoSizeChanged(Lz3/W;)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onVolumeChanged(F)V
    .locals 0

    .line 1
    return-void
.end method

.method public final setEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method

.method public final setNumTracksInAutoPlay(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->numTracksInAutoPlay:I

    .line 2
    .line 3
    return-void
.end method

.method public final setNumTracksToPlay(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->numTracksToPlay:I

    .line 2
    .line 3
    return-void
.end method
