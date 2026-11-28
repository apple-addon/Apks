.class public Lcom/auraudio/music/ui/fragment/H0;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"

# interfaces
.implements Lt5/i$a;


# instance fields
.field public a:Landroid/view/View;

.field public b:Landroid/view/View;

.field public c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public d:Landroid/widget/ProgressBar;

.field public e:Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter;

.field public f:Landroid/app/Activity;

.field public g:Lcom/auraudio/music/tools/HandlerThreadTool;

.field public h:Lcom/auraudio/music/sortlistview/SideBar;

.field public i:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;",
            ">;"
        }
    .end annotation
.end field

.field public j:Lt5/i;

.field public k:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

.field public l:I

.field public m:Landroid/view/View;

.field public n:I

.field public o:Landroidx/recyclerview/widget/LinearLayoutManager;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/ui/fragment/H0;->l:I

    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/widget/CommonLinearLayoutManager;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-direct {v0, v1}, Lcom/auraudio/music/widget/CommonLinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->o:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic A1(Lcom/auraudio/music/ui/fragment/H0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/H0;->G1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B1(Lcom/auraudio/music/ui/fragment/H0;)Lt5/i;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/H0;->j:Lt5/i;

    .line 2
    .line 3
    return-object p0
.end method

.method private C1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->e:Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/ui/fragment/H0$c;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/H0$c;-><init>(Lcom/auraudio/music/ui/fragment/H0;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter;->setOnItemClickListener(Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter$OnRecyclerItemClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->e:Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter;

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/ui/fragment/H0$d;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/H0$d;-><init>(Lcom/auraudio/music/ui/fragment/H0;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter;->setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter$OnRecyclerViewItemLongClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->e:Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter;

    .line 22
    .line 23
    new-instance v1, Lcom/auraudio/music/ui/fragment/G0;

    .line 24
    .line 25
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/G0;-><init>(Lcom/auraudio/music/ui/fragment/H0;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter;->setOptionClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H0;->k:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/PlayPositioningView;->getRecyclerScrollListener()Landroidx/recyclerview/widget/RecyclerView$t;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method private E1(Landroid/view/View;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const v0, 0x7f0a01f8

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->b:Landroid/view/View;

    .line 12
    .line 13
    const v0, 0x7f0a0564

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setFastScrollEnabled(Z)V

    .line 26
    .line 27
    .line 28
    const v0, 0x7f0a001b

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Landroid/widget/ProgressBar;

    .line 36
    .line 37
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->d:Landroid/widget/ProgressBar;

    .line 38
    .line 39
    const v0, 0x7f0a07bb

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Lcom/auraudio/music/sortlistview/SideBar;

    .line 47
    .line 48
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->h:Lcom/auraudio/music/sortlistview/SideBar;

    .line 49
    .line 50
    const v0, 0x7f0a0254

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Landroid/widget/TextView;

    .line 58
    .line 59
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H0;->h:Lcom/auraudio/music/sortlistview/SideBar;

    .line 60
    .line 61
    invoke-virtual {v1, v0}, Lcom/auraudio/music/sortlistview/SideBar;->setTextView(Landroid/widget/TextView;)V

    .line 62
    .line 63
    .line 64
    new-instance v0, Lcom/auraudio/music/widget/CommonLinearLayoutManager;

    .line 65
    .line 66
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H0;->f:Landroid/app/Activity;

    .line 67
    .line 68
    invoke-direct {v0, v1}, Lcom/auraudio/music/widget/CommonLinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 69
    .line 70
    .line 71
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->o:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 72
    .line 73
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H0;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 74
    .line 75
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 76
    .line 77
    .line 78
    const v0, 0x7f0a045a

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    check-cast v0, Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 86
    .line 87
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->k:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 88
    .line 89
    new-instance v1, Lcom/auraudio/music/ui/fragment/H0$b;

    .line 90
    .line 91
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/H0$b;-><init>(Lcom/auraudio/music/ui/fragment/H0;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 95
    .line 96
    .line 97
    new-instance v0, Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter;

    .line 98
    .line 99
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H0;->f:Landroid/app/Activity;

    .line 100
    .line 101
    invoke-direct {v0, v1}, Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter;-><init>(Landroid/content/Context;)V

    .line 102
    .line 103
    .line 104
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->e:Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter;

    .line 105
    .line 106
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H0;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 107
    .line 108
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 109
    .line 110
    .line 111
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/H0;->C1()V

    .line 112
    .line 113
    .line 114
    const v0, 0x7f0a048d

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H0;->m:Landroid/view/View;

    .line 122
    .line 123
    if-eqz p1, :cond_1

    .line 124
    .line 125
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    iput p1, p0, Lcom/auraudio/music/ui/fragment/H0;->n:I

    .line 130
    .line 131
    :cond_1
    return-void
.end method

.method private synthetic F1(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->j:Lt5/i;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-interface {v0, p1, v1}, Lt5/p;->onClickOptionButton(Landroid/view/View;I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private G1()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->j:Lt5/i;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H0;->o:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/H0;->o:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 10
    .line 11
    invoke-virtual {v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->findLastVisibleItemPosition()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    sget-object v3, Lcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;->RecyclerView:Lcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;

    .line 16
    .line 17
    invoke-interface {v0, v1, v2, v3}, Lt5/i;->moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v1, -0x1

    .line 22
    if-ne v0, v1, :cond_0

    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H0;->e:Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter;->getItemCount()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    const/4 v2, 0x1

    .line 32
    if-lt v0, v1, :cond_1

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->e:Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter;->getItemCount()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    sub-int/2addr v0, v2

    .line 41
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    const-string v3, "find_play_music_mode"

    .line 46
    .line 47
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    const/4 v5, 0x2

    .line 52
    invoke-virtual {v1, v3, v4, v5}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-ne v2, v1, :cond_2

    .line 57
    .line 58
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H0;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 59
    .line 60
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    if-ne v5, v1, :cond_3

    .line 65
    .line 66
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H0;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 67
    .line 68
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H0;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 73
    .line 74
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    .line 75
    .line 76
    .line 77
    :goto_0
    return-void
.end method

.method public static synthetic y1(Lcom/auraudio/music/ui/fragment/H0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/H0;->F1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic z1(Lcom/auraudio/music/ui/fragment/H0;)Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/H0;->e:Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public F0(ILcom/auraudio/music/smartplayer/meta/playlist/Playlist;Z)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    return p1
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

.method public H1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->e:Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->removePlayStateListener()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public X(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->e:Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemChanged(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->b:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public e1(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setSelection(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->j:Lt5/i;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Lt5/p;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public i(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->m:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public j()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/fragment/H0;->n:I

    .line 2
    .line 3
    return v0
.end method

.method public k()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->e:Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter;->setDatas(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public l(ILjava/util/List;Z)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;Z)I"
        }
    .end annotation

    .line 1
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/ui/fragment/L0;->getPositionForSection(ILjava/util/List;Z)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public lazyFetchData()V
    .locals 1

    .line 1
    invoke-super {p0}, LM6/y;->lazyFetchData()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->j:Lt5/i;

    .line 5
    .line 6
    invoke-interface {v0}, Lt5/p;->updateDatas()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public o0()Lcom/auraudio/music/sortlistview/SideBar;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->h:Lcom/auraudio/music/sortlistview/SideBar;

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
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H0;->f:Landroid/app/Activity;

    .line 5
    .line 6
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/fragment/H0;->l:I

    .line 2
    .line 3
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iput v1, p0, Lcom/auraudio/music/ui/fragment/H0;->l:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H0;->H1()V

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

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/auraudio/music/tools/HandlerThreadTool;

    .line 5
    .line 6
    const-string v0, "artistThread"

    .line 7
    .line 8
    invoke-direct {p1, v0}, Lcom/auraudio/music/tools/HandlerThreadTool;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H0;->g:Lcom/auraudio/music/tools/HandlerThreadTool;

    .line 12
    .line 13
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const p3, 0x7f0d013a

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
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H0;->a:Landroid/view/View;

    .line 10
    .line 11
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/H0;->E1(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    new-instance p1, Lcom/auraudio/music/Presenter/ArtistFragmentPresenter;

    .line 15
    .line 16
    invoke-direct {p1}, Lcom/auraudio/music/Presenter/ArtistFragmentPresenter;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H0;->j:Lt5/i;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-interface {p1, p0, p2}, Lt5/i;->getView(Lt5/i$a;Landroid/app/Activity;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H0;->a:Landroid/view/View;

    .line 29
    .line 30
    return-object p1
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->g:Lcom/auraudio/music/tools/HandlerThreadTool;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/HandlerThreadTool;->removeRunnable()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onDestroyView()V
    .locals 1

    .line 1
    invoke-super {p0}, LM6/y;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->j:Lt5/i;

    .line 5
    .line 6
    invoke-interface {v0}, Lt5/p;->onDestroy()V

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->j:Lt5/i;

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
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/H0;->H1()V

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
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->e:Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->addPlayStateListener()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->f:Landroid/app/Activity;

    .line 9
    .line 10
    new-instance v1, Lcom/auraudio/music/ui/fragment/H0$a;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/H0$a;-><init>(Lcom/auraudio/music/ui/fragment/H0;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/H0;->onHiddenChanged(Z)V

    .line 20
    .line 21
    .line 22
    invoke-super {p0}, Lcom/auraudio/music/ui/fragment/L0;->onResume()V

    .line 23
    .line 24
    .line 25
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

.method public u(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H0;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->e:Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter;->setDatas(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H0;->e:Lcom/auraudio/music/ui/adapters/ArtistMediaListRecyclerAdapter;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
