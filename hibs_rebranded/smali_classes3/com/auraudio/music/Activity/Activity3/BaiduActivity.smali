.class public Lcom/auraudio/music/Activity/Activity3/BaiduActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lt5/m$a;
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public a:Landroidx/recyclerview/widget/RecyclerView;

.field public b:Lt5/m;

.field public c:Lcom/auraudio/music/ui/adapters3/e;

.field public d:Landroidx/recyclerview/widget/LinearLayoutManager;

.field public e:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public f:Landroid/widget/ImageButton;

.field public g:Landroid/widget/ImageButton;

.field public h:Landroid/widget/TextView;

.field public i:Landroid/widget/ProgressBar;

.field public j:Landroid/view/View;

.field public k:Landroid/view/View;

.field public l:Landroid/widget/ImageView;

.field public m:Landroid/widget/ImageView;

.field public n:Landroid/widget/TextView;

.field public o:Landroid/widget/TextView;

.field public p:Lcom/auraudio/music/widget/m;

.field public q:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

.field public r:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

.field public s:Landroid/view/View;

.field public t:I

.field public u:Ljava/lang/Thread;

.field public v:Ljava/lang/Runnable;

.field public w:Ljava/lang/Runnable;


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

.method public static synthetic A3(Lcom/auraudio/music/Activity/Activity3/BaiduActivity;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->J3(Landroid/view/View;I)V

    return-void
.end method

.method private B3()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->u:Ljava/lang/Thread;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->u:Ljava/lang/Thread;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/Activity/Activity3/BaiduActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->N3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic D3(Lcom/auraudio/music/Activity/Activity3/BaiduActivity;)Lcom/auraudio/music/ui/widgets/PlayPositioningView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->r:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic E3(Lcom/auraudio/music/Activity/Activity3/BaiduActivity;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->x(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private F3()Ljava/lang/Runnable;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->w:Ljava/lang/Runnable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity$f;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/Activity3/BaiduActivity$f;-><init>(Lcom/auraudio/music/Activity/Activity3/BaiduActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->w:Ljava/lang/Runnable;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->w:Ljava/lang/Runnable;

    .line 13
    .line 14
    return-object v0
.end method

.method private G3()Ljava/lang/Runnable;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->v:Ljava/lang/Runnable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity$e;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/Activity3/BaiduActivity$e;-><init>(Lcom/auraudio/music/Activity/Activity3/BaiduActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->v:Ljava/lang/Runnable;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->v:Ljava/lang/Runnable;

    .line 13
    .line 14
    return-object v0
.end method

.method private H3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/ui/adapters3/e;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/adapters3/e;-><init>(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->c:Lcom/auraudio/music/ui/adapters3/e;

    .line 13
    .line 14
    new-instance v0, Lcom/auraudio/music/widget/CommonLinearLayoutManager;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/CommonLinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->d:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->c:Lcom/auraudio/music/ui/adapters3/e;

    .line 22
    .line 23
    new-instance v1, LB4/Y;

    .line 24
    .line 25
    invoke-direct {v1, p0}, LB4/Y;-><init>(Lcom/auraudio/music/Activity/Activity3/BaiduActivity;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters3/e;->setOnItemClickListener(Lcom/auraudio/music/ui/adapters3/e$a;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->c:Lcom/auraudio/music/ui/adapters3/e;

    .line 32
    .line 33
    new-instance v1, LB4/Z;

    .line 34
    .line 35
    invoke-direct {v1, p0}, LB4/Z;-><init>(Lcom/auraudio/music/Activity/Activity3/BaiduActivity;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters3/e;->setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters3/e$b;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->c:Lcom/auraudio/music/ui/adapters3/e;

    .line 42
    .line 43
    new-instance v1, LB4/a0;

    .line 44
    .line 45
    invoke-direct {v1, p0}, LB4/a0;-><init>(Lcom/auraudio/music/Activity/Activity3/BaiduActivity;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters3/e;->setOnOptionClickListener(Landroid/view/View$OnClickListener;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 52
    .line 53
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->d:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 59
    .line 60
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->c:Lcom/auraudio/music/ui/adapters3/e;

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 66
    .line 67
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/BaiduActivity$c;

    .line 68
    .line 69
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/BaiduActivity$c;-><init>(Lcom/auraudio/music/Activity/Activity3/BaiduActivity;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method private N3()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->b:Lt5/m;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->d:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->d:Landroidx/recyclerview/widget/LinearLayoutManager;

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
    invoke-interface {v0, v1, v2, v3}, Lt5/m;->moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I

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
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->c:Lcom/auraudio/music/ui/adapters3/e;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters3/e;->getItemCount()I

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->c:Lcom/auraudio/music/ui/adapters3/e;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters3/e;->getItemCount()I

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
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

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
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 67
    .line 68
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->p:Lcom/auraudio/music/widget/m;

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
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->p:Lcom/auraudio/music/widget/m;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->f:Landroid/widget/ImageButton;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->g:Landroid/widget/ImageButton;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->l:Landroid/widget/ImageView;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->m:Landroid/widget/ImageView;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->o:Landroid/widget/TextView;

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->r:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 27
    .line 28
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/BaiduActivity$b;

    .line 29
    .line 30
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/BaiduActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/BaiduActivity;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method private initPresenter()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/BaiduActivityPresenter;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/Presenter/BaiduActivityPresenter;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->b:Lt5/m;

    .line 7
    .line 8
    invoke-interface {v0, p0, p0}, Lt5/m;->setView(Lt5/m$a;Landroid/app/Activity;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private initUI()V
    .locals 5

    .line 1
    const v0, 0x7f0a07d2

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->q:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 11
    .line 12
    new-instance v1, LB4/b0;

    .line 13
    .line 14
    invoke-direct {v1, p0}, LB4/b0;-><init>(Lcom/auraudio/music/Activity/Activity3/BaiduActivity;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 18
    .line 19
    .line 20
    const v0, 0x7f0a01f8

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->j:Landroid/view/View;

    .line 28
    .line 29
    const v0, 0x7f0a01f7

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->k:Landroid/view/View;

    .line 37
    .line 38
    const v0, 0x7f0a0a1e

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Landroid/widget/ImageView;

    .line 46
    .line 47
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->l:Landroid/widget/ImageView;

    .line 48
    .line 49
    const v0, 0x7f0a03e9

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Landroid/widget/ImageButton;

    .line 57
    .line 58
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->f:Landroid/widget/ImageButton;

    .line 59
    .line 60
    const/4 v1, 0x1

    .line 61
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->f:Landroid/widget/ImageButton;

    .line 65
    .line 66
    const v2, 0x7f1300fa

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 74
    .line 75
    .line 76
    const v0, 0x7f0a03ed

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    check-cast v0, Landroid/widget/ImageButton;

    .line 84
    .line 85
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->g:Landroid/widget/ImageButton;

    .line 86
    .line 87
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->g:Landroid/widget/ImageButton;

    .line 92
    .line 93
    const v3, 0x7f08049d

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0, v2, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 97
    .line 98
    .line 99
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->g:Landroid/widget/ImageButton;

    .line 100
    .line 101
    const/4 v2, 0x0

    .line 102
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 103
    .line 104
    .line 105
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->g:Landroid/widget/ImageButton;

    .line 106
    .line 107
    const v3, 0x7f130103

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    invoke-virtual {v0, v3}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 115
    .line 116
    .line 117
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->g:Landroid/widget/ImageButton;

    .line 118
    .line 119
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 120
    .line 121
    .line 122
    const v0, 0x7f0a094a

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    check-cast v0, Landroid/widget/TextView;

    .line 130
    .line 131
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->h:Landroid/widget/TextView;

    .line 132
    .line 133
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    const/high16 v4, 0x7f130000

    .line 138
    .line 139
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 144
    .line 145
    .line 146
    const v0, 0x7f0a00d9

    .line 147
    .line 148
    .line 149
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    check-cast v0, Landroid/widget/ProgressBar;

    .line 154
    .line 155
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->i:Landroid/widget/ProgressBar;

    .line 156
    .line 157
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->i:Landroid/widget/ProgressBar;

    .line 162
    .line 163
    invoke-virtual {v0, v3}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 164
    .line 165
    .line 166
    const v0, 0x7f0a06ee

    .line 167
    .line 168
    .line 169
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 174
    .line 175
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 176
    .line 177
    const v0, 0x7f0a0a20

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    check-cast v0, Landroid/widget/ImageView;

    .line 185
    .line 186
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->m:Landroid/widget/ImageView;

    .line 187
    .line 188
    const v0, 0x7f0a0a23

    .line 189
    .line 190
    .line 191
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    check-cast v0, Landroid/widget/TextView;

    .line 196
    .line 197
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->o:Landroid/widget/TextView;

    .line 198
    .line 199
    invoke-static {}, LR4/i;->n()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 204
    .line 205
    .line 206
    const v0, 0x7f0a0a21

    .line 207
    .line 208
    .line 209
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    check-cast v0, Landroid/widget/TextView;

    .line 214
    .line 215
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->n:Landroid/widget/TextView;

    .line 216
    .line 217
    const v0, 0x7f0a045a

    .line 218
    .line 219
    .line 220
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    check-cast v0, Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 225
    .line 226
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->r:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 227
    .line 228
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->m:Landroid/widget/ImageView;

    .line 233
    .line 234
    invoke-virtual {v0, v3, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 235
    .line 236
    .line 237
    const v0, 0x7f0a048d

    .line 238
    .line 239
    .line 240
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->s:Landroid/view/View;

    .line 245
    .line 246
    if-eqz v0, :cond_0

    .line 247
    .line 248
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 249
    .line 250
    .line 251
    move-result v0

    .line 252
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->t:I

    .line 253
    .line 254
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->H3()V

    .line 255
    .line 256
    .line 257
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->initButtonListener()V

    .line 258
    .line 259
    .line 260
    const v0, 0x7f0a091b

    .line 261
    .line 262
    .line 263
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    check-cast v0, Landroid/widget/TextView;

    .line 268
    .line 269
    const/16 v2, 0x8

    .line 270
    .line 271
    if-eqz v0, :cond_1

    .line 272
    .line 273
    invoke-virtual {v0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 274
    .line 275
    .line 276
    move-result-object v3

    .line 277
    invoke-virtual {v3, v2}, Landroid/graphics/Paint;->setFlags(I)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 281
    .line 282
    .line 283
    move-result-object v3

    .line 284
    invoke-virtual {v3, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 285
    .line 286
    .line 287
    new-instance v1, LB4/c0;

    .line 288
    .line 289
    invoke-direct {v1, p0}, LB4/c0;-><init>(Lcom/auraudio/music/Activity/Activity3/BaiduActivity;)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 293
    .line 294
    .line 295
    :cond_1
    const v0, 0x7f0a0a1f

    .line 296
    .line 297
    .line 298
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 303
    .line 304
    .line 305
    return-void
.end method

.method private synthetic lambda$initUI$0(Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->b:Lt5/m;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/m;->onClickBackButton()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$initUI$1(Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-static {p1}, LP6/r1;->y(I)V

    .line 3
    .line 4
    .line 5
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->b:Lt5/m;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-interface {p1}, Lt5/m;->onBackPressed()V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->b:Lt5/m;

    .line 13
    .line 14
    invoke-interface {p1}, Lt5/m;->showTracksDialog()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method private removeBottomPlayBar()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->p:Lcom/auraudio/music/widget/m;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->p:Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/BaiduActivity;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->M3(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/Activity3/BaiduActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->lambda$initUI$0(Z)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Activity3/BaiduActivity;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->L3(I)V

    return-void
.end method

.method private x(I)V
    .locals 1

    .line 1
    new-instance v0, LB4/d0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LB4/d0;-><init>(Lcom/auraudio/music/Activity/Activity3/BaiduActivity;I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/Activity3/BaiduActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->K3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Activity3/BaiduActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->lambda$initUI$1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/Activity3/BaiduActivity;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->I3(Landroid/view/View;I)V

    return-void
.end method


# virtual methods
.method public final synthetic I3(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->b:Lt5/m;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lt5/m;->onItemClick(Landroid/view/View;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic J3(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->b:Lt5/m;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lt5/m;->onItemLongClick(Landroid/view/View;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic K3(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->b:Lt5/m;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lt5/m;->onClickOptionButton(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic L3(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->n:Landroid/widget/TextView;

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

.method public final synthetic M3(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->c:Lcom/auraudio/music/ui/adapters3/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters3/e;->d(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 4
    .line 5
    .line 6
    const p1, 0x7f0a091b

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public b(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->o:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d()Landroidx/recyclerview/widget/RecyclerView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->j:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->k:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public h(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->h:Landroid/widget/TextView;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->h:Landroid/widget/TextView;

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

.method public i(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->s:Landroid/view/View;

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
    iget v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->t:I

    .line 2
    .line 3
    return v0
.end method

.method public k()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->F3()Ljava/lang/Runnable;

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
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->G3()Ljava/lang/Runnable;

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

.method public n(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->e:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    invoke-direct {p0, v0}, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->x(I)V

    .line 12
    .line 13
    .line 14
    new-instance v0, LB4/X;

    .line 15
    .line 16
    invoke-direct {v0, p0, p1}, LB4/X;-><init>(Lcom/auraudio/music/Activity/Activity3/BaiduActivity;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->c:Lcom/auraudio/music/ui/adapters3/e;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->b:Lt5/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/m;->onBackPressed()V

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->b:Lt5/m;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-interface {p1}, Lt5/m;->onClickPlayRandomButton()V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :sswitch_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->b:Lt5/m;

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-interface {p1}, Lt5/m;->onClickPlayAllMusicButton()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :sswitch_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->b:Lt5/m;

    .line 26
    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    invoke-interface {p1}, Lt5/m;->onClickBatchModeButton()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :sswitch_3
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->b:Lt5/m;

    .line 34
    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    invoke-interface {p1}, Lt5/m;->onClickCloseButton()V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :sswitch_4
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->b:Lt5/m;

    .line 42
    .line 43
    if-eqz p1, :cond_0

    .line 44
    .line 45
    invoke-interface {p1}, Lt5/m;->onClickBackButton()V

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
    const p1, 0x7f0d0038

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->initUI()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->initBottomPlayBar()V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->initPresenter()V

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->f:Landroid/widget/ImageButton;

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->g:Landroid/widget/ImageButton;

    .line 32
    .line 33
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->p:Lcom/auraudio/music/widget/m;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->b:Lt5/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/m;->onDestroy()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->removeBottomPlayBar()V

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->c:Lcom/auraudio/music/ui/adapters3/e;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->c:Lcom/auraudio/music/ui/adapters3/e;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->addPlayStateListener()V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity$a;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/Activity3/BaiduActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/BaiduActivity;)V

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->b:Lt5/m;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/m;->onStart()V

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->b:Lt5/m;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/m;->onStop()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public p(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->e:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->B3()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/auraudio/music/tools/SongCounter;

    .line 7
    .line 8
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/BaiduActivity$d;

    .line 9
    .line 10
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/BaiduActivity$d;-><init>(Lcom/auraudio/music/Activity/Activity3/BaiduActivity;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {v0, v1}, Lcom/auraudio/music/tools/SongCounter;-><init>(Lcom/auraudio/music/tools/SongCounter$ICount;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->u:Ljava/lang/Thread;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->c:Lcom/auraudio/music/ui/adapters3/e;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters3/e;->c(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 24
    .line 25
    .line 26
    const p1, 0x7f0a091b

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    const/4 v0, 0x4

    .line 36
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/BaiduActivity;->c:Lcom/auraudio/music/ui/adapters3/e;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
