.class public Lcom/auraudio/music/ui/fragment/Z0;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"

# interfaces
.implements Lt5/Z$a;


# instance fields
.field public a:Landroid/view/View;

.field public b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

.field public c:Landroid/widget/ProgressBar;

.field public d:Z

.field public e:I

.field public f:I

.field public g:Lcom/auraudio/music/ui/adapters/SonglistMediaListAdapter;

.field public h:Landroid/app/Activity;

.field public i:Lcom/auraudio/music/tools/HandlerThreadTool;

.field public j:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

.field public k:I

.field public l:Landroid/view/View;

.field public m:Landroid/view/View;

.field public n:LR6/a;

.field public o:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;

.field public p:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;

.field public q:I

.field public r:Z

.field public s:I

.field public t:Z

.field public u:Z


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->d:Z

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->e:I

    .line 8
    .line 9
    iput v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->f:I

    .line 10
    .line 11
    new-instance v1, Lcom/auraudio/music/tools/HandlerThreadTool;

    .line 12
    .line 13
    const-string v2, "songlistThread"

    .line 14
    .line 15
    invoke-direct {v1, v2}, Lcom/auraudio/music/tools/HandlerThreadTool;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, Lcom/auraudio/music/ui/fragment/Z0;->i:Lcom/auraudio/music/tools/HandlerThreadTool;

    .line 19
    .line 20
    const/4 v1, -0x1

    .line 21
    iput v1, p0, Lcom/auraudio/music/ui/fragment/Z0;->k:I

    .line 22
    .line 23
    const/4 v1, 0x2

    .line 24
    iput v1, p0, Lcom/auraudio/music/ui/fragment/Z0;->q:I

    .line 25
    .line 26
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->r:Z

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    iput v1, p0, Lcom/auraudio/music/ui/fragment/Z0;->s:I

    .line 30
    .line 31
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->t:Z

    .line 32
    .line 33
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->u:Z

    .line 34
    .line 35
    return-void
.end method

.method private C1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/Z0;->A1(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)LR6/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->n:LR6/a;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/Z0;->b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setFloatViewManager(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$k;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/Z0;->n:LR6/a;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 22
    .line 23
    iget-boolean v1, p0, Lcom/auraudio/music/ui/fragment/Z0;->u:Z

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setDragEnabled(Z)V

    .line 26
    .line 27
    .line 28
    new-instance v0, Lcom/auraudio/music/ui/fragment/W0;

    .line 29
    .line 30
    invoke-direct {v0}, Lcom/auraudio/music/ui/fragment/W0;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->p:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;

    .line 34
    .line 35
    new-instance v0, Lcom/auraudio/music/ui/fragment/X0;

    .line 36
    .line 37
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/X0;-><init>(Lcom/auraudio/music/ui/fragment/Z0;)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->o:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;

    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 43
    .line 44
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/Z0;->p:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setDropListener(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 50
    .line 51
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/Z0;->o:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setRemoveListener(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method private E1(Landroid/view/View;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const v0, 0x7f0a0564

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 14
    .line 15
    const v0, 0x7f0a001b

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroid/widget/ProgressBar;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->c:Landroid/widget/ProgressBar;

    .line 25
    .line 26
    const v0, 0x7f0a07bb

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const/4 v1, 0x4

    .line 34
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 35
    .line 36
    .line 37
    new-instance v0, Lcom/auraudio/music/ui/adapters/SonglistMediaListAdapter;

    .line 38
    .line 39
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/Z0;->h:Landroid/app/Activity;

    .line 40
    .line 41
    new-instance v2, Lcom/auraudio/music/ui/fragment/Z0$b;

    .line 42
    .line 43
    invoke-direct {v2, p0}, Lcom/auraudio/music/ui/fragment/Z0$b;-><init>(Lcom/auraudio/music/ui/fragment/Z0;)V

    .line 44
    .line 45
    .line 46
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/adapters/SonglistMediaListAdapter;-><init>(Landroid/content/Context;Lcom/auraudio/music/ui/adapters/SonglistMediaListAdapter$OnClickOptionsListener;)V

    .line 47
    .line 48
    .line 49
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->g:Lcom/auraudio/music/ui/adapters/SonglistMediaListAdapter;

    .line 50
    .line 51
    const v0, 0x7f0a01fc

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    new-instance v1, Lcom/auraudio/music/ui/fragment/Z0$c;

    .line 59
    .line 60
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/Z0$c;-><init>(Lcom/auraudio/music/ui/fragment/Z0;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 64
    .line 65
    .line 66
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_1

    .line 71
    .line 72
    new-instance v1, Lcom/auraudio/music/ui/fragment/Z0$d;

    .line 73
    .line 74
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/ui/fragment/Z0$d;-><init>(Lcom/auraudio/music/ui/fragment/Z0;Landroid/view/View;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 78
    .line 79
    .line 80
    :cond_1
    const v0, 0x7f0a01f8

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->l:Landroid/view/View;

    .line 88
    .line 89
    const v0, 0x7f0a01f7

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->m:Landroid/view/View;

    .line 97
    .line 98
    const v0, 0x7f0a0a1e

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    if-eqz p1, :cond_3

    .line 106
    .line 107
    new-instance v0, Lcom/auraudio/music/ui/fragment/V0;

    .line 108
    .line 109
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/V0;-><init>(Lcom/auraudio/music/ui/fragment/Z0;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 113
    .line 114
    .line 115
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-nez v0, :cond_2

    .line 124
    .line 125
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-eqz v0, :cond_3

    .line 130
    .line 131
    :cond_2
    const/16 v0, 0x8

    .line 132
    .line 133
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 134
    .line 135
    .line 136
    :cond_3
    return-void
.end method

.method public static synthetic F1(II)V
    .locals 0

    .line 1
    return-void
.end method

.method private s()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/Z0;->g:Lcom/auraudio/music/ui/adapters/SonglistMediaListAdapter;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters/SonglistMediaListAdapter;->getAllPlaylist()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/Z0;->l:Landroid/view/View;

    .line 12
    .line 13
    new-instance v3, Lcom/auraudio/music/ui/fragment/Z0$e;

    .line 14
    .line 15
    invoke-direct {v3, p0}, Lcom/auraudio/music/ui/fragment/Z0$e;-><init>(Lcom/auraudio/music/ui/fragment/Z0;)V

    .line 16
    .line 17
    .line 18
    sget-object v4, Lcom/auraudio/music/smartplayer/event/ComeFrom;->PlaylistFolder:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/auraudio/music/tools/BatchModeTool;->openBatchMode(Lcom/auraudio/music/smartplayer/medialist/MediaList;Landroid/view/View;Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->g:Lcom/auraudio/music/ui/adapters/SonglistMediaListAdapter;

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public static synthetic s1(Lcom/auraudio/music/ui/fragment/Z0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/Z0;->M1()V

    return-void
.end method

.method public static synthetic t1(Lcom/auraudio/music/ui/fragment/Z0;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/Z0;->G1(I)V

    return-void
.end method

.method public static synthetic u1(Lcom/auraudio/music/ui/fragment/Z0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/Z0;->N1()V

    return-void
.end method

.method public static synthetic w1(Lcom/auraudio/music/ui/fragment/Z0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/Z0;->H1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic x1(II)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/ui/fragment/Z0;->F1(II)V

    return-void
.end method

.method public static synthetic y1(Lcom/auraudio/music/ui/fragment/Z0;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/Z0;->h:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z1(Lcom/auraudio/music/ui/fragment/Z0;)Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/Z0;->b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public A1(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)LR6/a;
    .locals 1

    .line 1
    new-instance v0, LR6/a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LR6/a;-><init>(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)V

    .line 4
    .line 5
    .line 6
    const p1, 0x7f0a0015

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
    iget-boolean p1, p0, Lcom/auraudio/music/ui/fragment/Z0;->r:Z

    .line 19
    .line 20
    invoke-virtual {v0, p1}, LR6/a;->v(Z)V

    .line 21
    .line 22
    .line 23
    iget-boolean p1, p0, Lcom/auraudio/music/ui/fragment/Z0;->t:Z

    .line 24
    .line 25
    invoke-virtual {v0, p1}, LR6/a;->x(Z)V

    .line 26
    .line 27
    .line 28
    iget p1, p0, Lcom/auraudio/music/ui/fragment/Z0;->q:I

    .line 29
    .line 30
    invoke-virtual {v0, p1}, LR6/a;->s(I)V

    .line 31
    .line 32
    .line 33
    iget p1, p0, Lcom/auraudio/music/ui/fragment/Z0;->s:I

    .line 34
    .line 35
    invoke-virtual {v0, p1}, LR6/a;->w(I)V

    .line 36
    .line 37
    .line 38
    return-object v0
.end method

.method public final B1()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->a:Landroid/view/View;

    .line 2
    .line 3
    const v1, 0x7f0a01df

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/auraudio/music/ui/fragment/Z0$a;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/Z0$a;-><init>(Lcom/auraudio/music/ui/fragment/Z0;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_0

    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/Z0;->a:Landroid/view/View;

    .line 35
    .line 36
    const v2, 0x7f0a051a

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const/16 v2, 0x8

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 49
    .line 50
    .line 51
    :cond_1
    return-void
.end method

.method public final synthetic G1(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->g:Lcom/auraudio/music/ui/adapters/SonglistMediaListAdapter;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/SonglistMediaListAdapter;->getItem(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->delete()V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z0;->g:Lcom/auraudio/music/ui/adapters/SonglistMediaListAdapter;

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public H0()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final synthetic H1(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/Z0;->s()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic M1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->g:Lcom/auraudio/music/ui/adapters/SonglistMediaListAdapter;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic N1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->g:Lcom/auraudio/music/ui/adapters/SonglistMediaListAdapter;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public O0(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z0;->c:Landroid/widget/ProgressBar;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z0;->c:Landroid/widget/ProgressBar;

    .line 11
    .line 12
    const/4 v0, 0x4

    .line 13
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    :goto_0
    return-void
.end method

.method public O1()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->c:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/Z0;->g:Lcom/auraudio/music/ui/adapters/SonglistMediaListAdapter;

    .line 10
    .line 11
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 12
    .line 13
    .line 14
    iget-boolean v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->d:Z

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 19
    .line 20
    iget v2, p0, Lcom/auraudio/music/ui/fragment/Z0;->e:I

    .line 21
    .line 22
    iget v3, p0, Lcom/auraudio/music/ui/fragment/Z0;->f:I

    .line 23
    .line 24
    invoke-virtual {v0, v2, v3}, Landroid/widget/AbsListView;->setSelectionFromTop(II)V

    .line 25
    .line 26
    .line 27
    iput-boolean v1, p0, Lcom/auraudio/music/ui/fragment/Z0;->d:Z

    .line 28
    .line 29
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->c:Landroid/widget/ProgressBar;

    .line 30
    .line 31
    const/4 v1, 0x4

    .line 32
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 36
    .line 37
    new-instance v1, Lcom/auraudio/music/ui/fragment/Z0$f;

    .line 38
    .line 39
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/Z0$f;-><init>(Lcom/auraudio/music/ui/fragment/Z0;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemLongClickListener(Landroid/widget/AdapterView$OnItemLongClickListener;)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 46
    .line 47
    new-instance v1, Lcom/auraudio/music/ui/fragment/Z0$g;

    .line 48
    .line 49
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/Z0$g;-><init>(Lcom/auraudio/music/ui/fragment/Z0;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->b:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 56
    .line 57
    new-instance v1, Lcom/auraudio/music/ui/fragment/Z0$h;

    .line 58
    .line 59
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/Z0$h;-><init>(Lcom/auraudio/music/ui/fragment/Z0;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 63
    .line 64
    .line 65
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/Z0;->C1()V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public P1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->g:Lcom/auraudio/music/ui/adapters/SonglistMediaListAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->removePlayStateListener()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public Q1(Ljava/lang/String;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-class v2, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Landroid/os/Bundle;

    .line 13
    .line 14
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v2, "m3upath"

    .line 18
    .line 19
    invoke-virtual {v1, v2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string p1, "m3udatafromdilog"

    .line 23
    .line 24
    invoke-virtual {v0, p1, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 25
    .line 26
    .line 27
    const/16 p1, 0xf

    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Landroidx/fragment/app/Fragment;->startActivityForResult(Landroid/content/Intent;I)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public S1(Landroid/view/View;I)V
    .locals 1

    .line 1
    const v0, 0x7f0a04b3

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroid/widget/CheckBox;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/BatchModeTool;->removeBatchSelect(I)Z

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/BatchModeTool;->addBatchSelect(I)Z

    .line 29
    .line 30
    .line 31
    :goto_0
    return-void
.end method

.method public X(I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z0;->g:Lcom/auraudio/music/ui/adapters/SonglistMediaListAdapter;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/Fragment;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->j:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 5
    .line 6
    invoke-virtual {v0, p1, p2, p3}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->onActivityResult(IILandroid/content/Intent;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onAttach(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onAttach(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Z0;->h:Landroid/app/Activity;

    .line 5
    .line 6
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->k:I

    .line 2
    .line 3
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iput v1, p0, Lcom/auraudio/music/ui/fragment/Z0;->k:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/Z0;->P1()V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    invoke-static {p3}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result p3

    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p3, :cond_0

    .line 11
    .line 12
    const p3, 0x7f0d0171

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Z0;->a:Landroid/view/View;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const p3, 0x7f0d0170

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Z0;->a:Landroid/view/View;

    .line 30
    .line 31
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z0;->a:Landroid/view/View;

    .line 32
    .line 33
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/Z0;->E1(Landroid/view/View;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/Z0;->B1()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/Z0;->O1()V

    .line 40
    .line 41
    .line 42
    new-instance p1, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 43
    .line 44
    invoke-direct {p1}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Z0;->j:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 48
    .line 49
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/Z0;->h:Landroid/app/Activity;

    .line 50
    .line 51
    invoke-virtual {p1, p0, p2}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->getView(Lt5/Z$a;Landroid/app/Activity;)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z0;->a:Landroid/view/View;

    .line 55
    .line 56
    return-object p1
.end method

.method public onDestroyView()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->i:Lcom/auraudio/music/tools/HandlerThreadTool;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HandlerThreadTool;->removeRunnable()V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->j:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->onDestroy()V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->j:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->onHiddenChanged(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z0;->g:Lcom/auraudio/music/ui/adapters/SonglistMediaListAdapter;

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z0;->h:Landroid/app/Activity;

    .line 16
    .line 17
    new-instance v0, Lcom/auraudio/music/ui/fragment/U0;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/U0;-><init>(Lcom/auraudio/music/ui/fragment/Z0;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public onPause()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onPause()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/Z0;->P1()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->g:Lcom/auraudio/music/ui/adapters/SonglistMediaListAdapter;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->addPlayStateListener()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->h:Landroid/app/Activity;

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/ui/fragment/Y0;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/Y0;-><init>(Lcom/auraudio/music/ui/fragment/Z0;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 0
    .param p1    # Landroid/os/Bundle;
        .annotation build Lf/O;
        .end annotation
    .end param

    return-void
.end method

.method public r(Landroid/widget/CheckBox;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    xor-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x4

    .line 11
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public u(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->g:Lcom/auraudio/music/ui/adapters/SonglistMediaListAdapter;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/SonglistMediaListAdapter;->setAllPlaylistPersist(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z0;->g:Lcom/auraudio/music/ui/adapters/SonglistMediaListAdapter;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
