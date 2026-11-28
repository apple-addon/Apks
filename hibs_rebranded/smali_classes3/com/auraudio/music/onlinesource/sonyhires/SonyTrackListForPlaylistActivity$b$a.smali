.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestTrackListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$b;->onGlobalLayout()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$b$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFail(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$b$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$b;

    .line 11
    .line 12
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 13
    .line 14
    const-string v1, "result"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catch_0
    move-exception p1

    .line 25
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$b$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$b;

    .line 29
    .line 30
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 31
    .line 32
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->N3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public onLoad()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$b$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$b;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->M3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$b$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$b;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->N3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$b$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$b;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 11
    .line 12
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistBean;

    .line 13
    .line 14
    invoke-static {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->P3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistBean;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistBean;

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$b$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$b;

    .line 18
    .line 19
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 20
    .line 21
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->O3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistBean;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;->Q3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistBean;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
