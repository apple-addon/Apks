.class public LM6/o;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM6/o$g;
    }
.end annotation


# instance fields
.field public a:Landroid/app/Activity;

.field public b:Landroid/view/View;

.field public c:Landroid/widget/ImageView;

.field public d:Landroid/graphics/Bitmap;

.field public e:Loa/c;

.field public f:LM6/o$g;

.field public g:Ljava/lang/String;

.field public h:I

.field public i:Lcom/auraudio/music/ui/lyric/b;

.field public j:Landroid/os/Handler;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, LM6/o;->g:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    iput v0, p0, LM6/o;->h:I

    .line 10
    .line 11
    new-instance v0, Landroid/os/Handler;

    .line 12
    .line 13
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LM6/o;->j:Landroid/os/Handler;

    .line 17
    .line 18
    return-void
.end method

.method private A1()V
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/music/ui/lyric/b;

    .line 2
    .line 3
    iget-object v1, p0, LM6/o;->a:Landroid/app/Activity;

    .line 4
    .line 5
    iget-object v2, p0, LM6/o;->b:Landroid/view/View;

    .line 6
    .line 7
    invoke-virtual {v2}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/lyric/b;-><init>(Landroid/app/Activity;Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, LM6/o;->i:Lcom/auraudio/music/ui/lyric/b;

    .line 15
    .line 16
    iget-object v1, p0, LM6/o;->b:Landroid/view/View;

    .line 17
    .line 18
    check-cast v1, Landroid/view/ViewGroup;

    .line 19
    .line 20
    new-instance v2, LM6/o$a;

    .line 21
    .line 22
    invoke-direct {v2, p0}, LM6/o$a;-><init>(LM6/o;)V

    .line 23
    .line 24
    .line 25
    new-instance v3, LM6/o$b;

    .line 26
    .line 27
    invoke-direct {v3, p0}, LM6/o$b;-><init>(LM6/o;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/ui/lyric/b;->b0(Landroid/view/ViewGroup;Landroid/view/View$OnClickListener;Lcom/auraudio/music/ui/lyric/b$n;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, LM6/o;->i:Lcom/auraudio/music/ui/lyric/b;

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/b;->z0()V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method private synthetic C1(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/o;->b:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v0, v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LM6/o;->b:Landroid/view/View;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    iput p1, v0, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v0, p0, LM6/o;->b:Landroid/view/View;

    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    instance-of v0, v0, Landroid/widget/LinearLayout$LayoutParams;

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    iget-object v0, p0, LM6/o;->b:Landroid/view/View;

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Landroid/widget/LinearLayout$LayoutParams;

    .line 43
    .line 44
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    iput p1, v0, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 49
    .line 50
    :cond_1
    :goto_0
    iget-object p1, p0, LM6/o;->b:Landroid/view/View;

    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method private H1()V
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
    iget-object v1, p0, LM6/o;->i:Lcom/auraudio/music/ui/lyric/b;

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPosition()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/lyric/b;->w0(I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public static synthetic s1(LM6/o;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM6/o;->C1(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic t1(LM6/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/o;->updateUI()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u1(LM6/o;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/o;->G1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private updateUI()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/o;->j:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, LM6/o$c;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LM6/o$c;-><init>(LM6/o;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic w1(LM6/o;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/o;->a:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x1(LM6/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/o;->H1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final B1()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/o;->f:LM6/o$g;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LM6/o$g;

    .line 6
    .line 7
    invoke-direct {v0, p0}, LM6/o$g;-><init>(LM6/o;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LM6/o;->f:LM6/o$g;

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, LM6/o;->f:LM6/o$g;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->registerStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public E1()V
    .locals 3

    .line 1
    iget-object v0, p0, LM6/o;->e:Loa/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const-wide/16 v0, 0x1

    .line 7
    .line 8
    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    invoke-static {v0, v1, v2}, Lja/B;->interval(JLjava/util/concurrent/TimeUnit;)Lja/B;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v1, LM6/o$f;

    .line 31
    .line 32
    invoke-direct {v1, p0}, LM6/o$f;-><init>(LM6/o;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    new-instance v1, LM6/o$e;

    .line 40
    .line 41
    invoke-direct {v1, p0}, LM6/o$e;-><init>(LM6/o;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, LM6/o;->e:Loa/c;

    .line 49
    .line 50
    return-void
.end method

.method public final F1()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/o;->f:LM6/o$g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, LM6/o;->f:LM6/o$g;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->unregisterStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, LM6/o;->f:LM6/o$g;

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final G1()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->checkIsSmartLinking()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LM6/o;->j:Landroid/os/Handler;

    .line 8
    .line 9
    new-instance v1, LM6/o$d;

    .line 10
    .line 11
    invoke-direct {v1, p0}, LM6/o$d;-><init>(LM6/o;)V

    .line 12
    .line 13
    .line 14
    const-wide/16 v2, 0x12c

    .line 15
    .line 16
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p0, LM6/o;->i:Lcom/auraudio/music/ui/lyric/b;

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/b;->B0()V

    .line 23
    .line 24
    .line 25
    :goto_0
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    iget v0, p0, LM6/o;->h:I

    .line 2
    .line 3
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iput v1, p0, LM6/o;->h:I

    .line 8
    .line 9
    invoke-virtual {p0}, LM6/o;->F1()V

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
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/Q;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iput-object p2, p0, LM6/o;->a:Landroid/app/Activity;

    .line 6
    .line 7
    const p2, 0x7f0d0168

    .line 8
    .line 9
    .line 10
    const/4 p3, 0x0

    .line 11
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const p2, 0x7f0a01eb

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    iput-object p2, p0, LM6/o;->b:Landroid/view/View;

    .line 23
    .line 24
    const p2, 0x7f0a0402

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    check-cast p2, Landroid/widget/ImageView;

    .line 32
    .line 33
    iput-object p2, p0, LM6/o;->c:Landroid/widget/ImageView;

    .line 34
    .line 35
    invoke-direct {p0}, LM6/o;->A1()V

    .line 36
    .line 37
    .line 38
    invoke-direct {p0}, LM6/o;->updateUI()V

    .line 39
    .line 40
    .line 41
    iget-object p2, p0, LM6/o;->a:Landroid/app/Activity;

    .line 42
    .line 43
    instance-of v0, p2, Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 44
    .line 45
    if-eqz v0, :cond_0

    .line 46
    .line 47
    check-cast p2, Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 48
    .line 49
    invoke-virtual {p2}, Lcom/auraudio/music/Activity/AudioPlayActivity;->w4()Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    instance-of v0, p2, Lcom/auraudio/music/Activity/AudioPlayN6Activity;

    .line 55
    .line 56
    if-eqz v0, :cond_1

    .line 57
    .line 58
    check-cast p2, Lcom/auraudio/music/Activity/AudioPlayN6Activity;

    .line 59
    .line 60
    invoke-virtual {p2}, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->D3()Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object p3

    .line 64
    :cond_1
    :goto_0
    if-eqz p3, :cond_2

    .line 65
    .line 66
    new-instance p2, LM6/n;

    .line 67
    .line 68
    invoke-direct {p2, p0, p3}, LM6/n;-><init>(LM6/o;Landroid/view/View;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p3, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 72
    .line 73
    .line 74
    :cond_2
    return-object p1
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LM6/o;->z1()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LM6/o;->i:Lcom/auraudio/music/ui/lyric/b;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/b;->J()V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object v0, p0, LM6/o;->i:Lcom/auraudio/music/ui/lyric/b;

    .line 15
    .line 16
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPosition()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/lyric/b;->x0(I)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LM6/o;->i:Lcom/auraudio/music/ui/lyric/b;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/b;->U()V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0}, LM6/o;->F1()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LM6/o;->B1()V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, LM6/o;->updateUI()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, LM6/o;->G1()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public y1()Z
    .locals 1

    .line 1
    iget-object v0, p0, LM6/o;->i:Lcom/auraudio/music/ui/lyric/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/b;->D()Z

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
    return v0
.end method

.method public z1()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/o;->e:Loa/c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, LM6/o;->e:Loa/c;

    .line 11
    .line 12
    return-void
.end method
