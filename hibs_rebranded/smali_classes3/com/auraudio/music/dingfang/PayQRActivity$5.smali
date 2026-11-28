.class Lcom/auraudio/music/dingfang/PayQRActivity$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/PayQRActivity;->getbillsSattus()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/PayQRActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/PayQRActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onError(ILjava/lang/String;)V
    .locals 3

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "getbillStatus onError type : "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string p1, "   errorMessage : "

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 32
    .line 33
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$000(Lcom/auraudio/music/dingfang/PayQRActivity;)Landroid/os/Handler;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    if-eqz p1, :cond_0

    .line 38
    .line 39
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 40
    .line 41
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$000(Lcom/auraudio/music/dingfang/PayQRActivity;)Landroid/os/Handler;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const/16 p2, 0x3ea

    .line 46
    .line 47
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeMessages(I)V

    .line 48
    .line 49
    .line 50
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iput p2, p1, Landroid/os/Message;->what:I

    .line 55
    .line 56
    iget-object p2, p0, Lcom/auraudio/music/dingfang/PayQRActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 57
    .line 58
    invoke-static {p2}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$000(Lcom/auraudio/music/dingfang/PayQRActivity;)Landroid/os/Handler;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-virtual {p2, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 63
    .line 64
    .line 65
    :cond_0
    return-void
.end method

.method public onSuccess(ILorg/json/JSONObject;)V
    .locals 4

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "getbillStatus onSuccess type : "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string p1, "   response : "

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const/4 p1, 0x3

    .line 36
    :try_start_0
    const-string v0, "data"

    .line 37
    .line 38
    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    const-string v0, "status"

    .line 43
    .line 44
    invoke-static {p2, v0}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    const-string v0, "channel"

    .line 49
    .line 50
    invoke-static {p2, v0}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p2
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    goto :goto_0

    .line 55
    :catch_0
    move-exception p2

    .line 56
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 57
    .line 58
    .line 59
    const-string p2, "ALI_OFFLINE_QRCODE"

    .line 60
    .line 61
    :goto_0
    new-instance v0, Landroid/content/Intent;

    .line 62
    .line 63
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 64
    .line 65
    const-class v2, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;

    .line 66
    .line 67
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 68
    .line 69
    .line 70
    sget-object v1, Lcom/auraudio/music/dingfang/PaymentActivity;->MODLE_SONG_TYPE:Ljava/lang/String;

    .line 71
    .line 72
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 73
    .line 74
    invoke-static {v2}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$500(Lcom/auraudio/music/dingfang/PayQRActivity;)I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 79
    .line 80
    .line 81
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 82
    .line 83
    invoke-static {v1}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$600(Lcom/auraudio/music/dingfang/PayQRActivity;)I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    const/4 v2, 0x1

    .line 88
    if-ne v1, v2, :cond_0

    .line 89
    .line 90
    sget-object v1, Lcom/auraudio/music/dingfang/PaymentActivity;->PAYMENT_MONTH:Ljava/lang/String;

    .line 91
    .line 92
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 93
    .line 94
    invoke-static {v2}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$700(Lcom/auraudio/music/dingfang/PayQRActivity;)I

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 99
    .line 100
    .line 101
    sget-object v1, Lcom/auraudio/music/dingfang/PaymentActivity;->PAYMENT_INDATE:Ljava/lang/String;

    .line 102
    .line 103
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 104
    .line 105
    invoke-static {v2}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$800(Lcom/auraudio/music/dingfang/PayQRActivity;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 114
    .line 115
    invoke-static {v1}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$600(Lcom/auraudio/music/dingfang/PayQRActivity;)I

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    const/4 v2, 0x2

    .line 120
    if-ne v1, v2, :cond_1

    .line 121
    .line 122
    sget-object v1, Lcom/auraudio/music/dingfang/PaymentActivity;->SONG_NAME:Ljava/lang/String;

    .line 123
    .line 124
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 125
    .line 126
    invoke-static {v2}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$900(Lcom/auraudio/music/dingfang/PayQRActivity;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 135
    .line 136
    invoke-static {v1}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$600(Lcom/auraudio/music/dingfang/PayQRActivity;)I

    .line 137
    .line 138
    .line 139
    :goto_1
    sget-object v1, Lcom/auraudio/music/dingfang/PaymentActivity;->PAYMENT_MONEY:Ljava/lang/String;

    .line 140
    .line 141
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 142
    .line 143
    invoke-static {v2}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$1000(Lcom/auraudio/music/dingfang/PayQRActivity;)D

    .line 144
    .line 145
    .line 146
    move-result-wide v2

    .line 147
    invoke-virtual {v0, v1, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;D)Landroid/content/Intent;

    .line 148
    .line 149
    .line 150
    iget-object v1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 151
    .line 152
    invoke-static {v1}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$600(Lcom/auraudio/music/dingfang/PayQRActivity;)I

    .line 153
    .line 154
    .line 155
    move-result v1

    .line 156
    const-string v2, "payment_mode"

    .line 157
    .line 158
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 159
    .line 160
    .line 161
    const-string v1, "payQR_status"

    .line 162
    .line 163
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 164
    .line 165
    .line 166
    const-string p1, "payQR_channel"

    .line 167
    .line 168
    invoke-virtual {v0, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 169
    .line 170
    .line 171
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 172
    .line 173
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 174
    .line 175
    .line 176
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 177
    .line 178
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 179
    .line 180
    .line 181
    return-void
.end method
