.class public Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final NativeRender:Ljava/lang/String;

.field private device:Lorg/teleal/cling/model/meta/Device;

.field private duration:Ljava/lang/String;

.field private label:[Ljava/lang/String;

.field private realTime:Ljava/lang/String;

.field private udn:Lorg/teleal/cling/model/types/UDN;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    const-string v0, "NativeRender"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->NativeRender:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lorg/teleal/cling/model/meta/Device;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-string v0, "NativeRender"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->NativeRender:Ljava/lang/String;

    .line 5
    invoke-virtual {p1}, Lorg/teleal/cling/model/meta/Device;->getIdentity()Lorg/teleal/cling/model/meta/DeviceIdentity;

    move-result-object v0

    invoke-virtual {v0}, Lorg/teleal/cling/model/meta/DeviceIdentity;->getUdn()Lorg/teleal/cling/model/types/UDN;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->udn:Lorg/teleal/cling/model/types/UDN;

    .line 6
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->device:Lorg/teleal/cling/model/meta/Device;

    return-void
.end method

.method public varargs constructor <init>(Lorg/teleal/cling/model/meta/Device;[Ljava/lang/String;)V
    .locals 1

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    const-string v0, "NativeRender"

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->NativeRender:Ljava/lang/String;

    .line 9
    invoke-virtual {p1}, Lorg/teleal/cling/model/meta/Device;->getIdentity()Lorg/teleal/cling/model/meta/DeviceIdentity;

    move-result-object v0

    invoke-virtual {v0}, Lorg/teleal/cling/model/meta/DeviceIdentity;->getUdn()Lorg/teleal/cling/model/types/UDN;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->udn:Lorg/teleal/cling/model/types/UDN;

    .line 10
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->device:Lorg/teleal/cling/model/meta/Device;

    .line 11
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->label:[Ljava/lang/String;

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
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_3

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
    goto :goto_0

    .line 19
    :cond_1
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;

    .line 20
    .line 21
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->udn:Lorg/teleal/cling/model/types/UDN;

    .line 22
    .line 23
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->udn:Lorg/teleal/cling/model/types/UDN;

    .line 24
    .line 25
    invoke-virtual {v2, p1}, Lorg/teleal/cling/model/types/UDN;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-nez p1, :cond_2

    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    return v0

    .line 33
    :cond_3
    :goto_0
    return v1
.end method

.method public getDevice()Lorg/teleal/cling/model/meta/Device;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->device:Lorg/teleal/cling/model/meta/Device;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDuration()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->duration:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLabel()[Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->label:[Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRealTime()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->realTime:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUdn()Lorg/teleal/cling/model/types/UDN;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->udn:Lorg/teleal/cling/model/types/UDN;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->udn:Lorg/teleal/cling/model/types/UDN;

    .line 2
    .line 3
    invoke-virtual {v0}, Lorg/teleal/cling/model/types/UDN;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public setDuration(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->duration:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLabel([Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->label:[Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setRealTime(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->realTime:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->device:Lorg/teleal/cling/model/meta/Device;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "NativeRender"

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    invoke-virtual {v0}, Lorg/teleal/cling/model/meta/Device;->getDetails()Lorg/teleal/cling/model/meta/DeviceDetails;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lorg/teleal/cling/model/meta/DeviceDetails;->getFriendlyName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->device:Lorg/teleal/cling/model/meta/Device;

    .line 19
    .line 20
    invoke-virtual {v0}, Lorg/teleal/cling/model/meta/Device;->getDetails()Lorg/teleal/cling/model/meta/DeviceDetails;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lorg/teleal/cling/model/meta/DeviceDetails;->getFriendlyName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->device:Lorg/teleal/cling/model/meta/Device;

    .line 30
    .line 31
    invoke-virtual {v0}, Lorg/teleal/cling/model/meta/Device;->getDisplayString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaDevice;->device:Lorg/teleal/cling/model/meta/Device;

    .line 36
    .line 37
    invoke-virtual {v1}, Lorg/teleal/cling/model/meta/Device;->isFullyHydrated()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v0, " *"

    .line 53
    .line 54
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    :goto_1
    return-object v0
.end method
