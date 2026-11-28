.class public Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->x3(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-ne p3, p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->x3(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_2

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    if-eq p3, p1, :cond_1

    .line 20
    .line 21
    const/4 p1, 0x2

    .line 22
    if-ne p3, p1, :cond_2

    .line 23
    .line 24
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-static {}, Lcom/auraudio/music/tools/UsbDeviceService;->getInstance()Lcom/auraudio/music/tools/UsbDeviceService;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-virtual {p2}, Lcom/auraudio/music/tools/UsbDeviceService;->getUsbDevice()Landroid/hardware/usb/UsbDevice;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-virtual {p1, p2}, Lcom/hiby/music/sdk/MediaPlayer;->isSupportHiByMmqDevice(Landroid/hardware/usb/UsbDevice;)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;

    .line 43
    .line 44
    const p2, 0x7f13014e

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->y3(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;Ljava/lang/String;I)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    if-nez p3, :cond_3

    .line 56
    .line 57
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->isUsbRender()Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_3

    .line 66
    .line 67
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;

    .line 68
    .line 69
    const p2, 0x7f130269

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->y3(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;Ljava/lang/String;I)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$e;->a:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;

    .line 81
    .line 82
    invoke-static {p1, p3}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->z3(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;I)V

    .line 83
    .line 84
    .line 85
    :goto_0
    return-void
.end method
