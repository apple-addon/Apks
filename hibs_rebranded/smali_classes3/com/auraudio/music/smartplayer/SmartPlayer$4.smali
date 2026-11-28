.class Lcom/auraudio/music/smartplayer/SmartPlayer$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/UsbDeviceService$SettingListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/SmartPlayer;->initUsbAudioSetting(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/SmartPlayer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$4;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onSetting()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$4;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getUacDsdVolumeLock()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    const/4 v1, -0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$4;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getUacDsdCompensate()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    :goto_0
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->setUacDsdCompensate(I)V

    .line 22
    .line 23
    .line 24
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$4;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getUacBusSpeed()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->setUacBusSpeed(I)V

    .line 35
    .line 36
    .line 37
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$4;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 42
    .line 43
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getUacWorkMode()Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->setUacWorkMode(Z)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$4;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getUacSampleBit()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    const/4 v2, 0x0

    .line 57
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setUacSampleBit(IZ)V

    .line 58
    .line 59
    .line 60
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v1}, Lcom/auraudio/music/tools/UsbDeviceService;->getUacMaxDsdSampleRate()I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->setUacMaxDsdSampleRate(I)V

    .line 73
    .line 74
    .line 75
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/SmartPlayer$4;->this$0:Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 80
    .line 81
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getUacResetAlt()Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->setUacResetAlt(I)V

    .line 86
    .line 87
    .line 88
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {v0}, Lcom/auraudio/music/tools/UsbDeviceService;->getUacVolumeLockFormOnline()Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_1

    .line 97
    .line 98
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {v0, v2, v2}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->enableVolCtrl(ZZ)V

    .line 107
    .line 108
    .line 109
    :cond_1
    return-void
.end method
