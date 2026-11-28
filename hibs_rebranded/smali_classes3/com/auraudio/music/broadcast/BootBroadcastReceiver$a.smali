.class public final Lcom/auraudio/music/broadcast/BootBroadcastReceiver$a;
.super Landroid/telephony/PhoneStateListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/broadcast/BootBroadcastReceiver;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public final synthetic b:Lcom/auraudio/music/broadcast/BootBroadcastReceiver;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/broadcast/BootBroadcastReceiver;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/broadcast/BootBroadcastReceiver$a;->b:Lcom/auraudio/music/broadcast/BootBroadcastReceiver;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/telephony/PhoneStateListener;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/broadcast/BootBroadcastReceiver$a;->a:Landroid/content/Context;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onCallStateChanged(ILjava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    const/4 p2, 0x1

    .line 4
    if-eq p1, p2, :cond_0

    .line 5
    .line 6
    goto :goto_1

    .line 7
    :cond_0
    :try_start_0
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->isUACRenderEnable()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_2

    .line 16
    .line 17
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Lcom/hiby/music/sdk/usb/SmartUsb;->getActiveAudioDevice()Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_2

    .line 26
    .line 27
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Lcom/hiby/music/sdk/usb/SmartUsb;->usbDisconnected()V

    .line 32
    .line 33
    .line 34
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->updateRender()V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/broadcast/BootBroadcastReceiver$a;->b:Lcom/auraudio/music/broadcast/BootBroadcastReceiver;

    .line 42
    .line 43
    invoke-static {p1, p2}, Lcom/auraudio/music/broadcast/BootBroadcastReceiver;->b(Lcom/auraudio/music/broadcast/BootBroadcastReceiver;Z)Z

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :catch_0
    move-exception p1

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->isUACRenderEnable()Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-eqz p1, :cond_2

    .line 58
    .line 59
    iget-object p1, p0, Lcom/auraudio/music/broadcast/BootBroadcastReceiver$a;->b:Lcom/auraudio/music/broadcast/BootBroadcastReceiver;

    .line 60
    .line 61
    invoke-static {p1}, Lcom/auraudio/music/broadcast/BootBroadcastReceiver;->a(Lcom/auraudio/music/broadcast/BootBroadcastReceiver;)Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_2

    .line 66
    .line 67
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p1}, Lcom/hiby/music/sdk/SmartAv;->native_resume()V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 76
    .line 77
    .line 78
    :cond_2
    :goto_1
    return-void
.end method
