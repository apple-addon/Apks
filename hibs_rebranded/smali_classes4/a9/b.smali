.class public La9/b;
.super La9/a;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public h:Ljava/lang/String;

.field public transient i:I

.field public transient j:Z

.field public k:Z

.field public l:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LZ8/a;",
            ">;"
        }
    .end annotation
.end field

.field public transient m:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "LZ8/a;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public n:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 13
    invoke-direct {p0}, La9/a;-><init>()V

    const/4 v0, 0x0

    .line 14
    iput v0, p0, La9/b;->i:I

    .line 15
    iput-boolean v0, p0, La9/b;->j:Z

    .line 16
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, La9/b;->m:Ljava/util/HashMap;

    .line 17
    iput-boolean v0, p0, La9/b;->n:Z

    .line 18
    iput-object p1, p0, La9/b;->h:Ljava/lang/String;

    .line 19
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, La9/b;->l:Ljava/util/List;

    const/4 p1, 0x1

    .line 20
    iput-boolean p1, p0, La9/b;->k:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;ZZZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "LZ8/a;",
            ">;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;",
            "ZZZ)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p3, v0}, La9/a;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;Z)V

    .line 3
    iput v0, p0, La9/b;->i:I

    .line 4
    iput-boolean v0, p0, La9/b;->j:Z

    .line 5
    new-instance p3, Ljava/util/HashMap;

    invoke-direct {p3}, Ljava/util/HashMap;-><init>()V

    iput-object p3, p0, La9/b;->m:Ljava/util/HashMap;

    .line 6
    iput-boolean v0, p0, La9/b;->n:Z

    .line 7
    iput-object p1, p0, La9/b;->h:Ljava/lang/String;

    .line 8
    iput-object p2, p0, La9/b;->l:Ljava/util/List;

    .line 9
    iput-boolean v0, p0, La9/b;->k:Z

    .line 10
    invoke-virtual {p0, p6}, La9/b;->p(Z)V

    if-eqz p4, :cond_1

    if-eqz p5, :cond_0

    const/4 p1, 0x0

    .line 11
    invoke-virtual {p0, p1}, La9/a;->sortAsync(La9/c$d;)V

    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0}, La9/a;->forceSort()V

    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method public a(LZ8/a;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, La9/a;->d:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_DESTROYED:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 4
    .line 5
    if-eq v0, v1, :cond_2

    .line 6
    .line 7
    invoke-virtual {p0}, La9/b;->n()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, La9/b;->l:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-virtual {p0}, La9/b;->o()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-virtual {p0, v0}, La9/a;->saveAsync(La9/c$c;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, La9/a;->i()V

    .line 29
    .line 30
    .line 31
    :cond_1
    return p1

    .line 32
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 33
    .line 34
    const-string v0, "Playlist already destroyed."

    .line 35
    .line 36
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p1
.end method

.method public add(Ljava/util/List;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LZ8/a;",
            ">;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, La9/a;->d:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_DESTROYED:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 4
    .line 5
    if-eq v0, v1, :cond_2

    .line 6
    .line 7
    invoke-virtual {p0}, La9/b;->n()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, La9/b;->l:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-virtual {p0}, La9/b;->o()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-virtual {p0, v0}, La9/a;->saveAsync(La9/c$c;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, La9/a;->i()V

    .line 29
    .line 30
    .line 31
    :cond_1
    return p1

    .line 32
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 33
    .line 34
    const-string v0, "Playlist already destroyed."

    .line 35
    .line 36
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p1
.end method

.method public b(LZ8/a;)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, La9/a;->d:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_DESTROYED:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, La9/b;->l:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string v0, "Playlist already destroyed."

    .line 17
    .line 18
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p1
.end method

.method public c(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, La9/b;->n:Z

    .line 2
    .line 3
    return-void
.end method

.method public clear()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, La9/a;->d:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_DESTROYED:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    iget-boolean v0, p0, La9/b;->k:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, La9/b;->l:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, La9/b;->o()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-virtual {p0, v0}, La9/a;->saveAsync(La9/c$c;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    invoke-virtual {p0}, La9/a;->i()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 31
    .line 32
    const-string v1, "Playlist already destroyed."

    .line 33
    .line 34
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw v0
.end method

.method public clearPlayedState()V
    .locals 1

    .line 1
    iget-object v0, p0, La9/b;->m:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, La9/b;->n:Z

    .line 2
    .line 3
    return v0
.end method

.method public destroy()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    invoke-super {p0}, La9/a;->destroy()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, La9/b;->k:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, La9/b;->l:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public e(LZ8/a;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, La9/a;->d:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_DESTROYED:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 4
    .line 5
    if-eq v0, v1, :cond_5

    .line 6
    .line 7
    invoke-virtual {p0}, La9/b;->n()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, La9/b;->l:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {p0}, La9/b;->name()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    invoke-virtual {p0, p1}, La9/b;->b(LZ8/a;)I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    iget v1, p0, La9/b;->i:I

    .line 45
    .line 46
    if-gt p1, v1, :cond_0

    .line 47
    .line 48
    add-int/lit8 v2, v1, -0x1

    .line 49
    .line 50
    iput v2, p0, La9/b;->i:I

    .line 51
    .line 52
    :cond_0
    iget v2, p0, La9/b;->i:I

    .line 53
    .line 54
    if-gez v2, :cond_1

    .line 55
    .line 56
    const/4 v2, 0x0

    .line 57
    iput v2, p0, La9/b;->i:I

    .line 58
    .line 59
    :cond_1
    if-ne p1, v1, :cond_2

    .line 60
    .line 61
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    .line 66
    .line 67
    .line 68
    :cond_2
    invoke-virtual {p0}, La9/b;->o()Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-eqz p1, :cond_3

    .line 73
    .line 74
    const/4 p1, 0x0

    .line 75
    invoke-virtual {p0, p1}, La9/a;->saveAsync(La9/c$c;)V

    .line 76
    .line 77
    .line 78
    :cond_3
    if-eqz v0, :cond_4

    .line 79
    .line 80
    invoke-virtual {p0}, La9/a;->i()V

    .line 81
    .line 82
    .line 83
    :cond_4
    return v0

    .line 84
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 85
    .line 86
    const-string v0, "Playlist already destroyed."

    .line 87
    .line 88
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    throw p1
.end method

.method public get(I)LZ8/a;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    if-ltz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, La9/b;->l:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lt p1, v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, La9/b;->l:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, LZ8/a;

    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 22
    return-object p1
.end method

.method public getAudioListByOriginalIndex(I)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "LZ8/a;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, La9/b;->get(I)LZ8/a;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public getCurrentPositionOrigIndex()I
    .locals 1

    .line 1
    iget v0, p0, La9/b;->i:I

    .line 2
    .line 3
    return v0
.end method

.method public getItemInfo(I)La9/c$e;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public getPosition()I
    .locals 1

    .line 1
    iget v0, p0, La9/b;->i:I

    .line 2
    .line 3
    return v0
.end method

.method public getPositionOrigIndex(I)I
    .locals 1

    .line 1
    if-ltz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, La9/b;->l:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lt p1, v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return p1

    .line 13
    :cond_1
    :goto_0
    const/4 p1, -0x1

    .line 14
    return p1
.end method

.method public initIfNeeded()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, La9/b;->j:Z

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, La9/b;->i:I

    .line 6
    .line 7
    iget-object v0, p0, La9/b;->m:Ljava/util/HashMap;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, La9/b;->m:Ljava/util/HashMap;

    .line 17
    .line 18
    :cond_0
    invoke-super {p0}, La9/a;->initIfNeeded()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public isAllAudioBeenPlayed()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, La9/b;->l:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/PlayMode;->ORDER:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    if-ne v0, v2, :cond_0

    .line 19
    .line 20
    iget v0, p0, La9/b;->i:I

    .line 21
    .line 22
    add-int/lit8 v2, v1, -0x1

    .line 23
    .line 24
    if-ne v0, v2, :cond_0

    .line 25
    .line 26
    return v3

    .line 27
    :cond_0
    iget-object v0, p0, La9/b;->m:Ljava/util/HashMap;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-ne v0, v1, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v3, 0x0

    .line 37
    :goto_0
    return v3
.end method

.method public items()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LZ8/a;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, La9/b;->l:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "LZ8/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, La9/b;->l:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final declared-synchronized n()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, La9/b;->k:Z

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, La9/b;->l:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, La9/b;->l:Ljava/util/List;

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    iput-boolean v0, p0, La9/b;->k:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    :goto_0
    monitor-exit p0

    .line 25
    return-void

    .line 26
    :goto_1
    monitor-exit p0

    .line 27
    throw v0
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, La9/b;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public o()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, La9/b;->j:Z

    .line 2
    .line 3
    return v0
.end method

.method public originalIndex2RealIndex(I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    if-ltz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, La9/b;->l:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lt p1, v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return p1

    .line 13
    :cond_1
    :goto_0
    const/4 p1, -0x1

    .line 14
    return p1
.end method

.method public p(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, La9/b;->j:Z

    .line 2
    .line 3
    return-void
.end method

.method public playIndex(I)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    return p1
.end method

.method public playIndex(II)Z
    .locals 0

    .line 2
    const/4 p1, 0x0

    return p1
.end method

.method public playNext(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public playPrevious(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public playRealIndex(I)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, La9/b;->playIndex(I)Z

    move-result p1

    return p1
.end method

.method public playRealIndex(II)Z
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, La9/b;->playIndex(II)Z

    move-result p1

    return p1
.end method

.method public remove(I)LZ8/a;
    .locals 3

    .line 1
    iget-object v0, p0, La9/a;->d:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_DESTROYED:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    if-eq v0, v1, :cond_5

    .line 2
    invoke-virtual {p0}, La9/b;->n()V

    .line 3
    iget-object v0, p0, La9/b;->l:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LZ8/a;

    .line 4
    iget v1, p0, La9/b;->i:I

    if-gt p1, v1, :cond_0

    add-int/lit8 v2, v1, -0x1

    .line 5
    iput v2, p0, La9/b;->i:I

    .line 6
    :cond_0
    iget v2, p0, La9/b;->i:I

    if-gez v2, :cond_1

    const/4 v2, 0x0

    .line 7
    iput v2, p0, La9/b;->i:I

    :cond_1
    if-ne p1, v1, :cond_2

    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object p1

    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 10
    invoke-virtual {p0}, La9/b;->name()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    .line 12
    :cond_2
    invoke-virtual {p0}, La9/b;->o()Z

    move-result p1

    if-eqz p1, :cond_3

    const/4 p1, 0x0

    .line 13
    invoke-virtual {p0, p1}, La9/a;->saveAsync(La9/c$c;)V

    :cond_3
    if-eqz v0, :cond_4

    .line 14
    invoke-virtual {p0}, La9/a;->i()V

    :cond_4
    return-object v0

    .line 15
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Playlist already destroyed."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public remove(Ljava/util/List;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LZ8/a;",
            ">;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 16
    iget-object v0, p0, La9/a;->d:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_DESTROYED:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    if-eq v0, v1, :cond_2

    .line 17
    invoke-virtual {p0}, La9/b;->n()V

    .line 18
    iget-object v0, p0, La9/b;->l:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    move-result p1

    .line 19
    invoke-virtual {p0}, La9/b;->o()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    .line 20
    invoke-virtual {p0, v0}, La9/a;->saveAsync(La9/c$c;)V

    :cond_0
    if-eqz p1, :cond_1

    .line 21
    invoke-virtual {p0}, La9/a;->i()V

    :cond_1
    return p1

    .line 22
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Playlist already destroyed."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public remove([I)[I
    .locals 1

    .line 23
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "NetworkPlaylist cannot be modified."

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public rename(Ljava/lang/String;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, La9/b;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPosition(I)V
    .locals 0

    .line 1
    iput p1, p0, La9/b;->i:I

    .line 2
    .line 3
    return-void
.end method

.method public size()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, La9/b;->l:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
