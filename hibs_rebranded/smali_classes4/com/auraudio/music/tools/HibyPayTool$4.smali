.class Lcom/auraudio/music/tools/HibyPayTool$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/HibyPayTool;->payAndAddBill(Landroid/app/Activity;Ljava/util/List;I)V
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

.field final synthetic val$channel:Ljava/lang/String;

.field final synthetic val$priceInfos:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/HibyPayTool;Ljava/lang/String;Landroid/app/Activity;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool$4;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/HibyPayTool$4;->val$channel:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/HibyPayTool$4;->val$activity:Landroid/app/Activity;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/tools/HibyPayTool$4;->val$priceInfos:Ljava/util/List;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "requestBillInfo onError: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const-string v0, "HibyPayTool"

    .line 23
    .line 24
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool$4;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    .line 28
    .line 29
    invoke-static {p1}, Lcom/auraudio/music/tools/HibyPayTool;->access$400(Lcom/auraudio/music/tools/HibyPayTool;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool$4;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    .line 33
    .line 34
    invoke-static {p1}, Lcom/auraudio/music/tools/HibyPayTool;->access$500(Lcom/auraudio/music/tools/HibyPayTool;)Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const v0, 0x7f130598

    .line 39
    .line 40
    .line 41
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/online/sony/BillInfoV3;)V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/tools/HibyPayTool$4;->val$channel:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, -0x1

    sparse-switch v1, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v1, "WX_NATIVE"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x3

    goto :goto_0

    :sswitch_1
    const-string v1, "ALI_APP"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v2, 0x2

    goto :goto_0

    :sswitch_2
    const-string v1, "ALI_OFFLINE_QRCODE"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    const/4 v2, 0x1

    goto :goto_0

    :sswitch_3
    const-string v1, "WX_APP"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    const/4 v2, 0x0

    :goto_0
    packed-switch v2, :pswitch_data_0

    goto :goto_1

    .line 3
    :pswitch_0
    iget-object v0, p0, Lcom/auraudio/music/tools/HibyPayTool$4;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    iget-object v1, p0, Lcom/auraudio/music/tools/HibyPayTool$4;->val$activity:Landroid/app/Activity;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/tools/HibyPayTool;->access$100(Lcom/auraudio/music/tools/HibyPayTool;Landroid/app/Activity;Lcom/auraudio/music/online/sony/BillInfoV3;)V

    goto :goto_1

    .line 4
    :pswitch_1
    iget-object v0, p0, Lcom/auraudio/music/tools/HibyPayTool$4;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    iget-object v1, p0, Lcom/auraudio/music/tools/HibyPayTool$4;->val$activity:Landroid/app/Activity;

    iget-object v2, p0, Lcom/auraudio/music/tools/HibyPayTool$4;->val$channel:Ljava/lang/String;

    iget-object v3, p0, Lcom/auraudio/music/tools/HibyPayTool$4;->val$priceInfos:Ljava/util/List;

    invoke-static {v0, v1, v2, p1, v3}, Lcom/auraudio/music/tools/HibyPayTool;->access$300(Lcom/auraudio/music/tools/HibyPayTool;Landroid/app/Activity;Ljava/lang/String;Lcom/auraudio/music/online/sony/BillInfoV3;Ljava/util/List;)V

    goto :goto_1

    .line 5
    :pswitch_2
    iget-object v0, p0, Lcom/auraudio/music/tools/HibyPayTool$4;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    iget-object v1, p0, Lcom/auraudio/music/tools/HibyPayTool$4;->val$activity:Landroid/app/Activity;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/tools/HibyPayTool;->access$200(Lcom/auraudio/music/tools/HibyPayTool;Landroid/app/Activity;Lcom/auraudio/music/online/sony/BillInfoV3;)V

    .line 6
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool$4;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    invoke-static {p1}, Lcom/auraudio/music/tools/HibyPayTool;->access$400(Lcom/auraudio/music/tools/HibyPayTool;)V

    return-void

    :sswitch_data_0
    .sparse-switch
        -0x6686205d -> :sswitch_3
        -0x39fdd195 -> :sswitch_2
        -0xba9c440 -> :sswitch_1
        0x42ee6735 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/online/sony/BillInfoV3;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/HibyPayTool$4;->onSuccess(Lcom/auraudio/music/online/sony/BillInfoV3;)V

    return-void
.end method
