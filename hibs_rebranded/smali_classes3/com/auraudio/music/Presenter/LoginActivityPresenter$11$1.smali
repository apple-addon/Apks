.class Lcom/auraudio/music/Presenter/LoginActivityPresenter$11$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/LoginActivityPresenter$11;->onComplete(Ljava/lang/Object;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "Lcom/auraudio/music/smartplayer/user/HibyUser;",
        ">;"
    }
.end annotation


# instance fields
.field D:Loa/c;

.field final synthetic this$1:Lcom/auraudio/music/Presenter/LoginActivityPresenter$11;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/LoginActivityPresenter$11;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$11$1;->this$1:Lcom/auraudio/music/Presenter/LoginActivityPresenter$11;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private cancel()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$11$1;->D:Loa/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$11$1;->D:Loa/c;

    .line 12
    .line 13
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter$11$1;->cancel()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lna/f;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter$11$1;->cancel()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$11$1;->this$1:Lcom/auraudio/music/Presenter/LoginActivityPresenter$11;

    .line 5
    .line 6
    iget-object p1, p1, Lcom/auraudio/music/Presenter/LoginActivityPresenter$11;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->access$400(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 v0, -0x1

    .line 13
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;->onError(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onNext(Lcom/auraudio/music/smartplayer/user/HibyUser;)V
    .locals 1
    .param p1    # Lcom/auraudio/music/smartplayer/user/HibyUser;
        .annotation build Lna/f;
        .end annotation
    .end param

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$11$1;->this$1:Lcom/auraudio/music/Presenter/LoginActivityPresenter$11;

    iget-object v0, v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$11;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    invoke-static {v0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->access$400(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;->onSuccess(Lcom/auraudio/music/smartplayer/user/HibyUser;)V

    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lna/f;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/user/HibyUser;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter$11$1;->onNext(Lcom/auraudio/music/smartplayer/user/HibyUser;)V

    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 0
    .param p1    # Loa/c;
        .annotation build Lna/f;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$11$1;->D:Loa/c;

    .line 2
    .line 3
    return-void
.end method
