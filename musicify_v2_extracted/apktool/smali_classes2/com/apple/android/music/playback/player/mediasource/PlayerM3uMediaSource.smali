.class public Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;
.super Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/upstream/Loader$Callback;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;",
        "Lcom/google/android/exoplayer2/upstream/Loader$Callback<",
        "Lcom/google/android/exoplayer2/upstream/ParsingLoadable<",
        "Lcom/apple/android/music/playback/player/mediasource/IPlaylist;",
        ">;>;"
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "PlayerM3uMediaSource"


# instance fields
.field private final dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

.field private final eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

.field private final flavor:Ljava/lang/String;

.field private final m3uManifestLoadable:Lcom/google/android/exoplayer2/upstream/Loader;

.field private m3uStreamUri:Landroid/net/Uri;

.field private final manifestUri:Landroid/net/Uri;

.field private mediaTransferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

.field private nextStreamUrlIndexToTry:I

.field private playlist:Lcom/apple/android/music/playback/player/mediasource/IPlaylist;


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/net/Uri;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;Ljava/lang/String;Lcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;-><init>(Ljava/lang/String;Landroid/net/Uri;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;Ljava/lang/String;Lcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->m3uStreamUri:Landroid/net/Uri;

    .line 6
    .line 7
    iput-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->manifestUri:Landroid/net/Uri;

    .line 8
    .line 9
    iput-object p3, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

    .line 10
    .line 11
    iput-object p4, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->flavor:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p5, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 14
    .line 15
    new-instance p1, Lcom/google/android/exoplayer2/upstream/Loader;

    .line 16
    .line 17
    const-string p2, "M3uPlaylistTracker:MasterPlaylist"

    .line 18
    .line 19
    invoke-direct {p1, p2}, Lcom/google/android/exoplayer2/upstream/Loader;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->m3uManifestLoadable:Lcom/google/android/exoplayer2/upstream/Loader;

    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    iput p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->nextStreamUrlIndexToTry:I

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public createPeriod(Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;Lcom/google/android/exoplayer2/upstream/Allocator;J)Lcom/google/android/exoplayer2/source/MediaPeriod;
    .locals 7

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaPeriod;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->url:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v3, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->flavor:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->createPeriodUpstream(Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;Lcom/google/android/exoplayer2/upstream/Allocator;J)Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    iget-object v5, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 12
    .line 13
    move-object v6, p0

    .line 14
    move-object v2, p1

    .line 15
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaPeriod;-><init>(Ljava/lang/String;Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;Ljava/lang/String;Lcom/google/android/exoplayer2/source/MediaPeriod;Lcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/apple/android/music/playback/player/mediasource/MediaPeriodPrepareListener;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public createUpstreamSourceInternal(Landroid/net/Uri;Lcom/google/android/exoplayer2/upstream/TransferListener;)V
    .locals 3

    .line 1
    iput-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->mediaTransferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->m3uStreamUri:Landroid/net/Uri;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    new-instance p1, Lcom/apple/android/music/playback/player/mediasource/M3uPlaylistParser;

    .line 8
    .line 9
    invoke-direct {p1}, Lcom/apple/android/music/playback/player/mediasource/M3uPlaylistParser;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance p2, Lcom/google/android/exoplayer2/upstream/ParsingLoadable;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->createDataSource()Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->manifestUri:Landroid/net/Uri;

    .line 21
    .line 22
    const/4 v2, 0x4

    .line 23
    invoke-direct {p2, v0, v1, v2, p1}, Lcom/google/android/exoplayer2/upstream/ParsingLoadable;-><init>(Lcom/google/android/exoplayer2/upstream/DataSource;Landroid/net/Uri;ILcom/google/android/exoplayer2/upstream/ParsingLoadable$Parser;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->m3uManifestLoadable:Lcom/google/android/exoplayer2/upstream/Loader;

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    invoke-virtual {p1, p2, p0, v0}, Lcom/google/android/exoplayer2/upstream/Loader;->startLoading(Lcom/google/android/exoplayer2/upstream/Loader$Loadable;Lcom/google/android/exoplayer2/upstream/Loader$Callback;I)J

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->createUpstreamSourceInternal(Landroid/net/Uri;Lcom/google/android/exoplayer2/upstream/TransferListener;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public maybeThrowSourceInfoRefreshError()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->m3uManifestLoadable:Lcom/google/android/exoplayer2/upstream/Loader;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/exoplayer2/upstream/Loader;->maybeThrowError()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->maybeThrowSourceInfoRefreshError()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public bridge synthetic onLoadCanceled(Lcom/google/android/exoplayer2/upstream/Loader$Loadable;JJZ)V
    .locals 0

    .line 2
    check-cast p1, Lcom/google/android/exoplayer2/upstream/ParsingLoadable;

    invoke-virtual/range {p0 .. p6}, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->onLoadCanceled(Lcom/google/android/exoplayer2/upstream/ParsingLoadable;JJZ)V

    return-void
.end method

.method public onLoadCanceled(Lcom/google/android/exoplayer2/upstream/ParsingLoadable;JJZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onLoadCompleted(Lcom/google/android/exoplayer2/upstream/Loader$Loadable;JJ)V
    .locals 0

    .line 1
    check-cast p1, Lcom/google/android/exoplayer2/upstream/ParsingLoadable;

    invoke-virtual/range {p0 .. p5}, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->onLoadCompleted(Lcom/google/android/exoplayer2/upstream/ParsingLoadable;JJ)V

    return-void
.end method

.method public onLoadCompleted(Lcom/google/android/exoplayer2/upstream/ParsingLoadable;JJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/exoplayer2/upstream/ParsingLoadable<",
            "Lcom/apple/android/music/playback/player/mediasource/IPlaylist;",
            ">;JJ)V"
        }
    .end annotation

    .line 2
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/upstream/ParsingLoadable;->getResult()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/android/music/playback/player/mediasource/IPlaylist;

    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->playlist:Lcom/apple/android/music/playback/player/mediasource/IPlaylist;

    const/4 p2, 0x0

    .line 3
    invoke-interface {p1, p2}, Lcom/apple/android/music/playback/player/mediasource/IPlaylist;->getStreamUrl(I)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_0

    return-void

    .line 4
    :cond_0
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->m3uStreamUri:Landroid/net/Uri;

    .line 5
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 6
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->m3uStreamUri:Landroid/net/Uri;

    iget-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->mediaTransferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->createUpstreamSourceInternal(Landroid/net/Uri;Lcom/google/android/exoplayer2/upstream/TransferListener;)V

    return-void
.end method

.method public bridge synthetic onLoadError(Lcom/google/android/exoplayer2/upstream/Loader$Loadable;JJLjava/io/IOException;I)Lcom/google/android/exoplayer2/upstream/Loader$LoadErrorAction;
    .locals 0

    .line 1
    check-cast p1, Lcom/google/android/exoplayer2/upstream/ParsingLoadable;

    invoke-virtual/range {p0 .. p7}, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->onLoadError(Lcom/google/android/exoplayer2/upstream/ParsingLoadable;JJLjava/io/IOException;I)Lcom/google/android/exoplayer2/upstream/Loader$LoadErrorAction;

    move-result-object p0

    return-object p0
.end method

.method public onLoadError(Lcom/google/android/exoplayer2/upstream/ParsingLoadable;JJLjava/io/IOException;I)Lcom/google/android/exoplayer2/upstream/Loader$LoadErrorAction;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/exoplayer2/upstream/ParsingLoadable<",
            "Lcom/apple/android/music/playback/player/mediasource/IPlaylist;",
            ">;JJ",
            "Ljava/io/IOException;",
            "I)",
            "Lcom/google/android/exoplayer2/upstream/Loader$LoadErrorAction;"
        }
    .end annotation

    .line 2
    invoke-virtual {p6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 3
    instance-of p1, p6, Lcom/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException;

    if-eqz p1, :cond_1

    .line 4
    move-object p1, p6

    check-cast p1, Lcom/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException;

    .line 5
    iget-object p2, p1, Lcom/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    if-eqz p2, :cond_1

    iget-object p2, p2, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    if-eqz p2, :cond_1

    .line 6
    iget-object p3, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->m3uStreamUri:Landroid/net/Uri;

    invoke-virtual {p2, p3}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1

    .line 7
    iget-object p1, p1, Lcom/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    iget-object p1, p1, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 8
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 9
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->m3uStreamUri:Landroid/net/Uri;

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 10
    :goto_0
    sget-object p0, Lcom/google/android/exoplayer2/upstream/Loader;->DONT_RETRY:Lcom/google/android/exoplayer2/upstream/Loader$LoadErrorAction;

    return-object p0

    .line 11
    :cond_1
    iget p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->nextStreamUrlIndexToTry:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->nextStreamUrlIndexToTry:I

    .line 12
    iget-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->playlist:Lcom/apple/android/music/playback/player/mediasource/IPlaylist;

    invoke-interface {p2, p1}, Lcom/apple/android/music/playback/player/mediasource/IPlaylist;->getStreamUrl(I)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_2

    const/4 p1, 0x0

    .line 13
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->m3uStreamUri:Landroid/net/Uri;

    goto :goto_1

    .line 14
    :cond_2
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->m3uStreamUri:Landroid/net/Uri;

    .line 15
    :goto_1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->m3uStreamUri:Landroid/net/Uri;

    if-nez p1, :cond_3

    const/4 p1, 0x0

    .line 16
    iput p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->nextStreamUrlIndexToTry:I

    .line 17
    invoke-virtual {p6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    goto :goto_2

    .line 18
    :cond_3
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    invoke-virtual {p6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 19
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->m3uStreamUri:Landroid/net/Uri;

    iget-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->mediaTransferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

    invoke-super {p0, p1, p2}, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->createUpstreamSourceInternal(Landroid/net/Uri;Lcom/google/android/exoplayer2/upstream/TransferListener;)V

    .line 20
    :goto_2
    sget-object p0, Lcom/google/android/exoplayer2/upstream/Loader;->DONT_RETRY:Lcom/google/android/exoplayer2/upstream/Loader$LoadErrorAction;

    return-object p0
.end method

.method public releasePeriod(Lcom/google/android/exoplayer2/source/MediaPeriod;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaPeriod;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaPeriod;->release()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public releaseSource(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->releaseSource(Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerM3uMediaSource;->m3uManifestLoadable:Lcom/google/android/exoplayer2/upstream/Loader;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/upstream/Loader;->release()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
