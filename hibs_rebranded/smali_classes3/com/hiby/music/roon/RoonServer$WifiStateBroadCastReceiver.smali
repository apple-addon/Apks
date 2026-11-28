.class Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/roon/RoonServer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "WifiStateBroadCastReceiver"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/roon/RoonServer;


# direct methods
.method private constructor <init>(Lcom/hiby/music/roon/RoonServer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;->this$0:Lcom/hiby/music/roon/RoonServer;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/hiby/music/roon/RoonServer;Lcom/hiby/music/roon/RoonServer$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;-><init>(Lcom/hiby/music/roon/RoonServer;)V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, -0x1

    .line 13
    sparse-switch v0, :sswitch_data_0

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :sswitch_0
    const-string v0, "roon_service_check_on_off_from_audio_setting"

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-nez p1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v1, 0x3

    .line 27
    goto :goto_0

    .line 28
    :sswitch_1
    const-string v0, "android.net.wifi.STATE_CHANGE"

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-nez p1, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v1, 0x2

    .line 38
    goto :goto_0

    .line 39
    :sswitch_2
    const-string v0, "hiby_audio_server_mute_state_change"

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-nez p1, :cond_2

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    const/4 v1, 0x1

    .line 49
    goto :goto_0

    .line 50
    :sswitch_3
    const-string v0, "android.media.VOLUME_CHANGED_ACTION"

    .line 51
    .line 52
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-nez p1, :cond_3

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    const/4 v1, 0x0

    .line 60
    :goto_0
    packed-switch v1, :pswitch_data_0

    .line 61
    .line 62
    .line 63
    goto/16 :goto_1

    .line 64
    .line 65
    :pswitch_0
    iget-object p1, p0, Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;->this$0:Lcom/hiby/music/roon/RoonServer;

    .line 66
    .line 67
    invoke-static {p1}, Lcom/hiby/music/roon/RoonServer;->access$1200(Lcom/hiby/music/roon/RoonServer;)Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    invoke-virtual {p1, p2}, Lcom/hiby/music/roon/RoonServer;->isRoonServicesOn(Landroid/content/Context;)Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_4

    .line 76
    .line 77
    iget-object p1, p0, Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;->this$0:Lcom/hiby/music/roon/RoonServer;

    .line 78
    .line 79
    invoke-virtual {p1}, Lcom/hiby/music/roon/RoonServer;->isRoonStart()Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-nez p1, :cond_6

    .line 84
    .line 85
    iget-object p1, p0, Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;->this$0:Lcom/hiby/music/roon/RoonServer;

    .line 86
    .line 87
    iget-object p2, p1, Lcom/hiby/music/roon/RoonServer;->JSonSring:Ljava/lang/String;

    .line 88
    .line 89
    invoke-static {p1, p2}, Lcom/hiby/music/roon/RoonServer;->access$1300(Lcom/hiby/music/roon/RoonServer;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    goto/16 :goto_1

    .line 93
    .line 94
    :cond_4
    iget-object p1, p0, Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;->this$0:Lcom/hiby/music/roon/RoonServer;

    .line 95
    .line 96
    invoke-virtual {p1}, Lcom/hiby/music/roon/RoonServer;->isRoonStart()Z

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    if-eqz p1, :cond_6

    .line 101
    .line 102
    iget-object p1, p0, Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;->this$0:Lcom/hiby/music/roon/RoonServer;

    .line 103
    .line 104
    invoke-static {p1}, Lcom/hiby/music/roon/RoonServer;->access$1100(Lcom/hiby/music/roon/RoonServer;)Z

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :pswitch_1
    const-string p1, "networkInfo"

    .line 109
    .line 110
    invoke-virtual {p2, p1}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    check-cast p1, Landroid/net/NetworkInfo;

    .line 115
    .line 116
    if-eqz p1, :cond_6

    .line 117
    .line 118
    invoke-virtual {p1}, Landroid/net/NetworkInfo;->getState()Landroid/net/NetworkInfo$State;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    new-instance p2, Ljava/lang/StringBuilder;

    .line 123
    .line 124
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 125
    .line 126
    .line 127
    const-string v0, "onReceive: isRoonStart "

    .line 128
    .line 129
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    iget-object v0, p0, Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;->this$0:Lcom/hiby/music/roon/RoonServer;

    .line 133
    .line 134
    invoke-virtual {v0}, Lcom/hiby/music/roon/RoonServer;->isRoonStart()Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    const-string v0, "RoonServer"

    .line 146
    .line 147
    invoke-static {v0, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 148
    .line 149
    .line 150
    sget-object p2, Landroid/net/NetworkInfo$State;->CONNECTED:Landroid/net/NetworkInfo$State;

    .line 151
    .line 152
    if-ne p1, p2, :cond_5

    .line 153
    .line 154
    iget-object p1, p0, Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;->this$0:Lcom/hiby/music/roon/RoonServer;

    .line 155
    .line 156
    invoke-virtual {p1}, Lcom/hiby/music/roon/RoonServer;->isRoonStart()Z

    .line 157
    .line 158
    .line 159
    move-result p1

    .line 160
    if-nez p1, :cond_6

    .line 161
    .line 162
    iget-object p1, p0, Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;->this$0:Lcom/hiby/music/roon/RoonServer;

    .line 163
    .line 164
    invoke-static {p1}, Lcom/hiby/music/roon/RoonServer;->access$1000(Lcom/hiby/music/roon/RoonServer;)Landroid/os/Handler;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    new-instance p2, Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver$1;

    .line 169
    .line 170
    invoke-direct {p2, p0}, Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver$1;-><init>(Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;)V

    .line 171
    .line 172
    .line 173
    const-wide/16 v0, 0x7d0

    .line 174
    .line 175
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 176
    .line 177
    .line 178
    goto :goto_1

    .line 179
    :cond_5
    sget-object p2, Landroid/net/NetworkInfo$State;->DISCONNECTED:Landroid/net/NetworkInfo$State;

    .line 180
    .line 181
    if-ne p1, p2, :cond_6

    .line 182
    .line 183
    iget-object p1, p0, Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;->this$0:Lcom/hiby/music/roon/RoonServer;

    .line 184
    .line 185
    invoke-virtual {p1}, Lcom/hiby/music/roon/RoonServer;->isRoonStart()Z

    .line 186
    .line 187
    .line 188
    move-result p1

    .line 189
    if-eqz p1, :cond_6

    .line 190
    .line 191
    iget-object p1, p0, Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;->this$0:Lcom/hiby/music/roon/RoonServer;

    .line 192
    .line 193
    invoke-static {p1}, Lcom/hiby/music/roon/RoonServer;->access$1100(Lcom/hiby/music/roon/RoonServer;)Z

    .line 194
    .line 195
    .line 196
    goto :goto_1

    .line 197
    :pswitch_2
    iget-object p1, p0, Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;->this$0:Lcom/hiby/music/roon/RoonServer;

    .line 198
    .line 199
    invoke-static {p1}, Lcom/hiby/music/roon/RoonServer;->access$1400(Lcom/hiby/music/roon/RoonServer;)V

    .line 200
    .line 201
    .line 202
    goto :goto_1

    .line 203
    :pswitch_3
    iget-object p1, p0, Lcom/hiby/music/roon/RoonServer$WifiStateBroadCastReceiver;->this$0:Lcom/hiby/music/roon/RoonServer;

    .line 204
    .line 205
    invoke-static {p1}, Lcom/hiby/music/roon/RoonServer;->access$1400(Lcom/hiby/music/roon/RoonServer;)V

    .line 206
    .line 207
    .line 208
    :cond_6
    :goto_1
    return-void

    .line 209
    :sswitch_data_0
    .sparse-switch
        -0x73abbf83 -> :sswitch_3
        -0x6d0a2e28 -> :sswitch_2
        -0x147b62d9 -> :sswitch_1
        0x64eca7de -> :sswitch_0
    .end sparse-switch

    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
