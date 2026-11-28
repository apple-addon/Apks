.class public Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lt5/H$a;
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public a:Landroidx/recyclerview/widget/RecyclerView;

.field public b:Lt5/H;

.field public c:Lcom/auraudio/music/ui/adapters3/o;

.field public d:Landroidx/recyclerview/widget/LinearLayoutManager;

.field public e:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public f:Landroid/widget/ImageButton;

.field public g:Landroid/widget/ImageButton;

.field public h:Landroid/widget/TextView;

.field public i:Landroid/widget/TextView;

.field public j:Landroid/widget/ProgressBar;

.field public k:Landroid/view/View;

.field public l:Landroid/view/View;

.field public m:Landroid/widget/ImageView;

.field public n:Landroid/widget/ImageView;

.field public o:Landroid/widget/TextView;

.field public p:Lcom/auraudio/music/widget/m;

.field public q:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

.field public r:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

.field public s:Landroid/view/View;

.field public t:I

.field public u:Landroid/view/View;

.field public v:Landroid/view/View;

.field public w:Ljava/lang/Thread;

.field public x:Ljava/lang/Runnable;

.field public y:Ljava/lang/Runnable;

.field public z:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->a4()V

    return-void
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->b4()V

    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->c4(I)V

    return-void
.end method

.method public static synthetic D3(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->Y3(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;)V

    return-void
.end method

.method public static synthetic E3(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->W3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic F3(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->R3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic G3(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->V3(Z)V

    return-void
.end method

.method public static synthetic H3(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->X3(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;)V

    return-void
.end method

.method public static synthetic I3(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->S3(Landroid/view/View;I)V

    return-void
.end method

.method private J3()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->w:Ljava/lang/Thread;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->w:Ljava/lang/Thread;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public static synthetic K3(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;)Lcom/auraudio/music/ui/widgets/PlayPositioningView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->r:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic L3(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->x(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private N3()Ljava/lang/Runnable;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->y:Ljava/lang/Runnable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity$e;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity$e;-><init>(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->y:Ljava/lang/Runnable;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->y:Ljava/lang/Runnable;

    .line 13
    .line 14
    return-object v0
.end method

.method private O3()Ljava/lang/Runnable;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->x:Ljava/lang/Runnable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity$d;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity$d;-><init>(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->x:Ljava/lang/Runnable;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->x:Ljava/lang/Runnable;

    .line 13
    .line 14
    return-object v0
.end method

.method private P3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/ui/adapters3/o;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/ui/adapters3/o;-><init>(Landroid/content/Context;LS7/c;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->c:Lcom/auraudio/music/ui/adapters3/o;

    .line 14
    .line 15
    new-instance v0, Lcom/auraudio/music/widget/CommonLinearLayoutManager;

    .line 16
    .line 17
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/CommonLinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->d:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->c:Lcom/auraudio/music/ui/adapters3/o;

    .line 23
    .line 24
    new-instance v1, LB4/v2;

    .line 25
    .line 26
    invoke-direct {v1, p0}, LB4/v2;-><init>(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters3/o;->setOnItemClickListener(Lcom/auraudio/music/ui/adapters3/o$a;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->c:Lcom/auraudio/music/ui/adapters3/o;

    .line 33
    .line 34
    new-instance v1, LB4/w2;

    .line 35
    .line 36
    invoke-direct {v1, p0}, LB4/w2;-><init>(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters3/o;->setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters3/o$b;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->c:Lcom/auraudio/music/ui/adapters3/o;

    .line 43
    .line 44
    new-instance v1, LB4/x2;

    .line 45
    .line 46
    invoke-direct {v1, p0}, LB4/x2;-><init>(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters3/o;->setOnOptionClickListener(Landroid/view/View$OnClickListener;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 53
    .line 54
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->d:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 60
    .line 61
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->c:Lcom/auraudio/music/ui/adapters3/o;

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 64
    .line 65
    .line 66
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 67
    .line 68
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity$a;

    .line 69
    .line 70
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 77
    .line 78
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity$b;

    .line 79
    .line 80
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->addOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method private synthetic W3(Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-static {p1}, LP6/r1;->y(I)V

    .line 3
    .line 4
    .line 5
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->b:Lt5/H;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-interface {p1}, Lt5/H;->onBackPressed()V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->b:Lt5/H;

    .line 13
    .line 14
    invoke-interface {p1}, Lt5/H;->showTracksDialog()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public static synthetic X3(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method private synthetic Z3()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->c:Lcom/auraudio/music/ui/adapters3/o;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private f4()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->b:Lt5/H;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->d:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->d:Landroidx/recyclerview/widget/LinearLayoutManager;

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
    invoke-interface {v0, v1, v2, v3}, Lt5/H;->moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I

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
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->c:Lcom/auraudio/music/ui/adapters3/o;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters3/o;->getItemCount()I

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->c:Lcom/auraudio/music/ui/adapters3/o;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters3/o;->getItemCount()I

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
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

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
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 59
    .line 60
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    if-ne v5, v1, :cond_3

    .line 65
    .line 66
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 67
    .line 68
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 73
    .line 74
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    .line 75
    .line 76
    .line 77
    :goto_0
    return-void
.end method

.method private initBottomPlayBar()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->p:Lcom/auraudio/music/widget/m;

    .line 7
    .line 8
    const v0, 0x7f0a01c8

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroid/widget/FrameLayout;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->p:Lcom/auraudio/music/widget/m;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    const/16 v1, 0x8

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v1, 0x0

    .line 39
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 40
    .line 41
    .line 42
    :goto_0
    return-void
.end method

.method private initButtonListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->f:Landroid/widget/ImageButton;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->g:Landroid/widget/ImageButton;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->m:Landroid/widget/ImageView;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->n:Landroid/widget/ImageView;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->i:Landroid/widget/TextView;

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->r:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 27
    .line 28
    new-instance v1, LB4/G2;

    .line 29
    .line 30
    invoke-direct {v1, p0}, LB4/G2;-><init>(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->v:Landroid/view/View;

    .line 37
    .line 38
    new-instance v1, LB4/H2;

    .line 39
    .line 40
    invoke-direct {v1, p0}, LB4/H2;-><init>(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method private initPresenter()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/Presenter/OneDrive2ActivityPresenter;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->b:Lt5/H;

    .line 7
    .line 8
    invoke-interface {v0, p0, p0}, Lt5/H;->setView(Lt5/H$a;Landroid/app/Activity;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private initUI()V
    .locals 4

    .line 1
    const v0, 0x7f0a04e2

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->u:Landroid/view/View;

    .line 9
    .line 10
    const v0, 0x7f0a04f6

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->v:Landroid/view/View;

    .line 18
    .line 19
    const v0, 0x7f0a07d2

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 27
    .line 28
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->q:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 29
    .line 30
    new-instance v1, LB4/A2;

    .line 31
    .line 32
    invoke-direct {v1, p0}, LB4/A2;-><init>(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 36
    .line 37
    .line 38
    const v0, 0x7f0a01f8

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->k:Landroid/view/View;

    .line 46
    .line 47
    const v0, 0x7f0a01f7

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->l:Landroid/view/View;

    .line 55
    .line 56
    const v0, 0x7f0a0a1e

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Landroid/widget/ImageView;

    .line 64
    .line 65
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->m:Landroid/widget/ImageView;

    .line 66
    .line 67
    const v0, 0x7f0a03e9

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    check-cast v0, Landroid/widget/ImageButton;

    .line 75
    .line 76
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->f:Landroid/widget/ImageButton;

    .line 77
    .line 78
    const/4 v1, 0x1

    .line 79
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 80
    .line 81
    .line 82
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->f:Landroid/widget/ImageButton;

    .line 83
    .line 84
    const v2, 0x7f1300fa

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 92
    .line 93
    .line 94
    const v0, 0x7f0a03ed

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    check-cast v0, Landroid/widget/ImageButton;

    .line 102
    .line 103
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->g:Landroid/widget/ImageButton;

    .line 104
    .line 105
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->g:Landroid/widget/ImageButton;

    .line 110
    .line 111
    const v3, 0x7f08049d

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v2, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 115
    .line 116
    .line 117
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->g:Landroid/widget/ImageButton;

    .line 118
    .line 119
    const/4 v2, 0x0

    .line 120
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 121
    .line 122
    .line 123
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->g:Landroid/widget/ImageButton;

    .line 124
    .line 125
    const v3, 0x7f130103

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    invoke-virtual {v0, v3}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 133
    .line 134
    .line 135
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->g:Landroid/widget/ImageButton;

    .line 136
    .line 137
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 138
    .line 139
    .line 140
    const v0, 0x7f0a094a

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    check-cast v0, Landroid/widget/TextView;

    .line 148
    .line 149
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->h:Landroid/widget/TextView;

    .line 150
    .line 151
    const-string v3, "OneDrive2"

    .line 152
    .line 153
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 154
    .line 155
    .line 156
    const v0, 0x7f0a00d9

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    check-cast v0, Landroid/widget/ProgressBar;

    .line 164
    .line 165
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->j:Landroid/widget/ProgressBar;

    .line 166
    .line 167
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->j:Landroid/widget/ProgressBar;

    .line 172
    .line 173
    invoke-virtual {v0, v3}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 174
    .line 175
    .line 176
    const v0, 0x7f0a06ee

    .line 177
    .line 178
    .line 179
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 184
    .line 185
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 186
    .line 187
    const v0, 0x7f0a0a20

    .line 188
    .line 189
    .line 190
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    check-cast v0, Landroid/widget/ImageView;

    .line 195
    .line 196
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->n:Landroid/widget/ImageView;

    .line 197
    .line 198
    const v0, 0x7f0a0a23

    .line 199
    .line 200
    .line 201
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    check-cast v0, Landroid/widget/TextView;

    .line 206
    .line 207
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->i:Landroid/widget/TextView;

    .line 208
    .line 209
    invoke-static {}, LR4/i;->n()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v3

    .line 213
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 214
    .line 215
    .line 216
    const v0, 0x7f0a0a21

    .line 217
    .line 218
    .line 219
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    check-cast v0, Landroid/widget/TextView;

    .line 224
    .line 225
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->o:Landroid/widget/TextView;

    .line 226
    .line 227
    const v0, 0x7f0a045a

    .line 228
    .line 229
    .line 230
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    check-cast v0, Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 235
    .line 236
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->r:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 237
    .line 238
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->n:Landroid/widget/ImageView;

    .line 243
    .line 244
    invoke-virtual {v0, v3, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 245
    .line 246
    .line 247
    const v0, 0x7f0a048d

    .line 248
    .line 249
    .line 250
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->s:Landroid/view/View;

    .line 255
    .line 256
    if-eqz v0, :cond_0

    .line 257
    .line 258
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 259
    .line 260
    .line 261
    move-result v0

    .line 262
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->t:I

    .line 263
    .line 264
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->P3()V

    .line 265
    .line 266
    .line 267
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->initButtonListener()V

    .line 268
    .line 269
    .line 270
    const v0, 0x7f0a091b

    .line 271
    .line 272
    .line 273
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    check-cast v0, Landroid/widget/TextView;

    .line 278
    .line 279
    const/16 v2, 0x8

    .line 280
    .line 281
    if-eqz v0, :cond_1

    .line 282
    .line 283
    invoke-virtual {v0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 284
    .line 285
    .line 286
    move-result-object v3

    .line 287
    invoke-virtual {v3, v2}, Landroid/graphics/Paint;->setFlags(I)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 291
    .line 292
    .line 293
    move-result-object v3

    .line 294
    invoke-virtual {v3, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 295
    .line 296
    .line 297
    new-instance v1, LB4/B2;

    .line 298
    .line 299
    invoke-direct {v1, p0}, LB4/B2;-><init>(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 303
    .line 304
    .line 305
    :cond_1
    const v0, 0x7f0a0a1f

    .line 306
    .line 307
    .line 308
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 309
    .line 310
    .line 311
    move-result-object v0

    .line 312
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 313
    .line 314
    .line 315
    const v0, 0x7f0a0826

    .line 316
    .line 317
    .line 318
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    check-cast v0, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 323
    .line 324
    if-eqz v0, :cond_2

    .line 325
    .line 326
    new-instance v1, LB4/C2;

    .line 327
    .line 328
    invoke-direct {v1, p0, v0}, LB4/C2;-><init>(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;)V

    .line 332
    .line 333
    .line 334
    :cond_2
    return-void
.end method

.method private removeBottomPlayBar()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->p:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->N()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->p:Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->e4(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->d4(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->T3(Landroid/view/View;I)V

    return-void
.end method

.method private x(I)V
    .locals 1

    .line 1
    new-instance v0, LB4/u2;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LB4/u2;-><init>(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->Z3()V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->Q3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->U3(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public A()V
    .locals 1

    .line 1
    new-instance v0, LB4/y2;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LB4/y2;-><init>(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public B()V
    .locals 1

    .line 1
    new-instance v0, LB4/t2;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LB4/t2;-><init>(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final M3(Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->z:Ljava/lang/Runnable;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->b:Lt5/H;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-interface {p1}, Lt5/H;->refreshFileExplorer()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final synthetic Q3(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->f4()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic R3(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->b:Lt5/H;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/H;->doAuth()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic S3(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->b:Lt5/H;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lt5/H;->onItemClick(Landroid/view/View;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic T3(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->b:Lt5/H;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lt5/H;->onItemLongClick(Landroid/view/View;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic U3(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->b:Lt5/H;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lt5/H;->onClickOptionButton(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic V3(Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->b:Lt5/H;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/H;->onClickBackButton()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic Y3(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;)V
    .locals 1

    .line 1
    new-instance v0, LB4/D2;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LB4/D2;-><init>(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->M3(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final synthetic a4()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->u:Landroid/view/View;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->v:Landroid/view/View;

    .line 8
    .line 9
    const/16 v1, 0x8

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public b(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->i:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic b4()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->u:Landroid/view/View;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->v:Landroid/view/View;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic c4(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->o:Landroid/widget/TextView;

    .line 2
    .line 3
    const v1, 0x7f1306e6

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v2, 0x1

    .line 15
    new-array v2, v2, [Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    aput-object p1, v2, v3

    .line 19
    .line 20
    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public d()Landroidx/recyclerview/widget/RecyclerView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    return-object v0
.end method

.method public final synthetic d4(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->h:Landroid/widget/TextView;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->h:Landroid/widget/TextView;

    .line 10
    .line 11
    const v0, 0x7f130737

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    return-void
.end method

.method public e()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->k:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public final synthetic e4(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->c:Lcom/auraudio/music/ui/adapters3/o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters3/o;->d(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->B()V

    .line 7
    .line 8
    .line 9
    const p1, 0x7f0a091b

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public g()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->l:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public h(Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, LB4/z2;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LB4/z2;-><init>(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public i(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->s:Landroid/view/View;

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
    iget v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->t:I

    .line 2
    .line 3
    return v0
.end method

.method public k()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->N3()Ljava/lang/Runnable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public l()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->O3()Ljava/lang/Runnable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public l0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->A()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->b:Lt5/H;

    .line 5
    .line 6
    invoke-interface {p1}, Lt5/H;->doAuth()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public n(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->e:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    invoke-direct {p0, v0}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->x(I)V

    .line 12
    .line 13
    .line 14
    new-instance v0, LB4/F2;

    .line 15
    .line 16
    invoke-direct {v0, p0, p1}, LB4/F2;-><init>(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public o(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->c:Lcom/auraudio/music/ui/adapters3/o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->setLoadingItem(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onBackPressed()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->b:Lt5/H;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/H;->onBackPressed()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    sparse-switch p1, :sswitch_data_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :sswitch_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->b:Lt5/H;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-interface {p1}, Lt5/H;->onClickPlayRandomButton()V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :sswitch_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->b:Lt5/H;

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-interface {p1}, Lt5/H;->onClickPlayAllMusicButton()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :sswitch_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->b:Lt5/H;

    .line 26
    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    invoke-interface {p1}, Lt5/H;->onClickBatchModeButton()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :sswitch_3
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->b:Lt5/H;

    .line 34
    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    invoke-interface {p1}, Lt5/H;->onClickCloseButton()V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :sswitch_4
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->b:Lt5/H;

    .line 42
    .line 43
    if-eqz p1, :cond_0

    .line 44
    .line 45
    invoke-interface {p1}, Lt5/H;->onClickBackButton()V

    .line 46
    .line 47
    .line 48
    :cond_0
    :goto_0
    return-void

    .line 49
    :sswitch_data_0
    .sparse-switch
        0x7f0a03e9 -> :sswitch_4
        0x7f0a03ed -> :sswitch_3
        0x7f0a0a1e -> :sswitch_2
        0x7f0a0a20 -> :sswitch_1
        0x7f0a0a23 -> :sswitch_0
    .end sparse-switch
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d003b

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->initUI()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->initBottomPlayBar()V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->initPresenter()V

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->f:Landroid/widget/ImageButton;

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->g:Landroid/widget/ImageButton;

    .line 32
    .line 33
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->p:Lcom/auraudio/music/widget/m;

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/auraudio/music/widget/m;->N()V

    .line 39
    .line 40
    .line 41
    :cond_0
    const p1, 0x7f0a01ec

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->b:Lt5/H;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/H;->onDestroy()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->removeBottomPlayBar()V

    .line 9
    .line 10
    .line 11
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->c:Lcom/auraudio/music/ui/adapters3/o;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->removePlayStateListener()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->c:Lcom/auraudio/music/ui/adapters3/o;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->addPlayStateListener()V

    .line 9
    .line 10
    .line 11
    new-instance v0, LB4/E2;

    .line 12
    .line 13
    invoke-direct {v0, p0}, LB4/E2;-><init>(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->b:Lt5/H;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/H;->onStart()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->b:Lt5/H;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/H;->onStop()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public p(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->e:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->J3()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/auraudio/music/tools/SongCounter;

    .line 7
    .line 8
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity$c;

    .line 9
    .line 10
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity$c;-><init>(Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {v0, v1}, Lcom/auraudio/music/tools/SongCounter;-><init>(Lcom/auraudio/music/tools/SongCounter$ICount;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->w:Ljava/lang/Thread;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->c:Lcom/auraudio/music/ui/adapters3/o;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters3/o;->c(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->B()V

    .line 27
    .line 28
    .line 29
    const p1, 0x7f0a091b

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    const/4 v0, 0x4

    .line 39
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 40
    .line 41
    .line 42
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->z:Ljava/lang/Runnable;

    .line 43
    .line 44
    if-eqz p1, :cond_1

    .line 45
    .line 46
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 47
    .line 48
    .line 49
    :cond_1
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/OneDrive2Activity;->c:Lcom/auraudio/music/ui/adapters3/o;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
