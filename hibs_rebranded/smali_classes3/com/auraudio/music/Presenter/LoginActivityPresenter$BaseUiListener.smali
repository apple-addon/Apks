.class Lcom/auraudio/music/Presenter/LoginActivityPresenter$BaseUiListener;
.super Lcom/tencent/tauth/DefaultUiListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/LoginActivityPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "BaseUiListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;


# direct methods
.method private constructor <init>(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$BaseUiListener;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    invoke-direct {p0}, Lcom/tencent/tauth/DefaultUiListener;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/LoginActivityPresenter;Lcom/auraudio/music/Presenter/LoginActivityPresenter$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter$BaseUiListener;-><init>(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)V

    return-void
.end method


# virtual methods
.method public doComplete(Lorg/json/JSONObject;)V
    .locals 0

    return-void
.end method

.method public onCancel()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$BaseUiListener;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->access$400(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$BaseUiListener;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->access$400(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;->onCancel()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onComplete(Ljava/lang/Object;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    check-cast p1, Lorg/json/JSONObject;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter$BaseUiListener;->doComplete(Lorg/json/JSONObject;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$BaseUiListener;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->access$400(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$BaseUiListener;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 18
    .line 19
    invoke-static {p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->access$400(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const/4 v0, -0x1

    .line 24
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;->onError(I)V

    .line 25
    .line 26
    .line 27
    :cond_1
    :goto_0
    return-void
.end method

.method public onError(Lcom/tencent/tauth/UiError;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$BaseUiListener;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->access$400(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$BaseUiListener;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->access$400(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const/4 v0, -0x1

    .line 16
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/user/UserManager$ThirdPartyLoginCallback;->onError(I)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method
