.class Lcom/auraudio/music/Presenter/LoginActivityPresenter$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/LoginActivityPresenter;->startWeiXinQrCodeGet()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "Lokhttp3/ResponseBody;",
        ">;"
    }
.end annotation


# instance fields
.field D:Loa/c;

.field final synthetic this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$6;->D:Loa/c;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$6;->D:Loa/c;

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
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter$6;->cancel()V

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
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter$6;->cancel()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->access$400(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const/4 v0, -0x1

    .line 11
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;->onError(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lna/f;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lokhttp3/ResponseBody;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter$6;->onNext(Lokhttp3/ResponseBody;)V

    return-void
.end method

.method public onNext(Lokhttp3/ResponseBody;)V
    .locals 1
    .param p1    # Lokhttp3/ResponseBody;
        .annotation build Lna/f;
        .end annotation
    .end param

    .line 2
    :try_start_0
    invoke-virtual {p1}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    move-result-object p1

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/LoginActivityPresenter;Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/LoginActivityPresenter;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 5
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 0
    .param p1    # Loa/c;
        .annotation build Lna/f;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$6;->D:Loa/c;

    .line 2
    .line 3
    return-void
.end method
