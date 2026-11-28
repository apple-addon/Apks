.class public Lcom/auraudio/music/ui/fragment/h1;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"

# interfaces
.implements Lt5/Y$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/fragment/h1$f;
    }
.end annotation


# instance fields
.field public a:Landroid/app/Activity;

.field public b:Lt5/Y;

.field public c:Landroid/widget/TextView;

.field public d:Landroid/widget/TextView;

.field public e:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

.field public f:Landroid/widget/ProgressBar;

.field public g:Landroid/widget/RelativeLayout;

.field public h:Landroid/widget/ImageView;

.field public i:Landroid/view/View;

.field public j:Lcom/auraudio/music/sortlistview/SideBar;

.field public k:Landroid/widget/RelativeLayout;

.field public l:Landroid/widget/TextView;

.field public m:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

.field public n:Lcom/auraudio/music/ui/fragment/h1$f;

.field public o:Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;

.field public p:I

.field public q:LR6/a;

.field public r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;

.field public s:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;

.field public t:I

.field public u:Z

.field public v:I

.field public w:Z

.field public x:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/ui/fragment/h1;->p:I

    .line 6
    .line 7
    const/4 v0, 0x2

    .line 8
    iput v0, p0, Lcom/auraudio/music/ui/fragment/h1;->t:I

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/h1;->u:Z

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    iput v0, p0, Lcom/auraudio/music/ui/fragment/h1;->v:I

    .line 15
    .line 16
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/h1;->w:Z

    .line 17
    .line 18
    iput-boolean v0, p0, Lcom/auraudio/music/ui/fragment/h1;->x:Z

    .line 19
    .line 20
    return-void
.end method

.method private B1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->e:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/h1;->A1(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)LR6/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->q:LR6/a;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/h1;->e:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setFloatViewManager(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$k;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->e:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/h1;->q:LR6/a;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->e:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 22
    .line 23
    iget-boolean v1, p0, Lcom/auraudio/music/ui/fragment/h1;->x:Z

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setDragEnabled(Z)V

    .line 26
    .line 27
    .line 28
    new-instance v0, Lcom/auraudio/music/ui/fragment/h1$d;

    .line 29
    .line 30
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/h1$d;-><init>(Lcom/auraudio/music/ui/fragment/h1;)V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->s:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;

    .line 34
    .line 35
    new-instance v0, Lcom/auraudio/music/ui/fragment/h1$e;

    .line 36
    .line 37
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/h1$e;-><init>(Lcom/auraudio/music/ui/fragment/h1;)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;

    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->e:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 43
    .line 44
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/h1;->s:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setDropListener(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$j;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->e:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 50
    .line 51
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/h1;->r:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setRemoveListener(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView$o;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method private initListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->h:Landroid/widget/ImageView;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/ui/fragment/h1$a;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/h1$a;-><init>(Lcom/auraudio/music/ui/fragment/h1;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->e:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/ui/fragment/h1$b;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/h1$b;-><init>(Lcom/auraudio/music/ui/fragment/h1;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->e:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 22
    .line 23
    new-instance v1, Lcom/auraudio/music/ui/fragment/h1$c;

    .line 24
    .line 25
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/h1$c;-><init>(Lcom/auraudio/music/ui/fragment/h1;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemLongClickListener(Landroid/widget/AdapterView$OnItemLongClickListener;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/h1;->B1()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public static synthetic y1(Lcom/auraudio/music/ui/fragment/h1;)Lt5/Y;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/h1;->b:Lt5/Y;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic z1(Lcom/auraudio/music/ui/fragment/h1;)Landroid/widget/RelativeLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/h1;->g:Landroid/widget/RelativeLayout;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public A()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->b:Lt5/Y;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/p;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->o:Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->notifyDataSetChanged()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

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
    const p1, 0x7f0a005d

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
    iget-boolean p1, p0, Lcom/auraudio/music/ui/fragment/h1;->u:Z

    .line 19
    .line 20
    invoke-virtual {v0, p1}, LR6/a;->v(Z)V

    .line 21
    .line 22
    .line 23
    iget-boolean p1, p0, Lcom/auraudio/music/ui/fragment/h1;->w:Z

    .line 24
    .line 25
    invoke-virtual {v0, p1}, LR6/a;->x(Z)V

    .line 26
    .line 27
    .line 28
    iget p1, p0, Lcom/auraudio/music/ui/fragment/h1;->t:I

    .line 29
    .line 30
    invoke-virtual {v0, p1}, LR6/a;->s(I)V

    .line 31
    .line 32
    .line 33
    iget p1, p0, Lcom/auraudio/music/ui/fragment/h1;->v:I

    .line 34
    .line 35
    invoke-virtual {v0, p1}, LR6/a;->w(I)V

    .line 36
    .line 37
    .line 38
    return-object v0
.end method

.method public C1(Landroid/view/View;)V
    .locals 2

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
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->e:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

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
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->f:Landroid/widget/ProgressBar;

    .line 25
    .line 26
    const v0, 0x7f0a039f

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 34
    .line 35
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->g:Landroid/widget/RelativeLayout;

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    const v0, 0x7f0a00d2

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Landroid/widget/ImageView;

    .line 49
    .line 50
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->h:Landroid/widget/ImageView;

    .line 51
    .line 52
    const v0, 0x7f0a0991

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Landroid/widget/TextView;

    .line 60
    .line 61
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->c:Landroid/widget/TextView;

    .line 62
    .line 63
    const v0, 0x7f0a0992

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Landroid/widget/TextView;

    .line 71
    .line 72
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->d:Landroid/widget/TextView;

    .line 73
    .line 74
    const v0, 0x7f0a00fa

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->i:Landroid/view/View;

    .line 82
    .line 83
    const v0, 0x7f0a07bb

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    check-cast v0, Lcom/auraudio/music/sortlistview/SideBar;

    .line 91
    .line 92
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->j:Lcom/auraudio/music/sortlistview/SideBar;

    .line 93
    .line 94
    const v0, 0x7f0a0254

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    check-cast v0, Landroid/widget/TextView;

    .line 102
    .line 103
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/h1;->j:Lcom/auraudio/music/sortlistview/SideBar;

    .line 104
    .line 105
    invoke-virtual {v1, v0}, Lcom/auraudio/music/sortlistview/SideBar;->setTextView(Landroid/widget/TextView;)V

    .line 106
    .line 107
    .line 108
    const v0, 0x7f0a039d

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 116
    .line 117
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->k:Landroid/widget/RelativeLayout;

    .line 118
    .line 119
    const v0, 0x7f0a0016

    .line 120
    .line 121
    .line 122
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    check-cast p1, Landroid/widget/TextView;

    .line 127
    .line 128
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/h1;->l:Landroid/widget/TextView;

    .line 129
    .line 130
    new-instance p1, Lcom/auraudio/music/Presenter/SongFragmentPresenter;

    .line 131
    .line 132
    invoke-direct {p1}, Lcom/auraudio/music/Presenter/SongFragmentPresenter;-><init>()V

    .line 133
    .line 134
    .line 135
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/h1;->b:Lt5/Y;

    .line 136
    .line 137
    new-instance p1, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;

    .line 138
    .line 139
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->a:Landroid/app/Activity;

    .line 140
    .line 141
    const/4 v1, 0x0

    .line 142
    invoke-direct {p1, v0, v1, p0}, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lt5/o;)V

    .line 143
    .line 144
    .line 145
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/h1;->o:Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;

    .line 146
    .line 147
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->e:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 148
    .line 149
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 150
    .line 151
    .line 152
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/h1;->b:Lt5/Y;

    .line 153
    .line 154
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-interface {p1, p0, v0}, Lt5/Y;->getView(Lt5/Y$a;Landroid/app/Activity;)V

    .line 159
    .line 160
    .line 161
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/h1;->b:Lt5/Y;

    .line 162
    .line 163
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->i:Landroid/view/View;

    .line 164
    .line 165
    invoke-interface {p1, v0}, Lt5/Y;->initFootViewControl(Landroid/view/View;)V

    .line 166
    .line 167
    .line 168
    return-void
.end method

.method public D()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->i:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public final E1()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->n:Lcom/auraudio/music/ui/fragment/h1$f;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/ui/fragment/h1$f;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/ui/fragment/h1$f;-><init>(Lcom/auraudio/music/ui/fragment/h1;Lcom/auraudio/music/ui/fragment/h1$a;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->n:Lcom/auraudio/music/ui/fragment/h1$f;

    .line 12
    .line 13
    :cond_0
    new-instance v0, Landroid/content/IntentFilter;

    .line 14
    .line 15
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v1, "update.songframent"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/h1;->a:Landroid/app/Activity;

    .line 24
    .line 25
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/h1;->n:Lcom/auraudio/music/ui/fragment/h1$f;

    .line 30
    .line 31
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public F0(ILcom/auraudio/music/smartplayer/meta/playlist/Playlist;Z)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    return p1
.end method

.method public F1()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public G1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->o:Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->removePlayStateListener()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public H(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 5

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/h1;->m:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->c:Landroid/widget/TextView;

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getPlaylistDisplayName(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->d:Landroid/widget/TextView;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/h1;->a:Landroid/app/Activity;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    const/4 v3, 0x1

    .line 37
    new-array v3, v3, [Ljava/lang/Object;

    .line 38
    .line 39
    const/4 v4, 0x0

    .line 40
    aput-object v2, v3, v4

    .line 41
    .line 42
    const v2, 0x7f1306e6

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, v2, v3}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->o:Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;

    .line 53
    .line 54
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->setPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 55
    .line 56
    .line 57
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

.method public H1(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->b:Lt5/Y;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lt5/Y;->init(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public T()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->i:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/16 v1, 0x8

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public X(I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/h1;->o:Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e1(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->e:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/widget/AdapterView;->setSelection(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->b:Lt5/Y;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/p;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method

.method public k()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->o:Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->setPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public o0()Lcom/auraudio/music/sortlistview/SideBar;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->j:Lcom/auraudio/music/sortlistview/SideBar;

    .line 2
    .line 3
    return-object v0
.end method

.method public onAttach(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/ui/fragment/L0;->onAttach(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/h1;->a:Landroid/app/Activity;

    .line 5
    .line 6
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/fragment/h1;->p:I

    .line 2
    .line 3
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iput v1, p0, Lcom/auraudio/music/ui/fragment/h1;->p:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/h1;->G1()V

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
    const p3, 0x7f0d0278

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/h1;->C1(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/h1;->initListener()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/h1;->E1()V

    .line 16
    .line 17
    .line 18
    return-object p1
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->b:Lt5/Y;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/p;->onDestroy()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->b:Lt5/Y;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lt5/p;->onHiddenChanged(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onPause()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/h1;->G1()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Lcom/auraudio/music/ui/fragment/L0;->onPause()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/ui/fragment/L0;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->o:Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->addPlayStateListener()V

    .line 7
    .line 8
    .line 9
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
    return-void
.end method

.method public s()V
    .locals 0

    .line 1
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1;->o:Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;->notifyDataSetChanged()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
