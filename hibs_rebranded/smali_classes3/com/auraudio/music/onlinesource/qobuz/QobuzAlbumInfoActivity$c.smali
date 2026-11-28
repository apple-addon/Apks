.class public Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf6/f$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->updateInfo()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$c;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onOptionClick(I)V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->getInstance()Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$c;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 6
    .line 7
    iget-object v1, v1, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->L:Lcom/auraudio/music/online/onlinesource/b;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->isUserPlaylist(Lcom/auraudio/music/online/onlinesource/b;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$c;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->H3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    new-instance v2, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$c;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 27
    .line 28
    iget-object v3, v3, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->L:Lcom/auraudio/music/online/onlinesource/b;

    .line 29
    .line 30
    check-cast v3, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;

    .line 31
    .line 32
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;->getId()J

    .line 33
    .line 34
    .line 35
    move-result-wide v3

    .line 36
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v3, ""

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    const/16 v3, 0x9

    .line 49
    .line 50
    invoke-static {v0, v3, v1, p1, v2}, Le6/x;->V(Landroid/content/Context;ILcom/auraudio/music/smartplayer/medialist/MediaList;ILjava/lang/String;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$c;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 55
    .line 56
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->H3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-static {v0, v1, p1}, Le6/x;->X(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 61
    .line 62
    .line 63
    return-void
.end method
