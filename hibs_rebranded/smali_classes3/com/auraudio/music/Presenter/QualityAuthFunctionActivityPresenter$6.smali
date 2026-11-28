.class Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->updateUser(Z)V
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
    iput-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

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
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Lt5/I;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    sget-object v0, Lt5/I$a;->b:Lt5/I$a;

    .line 8
    .line 9
    invoke-interface {p1, v0}, Lt5/I;->A1(Lt5/I$a;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$6;->onSuccess(Ljava/util/List;)V

    return-void
.end method

.method public onSuccess(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/user/BindQualityAuthDevice;",
            ">;)V"
        }
    .end annotation

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Lt5/I;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    invoke-static {v0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Landroid/app/Activity;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1303df

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-interface {p1, v0, v1}, Lt5/I;->P1(Ljava/lang/String;Z)V

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getMmq()I

    move-result p1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_0

    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Lt5/I;

    move-result-object p1

    sget-object v0, Lt5/I$a;->c:Lt5/I$a;

    invoke-interface {p1, v0}, Lt5/I;->A1(Lt5/I$a;)V

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$700(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)V

    goto :goto_0

    .line 6
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Lt5/I;

    move-result-object p1

    sget-object v0, Lt5/I$a;->b:Lt5/I$a;

    invoke-interface {p1, v0}, Lt5/I;->A1(Lt5/I$a;)V

    :goto_0
    return-void
.end method
