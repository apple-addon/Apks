.class public Lcom/hiby/music/smartlink/receiver/WifiStateReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# instance fields
.field private server:Lcom/hiby/music/smartlink/server/WifiServer;


# direct methods
.method public constructor <init>(Lcom/hiby/music/smartlink/server/WifiServer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/hiby/music/smartlink/receiver/WifiStateReceiver;->server:Lcom/hiby/music/smartlink/server/WifiServer;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "android.net.wifi.WIFI_STATE_CHANGED"

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    const-string v1, "wifi_state"

    .line 14
    .line 15
    const/4 v2, -0x1

    .line 16
    invoke-virtual {p2, v1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iget-object v2, p0, Lcom/hiby/music/smartlink/receiver/WifiStateReceiver;->server:Lcom/hiby/music/smartlink/server/WifiServer;

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    invoke-virtual {v2, v1}, Lcom/hiby/music/smartlink/server/WifiServer;->handleMessage(I)V

    .line 25
    .line 26
    .line 27
    :cond_0
    const-string v1, "android.net.wifi.STATE_CHANGE"

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_5

    .line 34
    .line 35
    const-string v0, "networkInfo"

    .line 36
    .line 37
    invoke-virtual {p2, v0}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    if-nez p2, :cond_1

    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    check-cast p2, Landroid/net/NetworkInfo;

    .line 45
    .line 46
    invoke-virtual {p2}, Landroid/net/NetworkInfo;->getTypeName()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    const-string v1, "WIFI"

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-nez v0, :cond_2

    .line 57
    .line 58
    return-void

    .line 59
    :cond_2
    invoke-virtual {p2}, Landroid/net/NetworkInfo;->getState()Landroid/net/NetworkInfo$State;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    sget-object v0, Landroid/net/NetworkInfo$State;->DISCONNECTING:Landroid/net/NetworkInfo$State;

    .line 64
    .line 65
    if-ne p2, v0, :cond_3

    .line 66
    .line 67
    iget-object p1, p0, Lcom/hiby/music/smartlink/receiver/WifiStateReceiver;->server:Lcom/hiby/music/smartlink/server/WifiServer;

    .line 68
    .line 69
    if-eqz p1, :cond_5

    .line 70
    .line 71
    const p2, 0x186a2

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, p2}, Lcom/hiby/music/smartlink/server/WifiServer;->handleMessage(I)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_3
    sget-object v0, Landroid/net/NetworkInfo$State;->CONNECTED:Landroid/net/NetworkInfo$State;

    .line 79
    .line 80
    if-ne p2, v0, :cond_5

    .line 81
    .line 82
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/server/JNIManager;->getServerIP()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-nez v0, :cond_4

    .line 95
    .line 96
    const/4 v0, 0x0

    .line 97
    invoke-static {p1, v0}, Lcom/hiby/music/smartlink/server/WifiServer;->getSimpleWifiIP(Landroid/content/Context;Z)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-nez v0, :cond_4

    .line 106
    .line 107
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result p2

    .line 111
    if-nez p2, :cond_4

    .line 112
    .line 113
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    invoke-virtual {p2, p1}, Lcom/hiby/music/smartlink/server/JNIManager;->setServerIP(Ljava/lang/String;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->native_get_new_ip()V

    .line 121
    .line 122
    .line 123
    :cond_4
    iget-object p1, p0, Lcom/hiby/music/smartlink/receiver/WifiStateReceiver;->server:Lcom/hiby/music/smartlink/server/WifiServer;

    .line 124
    .line 125
    if-eqz p1, :cond_5

    .line 126
    .line 127
    const p2, 0x186a1

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1, p2}, Lcom/hiby/music/smartlink/server/WifiServer;->handleMessage(I)V

    .line 131
    .line 132
    .line 133
    :cond_5
    :goto_0
    return-void
.end method
