.class public Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lt5/v$a;
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$MyReceiver;
    }
.end annotation


# instance fields
.field public C:F

.field public D:F

.field public E:F

.field public H:F

.field public I:Z

.field public K:Z

.field public L:Ljava/lang/Thread;

.field public M:Ljava/lang/String;

.field public O:Ljava/lang/Runnable;

.field public Q:Ljava/lang/Runnable;

.field public T:Ljava/lang/Thread;

.field public a:Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;

.field public b:Lt5/v;

.field public c:Lcom/auraudio/music/ui/adapters3/j;

.field public d:Landroidx/recyclerview/widget/LinearLayoutManager;

.field public e:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public f:Landroid/widget/ImageButton;

.field public g:Landroid/widget/ImageButton;

.field public h:Landroid/widget/TextView;

.field public i:Landroid/widget/TextView;

.field public j:Landroid/view/View;

.field public k:Landroid/view/View;

.field public l:Landroid/widget/ImageView;

.field public m:Landroid/widget/ImageView;

.field public n:Landroid/widget/ImageView;

.field public o:Landroid/widget/TextView;

.field public p:Lcom/auraudio/music/widget/m;

.field public q:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

.field public r:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

.field public s:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$MyReceiver;

.field public t:Z

.field public u:Landroid/view/View;

.field public v:I

.field public w:Landroid/view/View;

.field public x:I

.field public y:J

.field public z:J


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->t:Z

    .line 6
    .line 7
    const/4 v1, -0x1

    .line 8
    iput v1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->v:I

    .line 9
    .line 10
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->I:Z

    .line 11
    .line 12
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->K:Z

    .line 13
    .line 14
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->u4()V

    return-void
.end method

.method public static synthetic A4(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->restartApp()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->B4()V

    return-void
.end method

.method public static synthetic C3(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->x4(Landroid/content/DialogInterface;I)V

    return-void
.end method

.method public static synthetic D3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->n4(Landroid/view/View;I)V

    return-void
.end method

.method public static synthetic E3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->s4(I)V

    return-void
.end method

.method private E4()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->O3()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/Thread;

    .line 5
    .line 6
    new-instance v1, LB4/y1;

    .line 7
    .line 8
    invoke-direct {v1, p0}, LB4/y1;-><init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->T:Ljava/lang/Thread;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static synthetic F3(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->z4(Landroid/content/DialogInterface;I)V

    return-void
.end method

.method public static synthetic G3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;Landroid/view/View;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->l4(Landroid/view/View;)Z

    move-result p0

    return p0
.end method

.method public static synthetic H3(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->A4(Landroid/content/DialogInterface;I)V

    return-void
.end method

.method private H4()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->reload()V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, LB4/B1;

    .line 21
    .line 22
    invoke-direct {v1, p0}, LB4/B1;-><init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V

    .line 23
    .line 24
    .line 25
    const-wide/16 v2, 0x3e8

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public static synthetic I3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->m4(Landroid/view/View;I)V

    return-void
.end method

.method public static synthetic J3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->q4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic K3(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->w4(Landroid/content/DialogInterface;I)V

    return-void
.end method

.method public static synthetic L3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->p4(Z)V

    return-void
.end method

.method public static synthetic M3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->r4(I)V

    return-void
.end method

.method private N3()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->L:Ljava/lang/Thread;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->L:Ljava/lang/Thread;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public static synthetic P3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->H4()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic Q3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;Landroid/widget/TextView;Ljava/lang/String;I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->g4(Landroid/widget/TextView;Ljava/lang/String;I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic R3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->y:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic S3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->C:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic T3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;F)F
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->C:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic U3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)F
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->D:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic V3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;F)F
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->D:F

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic W3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->I:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic X3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->I:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic Y3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->K:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic Z3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->K:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic a4(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->d4(Landroid/view/MotionEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic b4(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)Lcom/auraudio/music/ui/widgets/PlayPositioningView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->r:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c4(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->x(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private h4()Ljava/lang/Runnable;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->Q:Ljava/lang/Runnable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$h;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$h;-><init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->Q:Ljava/lang/Runnable;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->Q:Ljava/lang/Runnable;

    .line 13
    .line 14
    return-object v0
.end method

.method private i4()Ljava/lang/Runnable;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->O:Ljava/lang/Runnable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$g;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$g;-><init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->O:Ljava/lang/Runnable;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->O:Ljava/lang/Runnable;

    .line 13
    .line 14
    return-object v0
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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->p:Lcom/auraudio/music/widget/m;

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
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->p:Lcom/auraudio/music/widget/m;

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
    const v1, 0x7f0a01c7

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->u:Landroid/view/View;

    .line 34
    .line 35
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_0

    .line 40
    .line 41
    const/16 v1, 0x8

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const/4 v1, 0x0

    .line 48
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 49
    .line 50
    .line 51
    :goto_0
    return-void
.end method

.method private initButtonListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->f:Landroid/widget/ImageButton;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->g:Landroid/widget/ImageButton;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->l:Landroid/widget/ImageView;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->m:Landroid/widget/ImageView;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    .line 20
    .line 21
    const v0, 0x7f0a0a23

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->r:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 32
    .line 33
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->i:Landroid/widget/TextView;

    .line 37
    .line 38
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->h:Landroid/widget/TextView;

    .line 42
    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    new-instance v1, LB4/z1;

    .line 46
    .line 47
    invoke-direct {v1, p0}, LB4/z1;-><init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    return-void
.end method

.method private initPresenter()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 7
    .line 8
    invoke-interface {v0, p0, p0}, Lt5/v;->setView(Lt5/v$a;Landroid/app/Activity;)V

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->q:Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 11
    .line 12
    new-instance v1, LB4/m1;

    .line 13
    .line 14
    invoke-direct {v1, p0}, LB4/m1;-><init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->j:Landroid/view/View;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->k:Landroid/view/View;

    .line 37
    .line 38
    const v0, 0x7f0a03e9

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Landroid/widget/ImageButton;

    .line 46
    .line 47
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->f:Landroid/widget/ImageButton;

    .line 48
    .line 49
    const/4 v1, 0x1

    .line 50
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->f:Landroid/widget/ImageButton;

    .line 54
    .line 55
    const v2, 0x7f1300fa

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 63
    .line 64
    .line 65
    const v0, 0x7f0a03ed

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    check-cast v0, Landroid/widget/ImageButton;

    .line 73
    .line 74
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->g:Landroid/widget/ImageButton;

    .line 75
    .line 76
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->g:Landroid/widget/ImageButton;

    .line 81
    .line 82
    const v3, 0x7f08049d

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v2, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 86
    .line 87
    .line 88
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->g:Landroid/widget/ImageButton;

    .line 89
    .line 90
    const/4 v2, 0x0

    .line 91
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 92
    .line 93
    .line 94
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->g:Landroid/widget/ImageButton;

    .line 95
    .line 96
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 97
    .line 98
    .line 99
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->g:Landroid/widget/ImageButton;

    .line 100
    .line 101
    const v3, 0x7f130103

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    invoke-virtual {v0, v3}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 109
    .line 110
    .line 111
    const v0, 0x7f0a094a

    .line 112
    .line 113
    .line 114
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    check-cast v0, Landroid/widget/TextView;

    .line 119
    .line 120
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->h:Landroid/widget/TextView;

    .line 121
    .line 122
    const v0, 0x7f0a06ee

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    check-cast v0, Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;

    .line 130
    .line 131
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->a:Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;

    .line 132
    .line 133
    const v0, 0x7f0a0a1e

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    check-cast v0, Landroid/widget/ImageView;

    .line 141
    .line 142
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->l:Landroid/widget/ImageView;

    .line 143
    .line 144
    const v0, 0x7f0a0a20

    .line 145
    .line 146
    .line 147
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    check-cast v0, Landroid/widget/ImageView;

    .line 152
    .line 153
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->m:Landroid/widget/ImageView;

    .line 154
    .line 155
    const v0, 0x7f0a0a21

    .line 156
    .line 157
    .line 158
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    check-cast v0, Landroid/widget/TextView;

    .line 163
    .line 164
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->o:Landroid/widget/TextView;

    .line 165
    .line 166
    const v0, 0x7f0a0a1f

    .line 167
    .line 168
    .line 169
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    check-cast v0, Landroid/widget/ImageView;

    .line 174
    .line 175
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->n:Landroid/widget/ImageView;

    .line 176
    .line 177
    const/16 v3, 0x8

    .line 178
    .line 179
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 180
    .line 181
    .line 182
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    iget-object v4, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->m:Landroid/widget/ImageView;

    .line 187
    .line 188
    invoke-virtual {v0, v4, v2}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 189
    .line 190
    .line 191
    const v0, 0x7f0a0a23

    .line 192
    .line 193
    .line 194
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    check-cast v0, Landroid/widget/TextView;

    .line 199
    .line 200
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->i:Landroid/widget/TextView;

    .line 201
    .line 202
    invoke-static {}, LR4/i;->n()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 207
    .line 208
    .line 209
    const v0, 0x7f0a045a

    .line 210
    .line 211
    .line 212
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    check-cast v0, Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 217
    .line 218
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->r:Lcom/auraudio/music/ui/widgets/PlayPositioningView;

    .line 219
    .line 220
    const v0, 0x7f0a048d

    .line 221
    .line 222
    .line 223
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->w:Landroid/view/View;

    .line 228
    .line 229
    if-eqz v0, :cond_0

    .line 230
    .line 231
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 232
    .line 233
    .line 234
    move-result v0

    .line 235
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->x:I

    .line 236
    .line 237
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->k4()V

    .line 238
    .line 239
    .line 240
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->initButtonListener()V

    .line 241
    .line 242
    .line 243
    const v0, 0x7f0a091b

    .line 244
    .line 245
    .line 246
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    check-cast v0, Landroid/widget/TextView;

    .line 251
    .line 252
    if-eqz v0, :cond_1

    .line 253
    .line 254
    invoke-virtual {v0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 255
    .line 256
    .line 257
    move-result-object v2

    .line 258
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setFlags(I)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {v0}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 262
    .line 263
    .line 264
    move-result-object v2

    .line 265
    invoke-virtual {v2, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 266
    .line 267
    .line 268
    new-instance v1, LB4/n1;

    .line 269
    .line 270
    invoke-direct {v1, p0}, LB4/n1;-><init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 274
    .line 275
    .line 276
    :cond_1
    return-void
.end method

.method private j4()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->h:Landroid/widget/TextView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->f:Landroid/widget/ImageButton;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->g:Landroid/widget/ImageButton;

    .line 13
    .line 14
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private k4()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->a:Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/ui/adapters3/j;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/adapters3/j;-><init>(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->c:Lcom/auraudio/music/ui/adapters3/j;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$g;->setHasStableIds(Z)V

    .line 15
    .line 16
    .line 17
    new-instance v0, Lcom/auraudio/music/widget/CommonLinearLayoutManager;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/CommonLinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->d:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->c:Lcom/auraudio/music/ui/adapters3/j;

    .line 25
    .line 26
    new-instance v1, LB4/v1;

    .line 27
    .line 28
    invoke-direct {v1, p0}, LB4/v1;-><init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters3/j;->setOnItemClickListener(Lcom/auraudio/music/ui/adapters3/j$e;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->c:Lcom/auraudio/music/ui/adapters3/j;

    .line 35
    .line 36
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$c;

    .line 37
    .line 38
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$c;-><init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters3/j;->setOnItemClickListener(Lcom/auraudio/music/ui/adapters3/j$e;)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->c:Lcom/auraudio/music/ui/adapters3/j;

    .line 45
    .line 46
    new-instance v1, LB4/w1;

    .line 47
    .line 48
    invoke-direct {v1, p0}, LB4/w1;-><init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters3/j;->setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters3/j$f;)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->c:Lcom/auraudio/music/ui/adapters3/j;

    .line 55
    .line 56
    new-instance v1, LB4/x1;

    .line 57
    .line 58
    invoke-direct {v1, p0}, LB4/x1;-><init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters3/j;->setOnOptionClickListener(Landroid/view/View$OnClickListener;)V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->a:Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;

    .line 65
    .line 66
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->d:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->a:Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;

    .line 72
    .line 73
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->c:Lcom/auraudio/music/ui/adapters3/j;

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->a:Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;

    .line 79
    .line 80
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$d;

    .line 81
    .line 82
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$d;-><init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 86
    .line 87
    .line 88
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->a:Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;

    .line 89
    .line 90
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$e;

    .line 91
    .line 92
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$e;-><init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 96
    .line 97
    .line 98
    return-void
.end method

.method private synthetic m4(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lt5/v;->onItemClick(Landroid/view/View;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic q4(Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-static {p1}, LP6/r1;->y(I)V

    .line 3
    .line 4
    .line 5
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-interface {p1}, Lt5/v;->onBackPressed()V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 13
    .line 14
    invoke-interface {p1}, Lt5/v;->showTracksDialog()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method private removeBottomPlayBar()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->p:Lcom/auraudio/music/widget/m;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->p:Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->D4(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->v4()V

    return-void
.end method

.method private synthetic v4()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->c:Lcom/auraudio/music/ui/adapters3/j;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->C4(I)V

    return-void
.end method

.method public static synthetic w4(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    return-void
.end method

.method private x(I)V
    .locals 1

    .line 1
    new-instance v0, LB4/t1;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LB4/t1;-><init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->t4(I)V

    return-void
.end method

.method public static synthetic x4(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->restartApp()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->y4()V

    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->o4(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic z4(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final synthetic B4()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->isInitHasFilePermission()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 8
    .line 9
    check-cast v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->isCurrentUsb()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 18
    .line 19
    check-cast v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    new-instance v0, Landroid/app/AlertDialog$Builder;

    .line 28
    .line 29
    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    const v1, 0x7f1306da

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(I)Landroid/app/AlertDialog$Builder;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const v1, 0x7f130506

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setMessage(I)Landroid/app/AlertDialog$Builder;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    new-instance v1, LB4/r1;

    .line 47
    .line 48
    invoke-direct {v1}, LB4/r1;-><init>()V

    .line 49
    .line 50
    .line 51
    const v2, 0x7f130505

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v2, v1}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    new-instance v1, LB4/s1;

    .line 59
    .line 60
    invoke-direct {v1}, LB4/s1;-><init>()V

    .line 61
    .line 62
    .line 63
    const v2, 0x7f130504

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v2, v1}, Landroid/app/AlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    .line 71
    .line 72
    .line 73
    :cond_0
    return-void
.end method

.method public final synthetic C4(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->o:Landroid/widget/TextView;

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

.method public final synthetic D4(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->c:Lcom/auraudio/music/ui/adapters3/j;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters3/j;->i(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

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
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public F4(II)I
    .locals 4

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->a:Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;

    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    add-int/lit8 v1, v1, -0x1

    .line 13
    .line 14
    :goto_0
    if-ltz v1, :cond_1

    .line 15
    .line 16
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->a:Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;

    .line 17
    .line 18
    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    invoke-virtual {v2, v0}, Landroid/view/View;->getHitRect(Landroid/graphics/Rect;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, p1, p2}, Landroid/graphics/Rect;->contains(II)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_0

    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->d:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 38
    .line 39
    invoke-virtual {p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    add-int/2addr p1, v1

    .line 44
    return p1

    .line 45
    :cond_0
    add-int/lit8 v1, v1, -0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    const/4 p1, -0x1

    .line 49
    return p1
.end method

.method public G4()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$MyReceiver;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$MyReceiver;-><init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->s:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$MyReceiver;

    .line 7
    .line 8
    new-instance v0, Landroid/content/IntentFilter;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "com.auraudio.music.sdCard.refresh"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->s:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$MyReceiver;

    .line 23
    .line 24
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final I4()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->h:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$b;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public J4()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->s:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$MyReceiver;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->s:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$MyReceiver;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->s:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$MyReceiver;

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final O3()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->T:Ljava/lang/Thread;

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
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->T:Ljava/lang/Thread;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public Q1(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->e:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->N3()V

    .line 4
    .line 5
    .line 6
    new-instance p2, Lcom/auraudio/music/tools/SongCounter;

    .line 7
    .line 8
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$f;

    .line 9
    .line 10
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$f;-><init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {p2, v0}, Lcom/auraudio/music/tools/SongCounter;-><init>(Lcom/auraudio/music/tools/SongCounter$ICount;)V

    .line 14
    .line 15
    .line 16
    iput-object p2, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->L:Ljava/lang/Thread;

    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/Thread;->start()V

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->c:Lcom/auraudio/music/ui/adapters3/j;

    .line 22
    .line 23
    invoke-virtual {p2, p1}, Lcom/auraudio/music/ui/adapters3/j;->h(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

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
    const/4 p2, 0x4

    .line 36
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method public b(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->i:Landroid/widget/TextView;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->a:Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d4(Landroid/view/MotionEvent;)Z
    .locals 5

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iput-wide v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->z:J

    .line 6
    .line 7
    iget-wide v2, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->y:J

    .line 8
    .line 9
    sub-long/2addr v0, v2

    .line 10
    const-wide/16 v2, 0x15e

    .line 11
    .line 12
    cmp-long v4, v0, v2

    .line 13
    .line 14
    if-lez v4, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->E:F

    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    iput p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->H:F

    .line 27
    .line 28
    iget p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->E:F

    .line 29
    .line 30
    iget v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->C:F

    .line 31
    .line 32
    sub-float/2addr p1, v0

    .line 33
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    const/high16 v0, 0x41a00000    # 20.0f

    .line 38
    .line 39
    cmpg-float p1, p1, v0

    .line 40
    .line 41
    if-gez p1, :cond_0

    .line 42
    .line 43
    iget p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->H:F

    .line 44
    .line 45
    iget v1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->D:F

    .line 46
    .line 47
    sub-float/2addr p1, v1

    .line 48
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    cmpg-float p1, p1, v0

    .line 53
    .line 54
    if-gez p1, :cond_0

    .line 55
    .line 56
    const/4 p1, 0x1

    .line 57
    return p1

    .line 58
    :cond_0
    const/4 p1, 0x0

    .line 59
    return p1
.end method

.method public e()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->j:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e4()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->clearCache()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final f4()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->hasFilePermission()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->H4()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance v0, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;-><init>(Landroid/app/Activity;)V

    .line 14
    .line 15
    .line 16
    const v1, 0x7f130502

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const v2, 0x7f130799

    .line 24
    .line 25
    .line 26
    invoke-static {p0, v2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    new-instance v3, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$a;

    .line 31
    .line 32
    invoke-direct {v3, p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->checkPermissionsAndAcquire(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/helpers/AcquirePermissionsHelper$PermissionsCallBack;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public g()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->k:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g4(Landroid/widget/TextView;Ljava/lang/String;I)Ljava/lang/String;
    .locals 11

    .line 1
    invoke-virtual {p1}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    mul-int/lit8 v1, p3, 0x2

    .line 10
    .line 11
    int-to-float v1, v1

    .line 12
    cmpg-float v0, v0, v1

    .line 13
    .line 14
    if-gez v0, :cond_0

    .line 15
    .line 16
    return-object p2

    .line 17
    :cond_0
    new-instance v7, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    .line 22
    const/4 v8, 0x0

    .line 23
    const/4 v0, 0x0

    .line 24
    const/4 v9, 0x0

    .line 25
    :goto_0
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-ge v0, v1, :cond_1

    .line 30
    .line 31
    add-int v10, v0, v9

    .line 32
    .line 33
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    int-to-float v5, p3

    .line 38
    const/4 v6, 0x0

    .line 39
    const/4 v4, 0x1

    .line 40
    move-object v0, p1

    .line 41
    move-object v1, p2

    .line 42
    move v2, v9

    .line 43
    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Paint;->breakText(Ljava/lang/CharSequence;IIZF[F)I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    add-int/2addr v0, v9

    .line 48
    invoke-virtual {p2, v9, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-interface {v7, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move v9, v0

    .line 56
    move v0, v10

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    invoke-interface {v7, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    check-cast p2, Ljava/lang/String;

    .line 63
    .line 64
    new-instance p3, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    add-int/lit8 v0, v0, -0x3

    .line 74
    .line 75
    invoke-virtual {p2, v8, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    const-string p2, "..."

    .line 83
    .line 84
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 92
    .line 93
    .line 94
    move-result p3

    .line 95
    add-int/lit8 p3, p3, -0x1

    .line 96
    .line 97
    invoke-interface {v7, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p3

    .line 101
    check-cast p3, Ljava/lang/String;

    .line 102
    .line 103
    invoke-virtual {p1, p3}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    float-to-int v0, v0

    .line 108
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    add-int/lit8 v1, v1, -0x2

    .line 113
    .line 114
    invoke-interface {v7, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    move-object v7, v1

    .line 119
    check-cast v7, Ljava/lang/String;

    .line 120
    .line 121
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 122
    .line 123
    .line 124
    move-result v3

    .line 125
    int-to-float v5, v0

    .line 126
    const/4 v6, 0x0

    .line 127
    const/4 v2, 0x0

    .line 128
    const/4 v4, 0x1

    .line 129
    move-object v0, p1

    .line 130
    move-object v1, v7

    .line 131
    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Paint;->breakText(Ljava/lang/CharSequence;IIZF[F)I

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    new-instance v0, Ljava/lang/StringBuilder;

    .line 136
    .line 137
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v7, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    new-instance p3, Ljava/lang/StringBuilder;

    .line 155
    .line 156
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    return-object p1
.end method

.method public h(Ljava/lang/String;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->h:Landroid/widget/TextView;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->h:Landroid/widget/TextView;

    .line 10
    .line 11
    const v1, 0x7f130737

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->M:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->I4()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public i(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->w:Landroid/view/View;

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
    iget v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->x:I

    .line 2
    .line 3
    return v0
.end method

.method public k()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->h4()Ljava/lang/Runnable;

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
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->i4()Ljava/lang/Runnable;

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

.method public final synthetic l4(Landroid/view/View;)Z
    .locals 1

    .line 1
    :try_start_0
    const-string p1, "clipboard"

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroid/content/ClipboardManager;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->M:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/content/ClipboardManager;->setText(Ljava/lang/CharSequence;)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const v0, 0x7f1301b3

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    const/4 p1, 0x0

    .line 34
    return p1
.end method

.method public n(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->e:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    invoke-direct {p0, v0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->x(I)V

    .line 12
    .line 13
    .line 14
    new-instance v0, LB4/A1;

    .line 15
    .line 16
    invoke-direct {v0, p0, p1}, LB4/A1;-><init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final synthetic n4(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lt5/v;->onItemLongClick(Landroid/view/View;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic o4(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lt5/v;->onClickOptionButton(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    :try_start_0
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->onActivityResult(IILandroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    goto :goto_0

    .line 8
    :catchall_0
    move-exception p1

    .line 9
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 10
    .line 11
    .line 12
    :goto_0
    return-void
.end method

.method public onBackPressed()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/v;->onBackPressed()V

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-interface {p1}, Lt5/v;->onClickPlayRandomButton()V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :sswitch_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-interface {p1}, Lt5/v;->onClickPlayAllMusicButton()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :sswitch_2
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 26
    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    invoke-interface {p1}, Lt5/v;->onClickBatchModeButton()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :sswitch_3
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->E4()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :sswitch_4
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 38
    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    invoke-interface {p1}, Lt5/v;->onClickCloseButton()V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :sswitch_5
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 46
    .line 47
    if-eqz p1, :cond_0

    .line 48
    .line 49
    invoke-interface {p1}, Lt5/v;->onClickBackButton()V

    .line 50
    .line 51
    .line 52
    :cond_0
    :goto_0
    return-void

    .line 53
    :sswitch_data_0
    .sparse-switch
        0x7f0a03e9 -> :sswitch_5
        0x7f0a03ed -> :sswitch_4
        0x7f0a045a -> :sswitch_3
        0x7f0a0a1e -> :sswitch_2
        0x7f0a0a20 -> :sswitch_1
        0x7f0a0a23 -> :sswitch_0
    .end sparse-switch
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->v:I

    .line 2
    .line 3
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iput v1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->v:I

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->a:Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->c:Lcom/auraudio/music/ui/adapters3/j;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->initBottomPlayBar()V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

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
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->initUI()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->initBottomPlayBar()V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->initPresenter()V

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->setActivity(Landroid/app/Activity;)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_0

    .line 38
    .line 39
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->j4()V

    .line 40
    .line 41
    .line 42
    :cond_0
    const p1, 0x7f0a01ec

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/v;->onDestroy()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->removeBottomPlayBar()V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->N3()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->O3()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->e4()V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->clearPlaylistTaskCache()V

    .line 30
    .line 31
    .line 32
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public onEvent(Ln5/d;)V
    .locals 3
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    instance-of v0, v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    if-eqz v0, :cond_1

    .line 5
    new-instance v0, Ljava/io/File;

    iget-object v1, p1, Ln5/d;->a:Ljava/lang/String;

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 6
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    .line 7
    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v2

    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 8
    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    check-cast v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    invoke-direct {v2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->updateDatas(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 10
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p1}, Lorg/greenrobot/eventbus/EventBus;->removeStickyEvent(Ljava/lang/Object;)Z

    :cond_1
    return-void
.end method

.method public onEvent(Ln5/e;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p1}, Ln5/e;->a()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    if-eqz p1, :cond_0

    .line 3
    invoke-interface {p1}, Lt5/v;->refreshFileList()V

    :cond_0
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onPause()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->J4()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->c:Lcom/auraudio/music/ui/adapters3/j;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->removePlayStateListener()V

    .line 12
    .line 13
    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->t:Z

    .line 16
    .line 17
    return-void
.end method

.method public onResume()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->G4()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->c:Lcom/auraudio/music/ui/adapters3/j;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->addPlayStateListener()V

    .line 12
    .line 13
    .line 14
    new-instance v0, LB4/k1;

    .line 15
    .line 16
    invoke-direct {v0, p0}, LB4/k1;-><init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->t:Z

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->t:Z

    .line 32
    .line 33
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->p:Lcom/auraudio/music/widget/m;

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->G0()V

    .line 36
    .line 37
    .line 38
    invoke-static {}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->hasFilePermission()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_2

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->f4()V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 49
    .line 50
    instance-of v0, v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 51
    .line 52
    if-eqz v0, :cond_3

    .line 53
    .line 54
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    new-instance v1, LB4/u1;

    .line 63
    .line 64
    invoke-direct {v1, p0}, LB4/u1;-><init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V

    .line 65
    .line 66
    .line 67
    const-wide/16 v2, 0x3e8

    .line 68
    .line 69
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 70
    .line 71
    .line 72
    :cond_3
    :goto_0
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lt5/v;->onStart()V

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 5
    .line 6
    invoke-interface {v0}, Lt5/v;->onStop()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final synthetic p4(Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 2
    .line 3
    invoke-interface {p1}, Lt5/v;->onClickBackButton()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic r4(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->a:Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic s4(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->a:Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->scrollToPosition(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic t4(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->a:Lcom/auraudio/music/ui/view/HIbyTvRecyclerView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->smoothScrollToPosition(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic u4()V
    .locals 6

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->d:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 8
    .line 9
    invoke-virtual {v3}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    iget-object v4, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->d:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 14
    .line 15
    invoke-virtual {v4}, Landroidx/recyclerview/widget/LinearLayoutManager;->findLastVisibleItemPosition()I

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    sget-object v5, Lcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;->RecyclerView:Lcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;

    .line 20
    .line 21
    invoke-interface {v2, v3, v4, v5}, Lt5/v;->moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    new-instance v3, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v4, "moveToPlaySelection , took:"

    .line 31
    .line 32
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 36
    .line 37
    .line 38
    move-result-wide v4

    .line 39
    sub-long/2addr v4, v0

    .line 40
    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_0

    .line 55
    .line 56
    return-void

    .line 57
    :cond_0
    const/4 v0, -0x1

    .line 58
    if-ne v2, v0, :cond_1

    .line 59
    .line 60
    return-void

    .line 61
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->c:Lcom/auraudio/music/ui/adapters3/j;

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters3/j;->getItemCount()I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    const/4 v1, 0x1

    .line 68
    if-lt v2, v0, :cond_2

    .line 69
    .line 70
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->c:Lcom/auraudio/music/ui/adapters3/j;

    .line 71
    .line 72
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters3/j;->getItemCount()I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    add-int/lit8 v2, v0, -0x1

    .line 77
    .line 78
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    const-string v3, "find_play_music_mode"

    .line 83
    .line 84
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    const/4 v5, 0x2

    .line 89
    invoke-virtual {v0, v3, v4, v5}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    new-instance v3, Ljava/lang/StringBuilder;

    .line 94
    .line 95
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 96
    .line 97
    .line 98
    const-string v4, "moveMode:"

    .line 99
    .line 100
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const-string v4, " ,selection:"

    .line 107
    .line 108
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    if-ne v1, v0, :cond_3

    .line 122
    .line 123
    new-instance v0, LB4/o1;

    .line 124
    .line 125
    invoke-direct {v0, p0, v2}, LB4/o1;-><init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;I)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 129
    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_3
    if-ne v5, v0, :cond_4

    .line 133
    .line 134
    new-instance v0, LB4/p1;

    .line 135
    .line 136
    invoke-direct {v0, p0, v2}, LB4/p1;-><init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;I)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 140
    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_4
    new-instance v0, LB4/q1;

    .line 144
    .line 145
    invoke-direct {v0, p0, v2}, LB4/q1;-><init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;I)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 149
    .line 150
    .line 151
    :goto_0
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->c:Lcom/auraudio/music/ui/adapters3/j;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic y4()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/APPSettingTool;->isInitHasFilePermission()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 8
    .line 9
    check-cast v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->isCurrentUsb()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 18
    .line 19
    check-cast v0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    new-instance v0, Landroid/app/AlertDialog$Builder;

    .line 28
    .line 29
    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    const v1, 0x7f1306da

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(I)Landroid/app/AlertDialog$Builder;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const v1, 0x7f130506

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setMessage(I)Landroid/app/AlertDialog$Builder;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    new-instance v1, LB4/C1;

    .line 47
    .line 48
    invoke-direct {v1}, LB4/C1;-><init>()V

    .line 49
    .line 50
    .line 51
    const v2, 0x7f130505

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v2, v1}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    new-instance v1, LB4/l1;

    .line 59
    .line 60
    invoke-direct {v1}, LB4/l1;-><init>()V

    .line 61
    .line 62
    .line 63
    const v2, 0x7f130504

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v2, v1}, Landroid/app/AlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    .line 71
    .line 72
    .line 73
    :cond_0
    return-void
.end method
