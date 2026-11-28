.class Lcom/auraudio/music/dingfang/PayQRActivity$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/PayQRActivity;->initQueryButton()V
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
    iput-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$4;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$4;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$4;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 40
    .line 41
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$000(Lcom/auraudio/music/dingfang/PayQRActivity;)Landroid/os/Handler;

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
    iget-object p2, p0, Lcom/auraudio/music/dingfang/PayQRActivity$4;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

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
    const/4 v1, 0x6

    .line 36
    if-ne p1, v1, :cond_3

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
    if-eq p1, p2, :cond_2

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$4;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 54
    .line 55
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$000(Lcom/auraudio/music/dingfang/PayQRActivity;)Landroid/os/Handler;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-eqz p1, :cond_3

    .line 60
    .line 61
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$4;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 62
    .line 63
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$000(Lcom/auraudio/music/dingfang/PayQRActivity;)Landroid/os/Handler;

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
    iget-object p2, p0, Lcom/auraudio/music/dingfang/PayQRActivity$4;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 79
    .line 80
    invoke-static {p2}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$000(Lcom/auraudio/music/dingfang/PayQRActivity;)Landroid/os/Handler;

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
    const-string p1, "result 0  \u5931\u8d25 \uff1a\u51fa\u73b0\u5f02\u5e38 "

    .line 89
    .line 90
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    :cond_2
    const-string p1, "result 1 \u672a\u7ed3\u675f\uff1a\u7ee7\u7eed\u5faa\u73af\u67e5\u6b64\u4efb\u52a1"

    .line 94
    .line 95
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$4;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 99
    .line 100
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$000(Lcom/auraudio/music/dingfang/PayQRActivity;)Landroid/os/Handler;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    if-eqz p1, :cond_3

    .line 105
    .line 106
    iget-object p1, p0, Lcom/auraudio/music/dingfang/PayQRActivity$4;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 107
    .line 108
    invoke-static {p1}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$000(Lcom/auraudio/music/dingfang/PayQRActivity;)Landroid/os/Handler;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    const/16 p2, 0x3e9

    .line 113
    .line 114
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeMessages(I)V

    .line 115
    .line 116
    .line 117
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    iput p2, p1, Landroid/os/Message;->what:I

    .line 122
    .line 123
    iget-object p2, p0, Lcom/auraudio/music/dingfang/PayQRActivity$4;->this$0:Lcom/auraudio/music/dingfang/PayQRActivity;

    .line 124
    .line 125
    invoke-static {p2}, Lcom/auraudio/music/dingfang/PayQRActivity;->access$000(Lcom/auraudio/music/dingfang/PayQRActivity;)Landroid/os/Handler;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    invoke-virtual {p2, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 130
    .line 131
    .line 132
    :cond_3
    :goto_0
    return-void
.end method
