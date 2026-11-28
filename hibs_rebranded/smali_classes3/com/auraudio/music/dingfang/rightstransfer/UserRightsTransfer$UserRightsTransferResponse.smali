.class Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferResponse;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/utils/MemberCenterUtils$ResponseInterface;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "UserRightsTransferResponse"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferResponse;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onError(ILjava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferResponse;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->access$000(Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;)Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferInterface;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferResponse;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->access$000(Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;)Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferInterface;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferInterface;->onError(ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public success(Ljava/lang/Object;II)V
    .locals 0

    .line 1
    packed-switch p2, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    goto/16 :goto_0

    .line 5
    .line 6
    :pswitch_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferResponse;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->access$000(Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;)Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferInterface;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferResponse;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 15
    .line 16
    invoke-static {p1}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->access$000(Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;)Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferInterface;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-interface {p1}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferInterface;->successRightsTransfer()V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferResponse;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 24
    .line 25
    invoke-static {p1}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->access$100(Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;)Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object p2, p0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferResponse;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 30
    .line 31
    invoke-static {p2}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->access$100(Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;)Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    const p3, 0x7f130698

    .line 36
    .line 37
    .line 38
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :pswitch_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferResponse;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 47
    .line 48
    invoke-static {p1}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->access$000(Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;)Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferInterface;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-eqz p1, :cond_1

    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferResponse;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 55
    .line 56
    invoke-static {p1}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->access$000(Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;)Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferInterface;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-interface {p1}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferInterface;->sendEmailSuccess()V

    .line 61
    .line 62
    .line 63
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferResponse;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 64
    .line 65
    invoke-static {p1}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->access$100(Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;)Landroid/content/Context;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iget-object p2, p0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferResponse;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 70
    .line 71
    invoke-static {p2}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->access$100(Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;)Landroid/content/Context;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    const p3, 0x7f1305f4

    .line 76
    .line 77
    .line 78
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :pswitch_2
    check-cast p1, Ljava/lang/String;

    .line 87
    .line 88
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 89
    .line 90
    .line 91
    move-result p2

    .line 92
    if-nez p2, :cond_2

    .line 93
    .line 94
    iget-object p2, p0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferResponse;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 95
    .line 96
    invoke-static {p2}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->access$000(Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;)Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferInterface;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    if-eqz p2, :cond_3

    .line 101
    .line 102
    iget-object p2, p0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferResponse;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 103
    .line 104
    invoke-static {p2}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->access$000(Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;)Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferInterface;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    invoke-interface {p2, p1}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferInterface;->getTokenSuccess(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferResponse;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 113
    .line 114
    invoke-static {p1}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->access$100(Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;)Landroid/content/Context;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    iget-object p2, p0, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer$UserRightsTransferResponse;->this$0:Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;

    .line 119
    .line 120
    invoke-static {p2}, Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;->access$100(Lcom/auraudio/music/dingfang/rightstransfer/UserRightsTransfer;)Landroid/content/Context;

    .line 121
    .line 122
    .line 123
    move-result-object p2

    .line 124
    const p3, 0x7f1301cf

    .line 125
    .line 126
    .line 127
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    :cond_3
    :goto_0
    return-void

    .line 135
    :pswitch_data_0
    .packed-switch 0x13
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
