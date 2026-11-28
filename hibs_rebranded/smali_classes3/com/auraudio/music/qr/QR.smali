.class public Lcom/auraudio/music/qr/QR;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/qr/QR$InstanceHolder;
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/qr/QR$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/qr/QR;-><init>()V

    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/qr/QR;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/qr/QR$InstanceHolder;->access$100()Lcom/auraudio/music/qr/QR;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public onDecode(Lcom/auraudio/music/Activity/BaseActivity;Ljava/lang/String;)V
    .locals 4

    .line 1
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/qr/QrManager;->getInstance()Lcom/auraudio/music/qr/QrManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2}, Lcom/auraudio/music/qr/QrManager;->detectDecoder(Ljava/lang/String;)Lcom/auraudio/music/qr/QrManager$AbsDecoder;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v1, v0, Lcom/auraudio/music/qr/decoder/MsebV1Decoder;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p2}, Lcom/auraudio/music/qr/QrManager$AbsDecoder;->onDecoded(Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    check-cast p2, Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    .line 18
    .line 19
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/Activity3/MsebSettingActivity;->C4(Landroid/content/Context;Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :catch_0
    move-exception p1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    instance-of v1, v0, Lcom/auraudio/music/qr/decoder/PeqV1Decoder;

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    invoke-virtual {v0, p2}, Lcom/auraudio/music/qr/QrManager$AbsDecoder;->onDecoded(Ljava/lang/String;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    check-cast p2, Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/Activity/PEQActivity;->T5(Landroid/content/Context;Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;Z)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    instance-of v1, v0, Lcom/auraudio/music/qr/decoder/EqV1Decoder;

    .line 41
    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    invoke-virtual {v0, p2}, Lcom/auraudio/music/qr/QrManager$AbsDecoder;->onDecoded(Ljava/lang/String;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    check-cast p2, Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    .line 49
    .line 50
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/EqActivity;->m6(Landroid/content/Context;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_2
    instance-of v1, v0, Lcom/auraudio/music/qr/decoder/LoginForExternalDecoder;

    .line 55
    .line 56
    if-eqz v1, :cond_4

    .line 57
    .line 58
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    if-nez v1, :cond_3

    .line 67
    .line 68
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    const p2, 0x7f13037b

    .line 73
    .line 74
    .line 75
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_3
    invoke-virtual {v0, p2}, Lcom/auraudio/music/qr/QrManager$AbsDecoder;->onDecoded(Ljava/lang/String;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    check-cast p2, Ljava/lang/String;

    .line 84
    .line 85
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/user/HibyUser;->token()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-static {p1}, Lcom/hiby/music/sdk/util/DspUtil;->getAPPLanguage(Landroid/content/Context;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    invoke-virtual {v0, v1, p2, v2, v3}, Lcom/auraudio/music/smartplayer/user/UserManager;->loginByExt(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    new-instance v0, Lcom/auraudio/music/qr/QR$1;

    .line 122
    .line 123
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/qr/QR$1;-><init>(Lcom/auraudio/music/qr/QR;Lcom/auraudio/music/Activity/BaseActivity;)V

    .line 124
    .line 125
    .line 126
    invoke-interface {p2, v0}, Lcom/auraudio/music/smartplayer/user/Call;->call(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :cond_4
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    const-string p2, "unknown decoder"

    .line 135
    .line 136
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 137
    .line 138
    .line 139
    goto :goto_1

    .line 140
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 141
    .line 142
    .line 143
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 148
    .line 149
    .line 150
    move-result-object p2

    .line 151
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {p2, v0}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    const v0, 0x7f130562

    .line 160
    .line 161
    .line 162
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object p2

    .line 166
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    :goto_1
    return-void
.end method
