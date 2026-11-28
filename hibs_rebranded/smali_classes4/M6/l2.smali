.class public LM6/l2;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"

# interfaces
.implements Lt5/W$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM6/l2$d;
    }
.end annotation


# instance fields
.field public C:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

.field public D:I

.field public E:Landroid/view/View;

.field public H:I

.field public I:Landroid/widget/TextView;

.field public K:Landroidx/recyclerview/widget/LinearLayoutManager;

.field public L:Landroid/os/Handler;

.field public a:Landroid/view/View;

.field public b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public c:Landroid/widget/ProgressBar;

.field public d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

.field public e:Landroid/app/Activity;

.field public f:Lcom/auraudio/music/sortlistview/SideBar;

.field public g:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;"
        }
    .end annotation
.end field

.field public h:I

.field public i:I

.field public j:Landroid/widget/ImageView;

.field public k:Landroid/widget/ImageView;

.field public l:Landroid/widget/TextView;

.field public final m:I

.field public final n:I

.field public final o:I

.field public p:I

.field public q:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public r:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public s:Z

.field public t:Z

.field public final u:Ljava/lang/String;

.field public v:LM6/l2$d;

.field public w:I

.field public x:Lt5/W;

.field public y:Landroid/view/View;

.field public z:Landroid/view/View;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, LM6/l2;->h:I

    .line 6
    .line 7
    iput v0, p0, LM6/l2;->i:I

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    iput v1, p0, LM6/l2;->m:I

    .line 11
    .line 12
    const/4 v1, 0x3

    .line 13
    iput v1, p0, LM6/l2;->n:I

    .line 14
    .line 15
    const/4 v2, 0x4

    .line 16
    iput v2, p0, LM6/l2;->o:I

    .line 17
    .line 18
    const/4 v2, -0x1

    .line 19
    iput v2, p0, LM6/l2;->p:I

    .line 20
    .line 21
    new-instance v3, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v3, p0, LM6/l2;->q:Ljava/util/ArrayList;

    .line 27
    .line 28
    new-instance v3, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v3, p0, LM6/l2;->r:Ljava/util/ArrayList;

    .line 34
    .line 35
    iput-boolean v0, p0, LM6/l2;->s:Z

    .line 36
    .line 37
    iput-boolean v0, p0, LM6/l2;->t:Z

    .line 38
    .line 39
    const-string v0, "com.auraudio.music.delete.db.my"

    .line 40
    .line 41
    iput-object v0, p0, LM6/l2;->u:Ljava/lang/String;

    .line 42
    .line 43
    iput v1, p0, LM6/l2;->w:I

    .line 44
    .line 45
    iput v2, p0, LM6/l2;->D:I

    .line 46
    .line 47
    new-instance v0, LM6/l2$c;

    .line 48
    .line 49
    invoke-direct {v0, p0}, LM6/l2$c;-><init>(LM6/l2;)V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, LM6/l2;->L:Landroid/os/Handler;

    .line 53
    .line 54
    return-void
.end method

.method public static synthetic A1(LM6/l2;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM6/l2;->g2(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B1(LM6/l2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/l2;->i2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C1(LM6/l2;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/l2;->f2(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E1(LM6/l2;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/l2;->j2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic F1(LM6/l2;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM6/l2;->c2(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic G1(LM6/l2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/l2;->k2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic H1(LM6/l2;)Lt5/W;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/l2;->x:Lt5/W;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic M1(LM6/l2;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LM6/l2;->s:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic N1(LM6/l2;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, LM6/l2;->s:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic O1(LM6/l2;)I
    .locals 0

    .line 1
    iget p0, p0, LM6/l2;->p:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic P1(LM6/l2;I)I
    .locals 0

    .line 1
    iput p1, p0, LM6/l2;->p:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic Q1(LM6/l2;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LM6/l2;->t:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic S1(LM6/l2;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, LM6/l2;->t:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic T1(LM6/l2;Ljava/util/ArrayList;)Ljava/util/ArrayList;
    .locals 0

    .line 1
    iput-object p1, p0, LM6/l2;->q:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic U1(LM6/l2;Ljava/util/ArrayList;)Ljava/util/ArrayList;
    .locals 0

    .line 1
    iput-object p1, p0, LM6/l2;->r:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object p1
.end method

.method private X1()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/l2;->j:Landroid/widget/ImageView;

    .line 2
    .line 3
    new-instance v1, LM6/e2;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LM6/e2;-><init>(LM6/l2;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LM6/l2;->k:Landroid/widget/ImageView;

    .line 12
    .line 13
    new-instance v1, LM6/f2;

    .line 14
    .line 15
    invoke-direct {v1, p0}, LM6/f2;-><init>(LM6/l2;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LM6/l2;->I:Landroid/widget/TextView;

    .line 22
    .line 23
    new-instance v1, LM6/l2$b;

    .line 24
    .line 25
    invoke-direct {v1, p0}, LM6/l2$b;-><init>(LM6/l2;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private a2()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/widget/CommonLinearLayoutManager;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-direct {v0, v1}, Lcom/auraudio/music/widget/CommonLinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, LM6/l2;->K:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 15
    .line 16
    iget-object v1, p0, LM6/l2;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 17
    .line 18
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LM6/l2;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 22
    .line 23
    iget-object v1, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 29
    .line 30
    new-instance v1, LM6/g2;

    .line 31
    .line 32
    invoke-direct {v1, p0}, LM6/g2;-><init>(LM6/l2;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->setOnOptionClickListener(Landroid/view/View$OnClickListener;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 39
    .line 40
    new-instance v1, LM6/h2;

    .line 41
    .line 42
    invoke-direct {v1, p0}, LM6/h2;-><init>(LM6/l2;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->setOnItemClickListener(Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter$OnRecyclerItemClickListener;)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 49
    .line 50
    new-instance v1, LM6/i2;

    .line 51
    .line 52
    invoke-direct {v1, p0}, LM6/i2;-><init>(LM6/l2;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter$OnRecyclerViewItemLongClickListener;)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, LM6/l2;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 59
    .line 60
    iget-object v1, p0, LM6/l2;->C:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 61
    .line 62
    invoke-virtual {v1}, Lcom/auraudio/music/ui/widgets/PlayPositioningView;->getRecyclerScrollListener()Landroidx/recyclerview/widget/RecyclerView$t;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 67
    .line 68
    .line 69
    :cond_0
    return-void
.end method

.method private synthetic c2(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, LM6/l2;->x:Lt5/W;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/W;->onClickPlayAllButton()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic e2(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, LM6/l2;->x:Lt5/W;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/W;->onClickBatchModelButton()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic h2(Landroid/view/View;I)V
    .locals 7

    .line 1
    iget-object v0, p0, LM6/l2;->z:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->isShown()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v1, p0, LM6/l2;->x:Lt5/W;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    int-to-long v5, p2

    .line 16
    move-object v3, p1

    .line 17
    move v4, p2

    .line 18
    invoke-interface/range {v1 .. v6}, Lt5/p;->onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private synthetic i2()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private k2()V
    .locals 6

    .line 1
    iget-object v0, p0, LM6/l2;->x:Lt5/W;

    .line 2
    .line 3
    iget-object v1, p0, LM6/l2;->K:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, LM6/l2;->K:Landroidx/recyclerview/widget/LinearLayoutManager;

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
    invoke-interface {v0, v1, v2, v3}, Lt5/W;->moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I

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
    iget-object v1, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getItemCount()I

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
    iget-object v0, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getItemCount()I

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
    iget-object v1, p0, LM6/l2;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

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
    iget-object v1, p0, LM6/l2;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 67
    .line 68
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_3
    iget-object v1, p0, LM6/l2;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 73
    .line 74
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    .line 75
    .line 76
    .line 77
    :goto_0
    return-void
.end method

.method private x(I)V
    .locals 4

    .line 1
    iget-object v0, p0, LM6/l2;->l:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const v2, 0x7f1306e6

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/4 v2, 0x1

    .line 19
    new-array v2, v2, [Ljava/lang/Object;

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    aput-object p1, v2, v3

    .line 23
    .line 24
    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public static synthetic y1(LM6/l2;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM6/l2;->e2(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z1(LM6/l2;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM6/l2;->h2(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public F0(ILcom/auraudio/music/smartplayer/meta/playlist/Playlist;Z)I
    .locals 0

    .line 1
    iget-object p2, p0, LM6/l2;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/fragment/L0;->getPositionForSection(ILcom/auraudio/music/smartplayer/medialist/MediaList;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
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

.method public final V1()V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, LM6/l2;->p:I

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LM6/l2;->s:Z

    .line 6
    .line 7
    iput-boolean v0, p0, LM6/l2;->t:Z

    .line 8
    .line 9
    iget-object v0, p0, LM6/l2;->q:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LM6/l2;->r:Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetFavData()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public W1()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/l2;->r:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, LM6/l2;->V1()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public X(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemChanged(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Z1()V
    .locals 3

    .line 1
    new-instance v0, LM6/l2$d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LM6/l2$d;-><init>(LM6/l2;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, LM6/l2;->v:LM6/l2$d;

    .line 7
    .line 8
    new-instance v0, Landroid/content/IntentFilter;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "com.auraudio.music.delete.db.my"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, LM6/l2;->e:Landroid/app/Activity;

    .line 19
    .line 20
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iget-object v2, p0, LM6/l2;->v:LM6/l2$d;

    .line 25
    .line 26
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public b(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/l2;->I:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b2(Landroid/view/View;)V
    .locals 4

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
    iput-object v0, p0, LM6/l2;->y:Landroid/view/View;

    .line 12
    .line 13
    const v0, 0x7f0a01f7

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, LM6/l2;->z:Landroid/view/View;

    .line 21
    .line 22
    const v0, 0x7f0a0564

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 30
    .line 31
    iput-object v0, p0, LM6/l2;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setFastScrollEnabled(Z)V

    .line 35
    .line 36
    .line 37
    const v0, 0x7f0a001b

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroid/widget/ProgressBar;

    .line 45
    .line 46
    iput-object v0, p0, LM6/l2;->c:Landroid/widget/ProgressBar;

    .line 47
    .line 48
    const v0, 0x7f0a07bb

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Lcom/auraudio/music/sortlistview/SideBar;

    .line 56
    .line 57
    iput-object v0, p0, LM6/l2;->f:Lcom/auraudio/music/sortlistview/SideBar;

    .line 58
    .line 59
    const v0, 0x7f0a0254

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, Landroid/widget/TextView;

    .line 67
    .line 68
    iget-object v2, p0, LM6/l2;->f:Lcom/auraudio/music/sortlistview/SideBar;

    .line 69
    .line 70
    invoke-virtual {v2, v0}, Lcom/auraudio/music/sortlistview/SideBar;->setTextView(Landroid/widget/TextView;)V

    .line 71
    .line 72
    .line 73
    new-instance v0, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 74
    .line 75
    iget-object v2, p0, LM6/l2;->e:Landroid/app/Activity;

    .line 76
    .line 77
    const/4 v3, 0x0

    .line 78
    invoke-direct {v0, v2, v3}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 79
    .line 80
    .line 81
    iput-object v0, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 82
    .line 83
    iget v2, p0, LM6/l2;->w:I

    .line 84
    .line 85
    invoke-virtual {v0, v2}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->setDataSource(I)V

    .line 86
    .line 87
    .line 88
    const v0, 0x7f0a048d

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 96
    .line 97
    .line 98
    const v2, 0x7f0a0a20

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    check-cast v2, Landroid/widget/ImageView;

    .line 106
    .line 107
    iput-object v2, p0, LM6/l2;->j:Landroid/widget/ImageView;

    .line 108
    .line 109
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    iget-object v3, p0, LM6/l2;->j:Landroid/widget/ImageView;

    .line 114
    .line 115
    invoke-virtual {v2, v3, v1}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 116
    .line 117
    .line 118
    const v1, 0x7f0a0a23

    .line 119
    .line 120
    .line 121
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    check-cast v1, Landroid/widget/TextView;

    .line 126
    .line 127
    iput-object v1, p0, LM6/l2;->I:Landroid/widget/TextView;

    .line 128
    .line 129
    invoke-static {}, LR4/i;->n()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 134
    .line 135
    .line 136
    const v1, 0x7f0a0a1e

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    check-cast v1, Landroid/widget/ImageView;

    .line 144
    .line 145
    iput-object v1, p0, LM6/l2;->k:Landroid/widget/ImageView;

    .line 146
    .line 147
    const v1, 0x7f0a0a21

    .line 148
    .line 149
    .line 150
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    check-cast v1, Landroid/widget/TextView;

    .line 155
    .line 156
    iput-object v1, p0, LM6/l2;->l:Landroid/widget/TextView;

    .line 157
    .line 158
    const v1, 0x7f0a0a1f

    .line 159
    .line 160
    .line 161
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    check-cast v1, Landroid/widget/ImageView;

    .line 166
    .line 167
    const/16 v2, 0x8

    .line 168
    .line 169
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 170
    .line 171
    .line 172
    const v1, 0x7f0a045a

    .line 173
    .line 174
    .line 175
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    check-cast v1, Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 180
    .line 181
    iput-object v1, p0, LM6/l2;->C:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 182
    .line 183
    new-instance v2, LM6/l2$a;

    .line 184
    .line 185
    invoke-direct {v2, p0}, LM6/l2$a;-><init>(LM6/l2;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 189
    .line 190
    .line 191
    invoke-direct {p0}, LM6/l2;->a2()V

    .line 192
    .line 193
    .line 194
    invoke-direct {p0}, LM6/l2;->X1()V

    .line 195
    .line 196
    .line 197
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    iput-object p1, p0, LM6/l2;->E:Landroid/view/View;

    .line 202
    .line 203
    if-eqz p1, :cond_1

    .line 204
    .line 205
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 206
    .line 207
    .line 208
    move-result p1

    .line 209
    iput p1, p0, LM6/l2;->H:I

    .line 210
    .line 211
    :cond_1
    return-void
.end method

.method public e()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, LM6/l2;->y:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public e1(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/l2;->b:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setSelection(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final synthetic f2(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/l2;->x:Lt5/W;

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

.method public g()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, LM6/l2;->z:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public final synthetic g2(Landroid/view/View;I)V
    .locals 6

    .line 1
    iget-object v0, p0, LM6/l2;->x:Lt5/W;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    int-to-long v4, p2

    .line 5
    move-object v2, p1

    .line 6
    move v3, p2

    .line 7
    invoke-interface/range {v0 .. v5}, Lt5/p;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
    .locals 1

    .line 1
    iget-object v0, p0, LM6/l2;->x:Lt5/W;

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

.method public i(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/l2;->E:Landroid/view/View;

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
    iget v0, p0, LM6/l2;->H:I

    .line 2
    .line 3
    return v0
.end method

.method public final synthetic j2()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/l2;->c:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 9
    .line 10
    iget-object v1, p0, LM6/l2;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->setMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getItemCount()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-direct {p0, v0}, LM6/l2;->x(I)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public l2()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/l2;->q:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_2

    .line 10
    .line 11
    iget-object v0, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    iget-object v0, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-lez v0, :cond_2

    .line 30
    .line 31
    iget-object v0, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    iget-object v1, p0, LM6/l2;->q:Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-le v0, v1, :cond_0

    .line 48
    .line 49
    iget-object v0, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 50
    .line 51
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iget-object v1, p0, LM6/l2;->q:Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeAllByIndex(Ljava/util/List;)I

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, LM6/l2;->V1()V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    if-eqz v0, :cond_1

    .line 69
    .line 70
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    if-eqz v0, :cond_1

    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clearPlayedState()V

    .line 80
    .line 81
    .line 82
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->clear()V

    .line 91
    .line 92
    .line 93
    :cond_1
    iget-object v0, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 94
    .line 95
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    iget-object v1, p0, LM6/l2;->q:Ljava/util/ArrayList;

    .line 100
    .line 101
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeAllByIndex(Ljava/util/List;)I

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0}, LM6/l2;->V1()V

    .line 105
    .line 106
    .line 107
    :cond_2
    :goto_0
    return-void
.end method

.method public m2()V
    .locals 2

    .line 1
    iget v0, p0, LM6/l2;->p:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-lez v0, :cond_0

    .line 25
    .line 26
    iget-object v0, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getmMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget v1, p0, LM6/l2;->p:I

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->remove(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, LM6/l2;->V1()V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method

.method public n2()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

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

.method public o(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->setLoadingItem(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o0()Lcom/auraudio/music/sortlistview/SideBar;
    .locals 1

    .line 1
    iget-object v0, p0, LM6/l2;->f:Lcom/auraudio/music/sortlistview/SideBar;

    .line 2
    .line 3
    return-object v0
.end method

.method public o2(I)V
    .locals 1

    .line 1
    iget v0, p0, LM6/l2;->w:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput p1, p0, LM6/l2;->w:I

    .line 6
    .line 7
    iget-object v0, p0, LM6/l2;->x:Lt5/W;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0, p1}, Lt5/W;->updateDataSource(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v0, "setDataSource mDatas_Source:"

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    iget v0, p0, LM6/l2;->w:I

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const-string v0, "lwp"

    .line 34
    .line 35
    invoke-static {v0, p1}, Lcom/activeandroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public onAttach(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/ui/fragment/L0;->onAttach(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM6/l2;->e:Landroid/app/Activity;

    .line 5
    .line 6
    return-void
.end method

.method public onAudioPlayComplete(Lcom/auraudio/music/smartplayer/event/OnAudioPlayComplete;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "onPlayPreCook Statistics visible:"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getUserVisibleHint()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v0, " ;mData_Source:"

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget v0, p0, LM6/l2;->w:I

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-string v0, "Statistics"

    .line 33
    .line 34
    invoke-static {v0, p1}, Lcom/activeandroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    iget p1, p0, LM6/l2;->w:I

    .line 38
    .line 39
    const/4 v0, 0x4

    .line 40
    if-ne p1, v0, :cond_0

    .line 41
    .line 42
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getUserVisibleHint()Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_0

    .line 47
    .line 48
    invoke-virtual {p0}, LM6/l2;->onResume()V

    .line 49
    .line 50
    .line 51
    :cond_0
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    iget v0, p0, LM6/l2;->D:I

    .line 2
    .line 3
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iput v1, p0, LM6/l2;->D:I

    .line 8
    .line 9
    invoke-virtual {p0}, LM6/l2;->n2()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, LM6/l2;->x:Lt5/W;

    .line 13
    .line 14
    invoke-interface {v0}, Lt5/W;->removeScanFileListener()V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 18
    .line 19
    .line 20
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
    iput-object p1, p0, LM6/l2;->a:Landroid/view/View;

    .line 10
    .line 11
    iget-object p1, p0, LM6/l2;->x:Lt5/W;

    .line 12
    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    new-instance p1, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;

    .line 16
    .line 17
    invoke-direct {p1}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, LM6/l2;->x:Lt5/W;

    .line 21
    .line 22
    :cond_0
    iget-object p1, p0, LM6/l2;->a:Landroid/view/View;

    .line 23
    .line 24
    invoke-virtual {p0, p1}, LM6/l2;->b2(Landroid/view/View;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, LM6/l2;->x:Lt5/W;

    .line 28
    .line 29
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    iget p3, p0, LM6/l2;->w:I

    .line 34
    .line 35
    invoke-interface {p1, p0, p2, p3}, Lt5/W;->getView(Lt5/W$a;Landroid/app/Activity;I)V

    .line 36
    .line 37
    .line 38
    iget p1, p0, LM6/l2;->w:I

    .line 39
    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    iget-object p2, p0, LM6/l2;->x:Lt5/W;

    .line 43
    .line 44
    if-eqz p2, :cond_1

    .line 45
    .line 46
    invoke-interface {p2, p1}, Lt5/W;->updateDataSource(I)V

    .line 47
    .line 48
    .line 49
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 52
    .line 53
    .line 54
    const-string p2, "onCreateView mDatas_Source:"

    .line 55
    .line 56
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    iget p2, p0, LM6/l2;->w:I

    .line 60
    .line 61
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    const-string p2, "lwp"

    .line 69
    .line 70
    invoke-static {p2, p1}, Lcom/activeandroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, LM6/l2;->Z1()V

    .line 74
    .line 75
    .line 76
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    iget-object p1, p0, LM6/l2;->a:Landroid/view/View;

    .line 84
    .line 85
    return-object p1
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/l2;->v:LM6/l2$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LM6/l2;->e:Landroid/app/Activity;

    .line 6
    .line 7
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, LM6/l2;->v:LM6/l2$d;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, LM6/l2;->v:LM6/l2$d;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, LM6/l2;->x:Lt5/W;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-interface {v0}, Lt5/p;->onDestroy()V

    .line 24
    .line 25
    .line 26
    :cond_1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public onDestroyView()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/l2;->x:Lt5/W;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/W;->removeScanFileListener()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0}, LM6/y;->onDestroyView()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LM6/l2;->x:Lt5/W;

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
    if-nez p1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, LM6/l2;->v()V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->getItemCount()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-direct {p0, p1}, LM6/l2;->x(I)V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public onPause()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/l2;->n2()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Lcom/auraudio/music/ui/fragment/L0;->onPause()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onRecentPlayCook(Lcom/auraudio/music/smartplayer/event/OnPlayAfterCookEvent;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "onRecentPlayCook Statistics visible:"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getUserVisibleHint()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v0, " ;mData_Source:"

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget v0, p0, LM6/l2;->w:I

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-string v0, "Statistics"

    .line 33
    .line 34
    invoke-static {v0, p1}, Lcom/activeandroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    iget p1, p0, LM6/l2;->w:I

    .line 38
    .line 39
    const/4 v0, 0x3

    .line 40
    if-ne p1, v0, :cond_0

    .line 41
    .line 42
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getUserVisibleHint()Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_0

    .line 47
    .line 48
    invoke-virtual {p0}, LM6/l2;->onResume()V

    .line 49
    .line 50
    .line 51
    :cond_0
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->addPlayStateListener()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LM6/l2;->e:Landroid/app/Activity;

    .line 9
    .line 10
    new-instance v1, LM6/k2;

    .line 11
    .line 12
    invoke-direct {v1, p0}, LM6/k2;-><init>(LM6/l2;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget v0, p0, LM6/l2;->w:I

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-object v1, p0, LM6/l2;->x:Lt5/W;

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-interface {v1, v0}, Lt5/W;->updateDataSource(I)V

    .line 27
    .line 28
    .line 29
    :cond_1
    invoke-super {p0}, Lcom/auraudio/music/ui/fragment/L0;->onResume()V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public onStaticsAvailable(Ljava/lang/String;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "onStaticsAvailable Statistics visible:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getUserVisibleHint()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v1, " ;mData_Source:"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    iget v1, p0, LM6/l2;->w:I

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v1, "Statistics"

    .line 33
    .line 34
    invoke-static {v1, v0}, Lcom/activeandroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    iget v0, p0, LM6/l2;->w:I

    .line 38
    .line 39
    const/4 v1, 0x4

    .line 40
    if-ne v0, v1, :cond_0

    .line 41
    .line 42
    const-string v0, "onStaticsAvailable"

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_0

    .line 49
    .line 50
    iget-object p1, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 51
    .line 52
    const/4 v0, 0x1

    .line 53
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->setIsCurrentStatisticsFragment(Z)V

    .line 54
    .line 55
    .line 56
    :cond_0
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
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public setUserVisibleHint(Z)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, LM6/y;->setUserVisibleHint(Z)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string v1, "setUserVisibleHint isVisibleToUser:"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, " ;mCommonSongAdapter:"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v1, " mData_Source:"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    iget v1, p0, LM6/l2;->w:I

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const-string v1, "lwp"

    .line 42
    .line 43
    invoke-static {v1, v0}, Lcom/activeandroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 44
    .line 45
    .line 46
    if-eqz p1, :cond_1

    .line 47
    .line 48
    iget p1, p0, LM6/l2;->w:I

    .line 49
    .line 50
    const/4 v0, 0x4

    .line 51
    if-ne p1, v0, :cond_1

    .line 52
    .line 53
    iget-object p1, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 54
    .line 55
    const/4 v0, 0x1

    .line 56
    if-nez p1, :cond_0

    .line 57
    .line 58
    new-instance p1, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 59
    .line 60
    iget-object v1, p0, LM6/l2;->e:Landroid/app/Activity;

    .line 61
    .line 62
    const/4 v2, 0x0

    .line 63
    invoke-direct {p1, v1, v2}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 64
    .line 65
    .line 66
    iput-object p1, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 67
    .line 68
    iget v1, p0, LM6/l2;->w:I

    .line 69
    .line 70
    invoke-virtual {p1, v1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->setDataSource(I)V

    .line 71
    .line 72
    .line 73
    iget-object p1, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 74
    .line 75
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->setIsCurrentStatisticsFragment(Z)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->setIsCurrentStatisticsFragment(Z)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_1
    iget-object p1, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 84
    .line 85
    if-eqz p1, :cond_2

    .line 86
    .line 87
    const/4 v0, 0x0

    .line 88
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->setIsCurrentStatisticsFragment(Z)V

    .line 89
    .line 90
    .line 91
    :cond_2
    :goto_0
    return-void
.end method

.method public u(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LM6/l2;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {p0}, LM6/l2;->H0()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p1, p0, LM6/l2;->e:Landroid/app/Activity;

    .line 11
    .line 12
    new-instance v0, LM6/j2;

    .line 13
    .line 14
    invoke-direct {v0, p0}, LM6/j2;-><init>(LM6/l2;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public v()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LM6/l2;->j:Landroid/widget/ImageView;

    .line 6
    .line 7
    const v2, 0x7f0804ca

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->e0(Landroid/view/View;I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public w()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/l2;->d:Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/AudioListRecyclerAdapter;->setMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
