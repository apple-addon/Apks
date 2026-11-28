.class public Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver$a;
    }
.end annotation


# static fields
.field public static c:I = 0x1

.field public static final d:Ljava/lang/String; = "BluetoothConnectState"

.field public static final e:J = 0x3e8L

.field public static final f:I = 0x540

.field public static final g:I = 0x50c


# instance fields
.field public a:Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver$a;

.field public b:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Landroid/bluetooth/BluetoothDevice;)I
    .locals 2

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 4
    .line 5
    const/16 v1, 0x1f

    .line 6
    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    const-string v0, "android.permission.BLUETOOTH_CONNECT"

    .line 10
    .line 11
    invoke-static {p1, v0}, LJ/d;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p2}, Landroid/bluetooth/BluetoothDevice;->getBluetoothClass()Landroid/bluetooth/BluetoothClass;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    :try_start_0
    invoke-virtual {p2}, Landroid/bluetooth/BluetoothDevice;->getBluetoothClass()Landroid/bluetooth/BluetoothClass;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothClass;->getDeviceClass()I

    .line 28
    .line 29
    .line 30
    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    goto :goto_1

    .line 32
    :catch_0
    move-exception p1

    .line 33
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-virtual {p2}, Landroid/bluetooth/BluetoothDevice;->getBluetoothClass()Landroid/bluetooth/BluetoothClass;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    :try_start_1
    invoke-virtual {p2}, Landroid/bluetooth/BluetoothDevice;->getBluetoothClass()Landroid/bluetooth/BluetoothClass;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1}, Landroid/bluetooth/BluetoothClass;->getDeviceClass()I

    .line 48
    .line 49
    .line 50
    move-result p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 51
    goto :goto_1

    .line 52
    :catch_1
    move-exception p1

    .line 53
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 54
    .line 55
    .line 56
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 57
    :goto_1
    return p1
.end method

.method public final b(Landroid/content/Context;Landroid/bluetooth/BluetoothDevice;)Z
    .locals 5

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "0000110a-0000-1000-8000-00805f9b34fb"

    .line 7
    .line 8
    invoke-static {v1}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    const-string v1, "0000110b-0000-1000-8000-00805f9b34fb"

    .line 16
    .line 17
    invoke-static {v1}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    const-string v1, "00001108-0000-1000-8000-00805f9b34fb"

    .line 25
    .line 26
    invoke-static {v1}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    const-string v1, "0000111e-0000-1000-8000-00805f9b34fb"

    .line 34
    .line 35
    invoke-static {v1}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 43
    .line 44
    const/16 v2, 0x1f

    .line 45
    .line 46
    const/4 v3, 0x1

    .line 47
    const/4 v4, 0x0

    .line 48
    if-lt v1, v2, :cond_2

    .line 49
    .line 50
    const-string v1, "android.permission.BLUETOOTH_CONNECT"

    .line 51
    .line 52
    invoke-static {p1, v1}, LJ/d;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-nez p1, :cond_5

    .line 57
    .line 58
    invoke-virtual {p2}, Landroid/bluetooth/BluetoothDevice;->getUuids()[Landroid/os/ParcelUuid;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-static {}, Lcom/hiby/music/sdk/util/LogWriter;->getInstance()Lcom/hiby/music/sdk/util/LogWriter;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    new-instance v1, Ljava/lang/StringBuilder;

    .line 67
    .line 68
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 69
    .line 70
    .line 71
    const-string v2, "###uuids:"

    .line 72
    .line 73
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-static {p1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {p2, v1}, Lcom/hiby/music/sdk/util/LogWriter;->recordErrorLog(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    if-nez p1, :cond_0

    .line 91
    .line 92
    return v4

    .line 93
    :cond_0
    array-length p2, p1

    .line 94
    const/4 v1, 0x0

    .line 95
    :goto_0
    if-ge v1, p2, :cond_5

    .line 96
    .line 97
    aget-object v2, p1, v1

    .line 98
    .line 99
    invoke-virtual {v2}, Landroid/os/ParcelUuid;->getUuid()Ljava/util/UUID;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    invoke-interface {v0, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    if-eqz v2, :cond_1

    .line 108
    .line 109
    return v3

    .line 110
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_2
    invoke-virtual {p2}, Landroid/bluetooth/BluetoothDevice;->getUuids()[Landroid/os/ParcelUuid;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    if-nez p1, :cond_3

    .line 118
    .line 119
    return v4

    .line 120
    :cond_3
    array-length p2, p1

    .line 121
    const/4 v1, 0x0

    .line 122
    :goto_1
    if-ge v1, p2, :cond_5

    .line 123
    .line 124
    aget-object v2, p1, v1

    .line 125
    .line 126
    invoke-virtual {v2}, Landroid/os/ParcelUuid;->getUuid()Ljava/util/UUID;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    invoke-interface {v0, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    if-eqz v2, :cond_4

    .line 135
    .line 136
    return v3

    .line 137
    :cond_4
    add-int/lit8 v1, v1, 0x1

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_5
    return v4
.end method

.method public final c(Landroid/content/Context;Landroid/bluetooth/BluetoothDevice;)Z
    .locals 4

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;->a(Landroid/content/Context;Landroid/bluetooth/BluetoothDevice;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "###deviceClass:"

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lcom/hiby/music/sdk/util/LogWriter;->getInstance()Lcom/hiby/music/sdk/util/LogWriter;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    new-instance v3, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v1, v2}, Lcom/hiby/music/sdk/util/LogWriter;->recordErrorLog(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const/16 v1, 0x540

    .line 48
    .line 49
    const/4 v2, 0x0

    .line 50
    if-ne v0, v1, :cond_0

    .line 51
    .line 52
    return v2

    .line 53
    :cond_0
    const/16 v1, 0x400

    .line 54
    .line 55
    if-ne v0, v1, :cond_1

    .line 56
    .line 57
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;->b(Landroid/content/Context;Landroid/bluetooth/BluetoothDevice;)Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    invoke-static {}, Lcom/hiby/music/sdk/util/LogWriter;->getInstance()Lcom/hiby/music/sdk/util/LogWriter;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    new-instance v0, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    const-string v1, "###isAudioDevice:"

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {p2, v0}, Lcom/hiby/music/sdk/util/LogWriter;->recordErrorLog(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    return p1

    .line 86
    :cond_1
    return v2
.end method

.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 12

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsXiaopengCar()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1b

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1b

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCar()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1b

    .line 18
    .line 19
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->isCarDevice(Landroid/content/Context;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    goto/16 :goto_4

    .line 26
    .line 27
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-static {}, Lcom/hiby/music/sdk/util/LogWriter;->getInstance()Lcom/hiby/music/sdk/util/LogWriter;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    new-instance v3, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    const-string v4, "action   :  "

    .line 48
    .line 49
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-virtual {v2, v3}, Lcom/hiby/music/sdk/util/LogWriter;->recordErrorLog(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    const-string v2, "android.bluetooth.adapter.action.STATE_CHANGED"

    .line 63
    .line 64
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    const-wide/16 v3, 0xc8

    .line 69
    .line 70
    const/16 v5, 0xdf

    .line 71
    .line 72
    if-eqz v2, :cond_6

    .line 73
    .line 74
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->isHibyAudioDevice()Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-eqz p1, :cond_5

    .line 79
    .line 80
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    if-ne p1, v5, :cond_5

    .line 89
    .line 90
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlaying()Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-eqz p1, :cond_2

    .line 95
    .line 96
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->pause()V

    .line 97
    .line 98
    .line 99
    invoke-static {}, Lcom/hiby/music/sdk/util/AudioUtils;->pause()V

    .line 100
    .line 101
    .line 102
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;->a:Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver$a;

    .line 103
    .line 104
    if-nez p1, :cond_3

    .line 105
    .line 106
    new-instance p1, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver$a;

    .line 107
    .line 108
    invoke-direct {p1}, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver$a;-><init>()V

    .line 109
    .line 110
    .line 111
    iput-object p1, p0, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;->a:Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver$a;

    .line 112
    .line 113
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;->a:Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver$a;

    .line 114
    .line 115
    sget p2, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;->c:I

    .line 116
    .line 117
    invoke-virtual {p1, p2}, Landroid/os/Handler;->hasMessages(I)Z

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    if-eqz p1, :cond_4

    .line 122
    .line 123
    iget-object p1, p0, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;->a:Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver$a;

    .line 124
    .line 125
    sget p2, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;->c:I

    .line 126
    .line 127
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeMessages(I)V

    .line 128
    .line 129
    .line 130
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;->a:Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver$a;

    .line 131
    .line 132
    sget p2, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;->c:I

    .line 133
    .line 134
    invoke-virtual {p1, p2, v3, v4}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 135
    .line 136
    .line 137
    :cond_5
    return-void

    .line 138
    :cond_6
    const-string v2, "android.bluetooth.device.extra.DEVICE"

    .line 139
    .line 140
    invoke-virtual {p2, v2}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    check-cast v2, Landroid/bluetooth/BluetoothDevice;

    .line 145
    .line 146
    const-string v6, "android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED"

    .line 147
    .line 148
    invoke-virtual {v6, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v6

    .line 152
    const/4 v7, 0x0

    .line 153
    const/4 v8, 0x2

    .line 154
    if-eqz v6, :cond_7

    .line 155
    .line 156
    const-string v1, "android.bluetooth.adapter.extra.CONNECTION_STATE"

    .line 157
    .line 158
    invoke-virtual {p2, v1, v7}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 159
    .line 160
    .line 161
    move-result v7

    .line 162
    goto :goto_0

    .line 163
    :cond_7
    const-string v6, "android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED"

    .line 164
    .line 165
    invoke-virtual {v6, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v6

    .line 169
    const/4 v9, -0x1

    .line 170
    if-nez v6, :cond_8

    .line 171
    .line 172
    const-string v6, "android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED"

    .line 173
    .line 174
    invoke-virtual {v6, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    if-eqz v1, :cond_c

    .line 179
    .line 180
    :cond_8
    const-string v1, "android.bluetooth.profile.extra.STATE"

    .line 181
    .line 182
    invoke-virtual {p2, v1, v9}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 183
    .line 184
    .line 185
    move-result p2

    .line 186
    invoke-static {}, Lcom/hiby/music/sdk/util/LogWriter;->getInstance()Lcom/hiby/music/sdk/util/LogWriter;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    new-instance v6, Ljava/lang/StringBuilder;

    .line 191
    .line 192
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 193
    .line 194
    .line 195
    const-string v10, "profileState   :  "

    .line 196
    .line 197
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v6, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v6

    .line 207
    invoke-virtual {v1, v6}, Lcom/hiby/music/sdk/util/LogWriter;->recordErrorLog(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    if-ne p2, v8, :cond_9

    .line 211
    .line 212
    const/4 v7, 0x2

    .line 213
    goto :goto_0

    .line 214
    :cond_9
    const/4 v1, 0x1

    .line 215
    if-ne p2, v1, :cond_a

    .line 216
    .line 217
    const/4 v7, 0x1

    .line 218
    goto :goto_0

    .line 219
    :cond_a
    const/4 v1, 0x3

    .line 220
    if-ne p2, v1, :cond_b

    .line 221
    .line 222
    const/4 v7, 0x3

    .line 223
    goto :goto_0

    .line 224
    :cond_b
    if-nez p2, :cond_c

    .line 225
    .line 226
    goto :goto_0

    .line 227
    :cond_c
    const/4 v7, -0x1

    .line 228
    :goto_0
    invoke-static {}, Lcom/hiby/music/sdk/util/LogWriter;->getInstance()Lcom/hiby/music/sdk/util/LogWriter;

    .line 229
    .line 230
    .line 231
    move-result-object p2

    .line 232
    new-instance v1, Ljava/lang/StringBuilder;

    .line 233
    .line 234
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 235
    .line 236
    .line 237
    const-string v6, "blueconState   :  "

    .line 238
    .line 239
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 240
    .line 241
    .line 242
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 243
    .line 244
    .line 245
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    invoke-virtual {p2, v1}, Lcom/hiby/music/sdk/util/LogWriter;->recordErrorLog(Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {p0, p1, v2}, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;->a(Landroid/content/Context;Landroid/bluetooth/BluetoothDevice;)I

    .line 253
    .line 254
    .line 255
    move-result p2

    .line 256
    const/16 v1, 0x50c

    .line 257
    .line 258
    const/16 v6, 0x540

    .line 259
    .line 260
    if-eqz v7, :cond_12

    .line 261
    .line 262
    if-eq v7, v8, :cond_d

    .line 263
    .line 264
    goto/16 :goto_4

    .line 265
    .line 266
    :cond_d
    invoke-static {}, Lcom/hiby/music/sdk/util/LogWriter;->getInstance()Lcom/hiby/music/sdk/util/LogWriter;

    .line 267
    .line 268
    .line 269
    move-result-object v3

    .line 270
    const-string v4, "STATE_CONNECTED : -----"

    .line 271
    .line 272
    invoke-virtual {v3, v4}, Lcom/hiby/music/sdk/util/LogWriter;->recordErrorLog(Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    sput-object v2, Lcom/auraudio/music/tools/BluetoothUtil;->currentConnectDivice:Landroid/bluetooth/BluetoothDevice;

    .line 276
    .line 277
    if-eq p2, v6, :cond_11

    .line 278
    .line 279
    if-eq p2, v1, :cond_11

    .line 280
    .line 281
    invoke-virtual {p0, p1, v2}, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;->b(Landroid/content/Context;Landroid/bluetooth/BluetoothDevice;)Z

    .line 282
    .line 283
    .line 284
    move-result p1

    .line 285
    if-nez p1, :cond_e

    .line 286
    .line 287
    goto :goto_1

    .line 288
    :cond_e
    invoke-static {}, Lcom/hiby/music/sdk/uat/SmartUAT;->isUATDevice()Z

    .line 289
    .line 290
    .line 291
    move-result p1

    .line 292
    if-eqz p1, :cond_f

    .line 293
    .line 294
    const/16 p1, 0xe8

    .line 295
    .line 296
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->changeRender(I)V

    .line 297
    .line 298
    .line 299
    goto/16 :goto_4

    .line 300
    .line 301
    :cond_f
    invoke-static {}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->isLHDCDevice()Z

    .line 302
    .line 303
    .line 304
    move-result p1

    .line 305
    if-eqz p1, :cond_10

    .line 306
    .line 307
    const/16 p1, 0xe7

    .line 308
    .line 309
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->changeRender(I)V

    .line 310
    .line 311
    .line 312
    goto/16 :goto_4

    .line 313
    .line 314
    :cond_10
    invoke-virtual {v0, v5}, Lcom/auraudio/music/smartplayer/SmartPlayer;->changeRender(I)V

    .line 315
    .line 316
    .line 317
    goto/16 :goto_4

    .line 318
    .line 319
    :cond_11
    :goto_1
    return-void

    .line 320
    :cond_12
    invoke-static {}, Lcom/hiby/music/sdk/util/LogWriter;->getInstance()Lcom/hiby/music/sdk/util/LogWriter;

    .line 321
    .line 322
    .line 323
    move-result-object v7

    .line 324
    const-string v8, "STATE_DISCONNECTED : -----"

    .line 325
    .line 326
    invoke-virtual {v7, v8}, Lcom/hiby/music/sdk/util/LogWriter;->recordErrorLog(Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 330
    .line 331
    .line 332
    move-result-wide v7

    .line 333
    iget-wide v9, p0, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;->b:J

    .line 334
    .line 335
    sub-long/2addr v7, v9

    .line 336
    const-wide/16 v9, 0x3e8

    .line 337
    .line 338
    cmp-long v11, v7, v9

    .line 339
    .line 340
    if-gez v11, :cond_13

    .line 341
    .line 342
    return-void

    .line 343
    :cond_13
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 344
    .line 345
    .line 346
    move-result-wide v7

    .line 347
    iput-wide v7, p0, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;->b:J

    .line 348
    .line 349
    const/4 v7, 0x0

    .line 350
    sput-object v7, Lcom/auraudio/music/tools/BluetoothUtil;->currentConnectDivice:Landroid/bluetooth/BluetoothDevice;

    .line 351
    .line 352
    invoke-static {}, Lcom/auraudio/music/broadcast/HeadSetBroadcast;->b()Z

    .line 353
    .line 354
    .line 355
    move-result v7

    .line 356
    if-nez v7, :cond_1b

    .line 357
    .line 358
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 359
    .line 360
    .line 361
    move-result-object v7

    .line 362
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 363
    .line 364
    .line 365
    move-result-object v7

    .line 366
    invoke-virtual {v7}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 367
    .line 368
    .line 369
    move-result v7

    .line 370
    if-ne v7, v5, :cond_18

    .line 371
    .line 372
    invoke-static {}, Lcom/hiby/music/sdk/Util;->checkAppProduct()Z

    .line 373
    .line 374
    .line 375
    move-result v5

    .line 376
    if-eqz v5, :cond_14

    .line 377
    .line 378
    invoke-static {p1}, Lcom/auraudio/music/tools/OsBuildTool;->isCarUiMode(Landroid/content/Context;)Z

    .line 379
    .line 380
    .line 381
    move-result v5

    .line 382
    if-eqz v5, :cond_14

    .line 383
    .line 384
    return-void

    .line 385
    :cond_14
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 386
    .line 387
    .line 388
    move-result-object v5

    .line 389
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlaying()Z

    .line 390
    .line 391
    .line 392
    move-result v5

    .line 393
    if-eqz v5, :cond_18

    .line 394
    .line 395
    if-eq p2, v6, :cond_17

    .line 396
    .line 397
    if-eq p2, v1, :cond_17

    .line 398
    .line 399
    invoke-virtual {p0, p1, v2}, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;->b(Landroid/content/Context;Landroid/bluetooth/BluetoothDevice;)Z

    .line 400
    .line 401
    .line 402
    move-result p2

    .line 403
    if-nez p2, :cond_15

    .line 404
    .line 405
    goto :goto_2

    .line 406
    :cond_15
    invoke-virtual {p0, p1, v2}, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;->c(Landroid/content/Context;Landroid/bluetooth/BluetoothDevice;)Z

    .line 407
    .line 408
    .line 409
    move-result p2

    .line 410
    if-eqz p2, :cond_16

    .line 411
    .line 412
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->pause()V

    .line 413
    .line 414
    .line 415
    invoke-static {}, Lcom/hiby/music/sdk/util/AudioUtils;->pause()V

    .line 416
    .line 417
    .line 418
    :cond_16
    const-string p2, "android.permission.BLUETOOTH_CONNECT"

    .line 419
    .line 420
    invoke-static {p1, p2}, LJ/d;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    .line 421
    .line 422
    .line 423
    move-result p1

    .line 424
    if-nez p1, :cond_18

    .line 425
    .line 426
    if-eqz v2, :cond_18

    .line 427
    .line 428
    invoke-static {}, Lcom/hiby/music/sdk/util/LogWriter;->getInstance()Lcom/hiby/music/sdk/util/LogWriter;

    .line 429
    .line 430
    .line 431
    move-result-object p1

    .line 432
    new-instance p2, Ljava/lang/StringBuilder;

    .line 433
    .line 434
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 435
    .line 436
    .line 437
    const-string v0, "Disconnect blue device: "

    .line 438
    .line 439
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 440
    .line 441
    .line 442
    invoke-virtual {v2}, Landroid/bluetooth/BluetoothDevice;->getName()Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v0

    .line 446
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 447
    .line 448
    .line 449
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    move-result-object p2

    .line 453
    invoke-virtual {p1, p2}, Lcom/hiby/music/sdk/util/LogWriter;->recordErrorLog(Ljava/lang/String;)V

    .line 454
    .line 455
    .line 456
    goto :goto_3

    .line 457
    :cond_17
    :goto_2
    return-void

    .line 458
    :cond_18
    :goto_3
    iget-object p1, p0, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;->a:Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver$a;

    .line 459
    .line 460
    if-nez p1, :cond_19

    .line 461
    .line 462
    new-instance p1, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver$a;

    .line 463
    .line 464
    invoke-direct {p1}, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver$a;-><init>()V

    .line 465
    .line 466
    .line 467
    iput-object p1, p0, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;->a:Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver$a;

    .line 468
    .line 469
    :cond_19
    iget-object p1, p0, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;->a:Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver$a;

    .line 470
    .line 471
    sget p2, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;->c:I

    .line 472
    .line 473
    invoke-virtual {p1, p2}, Landroid/os/Handler;->hasMessages(I)Z

    .line 474
    .line 475
    .line 476
    move-result p1

    .line 477
    if-eqz p1, :cond_1a

    .line 478
    .line 479
    iget-object p1, p0, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;->a:Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver$a;

    .line 480
    .line 481
    sget p2, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;->c:I

    .line 482
    .line 483
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeMessages(I)V

    .line 484
    .line 485
    .line 486
    :cond_1a
    iget-object p1, p0, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;->a:Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver$a;

    .line 487
    .line 488
    sget p2, Lcom/auraudio/music/broadcast/BluetoothConnectStateReceiver;->c:I

    .line 489
    .line 490
    invoke-virtual {p1, p2, v3, v4}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 491
    .line 492
    .line 493
    :cond_1b
    :goto_4
    return-void
.end method
