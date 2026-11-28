.class Lcom/auraudio/music/Presenter/UsbHidHelper$3;
.super Landroid/content/BroadcastReceiver;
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
.method public constructor <init>(Lcom/auraudio/music/Presenter/UsbHidHelper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$3;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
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
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v1, "usbDeviceReceiver action: "

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 26
    .line 27
    .line 28
    const-string v0, "android.hardware.usb.action.USB_DEVICE_ATTACHED"

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    const-string p2, "android.hardware.usb.action.USB_DEVICE_DETACHED"

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-nez p1, :cond_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$3;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 46
    .line 47
    const/4 p2, 0x0

    .line 48
    invoke-static {p1, p2}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$1802(Lcom/auraudio/music/Presenter/UsbHidHelper;Landroid/hardware/usb/UsbDevice;)Landroid/hardware/usb/UsbDevice;

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$3;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 52
    .line 53
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$1900(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$3;->this$0:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 58
    .line 59
    const-string v0, "device"

    .line 60
    .line 61
    invoke-virtual {p2, v0}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    check-cast p2, Landroid/hardware/usb/UsbDevice;

    .line 66
    .line 67
    invoke-static {p1, p2}, Lcom/auraudio/music/Presenter/UsbHidHelper;->access$1802(Lcom/auraudio/music/Presenter/UsbHidHelper;Landroid/hardware/usb/UsbDevice;)Landroid/hardware/usb/UsbDevice;

    .line 68
    .line 69
    .line 70
    :goto_0
    return-void
.end method
