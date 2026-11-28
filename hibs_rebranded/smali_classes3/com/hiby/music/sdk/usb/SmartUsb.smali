.class public Lcom/hiby/music/sdk/usb/SmartUsb;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/sdk/usb/SmartUsb$MyHandler;,
        Lcom/hiby/music/sdk/usb/SmartUsb$UacDevice;,
        Lcom/hiby/music/sdk/usb/SmartUsb$SrDevice;
    }
.end annotation


# static fields
.field public static final ACTION_SMART_USB_PREPARED:Ljava/lang/String; = "com.hiby.music.sdk.SMART_USB_PREPARED"

.field private static final ACTION_USB_PERMISSION_RESULT:Ljava/lang/String; = "com.hiby.music.sdk.USB_PERMISSION_GRANTED"

.field public static final KEY_USB_DEVICE_TYPE:Ljava/lang/String; = "usb_device_type"

.field private static final TAG:Ljava/lang/String; = "SmartUsb"

.field public static final USBDATA:Ljava/lang/String; = "usb_data"

.field private static instance:Lcom/hiby/music/sdk/usb/SmartUsb;


# instance fields
.field private connectUsbDevice:Landroid/hardware/usb/UsbDevice;

.field private mActiveDeviceInfo:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mContext:Landroid/content/Context;

.field private mCurrentDevice:I

.field private mH:Lcom/hiby/music/sdk/usb/SmartUsb$MyHandler;

.field private mIsUSbOnlyForHiby:Z

.field private mUsbManager:Landroid/hardware/usb/UsbManager;

.field private final mUsbReceiver:Landroid/content/BroadcastReceiver;

.field private usbDeviceConnection:Landroid/hardware/usb/UsbDeviceConnection;


# direct methods
.method private constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mActiveDeviceInfo:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mIsUSbOnlyForHiby:Z

    .line 13
    .line 14
    new-instance v0, Lcom/hiby/music/sdk/usb/SmartUsb$MyHandler;

    .line 15
    .line 16
    invoke-direct {v0}, Lcom/hiby/music/sdk/usb/SmartUsb$MyHandler;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mH:Lcom/hiby/music/sdk/usb/SmartUsb$MyHandler;

    .line 20
    .line 21
    new-instance v0, Lcom/hiby/music/sdk/usb/SmartUsb$1;

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lcom/hiby/music/sdk/usb/SmartUsb$1;-><init>(Lcom/hiby/music/sdk/usb/SmartUsb;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mUsbReceiver:Landroid/content/BroadcastReceiver;

    .line 27
    .line 28
    const/4 v1, -0x1

    .line 29
    iput v1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mCurrentDevice:I

    .line 30
    .line 31
    iput-object p1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mContext:Landroid/content/Context;

    .line 32
    .line 33
    const-string v1, "usb"

    .line 34
    .line 35
    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Landroid/hardware/usb/UsbManager;

    .line 40
    .line 41
    iput-object p1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mUsbManager:Landroid/hardware/usb/UsbManager;

    .line 42
    .line 43
    new-instance p1, Landroid/content/IntentFilter;

    .line 44
    .line 45
    const-string v1, "com.hiby.music.sdk.USB_PERMISSION_GRANTED"

    .line 46
    .line 47
    invoke-direct {p1, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    iget-object v1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mContext:Landroid/content/Context;

    .line 51
    .line 52
    invoke-static {v1, v0, p1}, Lcom/hiby/music/sdk/Util;->registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/hiby/music/sdk/usb/SmartUsb;->native_init()I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    const-string v0, "SmartUsb"

    .line 60
    .line 61
    if-eqz p1, :cond_0

    .line 62
    .line 63
    const-string p1, "native init failed."

    .line 64
    .line 65
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 66
    .line 67
    .line 68
    :cond_0
    const-string p1, "SmartUsb init"

    .line 69
    .line 70
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public static Destroy()V
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/usb/SmartUsb;->instance:Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {v0}, Lcom/hiby/music/sdk/usb/SmartUsb;->destroy()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public static Initialization(Landroid/content/Context;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/usb/SmartUsb;->instance:Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/hiby/music/sdk/usb/SmartUsb;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/hiby/music/sdk/usb/SmartUsb;->instance:Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public static synthetic access$000(Lcom/hiby/music/sdk/usb/SmartUsb;Landroid/hardware/usb/UsbDevice;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hiby/music/sdk/usb/SmartUsb;->onPermissionGranted(Landroid/hardware/usb/UsbDevice;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$102(Lcom/hiby/music/sdk/usb/SmartUsb;Landroid/hardware/usb/UsbDevice;)Landroid/hardware/usb/UsbDevice;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->connectUsbDevice:Landroid/hardware/usb/UsbDevice;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$202(Lcom/hiby/music/sdk/usb/SmartUsb;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mIsUSbOnlyForHiby:Z

    .line 2
    .line 3
    return p1
.end method

.method private destroy()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/hiby/music/sdk/usb/SmartUsb;->native_deinit()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mContext:Landroid/content/Context;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mUsbReceiver:Landroid/content/BroadcastReceiver;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private findActiveDevice(Landroid/hardware/usb/UsbDevice;)Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mActiveDeviceInfo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->getPid()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getProductId()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-ne v2, v3, :cond_0

    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->getVid()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getVendorId()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-ne v2, v3, :cond_0

    .line 38
    .line 39
    return-object v1

    .line 40
    :cond_1
    const/4 p1, 0x0

    .line 41
    return-object p1
.end method

.method public static get()Lcom/hiby/music/sdk/usb/SmartUsb;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/usb/SmartUsb;->instance:Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 2
    .line 3
    return-object v0
.end method

.method private getUsbAudioList()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroid/hardware/usb/UsbDevice;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "usb"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/hardware/usb/UsbManager;

    .line 12
    .line 13
    new-instance v1, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/hardware/usb/UsbManager;->getDeviceList()Ljava/util/HashMap;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-eqz v2, :cond_2

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/hardware/usb/UsbManager;->getDeviceList()Ljava/util/HashMap;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v2}, Ljava/util/HashMap;->size()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-lez v2, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0}, Landroid/hardware/usb/UsbManager;->getDeviceList()Ljava/util/HashMap;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_2

    .line 51
    .line 52
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    check-cast v2, Landroid/hardware/usb/UsbDevice;

    .line 57
    .line 58
    invoke-direct {p0, v2}, Lcom/hiby/music/sdk/usb/SmartUsb;->hasAudioInteface(Landroid/hardware/usb/UsbDevice;)Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-nez v3, :cond_1

    .line 63
    .line 64
    invoke-direct {p0, v2}, Lcom/hiby/music/sdk/usb/SmartUsb;->isBulkAudioDevice(Landroid/hardware/usb/UsbDevice;)Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_0

    .line 69
    .line 70
    :cond_1
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    return-object v1
.end method

.method private hasAudioInteface(Landroid/hardware/usb/UsbDevice;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    :goto_0
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getInterfaceCount()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    if-ge v1, v2, :cond_2

    .line 11
    .line 12
    invoke-virtual {p1, v1}, Landroid/hardware/usb/UsbDevice;->getInterface(I)Landroid/hardware/usb/UsbInterface;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2}, Landroid/hardware/usb/UsbInterface;->getInterfaceClass()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x1

    .line 21
    if-ne v2, v3, :cond_1

    .line 22
    .line 23
    return v3

    .line 24
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_2
    return v0
.end method

.method private isBulkAudioDevice(Landroid/hardware/usb/UsbDevice;)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    :goto_0
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getInterfaceCount()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    if-ge v1, v2, :cond_2

    .line 11
    .line 12
    invoke-virtual {p1, v1}, Landroid/hardware/usb/UsbDevice;->getInterface(I)Landroid/hardware/usb/UsbInterface;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2}, Landroid/hardware/usb/UsbInterface;->getInterfaceClass()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    const/16 v4, 0xff

    .line 21
    .line 22
    if-ne v3, v4, :cond_1

    .line 23
    .line 24
    invoke-virtual {v2}, Landroid/hardware/usb/UsbInterface;->getInterfaceSubclass()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    const/4 v4, 0x2

    .line 29
    if-ne v3, v4, :cond_1

    .line 30
    .line 31
    invoke-virtual {v2}, Landroid/hardware/usb/UsbInterface;->getInterfaceProtocol()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    const/4 v3, 0x1

    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    return v3

    .line 39
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    return v0
.end method

.method private onPermissionGranted(Landroid/hardware/usb/UsbDevice;I)V
    .locals 3

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/usb/SmartUsb;->findActiveDevice(Landroid/hardware/usb/UsbDevice;)Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "SmartUsb"

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->setReady(Z)V

    .line 11
    .line 12
    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v2, "Broadcast ACTION_SMART_USB_PREPARED has sent, deviceType "

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    new-instance v0, Landroid/content/Intent;

    .line 34
    .line 35
    const-string v1, "com.hiby.music.sdk.SMART_USB_PREPARED"

    .line 36
    .line 37
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const-string v1, "usb_device_type"

    .line 41
    .line 42
    invoke-virtual {v0, v1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 43
    .line 44
    .line 45
    iget-object p2, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mContext:Landroid/content/Context;

    .line 46
    .line 47
    invoke-virtual {p2, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 48
    .line 49
    .line 50
    iput-boolean p1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mIsUSbOnlyForHiby:Z

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    const/4 p2, 0x0

    .line 54
    iput-object p2, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->connectUsbDevice:Landroid/hardware/usb/UsbDevice;

    .line 55
    .line 56
    const/4 p2, 0x0

    .line 57
    iput-boolean p2, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mIsUSbOnlyForHiby:Z

    .line 58
    .line 59
    new-instance p2, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 62
    .line 63
    .line 64
    const-string v0, "sorry but no such device : (vid="

    .line 65
    .line 66
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getVendorId()I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string v0, ";pid="

    .line 77
    .line 78
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getProductId()I

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    const-string p1, ")"

    .line 89
    .line 90
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-static {v1, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 98
    .line 99
    .line 100
    :goto_0
    return-void
.end method

.method private requestPermission(Landroid/hardware/usb/UsbDevice;I)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string v1, "requestPermission : , deviceType="

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "SmartUsb"

    .line 22
    .line 23
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mUsbManager:Landroid/hardware/usb/UsbManager;

    .line 27
    .line 28
    invoke-virtual {v0, p1}, Landroid/hardware/usb/UsbManager;->hasPermission(Landroid/hardware/usb/UsbDevice;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    const-string v0, "already has permission, use usb device directly without dialog."

    .line 35
    .line 36
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->connectUsbDevice:Landroid/hardware/usb/UsbDevice;

    .line 40
    .line 41
    invoke-direct {p0, p1, p2}, Lcom/hiby/music/sdk/usb/SmartUsb;->onPermissionGranted(Landroid/hardware/usb/UsbDevice;I)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/usb/SmartUsb;->tryGrantPermission(Landroid/hardware/usb/UsbDevice;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mUsbManager:Landroid/hardware/usb/UsbManager;

    .line 52
    .line 53
    invoke-virtual {v0, p1}, Landroid/hardware/usb/UsbManager;->hasPermission(Landroid/hardware/usb/UsbDevice;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_2

    .line 58
    .line 59
    const-string v0, "grantPermission success, use usb device directly without dialog."

    .line 60
    .line 61
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 62
    .line 63
    .line 64
    iput-object p1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->connectUsbDevice:Landroid/hardware/usb/UsbDevice;

    .line 65
    .line 66
    invoke-direct {p0, p1, p2}, Lcom/hiby/music/sdk/usb/SmartUsb;->onPermissionGranted(Landroid/hardware/usb/UsbDevice;I)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_2
    new-instance v0, Landroid/content/Intent;

    .line 71
    .line 72
    const-string v1, "com.hiby.music.sdk.USB_PERMISSION_GRANTED"

    .line 73
    .line 74
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    iget-object v1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mContext:Landroid/content/Context;

    .line 78
    .line 79
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 84
    .line 85
    .line 86
    const-string v1, "usb_device_type"

    .line 87
    .line 88
    invoke-virtual {v0, v1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 89
    .line 90
    .line 91
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 92
    .line 93
    const/16 v1, 0x1f

    .line 94
    .line 95
    const/4 v2, 0x0

    .line 96
    if-lt p2, v1, :cond_3

    .line 97
    .line 98
    iget-object p2, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mContext:Landroid/content/Context;

    .line 99
    .line 100
    const/high16 v1, 0x2000000

    .line 101
    .line 102
    invoke-static {p2, v2, v0, v1}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    goto :goto_0

    .line 107
    :cond_3
    iget-object p2, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mContext:Landroid/content/Context;

    .line 108
    .line 109
    invoke-static {p2, v2, v0, v2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    :goto_0
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    const/16 v1, 0xe7

    .line 126
    .line 127
    if-eq v0, v1, :cond_4

    .line 128
    .line 129
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-virtual {v0}, Lcom/hiby/music/sdk/SmartAv;->native_pause()V

    .line 134
    .line 135
    .line 136
    :cond_4
    iput-object p1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->connectUsbDevice:Landroid/hardware/usb/UsbDevice;

    .line 137
    .line 138
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mUsbManager:Landroid/hardware/usb/UsbManager;

    .line 139
    .line 140
    invoke-virtual {v0, p1, p2}, Landroid/hardware/usb/UsbManager;->requestPermission(Landroid/hardware/usb/UsbDevice;Landroid/app/PendingIntent;)V

    .line 141
    .line 142
    .line 143
    return-void
.end method

.method private tryGrantPermission(Landroid/hardware/usb/UsbDevice;)Z
    .locals 7

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1e

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-ge v0, v1, :cond_0

    .line 7
    .line 8
    return v2

    .line 9
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mUsbManager:Landroid/hardware/usb/UsbManager;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "grantPermission"

    .line 16
    .line 17
    const/4 v3, 0x2

    .line 18
    new-array v4, v3, [Ljava/lang/Class;

    .line 19
    .line 20
    const-class v5, Landroid/hardware/usb/UsbDevice;

    .line 21
    .line 22
    aput-object v5, v4, v2

    .line 23
    .line 24
    sget-object v5, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 25
    .line 26
    const/4 v6, 0x1

    .line 27
    aput-object v5, v4, v6

    .line 28
    .line 29
    invoke-virtual {v0, v1, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object v1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mUsbManager:Landroid/hardware/usb/UsbManager;

    .line 34
    .line 35
    new-array v3, v3, [Ljava/lang/Object;

    .line 36
    .line 37
    aput-object p1, v3, v2

    .line 38
    .line 39
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    aput-object p1, v3, v6

    .line 48
    .line 49
    invoke-virtual {v0, v1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    .line 52
    return v6

    .line 53
    :catch_0
    move-exception p1

    .line 54
    const-string v0, "SmartUsb"

    .line 55
    .line 56
    const-string v1, "tryGrantPermission failed, fallback to dialog."

    .line 57
    .line 58
    invoke-static {v0, v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 59
    .line 60
    .line 61
    return v2
.end method


# virtual methods
.method public close(I)I
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "close(fd="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string p1, "), conn="

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->usbDeviceConnection:Landroid/hardware/usb/UsbDeviceConnection;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const-string v0, "SmartUsb"

    .line 29
    .line 30
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->usbDeviceConnection:Landroid/hardware/usb/UsbDeviceConnection;

    .line 34
    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDeviceConnection;->close()V

    .line 38
    .line 39
    .line 40
    const/4 p1, 0x0

    .line 41
    iput-object p1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->usbDeviceConnection:Landroid/hardware/usb/UsbDeviceConnection;

    .line 42
    .line 43
    iput-object p1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->connectUsbDevice:Landroid/hardware/usb/UsbDevice;

    .line 44
    .line 45
    const/4 p1, 0x0

    .line 46
    return p1

    .line 47
    :cond_0
    const/4 p1, -0x1

    .line 48
    return p1
.end method

.method public getAccessUsbDevice()Landroid/hardware/usb/UsbDevice;
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/sdk/usb/SmartUsb;->getUsbAudioList()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    return-object v2

    .line 13
    :cond_0
    iget v1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mCurrentDevice:I

    .line 14
    .line 15
    const/4 v3, -0x1

    .line 16
    if-ne v1, v3, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroid/hardware/usb/UsbDevice;

    .line 24
    .line 25
    return-object v0

    .line 26
    :cond_1
    :try_start_0
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/hardware/usb/UsbDevice;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    return-object v0

    .line 33
    :catch_0
    move-exception v0

    .line 34
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 35
    .line 36
    .line 37
    return-object v2
.end method

.method public getActiveAudioDevice()Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mActiveDeviceInfo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->type()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/4 v3, 0x1

    .line 24
    if-ne v2, v3, :cond_0

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->ready()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    return-object v1

    .line 33
    :cond_1
    const/4 v0, 0x0

    .line 34
    return-object v0
.end method

.method public getActiveDevices()Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v2, "getActiveDevices: mActiveDeviceInfo size "

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget-object v2, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mActiveDeviceInfo:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const-string v2, "SmartUsb"

    .line 30
    .line 31
    invoke-static {v2, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mActiveDeviceInfo:Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-eqz v3, :cond_1

    .line 45
    .line 46
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    check-cast v3, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;

    .line 51
    .line 52
    invoke-virtual {v3}, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->ready()Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-eqz v4, :cond_0

    .line 57
    .line 58
    new-instance v4, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string v5, "getActiveDevices: bus "

    .line 64
    .line 65
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v3}, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->getBusNum()I

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string v5, ", devAddr "

    .line 76
    .line 77
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3}, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->getDeviceNum()I

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    invoke-static {v2, v4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 101
    .line 102
    .line 103
    const-string v3, "getActiveDevices: ret list size "

    .line 104
    .line 105
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-static {v2, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 120
    .line 121
    .line 122
    return-object v0
.end method

.method public getActiveSrDevice()Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mActiveDeviceInfo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->type()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/4 v3, 0x2

    .line 24
    if-ne v2, v3, :cond_0

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->ready()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    return-object v1

    .line 33
    :cond_1
    const/4 v0, 0x0

    .line 34
    return-object v0
.end method

.method public getActiveSrDevicePid()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mActiveDeviceInfo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->type()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/4 v3, 0x2

    .line 24
    if-ne v2, v3, :cond_0

    .line 25
    .line 26
    iget v0, v1, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->pid:I

    .line 27
    .line 28
    return v0

    .line 29
    :cond_1
    const/4 v0, 0x0

    .line 30
    return v0
.end method

.method public getActiveSrDeviceVid()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mActiveDeviceInfo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->type()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/4 v3, 0x2

    .line 24
    if-ne v2, v3, :cond_0

    .line 25
    .line 26
    iget v0, v1, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->vid:I

    .line 27
    .line 28
    return v0

    .line 29
    :cond_1
    const/4 v0, 0x0

    .line 30
    return v0
.end method

.method public getCurrentDevice()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mCurrentDevice:I

    .line 2
    .line 3
    return v0
.end method

.method public getUsbDeviceCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mUsbManager:Landroid/hardware/usb/UsbManager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/hardware/usb/UsbManager;->getDeviceList()Ljava/util/HashMap;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public getUsbVidPid()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mUsbManager:Landroid/hardware/usb/UsbManager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/hardware/usb/UsbManager;->getDeviceList()Ljava/util/HashMap;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-lez v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroid/hardware/usb/UsbDevice;

    .line 34
    .line 35
    new-instance v1, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Landroid/hardware/usb/UsbDevice;->getProductId()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v2, "_"

    .line 48
    .line 49
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Landroid/hardware/usb/UsbDevice;->getVendorId()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    return-object v0

    .line 64
    :cond_0
    const-string v0, "usb_data"

    .line 65
    .line 66
    return-object v0
.end method

.method public hasActiveAudioDevice()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mActiveDeviceInfo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->type()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/4 v3, 0x1

    .line 24
    if-ne v2, v3, :cond_0

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->ready()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v3, 0x0

    .line 34
    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v1, "hasActiveSrDevice return "

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const-string v1, "SmartUsb"

    .line 52
    .line 53
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 54
    .line 55
    .line 56
    return v3
.end method

.method public hasActiveSrDevice()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mActiveDeviceInfo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->type()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/4 v3, 0x2

    .line 24
    if-ne v2, v3, :cond_0

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->ready()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    const/4 v0, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 v0, 0x0

    .line 35
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string v2, "hasActiveSrDevice return "

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    const-string v2, "SmartUsb"

    .line 53
    .line 54
    invoke-static {v2, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    return v0
.end method

.method public hidConnected(Landroid/hardware/usb/UsbDevice;)V
    .locals 4

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "com.hiby.music.sdk.USB_PERMISSION_GRANTED"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mContext:Landroid/content/Context;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const/high16 v3, 0x2000000

    .line 12
    .line 13
    invoke-static {v1, v2, v0, v3}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mUsbManager:Landroid/hardware/usb/UsbManager;

    .line 18
    .line 19
    invoke-virtual {v1, p1, v0}, Landroid/hardware/usb/UsbManager;->requestPermission(Landroid/hardware/usb/UsbDevice;Landroid/app/PendingIntent;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public isUSbOnlyForHiby()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mIsUSbOnlyForHiby:Z

    .line 2
    .line 3
    return v0
.end method

.method public native native_deinit()V
.end method

.method public native native_get_usb_pid()I
.end method

.method public native native_get_usb_product_name()Ljava/lang/String;
.end method

.method public native native_get_usb_version()I
.end method

.method public native native_get_usb_vid()I
.end method

.method public native native_init()I
.end method

.method public open()I
    .locals 3

    .line 5
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->connectUsbDevice:Landroid/hardware/usb/UsbDevice;

    if-nez v0, :cond_0

    .line 6
    invoke-virtual {p0}, Lcom/hiby/music/sdk/usb/SmartUsb;->getAccessUsbDevice()Landroid/hardware/usb/UsbDevice;

    move-result-object v0

    iput-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->connectUsbDevice:Landroid/hardware/usb/UsbDevice;

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->connectUsbDevice:Landroid/hardware/usb/UsbDevice;

    if-eqz v0, :cond_2

    .line 8
    iget-object v1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mUsbManager:Landroid/hardware/usb/UsbManager;

    invoke-virtual {v1, v0}, Landroid/hardware/usb/UsbManager;->hasPermission(Landroid/hardware/usb/UsbDevice;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 9
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->usbDeviceConnection:Landroid/hardware/usb/UsbDeviceConnection;

    if-eqz v0, :cond_1

    .line 10
    invoke-virtual {v0}, Landroid/hardware/usb/UsbDeviceConnection;->close()V

    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->usbDeviceConnection:Landroid/hardware/usb/UsbDeviceConnection;

    .line 12
    :cond_1
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mUsbManager:Landroid/hardware/usb/UsbManager;

    iget-object v1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->connectUsbDevice:Landroid/hardware/usb/UsbDevice;

    invoke-virtual {v0, v1}, Landroid/hardware/usb/UsbManager;->openDevice(Landroid/hardware/usb/UsbDevice;)Landroid/hardware/usb/UsbDeviceConnection;

    move-result-object v0

    iput-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->usbDeviceConnection:Landroid/hardware/usb/UsbDeviceConnection;

    .line 13
    :cond_2
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->usbDeviceConnection:Landroid/hardware/usb/UsbDeviceConnection;

    const-string v1, "SmartUsb"

    if-eqz v0, :cond_3

    .line 14
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "open() fd="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->usbDeviceConnection:Landroid/hardware/usb/UsbDeviceConnection;

    invoke-virtual {v2}, Landroid/hardware/usb/UsbDeviceConnection;->getFileDescriptor()I

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ", conn="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->usbDeviceConnection:Landroid/hardware/usb/UsbDeviceConnection;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 15
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->usbDeviceConnection:Landroid/hardware/usb/UsbDeviceConnection;

    invoke-virtual {v0}, Landroid/hardware/usb/UsbDeviceConnection;->getFileDescriptor()I

    move-result v0

    return v0

    .line 16
    :cond_3
    const-string v0, "No such usb device open."

    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const/4 v0, -0x1

    return v0
.end method

.method public open(Ljava/lang/String;)Landroid/hardware/usb/UsbDeviceConnection;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mUsbManager:Landroid/hardware/usb/UsbManager;

    invoke-virtual {v0}, Landroid/hardware/usb/UsbManager;->getDeviceList()Ljava/util/HashMap;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/hardware/usb/UsbDevice;

    if-eqz p1, :cond_0

    .line 2
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mUsbManager:Landroid/hardware/usb/UsbManager;

    invoke-virtual {v0, p1}, Landroid/hardware/usb/UsbManager;->hasPermission(Landroid/hardware/usb/UsbDevice;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mUsbManager:Landroid/hardware/usb/UsbManager;

    invoke-virtual {v0, p1}, Landroid/hardware/usb/UsbManager;->openDevice(Landroid/hardware/usb/UsbDevice;)Landroid/hardware/usb/UsbDeviceConnection;

    move-result-object p1

    return-object p1

    .line 4
    :cond_0
    const-string p1, "SmartUsb"

    const-string v0, "No such usb device."

    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const/4 p1, 0x0

    return-object p1
.end method

.method public printlnString(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public screenOn()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mActiveDeviceInfo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->device()Landroid/hardware/usb/UsbDevice;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    if-nez v2, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    iget-object v2, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mUsbManager:Landroid/hardware/usb/UsbManager;

    .line 27
    .line 28
    invoke-virtual {v2}, Landroid/hardware/usb/UsbManager;->getDeviceList()Ljava/util/HashMap;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v1}, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->device()Landroid/hardware/usb/UsbDevice;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v3}, Landroid/hardware/usb/UsbDevice;->getDeviceName()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Landroid/hardware/usb/UsbDevice;

    .line 45
    .line 46
    if-eqz v2, :cond_0

    .line 47
    .line 48
    iget-object v3, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mUsbManager:Landroid/hardware/usb/UsbManager;

    .line 49
    .line 50
    invoke-virtual {v3, v2}, Landroid/hardware/usb/UsbManager;->hasPermission(Landroid/hardware/usb/UsbDevice;)Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-nez v3, :cond_0

    .line 55
    .line 56
    instance-of v3, v1, Lcom/hiby/music/sdk/usb/SmartUsb$UacDevice;

    .line 57
    .line 58
    const-string v4, "SmartUsb"

    .line 59
    .line 60
    if-eqz v3, :cond_2

    .line 61
    .line 62
    const-string v0, "requestPermission in screenOn for uac device."

    .line 63
    .line 64
    invoke-static {v4, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 65
    .line 66
    .line 67
    const/4 v0, 0x1

    .line 68
    invoke-direct {p0, v2, v0}, Lcom/hiby/music/sdk/usb/SmartUsb;->requestPermission(Landroid/hardware/usb/UsbDevice;I)V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_2
    instance-of v1, v1, Lcom/hiby/music/sdk/usb/SmartUsb$SrDevice;

    .line 73
    .line 74
    if-eqz v1, :cond_0

    .line 75
    .line 76
    const-string v0, "requestPermission in screenOn for sr device."

    .line 77
    .line 78
    invoke-static {v4, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 79
    .line 80
    .line 81
    const/4 v0, 0x2

    .line 82
    invoke-direct {p0, v2, v0}, Lcom/hiby/music/sdk/usb/SmartUsb;->requestPermission(Landroid/hardware/usb/UsbDevice;I)V

    .line 83
    .line 84
    .line 85
    :cond_3
    :goto_1
    return-void
.end method

.method public selectDevice(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mCurrentDevice:I

    .line 2
    .line 3
    return-void
.end method

.method public srConnected(Landroid/hardware/usb/UsbDevice;)V
    .locals 7

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getVendorId()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getProductId()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    iget-object v3, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mActiveDeviceInfo:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    :cond_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    const-string v5, "SmartUsb"

    .line 21
    .line 22
    if-eqz v4, :cond_1

    .line 23
    .line 24
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    check-cast v4, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;

    .line 29
    .line 30
    iget v6, v4, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->vid:I

    .line 31
    .line 32
    if-ne v6, v1, :cond_0

    .line 33
    .line 34
    iget v4, v4, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->pid:I

    .line 35
    .line 36
    if-ne v4, v2, :cond_0

    .line 37
    .line 38
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    new-array v0, v0, [Ljava/lang/Object;

    .line 47
    .line 48
    const/4 v2, 0x0

    .line 49
    aput-object p1, v0, v2

    .line 50
    .line 51
    const/4 p1, 0x1

    .line 52
    aput-object v1, v0, p1

    .line 53
    .line 54
    const-string p1, "Device (%d,%d) alrady exist."

    .line 55
    .line 56
    invoke-static {p1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-static {v5, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_1
    iget-object v1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mActiveDeviceInfo:Ljava/util/List;

    .line 65
    .line 66
    new-instance v2, Lcom/hiby/music/sdk/usb/SmartUsb$SrDevice;

    .line 67
    .line 68
    invoke-direct {v2, p0, p1}, Lcom/hiby/music/sdk/usb/SmartUsb$SrDevice;-><init>(Lcom/hiby/music/sdk/usb/SmartUsb;Landroid/hardware/usb/UsbDevice;)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    new-instance v1, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    const-string v2, "Active Device Info add sr device : "

    .line 80
    .line 81
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getDeviceName()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-static {v5, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 96
    .line 97
    .line 98
    iget-object v1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mContext:Landroid/content/Context;

    .line 99
    .line 100
    const-string v2, "keyguard"

    .line 101
    .line 102
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    check-cast v1, Landroid/app/KeyguardManager;

    .line 107
    .line 108
    iget-object v2, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mUsbManager:Landroid/hardware/usb/UsbManager;

    .line 109
    .line 110
    invoke-virtual {v2, p1}, Landroid/hardware/usb/UsbManager;->hasPermission(Landroid/hardware/usb/UsbDevice;)Z

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    if-nez v2, :cond_2

    .line 115
    .line 116
    invoke-virtual {v1}, Landroid/app/KeyguardManager;->inKeyguardRestrictedInputMode()Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-nez v1, :cond_3

    .line 121
    .line 122
    :cond_2
    invoke-direct {p0, p1, v0}, Lcom/hiby/music/sdk/usb/SmartUsb;->requestPermission(Landroid/hardware/usb/UsbDevice;I)V

    .line 123
    .line 124
    .line 125
    :cond_3
    return-void
.end method

.method public uacConnected(Landroid/hardware/usb/UsbDevice;)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getVendorId()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getProductId()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    iget-object v3, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mActiveDeviceInfo:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    :cond_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    const-string v5, "SmartUsb"

    .line 21
    .line 22
    if-eqz v4, :cond_1

    .line 23
    .line 24
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    check-cast v4, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;

    .line 29
    .line 30
    iget v6, v4, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->vid:I

    .line 31
    .line 32
    if-ne v6, v1, :cond_0

    .line 33
    .line 34
    iget v4, v4, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->pid:I

    .line 35
    .line 36
    if-ne v4, v2, :cond_0

    .line 37
    .line 38
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const/4 v2, 0x2

    .line 47
    new-array v2, v2, [Ljava/lang/Object;

    .line 48
    .line 49
    const/4 v3, 0x0

    .line 50
    aput-object p1, v2, v3

    .line 51
    .line 52
    aput-object v1, v2, v0

    .line 53
    .line 54
    const-string p1, "Device (%x,%x) alrady exist."

    .line 55
    .line 56
    invoke-static {p1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-static {v5, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_1
    iget-object v1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mActiveDeviceInfo:Ljava/util/List;

    .line 65
    .line 66
    new-instance v2, Lcom/hiby/music/sdk/usb/SmartUsb$UacDevice;

    .line 67
    .line 68
    invoke-direct {v2, p0, p1}, Lcom/hiby/music/sdk/usb/SmartUsb$UacDevice;-><init>(Lcom/hiby/music/sdk/usb/SmartUsb;Landroid/hardware/usb/UsbDevice;)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    new-instance v1, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    const-string v2, "Active Device Info add uac device : "

    .line 80
    .line 81
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getDeviceName()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-static {v5, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 96
    .line 97
    .line 98
    iget-object v1, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mContext:Landroid/content/Context;

    .line 99
    .line 100
    const-string v2, "keyguard"

    .line 101
    .line 102
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    check-cast v1, Landroid/app/KeyguardManager;

    .line 107
    .line 108
    iget-object v2, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mUsbManager:Landroid/hardware/usb/UsbManager;

    .line 109
    .line 110
    invoke-virtual {v2, p1}, Landroid/hardware/usb/UsbManager;->hasPermission(Landroid/hardware/usb/UsbDevice;)Z

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    if-nez v2, :cond_2

    .line 115
    .line 116
    invoke-virtual {v1}, Landroid/app/KeyguardManager;->inKeyguardRestrictedInputMode()Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-nez v1, :cond_3

    .line 121
    .line 122
    :cond_2
    invoke-direct {p0, p1, v0}, Lcom/hiby/music/sdk/usb/SmartUsb;->requestPermission(Landroid/hardware/usb/UsbDevice;I)V

    .line 123
    .line 124
    .line 125
    :cond_3
    return-void
.end method

.method public usbDisconnected()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb;->mActiveDeviceInfo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
