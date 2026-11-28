.class Lcom/auraudio/music/dingfang/PaymentActivity$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/PaymentActivity;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/PaymentActivity;

.field final synthetic val$billInfo:Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/PaymentActivity;Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/PaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/PaymentActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/PaymentActivity$2;->val$billInfo:Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/PaymentActivity;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/PaymentActivity;->access$702(Lcom/auraudio/music/dingfang/PaymentActivity;Z)Z

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/PaymentActivity;

    .line 30
    .line 31
    iget-object p1, p1, Lcom/auraudio/music/dingfang/PaymentActivity;->progBarDialog:LP6/s1;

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/PaymentActivity;

    .line 40
    .line 41
    iget-object p1, p1, Lcom/auraudio/music/dingfang/PaymentActivity;->progBarDialog:LP6/s1;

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/PaymentActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/PaymentActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/PaymentActivity;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/dingfang/PaymentActivity;->progBarDialog:LP6/s1;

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/PaymentActivity;

    .line 12
    .line 13
    iget-object p1, p1, Lcom/auraudio/music/dingfang/PaymentActivity;->progBarDialog:LP6/s1;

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
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/PaymentActivity;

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
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/PaymentActivity;

    .line 48
    .line 49
    invoke-static {v2}, Lcom/auraudio/music/dingfang/PaymentActivity;->access$000(Lcom/auraudio/music/dingfang/PaymentActivity;)I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 54
    .line 55
    .line 56
    sget-object v1, Lcom/auraudio/music/dingfang/PaymentActivity;->MODLE_SONG_TYPE:Ljava/lang/String;

    .line 57
    .line 58
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/PaymentActivity;

    .line 59
    .line 60
    invoke-static {v2}, Lcom/auraudio/music/dingfang/PaymentActivity;->access$100(Lcom/auraudio/music/dingfang/PaymentActivity;)I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 65
    .line 66
    .line 67
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/PaymentActivity;

    .line 68
    .line 69
    invoke-static {v1}, Lcom/auraudio/music/dingfang/PaymentActivity;->access$000(Lcom/auraudio/music/dingfang/PaymentActivity;)I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    const/4 v2, 0x1

    .line 74
    if-ne v2, v1, :cond_1

    .line 75
    .line 76
    sget-object v1, Lcom/auraudio/music/dingfang/PaymentActivity;->PAYMENT_MONTH:Ljava/lang/String;

    .line 77
    .line 78
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/PaymentActivity;

    .line 79
    .line 80
    invoke-static {v2}, Lcom/auraudio/music/dingfang/PaymentActivity;->access$200(Lcom/auraudio/music/dingfang/PaymentActivity;)I

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 85
    .line 86
    .line 87
    sget-object v1, Lcom/auraudio/music/dingfang/PaymentActivity;->PAYMENT_SONGCOUNT:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/PaymentActivity;

    .line 90
    .line 91
    invoke-static {v2}, Lcom/auraudio/music/dingfang/PaymentActivity;->access$300(Lcom/auraudio/music/dingfang/PaymentActivity;)I

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 96
    .line 97
    .line 98
    sget-object v1, Lcom/auraudio/music/dingfang/PaymentActivity;->PAYMENT_INDATE:Ljava/lang/String;

    .line 99
    .line 100
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/PaymentActivity;

    .line 101
    .line 102
    invoke-static {v2}, Lcom/auraudio/music/dingfang/PaymentActivity;->access$400(Lcom/auraudio/music/dingfang/PaymentActivity;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :catch_0
    move-exception p1

    .line 111
    goto :goto_1

    .line 112
    :cond_1
    sget-object v1, Lcom/auraudio/music/dingfang/PaymentActivity;->SONG_NAME:Ljava/lang/String;

    .line 113
    .line 114
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/PaymentActivity;

    .line 115
    .line 116
    invoke-static {v2}, Lcom/auraudio/music/dingfang/PaymentActivity;->access$500(Lcom/auraudio/music/dingfang/PaymentActivity;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 121
    .line 122
    .line 123
    :goto_0
    sget-object v1, Lcom/auraudio/music/dingfang/PaymentActivity;->PAYMENT_MONEY:Ljava/lang/String;

    .line 124
    .line 125
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PaymentActivity$2;->val$billInfo:Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;

    .line 126
    .line 127
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/commodity/BillInfo;->getTotalFee()D

    .line 128
    .line 129
    .line 130
    move-result-wide v2

    .line 131
    invoke-virtual {v0, v1, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;D)Landroid/content/Intent;

    .line 132
    .line 133
    .line 134
    sget-object v1, Lcom/auraudio/music/dingfang/PaymentActivity;->PAYMENT_ID:Ljava/lang/String;

    .line 135
    .line 136
    invoke-virtual {v0, v1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 137
    .line 138
    .line 139
    sget-object p2, Lcom/auraudio/music/dingfang/PaymentActivity;->PAYMENT_BILLNO:Ljava/lang/String;

    .line 140
    .line 141
    invoke-virtual {v0, p2, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 142
    .line 143
    .line 144
    sget-object p1, Lcom/auraudio/music/dingfang/PayQRActivity;->TYPE:Ljava/lang/String;

    .line 145
    .line 146
    iget-object p2, p0, Lcom/auraudio/music/dingfang/PaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/PaymentActivity;

    .line 147
    .line 148
    invoke-static {p2}, Lcom/auraudio/music/dingfang/PaymentActivity;->access$600(Lcom/auraudio/music/dingfang/PaymentActivity;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p2

    .line 152
    invoke-virtual {v0, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 153
    .line 154
    .line 155
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/PaymentActivity;

    .line 156
    .line 157
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 158
    .line 159
    .line 160
    goto :goto_2

    .line 161
    :goto_1
    iget-object p2, p0, Lcom/auraudio/music/dingfang/PaymentActivity$2;->this$0:Lcom/auraudio/music/dingfang/PaymentActivity;

    .line 162
    .line 163
    const/4 v0, 0x0

    .line 164
    invoke-static {p2, v0}, Lcom/auraudio/music/dingfang/PaymentActivity;->access$702(Lcom/auraudio/music/dingfang/PaymentActivity;Z)Z

    .line 165
    .line 166
    .line 167
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 168
    .line 169
    .line 170
    :goto_2
    return-void
.end method
