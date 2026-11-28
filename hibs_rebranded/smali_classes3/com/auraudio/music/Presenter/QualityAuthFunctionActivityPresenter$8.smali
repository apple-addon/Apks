.class Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->refreshMmqStatus()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Ljava/util/List<",
        "Lcom/auraudio/music/smartplayer/user/BindQualityAuthDevice;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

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
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$1100(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/16 v0, 0x1e

    .line 8
    .line 9
    if-le p1, v0, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$1000(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Landroid/app/Activity;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const v0, 0x7f1304d2

    .line 23
    .line 24
    .line 25
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-static {p1, v0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$1102(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;I)I

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$1300(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$QualityAuthHandle;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    new-instance v0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$8$1;

    .line 42
    .line 43
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$8$1;-><init>(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$8;)V

    .line 44
    .line 45
    .line 46
    const-wide/16 v1, 0x1f4

    .line 47
    .line 48
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$8;->onSuccess(Ljava/util/List;)V

    return-void
.end method

.method public onSuccess(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/user/BindQualityAuthDevice;",
            ">;)V"
        }
    .end annotation

    if-eqz p1, :cond_0

    .line 2
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-lez p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    const/4 v0, 0x1

    invoke-static {p1, v0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$900(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;Z)V

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$1000(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)V

    :cond_0
    return-void
.end method
