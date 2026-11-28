.class public Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/online/onlinesource/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean;
    }
.end annotation


# instance fields
.field private query:Ljava/lang/String;

.field private tracks:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean;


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
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean;->getTracks()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean;->getItems()Ljava/util/List;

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

.method public getQuery()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean;->query:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSize()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean;->getTracks()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean;->getItems()Ljava/util/List;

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
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean;->getTracks()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean;->getTotal()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public getTracks()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean;->tracks:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public setQuery(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean;->query:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTracks(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean;->tracks:Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzTrackListBean$TracksBean;

    .line 2
    .line 3
    return-void
.end method
