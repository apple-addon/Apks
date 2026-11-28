.class public LP6/j2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP6/j2$f;
    }
.end annotation


# instance fields
.field public a:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

.field public b:Landroid/content/Context;

.field public c:LP6/A;

.field public d:Landroid/view/View;

.field public e:Landroid/widget/Button;

.field public f:Landroid/view/View;

.field public g:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

.field public h:Lcom/auraudio/music/ui/adapters3/s;

.field public i:Z

.field public j:LP6/j2$f;

.field public k:LP6/l2;

.field public l:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, LP6/j2;->i:Z

    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, LP6/j2;->j:LP6/j2$f;

    .line 12
    iput-object p1, p0, LP6/j2;->b:Landroid/content/Context;

    .line 13
    invoke-virtual {p0}, LP6/j2;->s()V

    .line 14
    invoke-virtual {p0}, LP6/j2;->r()V

    .line 15
    invoke-virtual {p0, p1}, LP6/j2;->v(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LP6/j2;->i:Z

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, LP6/j2;->j:LP6/j2$f;

    .line 4
    iput-object p2, p0, LP6/j2;->a:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 5
    iput-object p1, p0, LP6/j2;->b:Landroid/content/Context;

    .line 6
    invoke-virtual {p0}, LP6/j2;->s()V

    .line 7
    invoke-virtual {p0}, LP6/j2;->r()V

    .line 8
    invoke-virtual {p0, p1}, LP6/j2;->v(Landroid/content/Context;)V

    return-void
.end method

.method public static synthetic a(LP6/j2;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/j2;->x()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LP6/j2;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/j2;->C()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(LP6/j2;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/j2;->z(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(LP6/j2;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/j2;->A()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(LP6/j2;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/j2;->y()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(LP6/j2;Landroid/view/View;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LP6/j2;->m(Landroid/view/View;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(LP6/j2;)Lcom/auraudio/music/ui/adapters3/s;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/j2;->h:Lcom/auraudio/music/ui/adapters3/s;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic h(LP6/j2;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LP6/j2;->i:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic i(LP6/j2;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, LP6/j2;->i:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic j(LP6/j2;)LP6/l2;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/j2;->k:LP6/l2;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic k(LP6/j2;)Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/j2;->g:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final synthetic A()V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LP6/j2;->d:Landroid/view/View;

    .line 4
    .line 5
    const v3, 0x7f0a094d

    .line 6
    .line 7
    .line 8
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    check-cast v2, Landroid/widget/TextView;

    .line 13
    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    if-nez v3, :cond_1

    .line 26
    .line 27
    const-string v0, ""

    .line 28
    .line 29
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 30
    .line 31
    .line 32
    const/16 v0, 0x8

    .line 33
    .line 34
    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    add-int/2addr v4, v0

    .line 46
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    const/4 v5, 0x2

    .line 59
    new-array v5, v5, [Ljava/lang/Object;

    .line 60
    .line 61
    aput-object v4, v5, v1

    .line 62
    .line 63
    aput-object v3, v5, v0

    .line 64
    .line 65
    const-string v0, "%d/%d"

    .line 66
    .line 67
    invoke-static {v0, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public final B()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LP6/j2;->i:Z

    .line 3
    .line 4
    iget-object v0, p0, LP6/j2;->k:LP6/l2;

    .line 5
    .line 6
    invoke-virtual {v0}, LP6/l2;->p()V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->restoreLastPosition()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LP6/j2;->j:LP6/j2$f;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-interface {v0}, LP6/j2$f;->a()V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final C()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LP6/j2;->i:Z

    .line 3
    .line 4
    iget-object v0, p0, LP6/j2;->k:LP6/l2;

    .line 5
    .line 6
    invoke-virtual {v0}, LP6/l2;->o()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, LP6/j2;->u()V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlaylistName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setWaitPlaySongListPosition(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, LP6/j2;->d:Landroid/view/View;

    .line 28
    .line 29
    const v1, 0x7f0a01cf

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-virtual {p0, v0, v1}, LP6/j2;->m(Landroid/view/View;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public D()V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/j2;->c:LP6/A;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, LP6/j2;->b:Landroid/content/Context;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_3

    .line 13
    .line 14
    invoke-virtual {p0}, LP6/j2;->w()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    iget-boolean v0, p0, LP6/j2;->l:Z

    .line 22
    .line 23
    if-eqz v0, :cond_5

    .line 24
    .line 25
    iget-object v0, p0, LP6/j2;->c:LP6/A;

    .line 26
    .line 27
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, LP6/j2;->s()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, LP6/j2;->r()V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, LP6/j2;->k:LP6/l2;

    .line 37
    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    invoke-virtual {v0}, LP6/l2;->p()V

    .line 41
    .line 42
    .line 43
    :cond_2
    iget-object v0, p0, LP6/j2;->b:Landroid/content/Context;

    .line 44
    .line 45
    invoke-virtual {p0, v0}, LP6/j2;->v(Landroid/content/Context;)V

    .line 46
    .line 47
    .line 48
    const/4 v0, 0x0

    .line 49
    iput-boolean v0, p0, LP6/j2;->l:Z

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_3
    :goto_0
    iget-object v0, p0, LP6/j2;->b:Landroid/content/Context;

    .line 53
    .line 54
    instance-of v0, v0, Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 55
    .line 56
    if-eqz v0, :cond_5

    .line 57
    .line 58
    iget-boolean v0, p0, LP6/j2;->l:Z

    .line 59
    .line 60
    if-nez v0, :cond_5

    .line 61
    .line 62
    iget-object v0, p0, LP6/j2;->c:LP6/A;

    .line 63
    .line 64
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 65
    .line 66
    .line 67
    const v0, 0x7f0d00fa

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v0}, LP6/j2;->t(I)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, LP6/j2;->r()V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, LP6/j2;->k:LP6/l2;

    .line 77
    .line 78
    if-eqz v0, :cond_4

    .line 79
    .line 80
    invoke-virtual {v0}, LP6/l2;->p()V

    .line 81
    .line 82
    .line 83
    :cond_4
    iget-object v0, p0, LP6/j2;->b:Landroid/content/Context;

    .line 84
    .line 85
    invoke-virtual {p0, v0}, LP6/j2;->v(Landroid/content/Context;)V

    .line 86
    .line 87
    .line 88
    const/4 v0, 0x1

    .line 89
    iput-boolean v0, p0, LP6/j2;->l:Z

    .line 90
    .line 91
    :cond_5
    :goto_1
    iget-object v0, p0, LP6/j2;->c:LP6/A;

    .line 92
    .line 93
    invoke-virtual {v0}, LP6/A;->show()V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0}, LP6/j2;->E()V

    .line 97
    .line 98
    .line 99
    return-void
.end method

.method public E()V
    .locals 1

    .line 1
    new-instance v0, LP6/d2;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LP6/d2;-><init>(LP6/j2;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public l(LP6/j2$f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/j2;->j:LP6/j2$f;

    .line 2
    .line 3
    return-void
.end method

.method public final m(Landroid/view/View;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, LP6/j2;->e:Landroid/widget/Button;

    .line 10
    .line 11
    const v3, 0x7f08048c

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v2, v3}, Lcom/auraudio/music/skinloader/a;->W(Landroid/view/View;I)V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, LP6/j2;->b:Landroid/content/Context;

    .line 18
    .line 19
    invoke-static {v1}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_4

    .line 24
    .line 25
    invoke-virtual {p0}, LP6/j2;->w()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    if-eqz p2, :cond_2

    .line 33
    .line 34
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    const/4 v1, 0x7

    .line 39
    if-le p2, v1, :cond_1

    .line 40
    .line 41
    iget-object p2, p0, LP6/j2;->b:Landroid/content/Context;

    .line 42
    .line 43
    const/high16 v1, 0x44070000    # 540.0f

    .line 44
    .line 45
    invoke-static {p2, v1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    iput p2, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    iget-object v1, p0, LP6/j2;->b:Landroid/content/Context;

    .line 53
    .line 54
    const/high16 v2, 0x42700000    # 60.0f

    .line 55
    .line 56
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    mul-int v1, v1, p2

    .line 61
    .line 62
    iget-object p2, p0, LP6/j2;->b:Landroid/content/Context;

    .line 63
    .line 64
    const/high16 v2, 0x42d00000    # 104.0f

    .line 65
    .line 66
    invoke-static {p2, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    add-int/2addr v1, p2

    .line 71
    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 72
    .line 73
    :cond_2
    :goto_0
    iget p2, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 74
    .line 75
    iget-object v1, p0, LP6/j2;->b:Landroid/content/Context;

    .line 76
    .line 77
    invoke-static {v1}, Lcom/auraudio/music/tools/StatusBarUtil;->getStatusBarHeight(Landroid/content/Context;)I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    add-int/2addr p2, v1

    .line 82
    iget-object v1, p0, LP6/j2;->b:Landroid/content/Context;

    .line 83
    .line 84
    invoke-static {v1}, Lcom/auraudio/music/tools/Util;->getDeviceHeight(Landroid/content/Context;)I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-le p2, v1, :cond_3

    .line 89
    .line 90
    iget-object p2, p0, LP6/j2;->b:Landroid/content/Context;

    .line 91
    .line 92
    invoke-static {p2}, Lcom/auraudio/music/tools/Util;->getDeviceHeight(Landroid/content/Context;)I

    .line 93
    .line 94
    .line 95
    move-result p2

    .line 96
    iget-object v1, p0, LP6/j2;->b:Landroid/content/Context;

    .line 97
    .line 98
    invoke-static {v1}, Lcom/auraudio/music/tools/StatusBarUtil;->getStatusBarHeight(Landroid/content/Context;)I

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    sub-int/2addr p2, v1

    .line 103
    iput p2, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 104
    .line 105
    :cond_3
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 106
    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_4
    :goto_1
    invoke-virtual {p0}, LP6/j2;->q()I

    .line 110
    .line 111
    .line 112
    move-result p2

    .line 113
    mul-int/lit8 p2, p2, 0x2

    .line 114
    .line 115
    div-int/lit8 p2, p2, 0x5

    .line 116
    .line 117
    iput p2, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 118
    .line 119
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 120
    .line 121
    const/16 v1, 0x1c

    .line 122
    .line 123
    if-lt p2, v1, :cond_5

    .line 124
    .line 125
    iget-object p2, p0, LP6/j2;->c:LP6/A;

    .line 126
    .line 127
    invoke-virtual {p2}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    if-eqz p2, :cond_5

    .line 132
    .line 133
    invoke-virtual {p2}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    const/4 v2, 0x1

    .line 138
    invoke-static {v1, v2}, LP6/M;->a(Landroid/view/WindowManager$LayoutParams;I)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p2, v1}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 142
    .line 143
    .line 144
    :cond_5
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 145
    .line 146
    .line 147
    new-instance p2, LP6/j2$e;

    .line 148
    .line 149
    invoke-direct {p2, p0}, LP6/j2$e;-><init>(LP6/j2;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 153
    .line 154
    .line 155
    :goto_2
    return-void
.end method

.method public n()V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/j2;->c:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LP6/j2;->c:LP6/A;

    .line 12
    .line 13
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public o()LP6/A;
    .locals 1

    .line 1
    iget-object v0, p0, LP6/j2;->c:LP6/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, LP6/j2;->k:LP6/l2;

    .line 2
    .line 3
    invoke-virtual {p1, p3}, LP6/l2;->n(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final p()I
    .locals 1

    .line 1
    iget-object v0, p0, LP6/j2;->b:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const v0, 0x7f140169

    .line 10
    .line 11
    .line 12
    return v0

    .line 13
    :cond_0
    const v0, 0x7f14016a

    .line 14
    .line 15
    .line 16
    return v0
.end method

.method public final q()I
    .locals 1

    .line 1
    iget-object v0, p0, LP6/j2;->b:Landroid/content/Context;

    .line 2
    .line 3
    check-cast v0, Landroid/app/Activity;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0
.end method

.method public final r()V
    .locals 3

    .line 1
    iget-object v0, p0, LP6/j2;->d:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a0258

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 11
    .line 12
    iput-object v0, p0, LP6/j2;->g:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 13
    .line 14
    iget-object v0, p0, LP6/j2;->d:Landroid/view/View;

    .line 15
    .line 16
    const v1, 0x7f0a0899

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroid/widget/TextView;

    .line 24
    .line 25
    iget-object v1, p0, LP6/j2;->d:Landroid/view/View;

    .line 26
    .line 27
    const v2, 0x7f0a01f4

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iput-object v1, p0, LP6/j2;->f:Landroid/view/View;

    .line 35
    .line 36
    new-instance v2, LP6/j2$b;

    .line 37
    .line 38
    invoke-direct {v2, p0}, LP6/j2$b;-><init>(LP6/j2;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 42
    .line 43
    .line 44
    iget-object v1, p0, LP6/j2;->d:Landroid/view/View;

    .line 45
    .line 46
    const v2, 0x7f0a046a

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Landroid/widget/Button;

    .line 54
    .line 55
    iput-object v1, p0, LP6/j2;->e:Landroid/widget/Button;

    .line 56
    .line 57
    new-instance v2, LP6/j2$c;

    .line 58
    .line 59
    invoke-direct {v2, p0}, LP6/j2$c;-><init>(LP6/j2;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 63
    .line 64
    .line 65
    iget-object v1, p0, LP6/j2;->b:Landroid/content/Context;

    .line 66
    .line 67
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    const v2, 0x7f130632

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0}, LP6/j2;->E()V

    .line 82
    .line 83
    .line 84
    new-instance v0, Lcom/auraudio/music/ui/adapters3/s;

    .line 85
    .line 86
    iget-object v1, p0, LP6/j2;->b:Landroid/content/Context;

    .line 87
    .line 88
    invoke-direct {v0, v1}, Lcom/auraudio/music/ui/adapters3/s;-><init>(Landroid/content/Context;)V

    .line 89
    .line 90
    .line 91
    iput-object v0, p0, LP6/j2;->h:Lcom/auraudio/music/ui/adapters3/s;

    .line 92
    .line 93
    iget-object v1, p0, LP6/j2;->g:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 94
    .line 95
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 96
    .line 97
    .line 98
    iget-object v0, p0, LP6/j2;->g:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 99
    .line 100
    invoke-virtual {v0, p0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 101
    .line 102
    .line 103
    iget-object v0, p0, LP6/j2;->b:Landroid/content/Context;

    .line 104
    .line 105
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    if-eqz v0, :cond_0

    .line 110
    .line 111
    iget-object v0, p0, LP6/j2;->c:LP6/A;

    .line 112
    .line 113
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    new-instance v1, LP6/j2$d;

    .line 118
    .line 119
    invoke-direct {v1, p0}, LP6/j2$d;-><init>(LP6/j2;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 123
    .line 124
    .line 125
    :cond_0
    return-void
.end method

.method public final s()V
    .locals 1

    .line 1
    const v0, 0x7f0d00f9

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, LP6/j2;->t(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final t(I)V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, LP6/j2;->b:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {p0}, LP6/j2;->p()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/16 v3, 0x61

    .line 10
    .line 11
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, LP6/j2;->c:LP6/A;

    .line 15
    .line 16
    new-instance v1, LP6/f2;

    .line 17
    .line 18
    invoke-direct {v1, p0}, LP6/f2;-><init>(LP6/j2;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, LP6/A;->setOnDialogShowListener(LP6/A$f;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, LP6/j2;->c:LP6/A;

    .line 25
    .line 26
    new-instance v1, LP6/g2;

    .line 27
    .line 28
    invoke-direct {v1, p0}, LP6/g2;-><init>(LP6/j2;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, LP6/A;->P(LP6/A$g;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, LP6/j2;->c:LP6/A;

    .line 35
    .line 36
    new-instance v1, LP6/h2;

    .line 37
    .line 38
    invoke-direct {v1, p0}, LP6/h2;-><init>(LP6/j2;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, LP6/A;->setOnWindowFocusChangedListener(Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, LP6/j2;->c:LP6/A;

    .line 45
    .line 46
    const/4 v1, 0x1

    .line 47
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, LP6/j2;->c:LP6/A;

    .line 51
    .line 52
    invoke-virtual {v0, p1}, LP6/A;->n(I)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, LP6/j2;->c:LP6/A;

    .line 56
    .line 57
    invoke-virtual {p1}, LP6/A;->s()Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iput-object p1, p0, LP6/j2;->d:Landroid/view/View;

    .line 62
    .line 63
    return-void
.end method

.method public final u()V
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
    iget-object v0, p0, LP6/j2;->f:Landroid/view/View;

    .line 24
    .line 25
    const/4 v1, 0x4

    .line 26
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v0, p0, LP6/j2;->f:Landroid/view/View;

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 34
    .line 35
    .line 36
    :goto_0
    return-void
.end method

.method public final v(Landroid/content/Context;)V
    .locals 3

    .line 1
    new-instance v0, LP6/l2;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LP6/l2;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, LP6/j2;->k:LP6/l2;

    .line 7
    .line 8
    iget-object p1, p0, LP6/j2;->g:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 9
    .line 10
    iget-object v1, p0, LP6/j2;->h:Lcom/auraudio/music/ui/adapters3/s;

    .line 11
    .line 12
    iget-object v2, p0, LP6/j2;->a:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 13
    .line 14
    invoke-virtual {v0, p1, v1, v2}, LP6/l2;->t(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;Lcom/auraudio/music/ui/adapters3/s;Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, LP6/j2;->k:LP6/l2;

    .line 18
    .line 19
    new-instance v0, LP6/j2$a;

    .line 20
    .line 21
    invoke-direct {v0, p0}, LP6/j2$a;-><init>(LP6/j2;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, LP6/l2;->setSizeChangedCallback(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final w()Z
    .locals 2

    .line 1
    iget-object v0, p0, LP6/j2;->b:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget v0, v0, Landroid/content/res/Configuration;->orientation:I

    .line 12
    .line 13
    const/4 v1, 0x2

    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    return v0
.end method

.method public final synthetic x()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/j2;->B()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic y()V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/j2;->k:LP6/l2;

    .line 2
    .line 3
    invoke-virtual {v0}, LP6/l2;->m()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic z(Z)V
    .locals 1

    .line 1
    iget-object p1, p0, LP6/j2;->k:LP6/l2;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/l2;->m()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LP6/j2;->g:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    new-instance v0, LP6/e2;

    .line 11
    .line 12
    invoke-direct {v0, p0}, LP6/e2;-><init>(LP6/j2;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
