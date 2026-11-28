.class public Lcom/auraudio/music/ui/fragment/P1;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"

# interfaces
.implements Lt5/n0$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/fragment/P1$e;
    }
.end annotation


# instance fields
.field public a:Landroid/view/View;

.field public b:Landroid/view/View;

.field public c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public d:Landroid/widget/ProgressBar;

.field public e:Lcom/auraudio/music/sortlistview/SideBar;

.field public f:Ljava/lang/String;

.field public g:Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter;

.field public h:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;",
            ">;"
        }
    .end annotation
.end field

.field public i:Lt5/n0;

.field public j:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

.field public k:I

.field public l:Landroidx/recyclerview/widget/LinearLayoutManager;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->f:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    iput v0, p0, Lcom/auraudio/music/ui/fragment/P1;->k:I

    .line 9
    .line 10
    new-instance v0, Lcom/auraudio/music/widget/CommonLinearLayoutManager;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-direct {v0, v1}, Lcom/auraudio/music/widget/CommonLinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->l:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 20
    .line 21
    return-void
.end method

.method public static synthetic A1(Lcom/auraudio/music/ui/fragment/P1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/P1;->G1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B1(Lcom/auraudio/music/ui/fragment/P1;)Lt5/n0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/P1;->i:Lt5/n0;

    .line 2
    .line 3
    return-object p0
.end method

.method private C1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->g:Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/ui/fragment/P1$c;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/P1$c;-><init>(Lcom/auraudio/music/ui/fragment/P1;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter;->setOnItemClickListener(Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter$OnRecyclerItemClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->g:Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter;

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/ui/fragment/P1$d;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/P1$d;-><init>(Lcom/auraudio/music/ui/fragment/P1;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter;->setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter$OnRecyclerViewItemLongClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->g:Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter;

    .line 22
    .line 23
    new-instance v1, Lcom/auraudio/music/ui/fragment/O1;

    .line 24
    .line 25
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/O1;-><init>(Lcom/auraudio/music/ui/fragment/P1;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter;->setOptionClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/P1;->j:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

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
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->b:Landroid/view/View;

    .line 12
    .line 13
    const v0, 0x7f0a045a

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->j:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 23
    .line 24
    new-instance v1, Lcom/auraudio/music/ui/fragment/P1$b;

    .line 25
    .line 26
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/P1$b;-><init>(Lcom/auraudio/music/ui/fragment/P1;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 30
    .line 31
    .line 32
    const v0, 0x7f0a0564

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 40
    .line 41
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 42
    .line 43
    const/4 v1, 0x1

    .line 44
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setFastScrollEnabled(Z)V

    .line 45
    .line 46
    .line 47
    new-instance v0, Lcom/auraudio/music/widget/CommonLinearLayoutManager;

    .line 48
    .line 49
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 50
    .line 51
    invoke-direct {v0, v1}, Lcom/auraudio/music/widget/CommonLinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 52
    .line 53
    .line 54
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->l:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 55
    .line 56
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/P1;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 57
    .line 58
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 59
    .line 60
    .line 61
    new-instance v0, Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter;

    .line 62
    .line 63
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 64
    .line 65
    invoke-direct {v0, v1}, Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter;-><init>(Landroid/content/Context;)V

    .line 66
    .line 67
    .line 68
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->g:Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter;

    .line 69
    .line 70
    const v0, 0x7f0a001b

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Landroid/widget/ProgressBar;

    .line 78
    .line 79
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->d:Landroid/widget/ProgressBar;

    .line 80
    .line 81
    const v0, 0x7f0a07bb

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Lcom/auraudio/music/sortlistview/SideBar;

    .line 89
    .line 90
    iput-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->e:Lcom/auraudio/music/sortlistview/SideBar;

    .line 91
    .line 92
    const v0, 0x7f0a0254

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    check-cast p1, Landroid/widget/TextView;

    .line 100
    .line 101
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->e:Lcom/auraudio/music/sortlistview/SideBar;

    .line 102
    .line 103
    invoke-virtual {v0, p1}, Lcom/auraudio/music/sortlistview/SideBar;->setTextView(Landroid/widget/TextView;)V

    .line 104
    .line 105
    .line 106
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/P1;->e:Lcom/auraudio/music/sortlistview/SideBar;

    .line 107
    .line 108
    new-instance v0, Lcom/auraudio/music/ui/fragment/P1$e;

    .line 109
    .line 110
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/P1$e;-><init>(Lcom/auraudio/music/ui/fragment/P1;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p1, v0}, Lcom/auraudio/music/sortlistview/SideBar;->setOnTouchingLetterChangedListener(Lcom/auraudio/music/sortlistview/SideBar$a;)V

    .line 114
    .line 115
    .line 116
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/P1;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 117
    .line 118
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->g:Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter;

    .line 119
    .line 120
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 121
    .line 122
    .line 123
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/P1;->C1()V

    .line 124
    .line 125
    .line 126
    return-void
.end method

.method private synthetic F1(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->i:Lt5/n0;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->i:Lt5/n0;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/P1;->l:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/P1;->l:Landroidx/recyclerview/widget/LinearLayoutManager;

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
    invoke-interface {v0, v1, v2, v3}, Lt5/n0;->moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I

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
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/P1;->g:Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter;->getItemCount()I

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->g:Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter;->getItemCount()I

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
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/P1;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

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
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/P1;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 67
    .line 68
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/P1;->c:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 73
    .line 74
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    .line 75
    .line 76
    .line 77
    :goto_0
    return-void
.end method

.method public static synthetic y1(Lcom/auraudio/music/ui/fragment/P1;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/P1;->F1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic z1(Lcom/auraudio/music/ui/fragment/P1;)Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/P1;->g:Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->g:Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->g:Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->b:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->i:Lt5/n0;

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

.method public onAttach(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/ui/fragment/L0;->onAttach(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 5
    .line 6
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/fragment/P1;->k:I

    .line 2
    .line 3
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iput v1, p0, Lcom/auraudio/music/ui/fragment/P1;->k:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/P1;->H1()V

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
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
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
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/P1;->a:Landroid/view/View;

    .line 10
    .line 11
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/P1;->E1(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    new-instance p1, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;

    .line 15
    .line 16
    invoke-direct {p1}, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/P1;->i:Lt5/n0;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-interface {p1, p0, p2}, Lt5/n0;->getView(Lt5/n0$a;Landroid/app/Activity;)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/P1;->a:Landroid/view/View;

    .line 29
    .line 30
    return-object p1
.end method

.method public onDestroyView()V
    .locals 1

    .line 1
    invoke-super {p0}, LM6/y;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->i:Lt5/n0;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->i:Lt5/n0;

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
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/P1;->H1()V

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->g:Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->addPlayStateListener()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 9
    .line 10
    new-instance v1, Lcom/auraudio/music/ui/fragment/P1$a;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/P1$a;-><init>(Lcom/auraudio/music/ui/fragment/P1;)V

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
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/fragment/P1;->onHiddenChanged(Z)V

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

.method public bridge synthetic t()Landroid/app/Activity;
    .locals 1
    .annotation build Lf/Q;
    .end annotation

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public u(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/P1;->h:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->g:Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter;->setDatas(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P1;->g:Lcom/auraudio/music/ui/adapters/StyleMediaListRecyclerAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
