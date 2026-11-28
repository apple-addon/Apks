.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$d;
.super Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public final synthetic b:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$d;->b:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$d;->a:Landroid/content/Context;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onAudioStarted(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$d;->a:Landroid/content/Context;

    .line 2
    .line 3
    check-cast p1, Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$d$b;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$d$b;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$d;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onError(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;->onError(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onMetaAvailable(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$d;->a:Landroid/content/Context;

    .line 2
    .line 3
    check-cast p1, Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$d$a;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$d$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$d;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onPause()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$d;->a:Landroid/content/Context;

    .line 2
    .line 3
    check-cast v0, Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$d$c;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$d$c;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$d;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$d;->a:Landroid/content/Context;

    .line 2
    .line 3
    check-cast v0, Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$d$e;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$d$e;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$d;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onStop()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$d;->a:Landroid/content/Context;

    .line 2
    .line 3
    check-cast v0, Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$d$d;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$d$d;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForDownloadedArtistActivity$d;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
