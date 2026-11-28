.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestTrackListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a;->onGlobalLayout()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a;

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
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a;

    .line 11
    .line 12
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->L3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a;

    .line 18
    .line 19
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 20
    .line 21
    const-string v1, "result"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catch_0
    move-exception p1

    .line 32
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void
.end method

.method public onLoad()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->H3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 4
    .line 5
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 6
    .line 7
    invoke-static {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->J3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a;

    .line 11
    .line 12
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->I3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->K3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a;

    .line 22
    .line 23
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 24
    .line 25
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;->L3(Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
