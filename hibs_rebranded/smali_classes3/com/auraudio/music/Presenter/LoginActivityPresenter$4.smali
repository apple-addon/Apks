.class Lcom/auraudio/music/Presenter/LoginActivityPresenter$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/LoginActivityPresenter;->onClickWXLogin(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onBadToken()V
    .locals 0

    return-void
.end method

.method public onCancel()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/D$a;->t1()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onError(I)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    .line 4
    .line 5
    invoke-interface {p1}, Lt5/D$a;->t1()V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 9
    .line 10
    iget-object p1, p1, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 11
    .line 12
    const v0, 0x7f130379

    .line 13
    .line 14
    .line 15
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/smartplayer/user/HibyUser;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/D$a;->t1()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)V

    .line 11
    .line 12
    .line 13
    new-instance v0, Landroid/content/Intent;

    .line 14
    .line 15
    sget-object v1, LP6/F1;->M:Ljava/lang/String;

    .line 16
    .line 17
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 21
    .line 22
    iget-object v1, v1, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 23
    .line 24
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1, v0}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 32
    .line 33
    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/LoginActivityPresenter;Lcom/auraudio/music/smartplayer/user/HibyUser;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public start()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$4;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/D$a;->u1()V

    .line 6
    .line 7
    .line 8
    return-void
.end method
