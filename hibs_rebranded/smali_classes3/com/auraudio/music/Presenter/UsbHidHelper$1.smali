.class Lcom/auraudio/music/Presenter/UsbHidHelper$1;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/UsbHidHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/UsbHidHelper;Landroid/os/Looper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$1;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 4
    .param p1    # Landroid/os/Message;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const-wide/16 v1, 0x1f4

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    :pswitch_0
    goto/16 :goto_1

    .line 9
    .line 10
    :pswitch_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$1;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$800(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 13
    .line 14
    .line 15
    goto/16 :goto_1

    .line 16
    .line 17
    :pswitch_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$1;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 18
    .line 19
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$400(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 20
    .line 21
    .line 22
    goto/16 :goto_1

    .line 23
    .line 24
    :pswitch_3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$1;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 25
    .line 26
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$1500(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 27
    .line 28
    .line 29
    goto/16 :goto_1

    .line 30
    .line 31
    :pswitch_4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$1;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 32
    .line 33
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$700(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 34
    .line 35
    .line 36
    goto/16 :goto_1

    .line 37
    .line 38
    :pswitch_5
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$1;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 39
    .line 40
    invoke-static {v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$200(Lcom/auraudio/music/Presenter/UsbHidHelper;)Landroid/os/Handler;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget p1, p1, Landroid/os/Message;->what:I

    .line 45
    .line 46
    invoke-virtual {v0, p1}, Landroid/os/Handler;->removeMessages(I)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$1;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 50
    .line 51
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$1400(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$1;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 55
    .line 56
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$200(Lcom/auraudio/music/Presenter/UsbHidHelper;)Landroid/os/Handler;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    const/16 v0, 0x6d

    .line 61
    .line 62
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 63
    .line 64
    .line 65
    goto/16 :goto_1

    .line 66
    .line 67
    :pswitch_6
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    const-string v1, "tag"

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    iget-object v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$1;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 78
    .line 79
    invoke-static {v1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$900(Lcom/auraudio/music/Presenter/UsbHidHelper;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    new-instance v2, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 86
    .line 87
    .line 88
    const-string v3, "MSG_USBHID_SET_COVER tag: "

    .line 89
    .line 90
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 104
    .line 105
    instance-of v0, p1, Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;

    .line 106
    .line 107
    if-eqz v0, :cond_1

    .line 108
    .line 109
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$1;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 110
    .line 111
    check-cast p1, Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;

    .line 112
    .line 113
    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$1000(Lcom/auraudio/music/Presenter/UsbHidHelper;Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;)V

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :pswitch_7
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    if-eqz p1, :cond_0

    .line 122
    .line 123
    const-string v0, "needCover"

    .line 124
    .line 125
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    goto :goto_0

    .line 130
    :cond_0
    const/4 p1, 0x1

    .line 131
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$1;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 132
    .line 133
    invoke-static {v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$1200(Lcom/auraudio/music/Presenter/UsbHidHelper;)Lo5/a;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-static {v0, v1, p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$1300(Lcom/auraudio/music/Presenter/UsbHidHelper;Lo5/a;Z)V

    .line 138
    .line 139
    .line 140
    goto :goto_1

    .line 141
    :pswitch_8
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$1;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 142
    .line 143
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$1100(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 144
    .line 145
    .line 146
    goto :goto_1

    .line 147
    :pswitch_9
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$1;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 148
    .line 149
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$600(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 150
    .line 151
    .line 152
    goto :goto_1

    .line 153
    :pswitch_a
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$1;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 154
    .line 155
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$500(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 156
    .line 157
    .line 158
    goto :goto_1

    .line 159
    :pswitch_b
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$1;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 160
    .line 161
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$200(Lcom/auraudio/music/Presenter/UsbHidHelper;)Landroid/os/Handler;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    const/16 v0, 0x65

    .line 166
    .line 167
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 168
    .line 169
    .line 170
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$1;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 171
    .line 172
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$300(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 173
    .line 174
    .line 175
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$1;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 176
    .line 177
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$200(Lcom/auraudio/music/Presenter/UsbHidHelper;)Landroid/os/Handler;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 182
    .line 183
    .line 184
    :cond_1
    :goto_1
    return-void

    .line 185
    :pswitch_data_0
    .packed-switch 0x65
        :pswitch_b
        :pswitch_0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method
