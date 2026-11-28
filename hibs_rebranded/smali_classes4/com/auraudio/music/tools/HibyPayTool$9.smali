.class Lcom/auraudio/music/tools/HibyPayTool$9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/HibyPayTool;->requestFreeBill(Landroid/app/Activity;Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Lcom/auraudio/music/online/sony/BillInfoV3;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/HibyPayTool;

.field final synthetic val$activity:Landroid/app/Activity;

.field final synthetic val$priceInfos:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/HibyPayTool;Landroid/app/Activity;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool$9;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/HibyPayTool$9;->val$activity:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/HibyPayTool$9;->val$priceInfos:Ljava/util/List;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HibyPayTool$9;->val$activity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/online/sony/BillInfoV3;)V
    .locals 4

    .line 2
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/BillInfoV3;->getRealPay()Ljava/lang/String;

    move-result-object v0

    const-string v1, "0"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/PayManager;->getInstance()Lcom/auraudio/music/smartplayer/user/PayManager;

    move-result-object v0

    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/BillInfoV3;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/BillInfoV3;->getBillNo()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/user/PayManager;->updateCouponBill(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/tools/HibyPayTool$9$1;

    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/HibyPayTool$9$1;-><init>(Lcom/auraudio/music/tools/HibyPayTool$9;)V

    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    goto :goto_0

    .line 4
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool$9;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    iget-object v0, p0, Lcom/auraudio/music/tools/HibyPayTool$9;->val$activity:Landroid/app/Activity;

    iget-object v1, p0, Lcom/auraudio/music/tools/HibyPayTool$9;->val$priceInfos:Ljava/util/List;

    const-string v2, "SONY"

    const/4 v3, 0x0

    invoke-static {p1, v0, v1, v2, v3}, Lcom/auraudio/music/tools/HibyPayTool;->access$700(Lcom/auraudio/music/tools/HibyPayTool;Landroid/app/Activity;Ljava/util/List;Ljava/lang/String;Z)V

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool$9;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    invoke-static {p1}, Lcom/auraudio/music/tools/HibyPayTool;->access$400(Lcom/auraudio/music/tools/HibyPayTool;)V

    :goto_0
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/online/sony/BillInfoV3;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/HibyPayTool$9;->onSuccess(Lcom/auraudio/music/online/sony/BillInfoV3;)V

    return-void
.end method
