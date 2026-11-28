.class public Lz5/A;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz5/W0;


# static fields
.field public static final g:I = 0xc8


# instance fields
.field public a:Lz5/W0$a;

.field public b:Landroid/content/Context;

.field public c:Landroid/app/Activity;

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ly4/d;",
            ">;"
        }
    .end annotation
.end field

.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public f:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lz5/A;->f:I

    .line 6
    .line 7
    return-void
.end method

.method private A(Ljava/util/List;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ly4/d;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p1
.end method

.method private C(I)V
    .locals 9

    .line 1
    iget-object v0, p0, Lz5/A;->d:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ly4/d;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, Lz5/A;->c:Landroid/app/Activity;

    .line 13
    .line 14
    new-instance v8, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$f;

    .line 15
    .line 16
    invoke-virtual {p1}, Ly4/d;->getId()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {p1}, Ly4/d;->getName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {p1}, Ly4/d;->getId()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    invoke-virtual {v1, v4}, Lu4/b;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    invoke-virtual {p1}, Ly4/d;->j0()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    invoke-virtual {p1}, Ly4/d;->Z0()Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    const-string v6, ""

    .line 45
    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    invoke-virtual {p1}, Ly4/d;->Z0()Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    move-object v7, v1

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    move-object v7, v6

    .line 59
    :goto_0
    invoke-virtual {p1}, Ly4/d;->S1()Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    if-eqz v1, :cond_2

    .line 64
    .line 65
    invoke-virtual {p1}, Ly4/d;->S1()Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p1}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    goto :goto_1

    .line 74
    :cond_2
    move-object p1, v6

    .line 75
    :goto_1
    move-object v1, v8

    .line 76
    move-object v6, v7

    .line 77
    move-object v7, p1

    .line 78
    invoke-direct/range {v1 .. v7}, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$f;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-static {v0, v8}, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;->O3(Landroid/content/Context;Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$f;)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method private D()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private E()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public static synthetic g(Lz5/A;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lz5/A;->B()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic v(Lz5/A;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lz5/A;->d:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic w(Lz5/A;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lz5/A;->d:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic x(Lz5/A;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lz5/A;->e:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic y(Lz5/A;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lz5/A;->A(Ljava/util/List;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final synthetic B()V
    .locals 2

    .line 1
    invoke-static {}, Lx5/a;->j()Lx5/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lx5/a;->c()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    :cond_0
    invoke-static {}, Lw5/b;->h()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, LA5/a;->b(Ljava/lang/String;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {}, Lx5/a;->j()Lx5/a;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1, v0}, Lx5/a;->l(Ljava/util/List;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    invoke-static {}, Lx5/a;->j()Lx5/a;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lx5/a;->c()Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    iput-object v0, p0, Lz5/A;->d:Ljava/util/List;

    .line 43
    .line 44
    :cond_2
    iget-object v0, p0, Lz5/A;->a:Lz5/W0$a;

    .line 45
    .line 46
    iget-object v1, p0, Lz5/A;->d:Ljava/util/List;

    .line 47
    .line 48
    invoke-interface {v0, v1}, Lz5/W0$a;->c(Ljava/util/List;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lz5/A;->c:Landroid/app/Activity;

    .line 52
    .line 53
    instance-of v1, v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 54
    .line 55
    if-eqz v1, :cond_3

    .line 56
    .line 57
    check-cast v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 58
    .line 59
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 60
    .line 61
    .line 62
    :cond_3
    iget-object v0, p0, Lz5/A;->a:Lz5/W0$a;

    .line 63
    .line 64
    const/4 v1, 0x0

    .line 65
    invoke-interface {v0, v1}, Lz5/W0$a;->a(Z)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public k(Lz5/W0$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lz5/A;->a:Lz5/W0$a;

    .line 2
    .line 3
    iput-object p2, p0, Lz5/A;->c:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p2, p0, Lz5/A;->b:Landroid/content/Context;

    .line 6
    .line 7
    invoke-direct {p0}, Lz5/A;->D()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public moveToPlaySelection(IIILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I
    .locals 0

    .line 1
    const/4 p1, -0x1

    .line 2
    return p1
.end method

.method public onClickOptionButton(Landroid/view/View;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lz5/A;->E()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onEvent(LH4/D;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 4
    iget p1, p1, LH4/D;->b:I

    const/4 v0, -0x1

    if-eq p1, v0, :cond_0

    const/4 v0, 0x1

    if-eq p1, v0, :cond_0

    return-void

    .line 5
    :cond_0
    invoke-virtual {p0}, Lz5/A;->updateDatas()V

    return-void
.end method

.method public onEvent(Lcom/auraudio/music/jellyfin/activity/JellyfinActivity$c;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/jellyfin/activity/JellyfinActivity$d;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 2
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/jellyfin/activity/JellyfinActivity$e;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 8
    invoke-virtual {p0}, Lz5/A;->updateDatas()V

    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/DeleteEvent;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 3
    return-void
.end method

.method public onEvent(Lw6/a;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 6
    invoke-virtual {p1}, Lw6/a;->a()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 7
    iget-object p1, p0, Lz5/A;->a:Lz5/W0$a;

    const/4 v0, 0x1

    invoke-interface {p1, v0}, Lz5/W0$a;->z(Z)V

    :cond_0
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lz5/A;->updateDatas()V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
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
    invoke-direct {p0, p3}, Lz5/A;->C(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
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
    return-void
.end method

.method public onListViewScrolledBottom()V
    .locals 1

    .line 1
    iget v0, p0, Lz5/A;->f:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lz5/A;->f:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lz5/A;->updateDatas()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public refreshData()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lz5/A;->f:I

    .line 3
    .line 4
    iget-object v0, p0, Lz5/A;->a:Lz5/W0$a;

    .line 5
    .line 6
    invoke-interface {v0}, Lz5/W0$a;->clearData()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lz5/A;->updateDatas()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public updateDatas()V
    .locals 2

    .line 1
    iget-object v0, p0, Lz5/A;->c:Landroid/app/Activity;

    .line 2
    .line 3
    new-instance v1, Lz5/w;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lz5/w;-><init>(Lz5/A;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Lz5/A;->a:Lz5/W0$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/o;->updateUI()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final z(Lu4/a;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu4/a<",
            "Ly4/r;",
            ">;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-interface {p1}, Lu4/a;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const-string v2, "MusicAlbum"

    .line 9
    .line 10
    iget v1, p0, Lz5/A;->f:I

    .line 11
    .line 12
    mul-int/lit16 v3, v1, 0xc8

    .line 13
    .line 14
    new-instance v5, Lz5/A$b;

    .line 15
    .line 16
    invoke-direct {v5, p0, p1}, Lz5/A$b;-><init>(Lz5/A;Lu4/a;)V

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    const/16 v4, 0xc8

    .line 21
    .line 22
    invoke-virtual/range {v0 .. v5}, Lu4/b;->j(Ljava/lang/String;Ljava/lang/String;IILu4/b$G;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catch_0
    move-exception v0

    .line 27
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    const-string v1, "err"

    .line 31
    .line 32
    invoke-interface {p1, v0, v1}, Lu4/a;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void
.end method
