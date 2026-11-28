.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h;
.super Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "h"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAudioStarted(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity;

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h$b;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h$b;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onError(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h$f;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h$f;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;->onError(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onMetaAvailable(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity;

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h$a;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onPause()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h$c;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h$c;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h$e;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h$e;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onStop()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h$d;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h$d;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedAlbumActivity$h;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
