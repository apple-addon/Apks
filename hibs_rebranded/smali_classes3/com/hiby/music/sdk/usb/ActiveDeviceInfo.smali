.class public abstract Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final USB_DEVICE_SA_RENDER:I = 0x2

.field public static final USB_DEVICE_UAC:I = 0x1


# instance fields
.field private busNum:I

.field private deviceNum:I

.field mDevice:Landroid/hardware/usb/UsbDevice;

.field private mReady:Z

.field pid:I

.field vid:I


# direct methods
.method public constructor <init>(Landroid/hardware/usb/UsbDevice;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->busNum:I

    .line 6
    .line 7
    iput v0, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->deviceNum:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->mReady:Z

    .line 11
    .line 12
    iput-object p1, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->mDevice:Landroid/hardware/usb/UsbDevice;

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getVendorId()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iput v0, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->vid:I

    .line 19
    .line 20
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getProductId()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    iput p1, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->pid:I

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public device()Landroid/hardware/usb/UsbDevice;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->mDevice:Landroid/hardware/usb/UsbDevice;

    .line 2
    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_6

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    if-eq v2, v3, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    check-cast p1, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;

    .line 20
    .line 21
    iget v2, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->vid:I

    .line 22
    .line 23
    iget v3, p1, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->vid:I

    .line 24
    .line 25
    if-eq v2, v3, :cond_2

    .line 26
    .line 27
    return v1

    .line 28
    :cond_2
    iget v2, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->pid:I

    .line 29
    .line 30
    iget v3, p1, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->pid:I

    .line 31
    .line 32
    if-eq v2, v3, :cond_3

    .line 33
    .line 34
    return v1

    .line 35
    :cond_3
    iget v2, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->busNum:I

    .line 36
    .line 37
    iget v3, p1, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->busNum:I

    .line 38
    .line 39
    if-eq v2, v3, :cond_4

    .line 40
    .line 41
    return v1

    .line 42
    :cond_4
    iget v2, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->deviceNum:I

    .line 43
    .line 44
    iget p1, p1, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->deviceNum:I

    .line 45
    .line 46
    if-ne v2, p1, :cond_5

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_5
    const/4 v0, 0x0

    .line 50
    :goto_0
    return v0

    .line 51
    :cond_6
    :goto_1
    return v1
.end method

.method public getBusNum()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->busNum:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->mDevice:Landroid/hardware/usb/UsbDevice;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/hardware/usb/UsbDevice;->getDeviceName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0}, Lorg/apache/commons/io/FilenameUtils;->getFullPathNoEndSeparator(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :try_start_0
    invoke-static {v0}, Lorg/apache/commons/io/FilenameUtils;->getBaseName(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iput v0, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->busNum:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catch_0
    move-exception v0

    .line 28
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    :goto_0
    iget v0, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->busNum:I

    .line 32
    .line 33
    return v0
.end method

.method public getDeviceNum()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->deviceNum:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->mDevice:Landroid/hardware/usb/UsbDevice;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/hardware/usb/UsbDevice;->getDeviceName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0}, Lorg/apache/commons/io/FilenameUtils;->getBaseName(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iput v0, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->deviceNum:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception v0

    .line 24
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    :goto_0
    iget v0, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->deviceNum:I

    .line 28
    .line 29
    return v0
.end method

.method public getPid()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->pid:I

    .line 2
    .line 3
    return v0
.end method

.method public getVid()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->vid:I

    .line 2
    .line 3
    return v0
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->vid:I

    .line 2
    .line 3
    mul-int/lit8 v0, v0, 0x1f

    .line 4
    .line 5
    iget v1, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->pid:I

    .line 6
    .line 7
    add-int/2addr v0, v1

    .line 8
    mul-int/lit8 v0, v0, 0x1f

    .line 9
    .line 10
    iget v1, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->busNum:I

    .line 11
    .line 12
    add-int/2addr v0, v1

    .line 13
    mul-int/lit8 v0, v0, 0x1f

    .line 14
    .line 15
    iget v1, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->deviceNum:I

    .line 16
    .line 17
    add-int/2addr v0, v1

    .line 18
    return v0
.end method

.method public ready()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->mReady:Z

    .line 2
    .line 3
    return v0
.end method

.method public setReady(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->mReady:Z

    .line 2
    .line 3
    return-void
.end method

.method public abstract type()I
.end method
