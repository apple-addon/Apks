.class public Ll5/x;
.super Lcom/auraudio/music/Presenter/BasePresenter;
.source "SourceFile"

# interfaces
.implements Ll5/o0;


# instance fields
.field public a:Ll5/o0$a;

.field public b:Landroid/app/Activity;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/BasePresenter;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic v(Ll5/x;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Ll5/x;->b:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic w(Ll5/x;)Ll5/o0$a;
    .locals 0

    .line 1
    iget-object p0, p0, Ll5/x;->a:Ll5/o0$a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public getState()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I
    .locals 0

    .line 1
    const/4 p1, -0x1

    .line 2
    return p1
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onClickBackButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Ll5/x;->b:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onClickChangeSortButton()V
    .locals 0

    .line 1
    return-void
.end method

.method public onClickOptionButton(Landroid/view/View;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public onClickPlayRandomButton()V
    .locals 0

    .line 1
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    return-void
.end method

.method public onEvent(LH4/h;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/emby/activity/EmbyActivity$d;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 2
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/emby/activity/EmbyActivity$e;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 3
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/emby/activity/EmbyActivity$f;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 4
    invoke-virtual {p0}, Ll5/x;->updateDatas()V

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
    return-void
.end method

.method public onItemLongClick(Landroid/view/View;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->registerEventbus()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStop()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->unregisterEventbus()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public p(Ll5/o0$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ll5/x;->a:Ll5/o0$a;

    .line 2
    .line 3
    iput-object p2, p0, Ll5/x;->b:Landroid/app/Activity;

    .line 4
    .line 5
    return-void
.end method

.method public updateDatas()V
    .locals 2

    .line 1
    iget-object v0, p0, Ll5/x;->b:Landroid/app/Activity;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/auraudio/music/emby/activity/ArtistInfoActivity;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    check-cast v0, Lcom/auraudio/music/emby/activity/ArtistInfoActivity;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/emby/activity/ArtistInfoActivity;->w3()Lt4/f;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Ll5/x$a;

    .line 15
    .line 16
    invoke-direct {v1, p0}, Ll5/x$a;-><init>(Ll5/x;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v0, v1}, Ll5/x;->x(Lt4/f;Lp4/c;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public updateUI()V
    .locals 0

    .line 1
    return-void
.end method

.method public final x(Lt4/f;Lp4/c;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/f;",
            "Lp4/c<",
            "Lt4/c2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ll5/x;->b:Landroid/app/Activity;

    .line 2
    .line 3
    instance-of v0, v0, Lcom/auraudio/music/emby/activity/ArtistInfoActivity;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_0
    invoke-interface {p2}, Lp4/c;->onStart()V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lp4/b;->l()Lp4/b;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p1}, Lt4/f;->getId()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const-string v3, "MusicAlbum"

    .line 20
    .line 21
    new-instance v6, Ll5/x$b;

    .line 22
    .line 23
    invoke-direct {v6, p0, p2}, Ll5/x$b;-><init>(Ll5/x;Lp4/c;)V

    .line 24
    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    const/16 v5, 0x64

    .line 28
    .line 29
    invoke-virtual/range {v1 .. v6}, Lp4/b;->g(Ljava/lang/String;Ljava/lang/String;IILp4/b$p;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catch_0
    move-exception p1

    .line 34
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    const-string v0, ""

    .line 38
    .line 39
    invoke-interface {p2, p1, v0}, Lp4/c;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    :goto_0
    return-void
.end method
