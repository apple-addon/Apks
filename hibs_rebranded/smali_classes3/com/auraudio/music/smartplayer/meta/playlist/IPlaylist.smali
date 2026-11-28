.class public interface abstract Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSortListener;,
        Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;,
        Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlaylistAbstractListener;,
        Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;,
        Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;,
        Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$SizeChangeCallBack;
    }
.end annotation


# static fields
.field public static final ALL_ITEMS_URI:Landroid/net/Uri;

.field public static final BASE_URI:Landroid/net/Uri;

.field public static final FLAG_CUE:I = 0x1

.field public static final FLAG_ISO:I = 0x10

.field public static final FLAG_M3U:I = 0x100

.field public static final FLAG_MASK:I = 0x1111


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "content://hibymusic/playlist"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->BASE_URI:Landroid/net/Uri;

    .line 8
    .line 9
    const-string v1, "items"

    .line 10
    .line 11
    invoke-static {v0, v1}, Landroid/net/Uri;->withAppendedPath(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->ALL_ITEMS_URI:Landroid/net/Uri;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public abstract add(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation
.end method

.method public abstract add(Ljava/util/List;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation
.end method

.method public abstract addAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
.end method

.method public abstract addAudioInfoList(Ljava/util/List;)I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)I"
        }
    .end annotation
.end method

.method public abstract autoSort(Z)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation
.end method

.method public abstract clear()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation
.end method

.method public abstract clearPlayedState()V
.end method

.method public abstract delete()V
.end method

.method public abstract destroy()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation
.end method

.method public abstract forceSort()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation
.end method

.method public abstract get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation
.end method

.method public abstract getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
.end method

.method public abstract getAudioListByOriginalIndex(I)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation
.end method

.method public abstract getCurrentPositionOrigIndex()I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation
.end method

.method public abstract getItemInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;
.end method

.method public abstract getPlayedAudioCount()I
.end method

.method public abstract getPosition()I
.end method

.method public abstract getPositionOrigIndex(I)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation
.end method

.method public abstract getPreparingPosition()I
.end method

.method public abstract getRealSize()I
.end method

.method public abstract index(Lcom/auraudio/music/smartplayer/meta/AudioItem;)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation
.end method

.method public abstract indexOf(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I
.end method

.method public abstract initIfNeeded()V
.end method

.method public abstract insert(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
.end method

.method public abstract insertAll(Ljava/util/List;I)I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;I)I"
        }
    .end annotation
.end method

.method public abstract insertOrMove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
.end method

.method public abstract insertOrMoveAll(Ljava/util/List;I)I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;I)I"
        }
    .end annotation
.end method

.method public abstract insertOrUpdateCount(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
.end method

.method public abstract isAllAudioBeenPlayed()Z
.end method

.method public abstract isPreparing()Z
.end method

.method public abstract items()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation
.end method

.method public abstract iterator()Ljava/util/Iterator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation
.end method

.method public abstract move(II)Z
.end method

.method public abstract name()Ljava/lang/String;
.end method

.method public abstract originalIndex2RealIndex(I)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation
.end method

.method public abstract pauseGetItems()V
.end method

.method public abstract playIndex(I)Z
.end method

.method public abstract playIndex(IILjava/lang/String;)Z
.end method

.method public abstract playIndex(IILjava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
.end method

.method public abstract playIndex(ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
.end method

.method public abstract playNext(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation
.end method

.method public abstract playPrevious(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation
.end method

.method public abstract playRealIndex(I)Z
.end method

.method public abstract playRealIndex(II)Z
.end method

.method public abstract playRealIndex(IILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
.end method

.method public abstract playRealIndex(ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
.end method

.method public abstract query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;
.end method

.method public abstract remove([I)I
.end method

.method public abstract remove(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;
.end method

.method public abstract remove(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation
.end method

.method public abstract remove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
.end method

.method public abstract remove(Ljava/util/List;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation
.end method

.method public abstract rename(Ljava/lang/String;)Z
.end method

.method public abstract resumeGetItems()V
.end method

.method public abstract save()Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation
.end method

.method public abstract saveAsync(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation
.end method

.method public abstract setName(Ljava/lang/String;)V
.end method

.method public abstract setPosition(I)V
.end method

.method public abstract setRealSize(I)V
.end method

.method public abstract setSizeChangeCallBack(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$SizeChangeCallBack;)V
.end method

.method public abstract setSorter(Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;)V
.end method

.method public abstract setStorePolicy(Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;)V
.end method

.method public abstract size()I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation
.end method

.method public abstract sortAsync(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSortListener;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation
.end method
