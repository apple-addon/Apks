.class Lcom/auraudio/music/dingfang/PayQRCodeActivity$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/PayQRCodeActivity;->initQueryButton()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/PayQRCodeActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/PayQRCodeActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRCodeActivity;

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
    const-string v2, "getPayResult onError type : "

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRCodeActivity;

    .line 32
    .line 33
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->access$100(Lcom/auraudio/music/dingfang/PayQRCodeActivity;)Landroid/os/Handler;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    if-eqz p1, :cond_0

    .line 38
    .line 39
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRCodeActivity;

    .line 40
    .line 41
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->access$100(Lcom/auraudio/music/dingfang/PayQRCodeActivity;)Landroid/os/Handler;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const/16 p2, 0x3e9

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
    iget-object p2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRCodeActivity;

    .line 57
    .line 58
    invoke-static {p2}, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->access$100(Lcom/auraudio/music/dingfang/PayQRCodeActivity;)Landroid/os/Handler;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    const-wide/16 v0, 0x5dc

    .line 63
    .line 64
    invoke-virtual {p2, p1, v0, v1}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 65
    .line 66
    .line 67
    :cond_0
    return-void
.end method

.method public onSuccess(ILorg/json/JSONObject;)V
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
    const-string v2, "getPayResult onSuccess type : "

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
    const-string v2, "   response : "

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const/4 v0, 0x6

    .line 36
    if-ne p1, v0, :cond_2

    .line 37
    .line 38
    const-string p1, "result"

    .line 39
    .line 40
    invoke-static {p2, p1}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-eqz p1, :cond_1

    .line 45
    .line 46
    const/4 p2, 0x1

    .line 47
    if-eq p1, p2, :cond_1

    .line 48
    .line 49
    const/4 p2, 0x2

    .line 50
    if-eq p1, p2, :cond_0

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRCodeActivity;

    .line 54
    .line 55
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->access$100(Lcom/auraudio/music/dingfang/PayQRCodeActivity;)Landroid/os/Handler;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-eqz p1, :cond_2

    .line 60
    .line 61
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRCodeActivity;

    .line 62
    .line 63
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->access$100(Lcom/auraudio/music/dingfang/PayQRCodeActivity;)Landroid/os/Handler;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const/16 p2, 0x3ea

    .line 68
    .line 69
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeMessages(I)V

    .line 70
    .line 71
    .line 72
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iput p2, p1, Landroid/os/Message;->what:I

    .line 77
    .line 78
    iget-object p2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRCodeActivity;

    .line 79
    .line 80
    invoke-static {p2}, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->access$100(Lcom/auraudio/music/dingfang/PayQRCodeActivity;)Landroid/os/Handler;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    invoke-virtual {p2, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRCodeActivity;

    .line 89
    .line 90
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->access$100(Lcom/auraudio/music/dingfang/PayQRCodeActivity;)Landroid/os/Handler;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    if-eqz p1, :cond_2

    .line 95
    .line 96
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRCodeActivity;

    .line 97
    .line 98
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->access$100(Lcom/auraudio/music/dingfang/PayQRCodeActivity;)Landroid/os/Handler;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    const/16 p2, 0x3e9

    .line 103
    .line 104
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeMessages(I)V

    .line 105
    .line 106
    .line 107
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    iput p2, p1, Landroid/os/Message;->what:I

    .line 112
    .line 113
    iget-object p2, p0, Lcom/auraudio/music/dingfang/PayQRCodeActivity$5;->this$0:Lcom/auraudio/music/dingfang/PayQRCodeActivity;

    .line 114
    .line 115
    invoke-static {p2}, Lcom/auraudio/music/dingfang/PayQRCodeActivity;->access$100(Lcom/auraudio/music/dingfang/PayQRCodeActivity;)Landroid/os/Handler;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    const-wide/16 v0, 0x3e8

    .line 120
    .line 121
    invoke-virtual {p2, p1, v0, v1}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 122
    .line 123
    .line 124
    :cond_2
    :goto_0
    return-void
.end method
