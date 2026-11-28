.class public Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/online/onlinesource/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean;
    }
.end annotation


# instance fields
.field private playlists:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean;

.field private user:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getItem(I)Lcom/auraudio/music/online/onlinesource/a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean;->getPlaylists()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean;->getItems()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lcom/auraudio/music/online/onlinesource/a;

    .line 14
    .line 15
    return-object p1
.end method

.method public getPlaylists()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean;->playlists:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSize()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean;->getPlaylists()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean;->getItems()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public getTotalNumberOfItems()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean;->getPlaylists()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean;->getTotal()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public getUser()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean;->user:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setPlaylists(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean;->playlists:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean;

    .line 2
    .line 3
    return-void
.end method

.method public setUser(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean;->user:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
