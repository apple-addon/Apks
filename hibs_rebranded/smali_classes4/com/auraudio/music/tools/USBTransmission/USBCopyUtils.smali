.class public Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils$SdcardReceiver;
    }
.end annotation


# static fields
.field private static mUSBUtils:Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;


# instance fields
.field private fileTool:LG4/a;

.field private mContext:Landroid/content/Context;

.field private mUsbManager:Landroid/hardware/usb/UsbManager;

.field private sdcardReceiver:Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils$SdcardReceiver;


# direct methods
.method private constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;->mContext:Landroid/content/Context;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;->init()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;)LG4/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;->fileTool:LG4/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static getInstance(Landroid/content/Context;)Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;->mUSBUtils:Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;->mUSBUtils:Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v0, p0}, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;->setContext(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    sget-object p0, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;->mUSBUtils:Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;

    .line 17
    .line 18
    return-object p0
.end method

.method private init()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    const-string v1, "usb"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/hardware/usb/UsbManager;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;->mUsbManager:Landroid/hardware/usb/UsbManager;

    .line 12
    .line 13
    new-instance v0, LG4/a;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;->mContext:Landroid/content/Context;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-direct {v0, v1, v2}, LG4/a;-><init>(Landroid/content/Context;LG4/a$l;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;->fileTool:LG4/a;

    .line 22
    .line 23
    new-instance v0, Landroid/content/IntentFilter;

    .line 24
    .line 25
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 26
    .line 27
    .line 28
    new-instance v0, Landroid/content/IntentFilter;

    .line 29
    .line 30
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v1, "android.intent.action.MEDIA_EJECT"

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string v1, "android.intent.action.MEDIA_UNMOUNTED"

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const-string v1, "android.intent.action.MEDIA_REMOVED"

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const-string v1, "android.intent.action.MEDIA_BAD_REMOVAL"

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const-string v1, "android.intent.action.MEDIA_MOUNTED"

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const/16 v1, 0x3e8

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->setPriority(I)V

    .line 61
    .line 62
    .line 63
    const-string v1, "file"

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addDataScheme(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    new-instance v1, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils$SdcardReceiver;

    .line 69
    .line 70
    invoke-direct {v1, p0}, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils$SdcardReceiver;-><init>(Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;)V

    .line 71
    .line 72
    .line 73
    iput-object v1, p0, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;->sdcardReceiver:Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils$SdcardReceiver;

    .line 74
    .line 75
    iget-object v2, p0, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;->mContext:Landroid/content/Context;

    .line 76
    .line 77
    invoke-static {v2, v1, v0}, Lcom/hiby/music/sdk/Util;->registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method


# virtual methods
.method public cancel()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;->sdcardReceiver:Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils$SdcardReceiver;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public getUSBDevices()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;->mUsbManager:Landroid/hardware/usb/UsbManager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/hardware/usb/UsbManager;->getDeviceList()Ljava/util/HashMap;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Ljava/util/Map$Entry;

    .line 26
    .line 27
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 28
    .line 29
    new-instance v3, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v4, " key : "

    .line 35
    .line 36
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    check-cast v4, Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v4, "    UsbDevice : "

    .line 49
    .line 50
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    check-cast v1, Landroid/hardware/usb/UsbDevice;

    .line 58
    .line 59
    invoke-virtual {v1}, Landroid/hardware/usb/UsbDevice;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    return-void
.end method

.method public setContext(Landroid/content/Context;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    new-instance v0, LG4/a;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v0, p1, v1}, LG4/a;-><init>(Landroid/content/Context;LG4/a$l;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/tools/USBTransmission/USBCopyUtils;->fileTool:LG4/a;

    .line 10
    .line 11
    return-void
.end method
