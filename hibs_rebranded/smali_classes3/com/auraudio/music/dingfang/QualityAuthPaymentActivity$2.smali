.class Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;

.field final synthetic val$billInfo:Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$2;->val$billInfo:Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onError(ILjava/lang/String;)V
    .locals 2

    .line 1
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v1, "createPurchaseOrder fial  :  "

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->access$202(Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;Z)Z

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;

    .line 30
    .line 31
    iget-object p1, p1, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->progBarDialog:LP6/s1;

    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_0

    .line 38
    .line 39
    iget-object p1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;

    .line 40
    .line 41
    iget-object p1, p1, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->progBarDialog:LP6/s1;

    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 44
    .line 45
    .line 46
    :cond_0
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    iget-object p1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;

    .line 53
    .line 54
    const p2, 0x7f13028d

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;

    .line 66
    .line 67
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    :goto_0
    return-void
.end method

.method public onSuccess(ILorg/json/JSONObject;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->progBarDialog:LP6/s1;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;

    .line 12
    .line 13
    iget-object p1, p1, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->progBarDialog:LP6/s1;

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 16
    .line 17
    .line 18
    :cond_0
    :try_start_0
    const-string p1, "data"

    .line 19
    .line 20
    invoke-virtual {p2, p1}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const-string p2, "id"

    .line 25
    .line 26
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    const-string v0, "billNo"

    .line 31
    .line 32
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    new-instance v0, Landroid/content/Intent;

    .line 37
    .line 38
    iget-object v1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;

    .line 39
    .line 40
    const-class v2, Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 41
    .line 42
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 43
    .line 44
    .line 45
    const-string v1, "payment_mode"

    .line 46
    .line 47
    iget-object v2, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;

    .line 48
    .line 49
    invoke-static {v2}, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->access$000(Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;)I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 54
    .line 55
    .line 56
    sget-object v1, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->PAYMENT_MONEY:Ljava/lang/String;

    .line 57
    .line 58
    iget-object v2, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$2;->val$billInfo:Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;

    .line 59
    .line 60
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->getTotalFee()D

    .line 61
    .line 62
    .line 63
    move-result-wide v2

    .line 64
    invoke-virtual {v0, v1, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;D)Landroid/content/Intent;

    .line 65
    .line 66
    .line 67
    sget-object v1, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->PAYMENT_ID:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {v0, v1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 70
    .line 71
    .line 72
    sget-object p2, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->PAYMENT_BILLNO:Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {v0, p2, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 75
    .line 76
    .line 77
    sget-object p1, Lcom/auraudio/music/dingfang/PayQRActivity;->TYPE:Ljava/lang/String;

    .line 78
    .line 79
    iget-object p2, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;

    .line 80
    .line 81
    invoke-static {p2}, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->access$100(Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    invoke-virtual {v0, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 86
    .line 87
    .line 88
    iget-object p1, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;

    .line 89
    .line 90
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :catch_0
    move-exception p1

    .line 95
    iget-object p2, p0, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;

    .line 96
    .line 97
    const/4 v0, 0x0

    .line 98
    invoke-static {p2, v0}, Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;->access$202(Lcom/auraudio/music/dingfang/QualityAuthPaymentActivity;Z)Z

    .line 99
    .line 100
    .line 101
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 102
    .line 103
    .line 104
    :goto_0
    return-void
.end method
