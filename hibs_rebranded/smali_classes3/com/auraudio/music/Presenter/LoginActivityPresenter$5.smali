.class Lcom/auraudio/music/Presenter/LoginActivityPresenter$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/LoginActivityPresenter;->getCallback()Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;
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
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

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
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v1, "tag-n debug 7-28 LoginActivityPresenter Facebook login bad token"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onCancel()V
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v1, "tag-n debug 7-28 LoginActivityPresenter Facebook login cancel"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    .line 11
    .line 12
    invoke-interface {v0}, Lt5/D$a;->t1()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onError(I)V
    .locals 1

    .line 1
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v0, "tag-n debug 7-28 LoginActivityPresenter Facebook login error"

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 9
    .line 10
    iget-object p1, p1, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    .line 11
    .line 12
    invoke-interface {p1}, Lt5/D$a;->t1()V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 16
    .line 17
    iget-object p1, p1, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 18
    .line 19
    const v0, 0x7f130379

    .line 20
    .line 21
    .line 22
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/smartplayer/user/HibyUser;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/D$a;->t1()V

    .line 6
    .line 7
    .line 8
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 9
    .line 10
    const-string v1, "tag-n debug 7-28 LoginActivityPresenter Facebook login success"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 16
    .line 17
    iget-object v0, v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 18
    .line 19
    const v1, 0x7f13028f

    .line 20
    .line 21
    .line 22
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)V

    .line 28
    .line 29
    .line 30
    new-instance v0, Landroid/content/Intent;

    .line 31
    .line 32
    sget-object v1, LP6/F1;->M:Ljava/lang/String;

    .line 33
    .line 34
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 38
    .line 39
    iget-object v1, v1, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 40
    .line 41
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v1, v0}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 49
    .line 50
    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/LoginActivityPresenter;Lcom/auraudio/music/smartplayer/user/HibyUser;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public start()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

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
