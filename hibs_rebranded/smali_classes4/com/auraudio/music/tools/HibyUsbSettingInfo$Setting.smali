.class Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/HibyUsbSettingInfo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "Setting"
.end annotation


# instance fields
.field private busspeed:I

.field private dsdCompensate:I

.field private dsdSample:I

.field private resetAlt:Z

.field private sampleBit:I

.field final synthetic this$0:Lcom/auraudio/music/tools/HibyUsbSettingInfo;

.field private volumeLock:Ljava/lang/String;

.field private workmode:Z


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/HibyUsbSettingInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;->this$0:Lcom/auraudio/music/tools/HibyUsbSettingInfo;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getBusspeed()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;->busspeed:I

    .line 2
    .line 3
    return v0
.end method

.method public getDsdCompensate()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;->dsdCompensate:I

    .line 2
    .line 3
    return v0
.end method

.method public getDsdSample()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;->dsdSample:I

    .line 2
    .line 3
    return v0
.end method

.method public getSampleBit()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;->sampleBit:I

    .line 2
    .line 3
    return v0
.end method

.method public getVolumeLock()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;->volumeLock:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isResetAlt()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;->resetAlt:Z

    .line 2
    .line 3
    return v0
.end method

.method public isWorkmode()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;->workmode:Z

    .line 2
    .line 3
    return v0
.end method

.method public setBusspeed(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;->busspeed:I

    .line 2
    .line 3
    return-void
.end method

.method public setDsdCompensate(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;->dsdCompensate:I

    .line 2
    .line 3
    return-void
.end method

.method public setDsdSample(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;->dsdSample:I

    .line 2
    .line 3
    return-void
.end method

.method public setResetAlt(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;->resetAlt:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSampleBit(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;->sampleBit:I

    .line 2
    .line 3
    return-void
.end method

.method public setVolumeLock(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;->volumeLock:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setWorkmode(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;->workmode:Z

    .line 2
    .line 3
    return-void
.end method
