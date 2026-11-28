.class Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$10;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->checkMmqFunctionResultForServer(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$1000(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSuccess(Ljava/lang/Boolean;)V
    .locals 2

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "onSuccess: ispass: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "QualityAuthPresenter"

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$1200(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)V

    goto :goto_0

    .line 5
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$1000(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)V

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Landroid/app/Activity;

    move-result-object p1

    const v0, 0x7f1304d2

    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    :goto_0
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$10;->onSuccess(Ljava/lang/Boolean;)V

    return-void
.end method
