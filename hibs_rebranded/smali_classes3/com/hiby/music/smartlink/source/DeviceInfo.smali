.class public Lcom/hiby/music/smartlink/source/DeviceInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private mCurVoltage:I

.field private mCurVolume:I

.field private mFirmwareRevision:Ljava/lang/String;

.field private mHardwareRevision:Ljava/lang/String;

.field private mIsCharge:Z

.field private mManufacturerName:Ljava/lang/String;

.field private mMaxVoltage:I

.field private mMaxVolume:I

.field private mMinVoltage:I

.field private mModelNumber:Ljava/lang/String;

.field private mSerialNumber:Ljava/lang/String;

.field private mSoftwareRevision:Ljava/lang/String;

.field private mSystemId:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mMaxVolume:I

    .line 3
    iput v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mCurVolume:I

    .line 4
    iput-boolean v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mIsCharge:Z

    .line 5
    iput v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mMaxVoltage:I

    .line 6
    iput v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mMinVoltage:I

    .line 7
    iput v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mCurVoltage:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 1

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 9
    iput v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mCurVolume:I

    .line 10
    iput-boolean v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mIsCharge:Z

    .line 11
    iput v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mMaxVoltage:I

    .line 12
    iput v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mMinVoltage:I

    .line 13
    iput v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mCurVoltage:I

    .line 14
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mManufacturerName:Ljava/lang/String;

    .line 15
    iput-object p2, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mModelNumber:Ljava/lang/String;

    .line 16
    iput-object p3, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mSerialNumber:Ljava/lang/String;

    .line 17
    iput-object p4, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mFirmwareRevision:Ljava/lang/String;

    .line 18
    iput-object p5, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mHardwareRevision:Ljava/lang/String;

    .line 19
    iput-object p6, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mSoftwareRevision:Ljava/lang/String;

    .line 20
    iput-object p7, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mSystemId:Ljava/lang/String;

    .line 21
    iput p8, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mMaxVolume:I

    return-void
.end method


# virtual methods
.method public canViewPower()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mMaxVoltage:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public getCurVolume()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mCurVolume:I

    .line 2
    .line 3
    return v0
.end method

.method public getFirmwareRevision()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mFirmwareRevision:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHardwareRevision()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mHardwareRevision:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getManufacturerName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mManufacturerName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMaxvolume()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mMaxVolume:I

    .line 2
    .line 3
    return v0
.end method

.method public getModelNumber()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mModelNumber:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPowerState()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mMinVoltage:I

    .line 2
    .line 3
    iget v1, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mMaxVoltage:I

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/16 v0, 0x64

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    sub-int/2addr v1, v0

    .line 11
    iget v2, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mCurVoltage:I

    .line 12
    .line 13
    sub-int/2addr v2, v0

    .line 14
    mul-int/lit8 v2, v2, 0xa

    .line 15
    .line 16
    div-int v0, v2, v1

    .line 17
    .line 18
    :goto_0
    return v0
.end method

.method public getSerialNumber()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mSerialNumber:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSoftwareRevision()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mSoftwareRevision:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSystemId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mSystemId:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isCharge()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mIsCharge:Z

    .line 2
    .line 3
    return v0
.end method

.method public reset()V
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mManufacturerName:Ljava/lang/String;

    .line 4
    .line 5
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mModelNumber:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mSerialNumber:Ljava/lang/String;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mFirmwareRevision:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mHardwareRevision:Ljava/lang/String;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mSoftwareRevision:Ljava/lang/String;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mSystemId:Ljava/lang/String;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mMaxVolume:I

    .line 19
    .line 20
    iput v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mMinVoltage:I

    .line 21
    .line 22
    iput v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mCurVolume:I

    .line 23
    .line 24
    iput-boolean v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mIsCharge:Z

    .line 25
    .line 26
    return-void
.end method

.method public setCurVolume(I)V
    .locals 1

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    iput p1, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mCurVolume:I

    .line 4
    .line 5
    iget v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mMaxVolume:I

    .line 6
    .line 7
    if-le p1, v0, :cond_0

    .line 8
    .line 9
    iput v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mCurVolume:I

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public setFirmwareRevision(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mFirmwareRevision:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setHardwareRevision(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mHardwareRevision:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setManufacturerName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mManufacturerName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMaxVolume(I)V
    .locals 1

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    iput p1, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mMaxVolume:I

    .line 4
    .line 5
    iget v0, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mCurVolume:I

    .line 6
    .line 7
    if-le v0, p1, :cond_0

    .line 8
    .line 9
    iput p1, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mCurVolume:I

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public setModelNumber(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mModelNumber:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPowerState(IIII)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p1, 0x0

    .line 6
    :goto_0
    iput-boolean p1, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mIsCharge:Z

    .line 7
    .line 8
    iput p2, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mMinVoltage:I

    .line 9
    .line 10
    iput p3, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mMaxVoltage:I

    .line 11
    .line 12
    iput p4, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mCurVoltage:I

    .line 13
    .line 14
    return-void
.end method

.method public setSerialNumber(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mSerialNumber:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSoftwareRevision(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mSoftwareRevision:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSystemId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/DeviceInfo;->mSystemId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
