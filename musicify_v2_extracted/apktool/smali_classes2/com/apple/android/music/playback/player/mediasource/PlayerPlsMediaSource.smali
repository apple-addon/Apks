.class public Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;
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
.field private static final TAG:Ljava/lang/String; = "PlayerPlsMediaSource"


# instance fields
.field private final dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

.field private final eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

.field private final flavor:Ljava/lang/String;

.field private final manifestUri:Landroid/net/Uri;

.field private mediaTransferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

.field private nextStreamUrlIndexToTry:I

.field private playlist:Lcom/apple/android/music/playback/player/mediasource/IPlaylist;

.field private final plsManifestLoadable:Lcom/google/android/exoplayer2/upstream/Loader;

.field private plsStreamUri:Landroid/net/Uri;


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/net/Uri;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;Ljava/lang/String;Lcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;-><init>(Ljava/lang/String;Landroid/net/Uri;Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;Ljava/lang/String;Lcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/apple/android/music/playback/player/mediasource/MediaSourcePrepareListener;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->manifestUri:Landroid/net/Uri;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->flavor:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p5, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 11
    .line 12
    new-instance p1, Lcom/google/android/exoplayer2/upstream/Loader;

    .line 13
    .line 14
    const-string p2, "PlsPlaylistTracker:MasterPlaylist"

    .line 15
    .line 16
    invoke-direct {p1, p2}, Lcom/google/android/exoplayer2/upstream/Loader;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->plsManifestLoadable:Lcom/google/android/exoplayer2/upstream/Loader;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public createPeriod(Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;Lcom/google/android/exoplayer2/upstream/Allocator;J)Lcom/google/android/exoplayer2/source/MediaPeriod;
    .locals 7

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaPeriod;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->url:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v3, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->flavor:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->createPeriodUpstream(Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;Lcom/google/android/exoplayer2/upstream/Allocator;J)Lcom/google/android/exoplayer2/source/MediaPeriod;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    iget-object v5, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->eventControl:Lcom/apple/android/music/playback/player/PlaybackEventControl;

    .line 12
    .line 13
    move-object v6, p0

    .line 14
    move-object v2, p1

    .line 15
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaPeriod;-><init>(Ljava/lang/String;Lcom/google/android/exoplayer2/source/MediaSource$MediaPeriodId;Ljava/lang/String;Lcom/google/android/exoplayer2/source/MediaPeriod;Lcom/apple/android/music/playback/player/PlaybackEventControl;Lcom/apple/android/music/playback/player/mediasource/MediaPeriodPrepareListener;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public createUpstreamSourceInternal(Landroid/net/Uri;Lcom/google/android/exoplayer2/upstream/TransferListener;)V
    .locals 3

    .line 1
    iput-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->mediaTransferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->plsStreamUri:Landroid/net/Uri;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance p1, Lcom/apple/android/music/playback/player/mediasource/PlsPlaylistParser;

    .line 8
    .line 9
    invoke-direct {p1}, Lcom/apple/android/music/playback/player/mediasource/PlsPlaylistParser;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance p2, Lcom/google/android/exoplayer2/upstream/ParsingLoadable;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->dataSourceFactory:Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/apple/android/music/playback/player/datasource/PlayerDataSourceFactory;->createDataSource()Lcom/google/android/exoplayer2/upstream/DataSource;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->manifestUri:Landroid/net/Uri;

    .line 21
    .line 22
    const/4 v2, 0x4

    .line 23
    invoke-direct {p2, v0, v1, v2, p1}, Lcom/google/android/exoplayer2/upstream/ParsingLoadable;-><init>(Lcom/google/android/exoplayer2/upstream/DataSource;Landroid/net/Uri;ILcom/google/android/exoplayer2/upstream/ParsingLoadable$Parser;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->plsManifestLoadable:Lcom/google/android/exoplayer2/upstream/Loader;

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
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->plsManifestLoadable:Lcom/google/android/exoplayer2/upstream/Loader;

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

    .line 1
    check-cast p1, Lcom/google/android/exoplayer2/upstream/ParsingLoadable;

    invoke-virtual/range {p0 .. p6}, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->onLoadCanceled(Lcom/google/android/exoplayer2/upstream/ParsingLoadable;JJZ)V

    return-void
.end method

.method public onLoadCanceled(Lcom/google/android/exoplayer2/upstream/ParsingLoadable;JJZ)V
    .locals 1

    .line 2
    sget-object p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->TAG:Ljava/lang/String;

    const-string p1, "onLoadCanceled "

    const-string v0, " "

    .line 3
    invoke-static {p2, p3, p1, v0}, LH/a;->g(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    .line 4
    invoke-virtual {p1, p4, p5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1}, Lcom/google/android/exoplayer2/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic onLoadCompleted(Lcom/google/android/exoplayer2/upstream/Loader$Loadable;JJ)V
    .locals 0

    .line 1
    check-cast p1, Lcom/google/android/exoplayer2/upstream/ParsingLoadable;

    invoke-virtual/range {p0 .. p5}, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->onLoadCompleted(Lcom/google/android/exoplayer2/upstream/ParsingLoadable;JJ)V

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

    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->playlist:Lcom/apple/android/music/playback/player/mediasource/IPlaylist;

    const/4 p2, 0x0

    .line 3
    invoke-interface {p1, p2}, Lcom/apple/android/music/playback/player/mediasource/IPlaylist;->getStreamUrl(I)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_0

    .line 4
    sget-object p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->TAG:Ljava/lang/String;

    const-string p1, "No stream in playlist!"

    invoke-static {p0, p1}, Lcom/google/android/exoplayer2/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 5
    :cond_0
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->plsStreamUri:Landroid/net/Uri;

    .line 6
    sget-object p1, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->TAG:Ljava/lang/String;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Trying first stream (@"

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget p3, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->nextStreamUrlIndexToTry:I

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p3, ") "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p3, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->plsStreamUri:Landroid/net/Uri;

    invoke-virtual {p3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, " ... "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Lcom/google/android/exoplayer2/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->plsStreamUri:Landroid/net/Uri;

    iget-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->mediaTransferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

    invoke-super {p0, p1, p2}, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->createUpstreamSourceInternal(Landroid/net/Uri;Lcom/google/android/exoplayer2/upstream/TransferListener;)V

    return-void
.end method

.method public bridge synthetic onLoadError(Lcom/google/android/exoplayer2/upstream/Loader$Loadable;JJLjava/io/IOException;I)Lcom/google/android/exoplayer2/upstream/Loader$LoadErrorAction;
    .locals 0

    .line 1
    check-cast p1, Lcom/google/android/exoplayer2/upstream/ParsingLoadable;

    invoke-virtual/range {p0 .. p7}, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->onLoadError(Lcom/google/android/exoplayer2/upstream/ParsingLoadable;JJLjava/io/IOException;I)Lcom/google/android/exoplayer2/upstream/Loader$LoadErrorAction;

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
    sget-object p1, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->TAG:Ljava/lang/String;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "onLoadError() at index: "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget p3, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->nextStreamUrlIndexToTry:I

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p3, " error: "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Lcom/google/android/exoplayer2/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    instance-of p2, p6, Lcom/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException;

    if-eqz p2, :cond_1

    .line 4
    move-object p2, p6

    check-cast p2, Lcom/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException;

    .line 5
    iget-object p3, p2, Lcom/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    if-eqz p3, :cond_1

    iget-object p3, p3, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    if-eqz p3, :cond_1

    .line 6
    iget-object p4, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->plsStreamUri:Landroid/net/Uri;

    invoke-virtual {p3, p4}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_1

    .line 7
    new-instance p3, Ljava/lang/StringBuilder;

    const-string p4, "Ignore Error. Its is for another uri ("

    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p2, p2, Lcom/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException;->dataSpec:Lcom/google/android/exoplayer2/upstream/DataSpec;

    iget-object p2, p2, Lcom/google/android/exoplayer2/upstream/DataSpec;->uri:Landroid/net/Uri;

    .line 8
    invoke-virtual {p2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, ") and not the currently loading one ("

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->plsStreamUri:Landroid/net/Uri;

    if-nez p0, :cond_0

    const-string p0, "null"

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p0

    :goto_0
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, ")"

    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    .line 10
    invoke-static {p1, p0}, Lcom/google/android/exoplayer2/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    sget-object p0, Lcom/google/android/exoplayer2/upstream/Loader;->DONT_RETRY:Lcom/google/android/exoplayer2/upstream/Loader$LoadErrorAction;

    return-object p0

    .line 12
    :cond_1
    iget p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->nextStreamUrlIndexToTry:I

    add-int/lit8 p2, p2, 0x1

    iput p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->nextStreamUrlIndexToTry:I

    .line 13
    iget-object p3, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->playlist:Lcom/apple/android/music/playback/player/mediasource/IPlaylist;

    const/4 p4, 0x0

    if-eqz p3, :cond_2

    invoke-interface {p3, p2}, Lcom/apple/android/music/playback/player/mediasource/IPlaylist;->getStreamUrl(I)Ljava/lang/String;

    move-result-object p2

    goto :goto_1

    :cond_2
    move-object p2, p4

    :goto_1
    if-nez p2, :cond_3

    .line 14
    iput-object p4, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->plsStreamUri:Landroid/net/Uri;

    goto :goto_2

    .line 15
    :cond_3
    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p2

    iput-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->plsStreamUri:Landroid/net/Uri;

    .line 16
    :goto_2
    iget-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->plsStreamUri:Landroid/net/Uri;

    if-nez p2, :cond_4

    const/4 p2, 0x0

    .line 17
    iput p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->nextStreamUrlIndexToTry:I

    .line 18
    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Exhausted all streams (@"

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->nextStreamUrlIndexToTry:I

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, "), giving up until used taps Play again. "

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p1, p0}, Lcom/google/android/exoplayer2/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_3

    .line 19
    :cond_4
    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Trying next stream (@"

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget p3, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->nextStreamUrlIndexToTry:I

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p3, ") "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p3, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->plsStreamUri:Landroid/net/Uri;

    invoke-virtual {p3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, " ... "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Lcom/google/android/exoplayer2/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    iget-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->plsStreamUri:Landroid/net/Uri;

    iget-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->mediaTransferListener:Lcom/google/android/exoplayer2/upstream/TransferListener;

    invoke-super {p0, p1, p2}, Lcom/apple/android/music/playback/player/mediasource/PlayerUrlStreamMediaSource;->createUpstreamSourceInternal(Landroid/net/Uri;Lcom/google/android/exoplayer2/upstream/TransferListener;)V

    .line 21
    :goto_3
    sget-object p0, Lcom/google/android/exoplayer2/upstream/Loader;->DONT_RETRY:Lcom/google/android/exoplayer2/upstream/Loader$LoadErrorAction;

    return-object p0
.end method

.method public releasePeriod(Lcom/google/android/exoplayer2/source/MediaPeriod;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaPeriod;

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
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/PlayerPlsMediaSource;->plsManifestLoadable:Lcom/google/android/exoplayer2/upstream/Loader;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/upstream/Loader;->release()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
