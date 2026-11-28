.class Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$7;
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
        "Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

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

    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;)V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$802(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;)Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$800(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;

    move-result-object p1

    if-eqz p1, :cond_3

    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    move-result p1

    if-eqz p1, :cond_3

    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    move-result p1

    if-nez p1, :cond_1

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$800(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;->getDiscountPrice()Ljava/lang/String;

    move-result-object p1

    .line 7
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const-string v1, "/"

    const-string v2, "\u00a5"

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    invoke-static {v0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$800(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;->getMoney()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$502(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;Ljava/lang/String;)Ljava/lang/String;

    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Lt5/I;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    invoke-static {v0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$800(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;->getMoney()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Lt5/I;->a0(Ljava/lang/String;)V

    goto :goto_0

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    invoke-static {v2}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$800(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;

    move-result-object v2

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;->getMoney()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$502(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;Ljava/lang/String;)Ljava/lang/String;

    .line 11
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Lt5/I;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    invoke-static {v1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$500(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    invoke-static {v1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Landroid/app/Activity;

    move-result-object v1

    const v2, 0x7f1303e5

    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    invoke-static {v1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    move-result-object v1

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getMmq()I

    move-result v1

    if-nez v1, :cond_2

    const/4 v1, 0x1

    goto :goto_1

    :cond_2
    const/4 v1, 0x0

    :goto_1
    invoke-interface {p1, v0, v1}, Lt5/I;->P1(Ljava/lang/String;Z)V

    :cond_3
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$7;->onSuccess(Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;)V

    return-void
.end method
