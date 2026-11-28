.class public LP6/l2;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP6/l2$c;,
        LP6/l2$d;
    }
.end annotation


# instance fields
.field public a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

.field public c:Lcom/auraudio/music/ui/adapters3/s;

.field public d:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

.field public e:Landroid/content/Context;

.field public f:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

.field public g:LP6/l2$c;

.field public h:LP6/l2$d;

.field public i:Landroid/os/Handler;

.field public j:LR6/a;

.field public k:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;

.field public l:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;

.field public m:I

.field public n:Z

.field public o:I

.field public p:Z

.field public q:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LP6/l2$c;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, p0, v1}, LP6/l2$c;-><init>(LP6/l2;LP6/l2$a;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LP6/l2;->g:LP6/l2$c;

    .line 11
    .line 12
    new-instance v0, Landroid/os/Handler;

    .line 13
    .line 14
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, LP6/l2;->i:Landroid/os/Handler;

    .line 18
    .line 19
    const/4 v0, 0x2

    .line 20
    iput v0, p0, LP6/l2;->m:I

    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    iput-boolean v0, p0, LP6/l2;->n:Z

    .line 24
    .line 25
    iput v0, p0, LP6/l2;->o:I

    .line 26
    .line 27
    iput-boolean v0, p0, LP6/l2;->p:Z

    .line 28
    .line 29
    iput-boolean v0, p0, LP6/l2;->q:Z

    .line 30
    .line 31
    iput-object p1, p0, LP6/l2;->e:Landroid/content/Context;

    .line 32
    .line 33
    return-void
.end method

.method public static synthetic a(LP6/l2;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/l2;->k()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LP6/l2;)Lcom/auraudio/music/ui/adapters3/s;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/l2;->c:Lcom/auraudio/music/ui/adapters3/s;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(LP6/l2;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/l2;->x()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(LP6/l2;II)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LP6/l2;->l(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(LP6/l2;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/l2;->r(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public f(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)LR6/a;
    .locals 1

    .line 1
    new-instance v0, LR6/a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LR6/a;-><init>(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)V

    .line 4
    .line 5
    .line 6
    const p1, 0x7f0a0200

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p1}, LR6/a;->r(I)V

    .line 10
    .line 11
    .line 12
    const p1, 0x7f0a02aa

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p1}, LR6/a;->q(I)V

    .line 16
    .line 17
    .line 18
    iget-boolean p1, p0, LP6/l2;->n:Z

    .line 19
    .line 20
    invoke-virtual {v0, p1}, LR6/a;->v(Z)V

    .line 21
    .line 22
    .line 23
    iget-boolean p1, p0, LP6/l2;->p:Z

    .line 24
    .line 25
    invoke-virtual {v0, p1}, LR6/a;->x(Z)V

    .line 26
    .line 27
    .line 28
    iget p1, p0, LP6/l2;->m:I

    .line 29
    .line 30
    invoke-virtual {v0, p1}, LR6/a;->s(I)V

    .line 31
    .line 32
    .line 33
    iget p1, p0, LP6/l2;->o:I

    .line 34
    .line 35
    invoke-virtual {v0, p1}, LR6/a;->w(I)V

    .line 36
    .line 37
    .line 38
    return-object v0
.end method

.method public final g()I
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz v1, :cond_2

    .line 19
    .line 20
    iget-object v1, p0, LP6/l2;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 21
    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    return v2

    .line 25
    :cond_0
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    return v2

    .line 32
    :cond_1
    iget-object v1, p0, LP6/l2;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->indexOf(Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    return v0

    .line 43
    :cond_2
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    if-eqz v0, :cond_3

    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    :cond_3
    return v2
.end method

.method public h()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    iput-boolean v0, p0, LP6/l2;->n:Z

    .line 25
    .line 26
    iput-boolean v0, p0, LP6/l2;->p:Z

    .line 27
    .line 28
    iput-boolean v0, p0, LP6/l2;->q:Z

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v0, 0x1

    .line 32
    iput-boolean v0, p0, LP6/l2;->n:Z

    .line 33
    .line 34
    iput-boolean v0, p0, LP6/l2;->p:Z

    .line 35
    .line 36
    iput-boolean v0, p0, LP6/l2;->q:Z

    .line 37
    .line 38
    :goto_0
    iget-object v0, p0, LP6/l2;->j:LR6/a;

    .line 39
    .line 40
    iget-boolean v1, p0, LP6/l2;->n:Z

    .line 41
    .line 42
    invoke-virtual {v0, v1}, LR6/a;->v(Z)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, LP6/l2;->j:LR6/a;

    .line 46
    .line 47
    iget-boolean v1, p0, LP6/l2;->p:Z

    .line 48
    .line 49
    invoke-virtual {v0, v1}, LR6/a;->x(Z)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, LP6/l2;->b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 53
    .line 54
    iget-boolean v1, p0, LP6/l2;->q:Z

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setDragEnabled(Z)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public final i()V
    .locals 2

    .line 1
    iget-object v0, p0, LP6/l2;->b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LP6/l2;->f(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)LR6/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, LP6/l2;->j:LR6/a;

    .line 8
    .line 9
    iget-object v1, p0, LP6/l2;->b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setFloatViewManager(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$k;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LP6/l2;->b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 15
    .line 16
    iget-object v1, p0, LP6/l2;->j:LR6/a;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LP6/l2;->b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 22
    .line 23
    iget-boolean v1, p0, LP6/l2;->q:Z

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setDragEnabled(Z)V

    .line 26
    .line 27
    .line 28
    new-instance v0, LP6/l2$a;

    .line 29
    .line 30
    invoke-direct {v0, p0}, LP6/l2$a;-><init>(LP6/l2;)V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, LP6/l2;->l:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;

    .line 34
    .line 35
    new-instance v0, LP6/l2$b;

    .line 36
    .line 37
    invoke-direct {v0, p0}, LP6/l2$b;-><init>(LP6/l2;)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, LP6/l2;->k:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;

    .line 41
    .line 42
    iget-object v0, p0, LP6/l2;->b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 43
    .line 44
    iget-object v1, p0, LP6/l2;->l:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setDropListener(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, LP6/l2;->b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 50
    .line 51
    iget-object v1, p0, LP6/l2;->k:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setRemoveListener(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final j()V
    .locals 2

    .line 1
    new-instance v0, LP6/l2$d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LP6/l2$d;-><init>(LP6/l2;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, LP6/l2;->h:LP6/l2$d;

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, LP6/l2;->h:LP6/l2$d;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->registerStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final synthetic k()V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/l2;->c:Lcom/auraudio/music/ui/adapters3/s;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters3/s;->notifyDataSetChanged()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final l(II)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->move(II)Z

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, LP6/l2;->c:Lcom/auraudio/music/ui/adapters3/s;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters3/s;->notifyDataSetChanged()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public m()V
    .locals 5

    .line 1
    iget-object v0, p0, LP6/l2;->b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, LP6/l2;->g()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, LP6/l2;->b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iget-object v2, p0, LP6/l2;->b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 16
    .line 17
    invoke-virtual {v2}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/4 v3, -0x1

    .line 22
    const/4 v4, 0x2

    .line 23
    if-eq v1, v3, :cond_0

    .line 24
    .line 25
    sub-int/2addr v1, v2

    .line 26
    div-int/lit8 v4, v1, 0x2

    .line 27
    .line 28
    :cond_0
    sub-int/2addr v0, v4

    .line 29
    iget-object v1, p0, LP6/l2;->b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Landroid/widget/AdapterView;->setSelection(I)V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method

.method public n(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/l2;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;->play()V

    .line 10
    .line 11
    .line 12
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->isCloudAudio()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, LP6/l2;->c:Lcom/auraudio/music/ui/adapters3/s;

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters3/s;->g(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public o()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/l2;->w()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LP6/l2;->j()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LP6/l2;->h()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, LP6/l2;->q()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onMetaGetCallback(Ln5/f;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    iget-object p1, p0, LP6/l2;->c:Lcom/auraudio/music/ui/adapters3/s;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters3/s;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public p()V
    .locals 2

    .line 1
    iget-object v0, p0, LP6/l2;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->setIsActive(Z)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, LP6/l2;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 10
    .line 11
    iget-object v1, p0, LP6/l2;->g:LP6/l2$c;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-virtual {p0}, LP6/l2;->v()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, LP6/l2;->u()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final q()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final r(I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->remove(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, LP6/l2;->c:Lcom/auraudio/music/ui/adapters3/s;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters3/s;->notifyDataSetChanged()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, LP6/l2;->d:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 22
    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updataDefCover()V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public s()V
    .locals 4

    .line 1
    iget-object v0, p0, LP6/l2;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->getInstance()Lcom/auraudio/music/tools/AudioOptionTool;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, LP6/l2;->e:Landroid/content/Context;

    .line 16
    .line 17
    iget-object v2, p0, LP6/l2;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 18
    .line 19
    sget-object v3, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;->PLAYLIST:Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/tools/AudioOptionTool;->addSongToList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack$FromEnum;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v0, p0, LP6/l2;->e:Landroid/content/Context;

    .line 26
    .line 27
    const v1, 0x7f1301cb

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :goto_0
    return-void
.end method

.method public setSizeChangedCallback(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/l2;->f:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 2
    .line 3
    return-void
.end method

.method public t(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;Lcom/auraudio/music/ui/adapters3/s;Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/l2;->b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 2
    .line 3
    iput-object p2, p0, LP6/l2;->c:Lcom/auraudio/music/ui/adapters3/s;

    .line 4
    .line 5
    iput-object p3, p0, LP6/l2;->d:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 6
    .line 7
    invoke-virtual {p0}, LP6/l2;->i()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final u()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final v()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LP6/l2;->h:LP6/l2$d;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->unregisterStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, LP6/l2;->h:LP6/l2$d;

    .line 12
    .line 13
    return-void
.end method

.method public final w()V
    .locals 2

    .line 1
    iget-object v0, p0, LP6/l2;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, LP6/l2;->g:LP6/l2$c;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getCurrentPlaylist()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, LP6/l2;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->setIsActive(Z)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, LP6/l2;->c:Lcom/auraudio/music/ui/adapters3/s;

    .line 25
    .line 26
    iget-object v1, p0, LP6/l2;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters3/s;->f(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, LP6/l2;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 32
    .line 33
    iget-object v1, p0, LP6/l2;->g:LP6/l2$c;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final x()V
    .locals 2

    .line 1
    iget-object v0, p0, LP6/l2;->i:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, LP6/k2;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LP6/k2;-><init>(LP6/l2;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method
