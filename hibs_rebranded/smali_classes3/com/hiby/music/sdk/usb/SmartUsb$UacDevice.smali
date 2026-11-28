.class Lcom/hiby/music/sdk/usb/SmartUsb$UacDevice;
.super Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/usb/SmartUsb;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "UacDevice"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/sdk/usb/SmartUsb;

.field type:I


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/usb/SmartUsb;Landroid/hardware/usb/UsbDevice;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/usb/SmartUsb$UacDevice;->this$0:Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;-><init>(Landroid/hardware/usb/UsbDevice;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iput p1, p0, Lcom/hiby/music/sdk/usb/SmartUsb$UacDevice;->type:I

    .line 8
    .line 9
    return-void
.end method


# virtual methods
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
    invoke-super {p0, p1}, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    return v2

    .line 13
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    if-eq v1, v3, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    check-cast p1, Lcom/hiby/music/sdk/usb/SmartUsb$SrDevice;

    .line 25
    .line 26
    iget v1, p0, Lcom/hiby/music/sdk/usb/SmartUsb$UacDevice;->type:I

    .line 27
    .line 28
    iget p1, p1, Lcom/hiby/music/sdk/usb/SmartUsb$SrDevice;->type:I

    .line 29
    .line 30
    if-eq v1, p1, :cond_3

    .line 31
    .line 32
    return v2

    .line 33
    :cond_3
    return v0
.end method

.method public hashCode()I
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/hiby/music/sdk/usb/ActiveDeviceInfo;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    mul-int/lit8 v0, v0, 0x1f

    .line 6
    .line 7
    iget v1, p0, Lcom/hiby/music/sdk/usb/SmartUsb$UacDevice;->type:I

    .line 8
    .line 9
    add-int/2addr v0, v1

    .line 10
    return v0
.end method

.method public type()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/sdk/usb/SmartUsb$UacDevice;->type:I

    .line 2
    .line 3
    return v0
.end method
