.class abstract Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;
.super Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/MediaPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401
    name = "VolCtrlRender"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;
    }
.end annotation


# instance fields
.field private final DAC_DEFAULT_LEVEL:I

.field private final DAC_MAX_LEVEL:I

.field private EMU_DEFAULT_LEVEL:I

.field private final EMU_MAX_LEVEL:I

.field private hasHardwareVolControl:Z

.field private mEmuVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

.field private mForceUseVolCtl:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

.field private mHardwareVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

.field private mHasVolCtl:Z

.field private mVolMode:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

.field final synthetic this$0:Lcom/hiby/music/sdk/MediaPlayer;


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/MediaPlayer;I)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;-><init>(Lcom/hiby/music/sdk/MediaPlayer;I)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->hasHardwareVolControl:Z

    .line 8
    .line 9
    new-instance p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 10
    .line 11
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->DAC_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 12
    .line 13
    invoke-direct {p1, p0, v0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;-><init>(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHardwareVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 17
    .line 18
    new-instance p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 19
    .line 20
    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->EMU_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 21
    .line 22
    invoke-direct {p1, p0, v1}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;-><init>(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mEmuVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mVolMode:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 28
    .line 29
    const/16 p1, 0x80

    .line 30
    .line 31
    iput p1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->EMU_MAX_LEVEL:I

    .line 32
    .line 33
    const/16 v0, 0x20

    .line 34
    .line 35
    iput v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->DAC_MAX_LEVEL:I

    .line 36
    .line 37
    const/16 v0, 0x10

    .line 38
    .line 39
    iput v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->DAC_DEFAULT_LEVEL:I

    .line 40
    .line 41
    iput v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->EMU_DEFAULT_LEVEL:I

    .line 42
    .line 43
    const/4 v0, 0x0

    .line 44
    iput-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mForceUseVolCtl:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 45
    .line 46
    const/4 v0, 0x1

    .line 47
    iput-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHasVolCtl:Z

    .line 48
    .line 49
    const/16 v0, 0xe3

    .line 50
    .line 51
    if-ne p2, v0, :cond_0

    .line 52
    .line 53
    sget-object p2, Lcom/hiby/music/sdk/HibyMusicSdk;->sConfig:Lcom/hiby/music/sdk/HibySdkConfiguration;

    .line 54
    .line 55
    iget p2, p2, Lcom/hiby/music/sdk/HibySdkConfiguration;->deviceType:I

    .line 56
    .line 57
    const/4 v0, 0x2

    .line 58
    if-ne p2, v0, :cond_0

    .line 59
    .line 60
    iput p1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->EMU_DEFAULT_LEVEL:I

    .line 61
    .line 62
    :cond_0
    return-void
.end method

.method private changeToEmuVolMode()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mVolMode:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 2
    .line 3
    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->EMU_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "Render vol change to emu mode"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    invoke-virtual {p0, v0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->setVolMode(I)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mEmuVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 24
    .line 25
    iget v1, v1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->getDefEmuVolume(I)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mEmuVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 32
    .line 33
    iput v0, v1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    .line 34
    .line 35
    iget-boolean v2, p0, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;->mIsVolCtrlEnable:Z

    .line 36
    .line 37
    if-eqz v2, :cond_1

    .line 38
    .line 39
    move v2, v0

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const/16 v2, 0x80

    .line 42
    .line 43
    :goto_0
    invoke-virtual {p0, v1, v2}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->uvmap_to_db(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    invoke-virtual {p0, v1, v2}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->setStreamVol(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)V

    .line 48
    .line 49
    .line 50
    const/4 v1, 0x1

    .line 51
    iput-boolean v1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHasVolCtl:Z

    .line 52
    .line 53
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    new-instance v2, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 60
    .line 61
    .line 62
    const-string v3, "emu vol_level="

    .line 63
    .line 64
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {v1, v0}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method private changeToHardwareVolMode()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mVolMode:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 2
    .line 3
    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->DAC_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "Render vol change to hardware mode"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    invoke-virtual {p0, v0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->setVolMode(I)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHardwareVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 22
    .line 23
    iget-boolean v2, p0, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;->mIsVolCtrlEnable:Z

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    iget v2, v1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/16 v2, 0x20

    .line 31
    .line 32
    :goto_0
    invoke-virtual {p0, v1, v2}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->uvmap_to_db(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    invoke-virtual {p0, v1, v2}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->setStreamVol(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)V

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const-string v2, "changeToHardwareVolMode change to hardware mode, set emu vol to max vol"

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mEmuVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 49
    .line 50
    const/16 v2, 0x80

    .line 51
    .line 52
    invoke-virtual {p0, v1, v2}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->uvmap_to_db(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    invoke-virtual {p0, v1, v2}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->setStreamVol(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)V

    .line 57
    .line 58
    .line 59
    iput-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHasVolCtl:Z

    .line 60
    .line 61
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    new-instance v1, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    const-string v2, "hardware vol_level="

    .line 71
    .line 72
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHardwareVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 76
    .line 77
    iget v2, v2, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    .line 78
    .line 79
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method private getHardwareStreamVolMax()I
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->hasHardwareVolControl:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "hardware_vol_max"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/SmartAv;->native_getIntAttr(Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0
.end method

.method private getHardwareStreamVolMin()I
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->hasHardwareVolControl:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "hardware_vol_min"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/SmartAv;->native_getIntAttr(Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0
.end method

.method private hasHardwareVolCtrl()Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "has_hardware_vol_ctrl"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/SmartAv;->native_getIntAttr(Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    return v0
.end method

.method private setCurVolLevel(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)V
    .locals 2

    .line 15
    iget v0, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    if-le v0, p2, :cond_0

    sub-int p2, v0, p2

    .line 16
    iget v1, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_res:I

    mul-int p2, p2, v1

    sub-int/2addr v0, p2

    iput v0, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    goto :goto_0

    :cond_0
    sub-int/2addr p2, v0

    .line 17
    iget v1, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_res:I

    mul-int p2, p2, v1

    add-int/2addr v0, p2

    iput v0, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    .line 18
    :goto_0
    iget p2, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    invoke-virtual {p0, p1, p2}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->uvmap_to_db(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->setStreamVol(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)V

    .line 19
    iget-object p2, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mVolMode:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    invoke-static {p2, v0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->access$400(Lcom/hiby/music/sdk/MediaPlayer;Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;)V

    return-void
.end method

.method private volDown(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;)V
    .locals 2

    .line 15
    iget v0, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    iget v1, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_res:I

    sub-int/2addr v0, v1

    iput v0, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    if-gez v0, :cond_0

    const/4 v0, 0x0

    .line 16
    iput v0, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    .line 17
    :cond_0
    iget v0, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    invoke-virtual {p0, p1, v0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->uvmap_to_db(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)I

    move-result v0

    invoke-virtual {p0, p1, v0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->setStreamVol(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)V

    .line 18
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mVolMode:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    invoke-static {v0, v1, p1}, Lcom/hiby/music/sdk/MediaPlayer;->access$400(Lcom/hiby/music/sdk/MediaPlayer;Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;)V

    return-void
.end method

.method private volUp(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;)V
    .locals 2

    .line 17
    iget v0, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    iget v1, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_res:I

    add-int/2addr v0, v1

    iput v0, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    .line 18
    iget v1, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level:I

    if-le v0, v1, :cond_0

    .line 19
    iput v1, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    .line 20
    :cond_0
    iget v0, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    invoke-virtual {p0, p1, v0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->uvmap_to_db(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)I

    move-result v0

    invoke-virtual {p0, p1, v0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->setStreamVol(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)V

    .line 21
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mVolMode:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    invoke-static {v0, v1, p1}, Lcom/hiby/music/sdk/MediaPlayer;->access$400(Lcom/hiby/music/sdk/MediaPlayer;Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;)V

    return-void
.end method


# virtual methods
.method public devices()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;->device:I

    .line 2
    .line 3
    return v0
.end method

.method public enableVolCtrl(ZZ)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;->enableVolCtrl(ZZ)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;->mIsVolCtrlEnable:Z

    .line 5
    .line 6
    const/16 p2, 0x80

    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mEmuVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->uvmap_to_db(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    invoke-virtual {p0, p1, p2}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->setStreamVol(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->hasHardwareVolCtrl()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_2

    .line 24
    .line 25
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHardwareVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 26
    .line 27
    const/16 p2, 0x20

    .line 28
    .line 29
    invoke-virtual {p0, p1, p2}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->uvmap_to_db(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)I

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    invoke-virtual {p0, p1, p2}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->setStreamVol(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->hasHardwareVolCtrl()Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHardwareVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 44
    .line 45
    iget v0, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    .line 46
    .line 47
    invoke-virtual {p0, p1, v0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->uvmap_to_db(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    invoke-virtual {p0, p1, v0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->setStreamVol(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mEmuVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 55
    .line 56
    invoke-virtual {p0, p1, p2}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->uvmap_to_db(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)I

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    invoke-virtual {p0, p1, p2}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->setStreamVol(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mEmuVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 65
    .line 66
    iget p2, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    .line 67
    .line 68
    invoke-virtual {p0, p1, p2}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->uvmap_to_db(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)I

    .line 69
    .line 70
    .line 71
    move-result p2

    .line 72
    invoke-virtual {p0, p1, p2}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->setStreamVol(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)V

    .line 73
    .line 74
    .line 75
    :cond_2
    :goto_0
    return-void
.end method

.method public getCurVolLevel()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mVolMode:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 2
    .line 3
    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->EMU_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mEmuVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 8
    .line 9
    iget v0, v0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    .line 10
    .line 11
    return v0

    .line 12
    :cond_0
    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->DAC_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 13
    .line 14
    if-ne v0, v1, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHardwareVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 17
    .line 18
    iget v0, v0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    .line 19
    .line 20
    return v0

    .line 21
    :cond_1
    const/4 v0, 0x0

    .line 22
    return v0
.end method

.method public getForceUseVolCtl()Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mForceUseVolCtl:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMaxVolLevel()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mVolMode:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 2
    .line 3
    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->EMU_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mEmuVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 8
    .line 9
    iget v0, v0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level:I

    .line 10
    .line 11
    return v0

    .line 12
    :cond_0
    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->DAC_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 13
    .line 14
    if-ne v0, v1, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHardwareVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 17
    .line 18
    iget v0, v0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level:I

    .line 19
    .line 20
    return v0

    .line 21
    :cond_1
    const/4 v0, 0x0

    .line 22
    return v0
.end method

.method public getStreamVol()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public hasHwVolCtrl()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->hasHardwareVolControl:Z

    .line 2
    .line 3
    return v0
.end method

.method public hasVolCtrl()Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "hasHwVolCtrl, device="

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    iget v2, p0, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;->device:I

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, ", HibyMusicSdk.sConfig.deviceType="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    sget-object v2, Lcom/hiby/music/sdk/HibyMusicSdk;->sConfig:Lcom/hiby/music/sdk/HibySdkConfiguration;

    .line 26
    .line 27
    iget v2, v2, Lcom/hiby/music/sdk/HibySdkConfiguration;->deviceType:I

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget v0, p0, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;->device:I

    .line 40
    .line 41
    const/16 v1, 0xe3

    .line 42
    .line 43
    if-ne v0, v1, :cond_0

    .line 44
    .line 45
    sget-object v0, Lcom/hiby/music/sdk/HibyMusicSdk;->sConfig:Lcom/hiby/music/sdk/HibySdkConfiguration;

    .line 46
    .line 47
    iget v0, v0, Lcom/hiby/music/sdk/HibySdkConfiguration;->deviceType:I

    .line 48
    .line 49
    const/4 v1, 0x2

    .line 50
    if-ne v0, v1, :cond_0

    .line 51
    .line 52
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    const-string v1, "hasHwVolCtrl i5 return false"

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    const/4 v0, 0x0

    .line 62
    return v0

    .line 63
    :cond_0
    iget-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHasVolCtl:Z

    .line 64
    .line 65
    return v0
.end method

.method public init()V
    .locals 9

    .line 1
    invoke-super {p0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;->init()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->DAC_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mVolMode:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->hasHardwareVolControl:Z

    .line 10
    .line 11
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHardwareVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 12
    .line 13
    const/4 v1, -0x1

    .line 14
    iput v1, v0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->min:I

    .line 15
    .line 16
    iput v1, v0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->max:I

    .line 17
    .line 18
    iput v1, v0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level:I

    .line 19
    .line 20
    iput v1, v0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    .line 21
    .line 22
    iput v1, v0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_res:I

    .line 23
    .line 24
    iget-object v3, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mEmuVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 25
    .line 26
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->hasHardwareVolCtrl()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 33
    .line 34
    const/16 v1, 0x80

    .line 35
    .line 36
    :goto_0
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->getDefEmuVolume(I)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    move v8, v0

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 43
    .line 44
    iget v1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->EMU_DEFAULT_LEVEL:I

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :goto_1
    const/16 v4, -0x7f00

    .line 48
    .line 49
    const/4 v5, 0x0

    .line 50
    const/4 v6, 0x1

    .line 51
    const/16 v7, 0x80

    .line 52
    .line 53
    move-object v2, p0

    .line 54
    invoke-virtual/range {v2 .. v8}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->uvmap_init(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;IIIII)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mVolMode:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 58
    .line 59
    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->EMU_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 60
    .line 61
    if-ne v0, v1, :cond_1

    .line 62
    .line 63
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->changeToEmuVolMode()V

    .line 64
    .line 65
    .line 66
    :cond_1
    return-void
.end method

.method public initVolIfNeeded()V
    .locals 12

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHardwareVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 2
    .line 3
    iget v0, v0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    .line 4
    .line 5
    const/4 v1, -0x1

    .line 6
    const/16 v2, 0xe3

    .line 7
    .line 8
    const/4 v3, 0x2

    .line 9
    const/4 v4, 0x0

    .line 10
    if-ne v0, v1, :cond_5

    .line 11
    .line 12
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->hasHardwareVolCtrl()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iput-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->hasHardwareVolControl:Z

    .line 17
    .line 18
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v5, "Render id("

    .line 28
    .line 29
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->id()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v5, ") name("

    .line 40
    .line 41
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;->displayName()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v5, "), hasHardwareVolControl = "

    .line 52
    .line 53
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    iget-boolean v5, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->hasHardwareVolControl:Z

    .line 57
    .line 58
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    iget-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->hasHardwareVolControl:Z

    .line 69
    .line 70
    if-eqz v0, :cond_5

    .line 71
    .line 72
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->getHardwareStreamVolMin()I

    .line 73
    .line 74
    .line 75
    move-result v7

    .line 76
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->getHardwareStreamVolMax()I

    .line 77
    .line 78
    .line 79
    move-result v8

    .line 80
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    new-instance v1, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    .line 88
    .line 89
    const-string v5, "volMin = "

    .line 90
    .line 91
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    const-string v5, ", volMax = "

    .line 98
    .line 99
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    if-ne v7, v8, :cond_0

    .line 113
    .line 114
    iput-boolean v4, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->hasHardwareVolControl:Z

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_0
    iget-object v6, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHardwareVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 118
    .line 119
    const/16 v10, 0x20

    .line 120
    .line 121
    const/16 v11, 0x20

    .line 122
    .line 123
    const/4 v9, 0x1

    .line 124
    move-object v5, p0

    .line 125
    invoke-virtual/range {v5 .. v11}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->uvmap_init(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;IIIII)V

    .line 126
    .line 127
    .line 128
    iget v0, p0, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;->device:I

    .line 129
    .line 130
    const/16 v1, 0x20

    .line 131
    .line 132
    if-ne v0, v2, :cond_1

    .line 133
    .line 134
    sget-object v5, Lcom/hiby/music/sdk/HibyMusicSdk;->sConfig:Lcom/hiby/music/sdk/HibySdkConfiguration;

    .line 135
    .line 136
    iget v5, v5, Lcom/hiby/music/sdk/HibySdkConfiguration;->deviceType:I

    .line 137
    .line 138
    if-ne v5, v3, :cond_1

    .line 139
    .line 140
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHardwareVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 141
    .line 142
    invoke-virtual {p0, v0, v1}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->uvmap_to_db(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)I

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    invoke-virtual {p0, v0, v1}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->setStreamVol(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)V

    .line 147
    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_1
    if-eq v0, v2, :cond_3

    .line 151
    .line 152
    const/16 v5, 0xe6

    .line 153
    .line 154
    if-ne v0, v5, :cond_2

    .line 155
    .line 156
    goto :goto_0

    .line 157
    :cond_2
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHardwareVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 158
    .line 159
    iget v1, v0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    .line 160
    .line 161
    invoke-virtual {p0, v0, v1}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->uvmap_to_db(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)I

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    invoke-virtual {p0, v0, v1}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->setStreamVol(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)V

    .line 166
    .line 167
    .line 168
    goto :goto_1

    .line 169
    :cond_3
    :goto_0
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 170
    .line 171
    const/16 v5, 0x10

    .line 172
    .line 173
    invoke-static {v0, v5}, Lcom/hiby/music/sdk/MediaPlayer;->access$200(Lcom/hiby/music/sdk/MediaPlayer;I)I

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    iget-object v5, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHardwareVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 178
    .line 179
    iput v0, v5, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    .line 180
    .line 181
    iget-boolean v6, p0, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;->mIsVolCtrlEnable:Z

    .line 182
    .line 183
    if-eqz v6, :cond_4

    .line 184
    .line 185
    move v1, v0

    .line 186
    :cond_4
    invoke-virtual {p0, v5, v1}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->uvmap_to_db(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)I

    .line 187
    .line 188
    .line 189
    move-result v0

    .line 190
    invoke-virtual {p0, v5, v0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->setStreamVol(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)V

    .line 191
    .line 192
    .line 193
    :cond_5
    :goto_1
    iget v0, p0, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;->device:I

    .line 194
    .line 195
    if-ne v0, v2, :cond_6

    .line 196
    .line 197
    sget-object v0, Lcom/hiby/music/sdk/HibyMusicSdk;->sConfig:Lcom/hiby/music/sdk/HibySdkConfiguration;

    .line 198
    .line 199
    iget v0, v0, Lcom/hiby/music/sdk/HibySdkConfiguration;->deviceType:I

    .line 200
    .line 201
    if-ne v0, v3, :cond_6

    .line 202
    .line 203
    iput-boolean v4, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHasVolCtl:Z

    .line 204
    .line 205
    const/4 v0, 0x0

    .line 206
    iput-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mForceUseVolCtl:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 207
    .line 208
    :cond_6
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    const-string v1, "mediarendermanager"

    .line 213
    .line 214
    invoke-virtual {v0, v1, v4}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    const-string v1, "force_use_vol_ctl"

    .line 219
    .line 220
    invoke-interface {v0, v1, v4}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 221
    .line 222
    .line 223
    move-result v0

    .line 224
    const/4 v1, 0x1

    .line 225
    if-eq v0, v1, :cond_a

    .line 226
    .line 227
    if-eq v0, v3, :cond_8

    .line 228
    .line 229
    iget-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->hasHardwareVolControl:Z

    .line 230
    .line 231
    if-eqz v0, :cond_7

    .line 232
    .line 233
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mVolMode:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 234
    .line 235
    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->EMU_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 236
    .line 237
    if-ne v0, v1, :cond_b

    .line 238
    .line 239
    :cond_7
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 244
    .line 245
    invoke-static {v1}, Lcom/hiby/music/sdk/MediaPlayer;->access$300(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    invoke-virtual {v0, v1, v3}, Lcom/hiby/music/sdk/MediaPlayer;->setForceUseVolCtl(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;I)V

    .line 250
    .line 251
    .line 252
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->changeToEmuVolMode()V

    .line 253
    .line 254
    .line 255
    goto :goto_2

    .line 256
    :cond_8
    iget-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->hasHardwareVolControl:Z

    .line 257
    .line 258
    if-nez v0, :cond_9

    .line 259
    .line 260
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 265
    .line 266
    invoke-static {v1}, Lcom/hiby/music/sdk/MediaPlayer;->access$300(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 267
    .line 268
    .line 269
    move-result-object v1

    .line 270
    invoke-virtual {v0, v1, v4}, Lcom/hiby/music/sdk/MediaPlayer;->setForceUseVolCtl(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;I)V

    .line 271
    .line 272
    .line 273
    iput-boolean v4, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHasVolCtl:Z

    .line 274
    .line 275
    goto :goto_2

    .line 276
    :cond_9
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 281
    .line 282
    invoke-static {v2}, Lcom/hiby/music/sdk/MediaPlayer;->access$300(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 283
    .line 284
    .line 285
    move-result-object v2

    .line 286
    invoke-virtual {v0, v2, v1}, Lcom/hiby/music/sdk/MediaPlayer;->setForceUseVolCtl(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;I)V

    .line 287
    .line 288
    .line 289
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->changeToHardwareVolMode()V

    .line 290
    .line 291
    .line 292
    goto :goto_2

    .line 293
    :cond_a
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 298
    .line 299
    invoke-static {v1}, Lcom/hiby/music/sdk/MediaPlayer;->access$300(Lcom/hiby/music/sdk/MediaPlayer;)Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 300
    .line 301
    .line 302
    move-result-object v1

    .line 303
    invoke-virtual {v0, v1, v3}, Lcom/hiby/music/sdk/MediaPlayer;->setForceUseVolCtl(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;I)V

    .line 304
    .line 305
    .line 306
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->changeToEmuVolMode()V

    .line 307
    .line 308
    .line 309
    :cond_b
    :goto_2
    return-void
.end method

.method public setCurVolLevel(I)V
    .locals 12

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;->mIsVolCtrlEnable:Z

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mForceUseVolCtl:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->EMU_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    const/4 v2, 0x0

    const/16 v3, 0x80

    if-ne v0, v1, :cond_3

    if-le p1, v3, :cond_1

    const/16 p1, 0x80

    goto :goto_0

    :cond_1
    if-gez p1, :cond_2

    const/4 p1, 0x0

    .line 3
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mEmuVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    goto :goto_4

    .line 4
    :cond_3
    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->DAC_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    const/16 v4, 0x20

    if-ne v0, v1, :cond_6

    if-le p1, v4, :cond_4

    const/16 p1, 0x20

    goto :goto_1

    :cond_4
    if-gez p1, :cond_5

    const/4 p1, 0x0

    .line 5
    :cond_5
    :goto_1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHardwareVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    goto :goto_4

    .line 6
    :cond_6
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mVolMode:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    if-ne v0, v1, :cond_b

    .line 7
    iget-object v6, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHardwareVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    iget v0, v6, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_7

    .line 8
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->getHardwareStreamVolMin()I

    move-result v7

    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->getHardwareStreamVolMax()I

    move-result v8

    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    const/16 v1, 0x10

    invoke-static {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->access$200(Lcom/hiby/music/sdk/MediaPlayer;I)I

    move-result v11

    const/4 v9, 0x1

    const/16 v10, 0x20

    move-object v5, p0

    invoke-virtual/range {v5 .. v11}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->uvmap_init(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;IIIII)V

    .line 9
    :cond_7
    iget-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->hasHardwareVolControl:Z

    if-nez v0, :cond_8

    .line 10
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->changeToEmuVolMode()V

    return-void

    :cond_8
    if-le p1, v4, :cond_9

    const/16 p1, 0x20

    goto :goto_2

    :cond_9
    if-gez p1, :cond_a

    const/4 p1, 0x0

    .line 11
    :cond_a
    :goto_2
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHardwareVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    goto :goto_4

    :cond_b
    if-le p1, v3, :cond_c

    const/16 p1, 0x80

    goto :goto_3

    :cond_c
    if-gez p1, :cond_d

    const/4 p1, 0x0

    .line 12
    :cond_d
    :goto_3
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mEmuVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 13
    :goto_4
    invoke-direct {p0, v0, p1}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->setCurVolLevel(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)V

    .line 14
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mVolMode:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    invoke-static {p1, v1, v0}, Lcom/hiby/music/sdk/MediaPlayer;->access$400(Lcom/hiby/music/sdk/MediaPlayer;Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;)V

    return-void
.end method

.method public setForceUseVolCtl(Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mForceUseVolCtl:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 2
    .line 3
    if-nez p1, :cond_1

    .line 4
    .line 5
    iget-boolean p1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->hasHardwareVolControl:Z

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    sget-object p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->DAC_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->EMU_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 13
    .line 14
    :cond_1
    :goto_0
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->EMU_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    if-ne p1, v0, :cond_2

    .line 18
    .line 19
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->changeToEmuVolMode()V

    .line 20
    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_2
    sget-object v2, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->DAC_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 24
    .line 25
    if-ne p1, v2, :cond_4

    .line 26
    .line 27
    iget-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mEmuVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    .line 28
    .line 29
    const/16 v2, 0x80

    .line 30
    .line 31
    invoke-virtual {p0, p1, v2}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->uvmap_to_db(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    invoke-virtual {p0, p1, v2}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->setStreamVol(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)V

    .line 36
    .line 37
    .line 38
    iget-boolean p1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->hasHardwareVolControl:Z

    .line 39
    .line 40
    if-nez p1, :cond_3

    .line 41
    .line 42
    iput-boolean v1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHasVolCtl:Z

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->changeToHardwareVolMode()V

    .line 46
    .line 47
    .line 48
    :cond_4
    :goto_1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    const-string v2, "mediarendermanager"

    .line 53
    .line 54
    invoke-virtual {p1, v2, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mForceUseVolCtl:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 63
    .line 64
    const-string v3, "force_use_vol_ctl"

    .line 65
    .line 66
    if-ne v2, v0, :cond_5

    .line 67
    .line 68
    const/4 v0, 0x1

    .line 69
    invoke-interface {p1, v3, v0}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_5
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->DAC_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 74
    .line 75
    if-ne v2, v0, :cond_6

    .line 76
    .line 77
    const/4 v0, 0x2

    .line 78
    invoke-interface {p1, v3, v0}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 79
    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_6
    invoke-interface {p1, v3, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 83
    .line 84
    .line 85
    :goto_2
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method public setStreamVol(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)V
    .locals 1

    .line 1
    iget-object p1, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->type:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 2
    .line 3
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->DAC_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 4
    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string v0, "set_hardware_vol"

    .line 12
    .line 13
    invoke-virtual {p1, v0, p2}, Lcom/hiby/music/sdk/SmartAv;->native_setIntAttr(Ljava/lang/String;I)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->EMU_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 18
    .line 19
    if-ne p1, v0, :cond_1

    .line 20
    .line 21
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const-string v0, "set_digital_vol"

    .line 26
    .line 27
    invoke-virtual {p1, v0, p2}, Lcom/hiby/music/sdk/SmartAv;->native_setIntAttr(Ljava/lang/String;I)V

    .line 28
    .line 29
    .line 30
    :cond_1
    :goto_0
    return-void
.end method

.method public setVolMode(I)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    sget-object p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->EMU_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mVolMode:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x1

    .line 10
    if-ne p1, v0, :cond_1

    .line 11
    .line 12
    sget-object p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->DAC_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 13
    .line 14
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mVolMode:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 15
    .line 16
    :cond_1
    :goto_0
    return-void
.end method

.method public uvmap_init(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;IIIII)V
    .locals 0

    .line 1
    iput p5, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level:I

    .line 2
    .line 3
    shl-int/lit8 p2, p2, 0x10

    .line 4
    .line 5
    shr-int/lit8 p2, p2, 0x10

    .line 6
    .line 7
    iput p2, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->min:I

    .line 8
    .line 9
    shl-int/lit8 p2, p3, 0x10

    .line 10
    .line 11
    shr-int/lit8 p2, p2, 0x10

    .line 12
    .line 13
    iput p2, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->max:I

    .line 14
    .line 15
    shl-int/lit8 p2, p4, 0x10

    .line 16
    .line 17
    shr-int/lit8 p2, p2, 0x10

    .line 18
    .line 19
    iput p2, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_res:I

    .line 20
    .line 21
    iput p6, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    .line 22
    .line 23
    return-void
.end method

.method public uvmap_to_db(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)I
    .locals 7

    .line 1
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->getType()Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->DAC_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-ne v0, v1, :cond_2

    .line 9
    .line 10
    iget p1, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level:I

    .line 11
    .line 12
    if-lt p2, p1, :cond_0

    .line 13
    .line 14
    return p2

    .line 15
    :cond_0
    if-gtz p2, :cond_1

    .line 16
    .line 17
    return v2

    .line 18
    :cond_1
    return p2

    .line 19
    :cond_2
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->getType()Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->EMU_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 24
    .line 25
    if-ne v0, v1, :cond_5

    .line 26
    .line 27
    const-wide/high16 v0, 0x4000000000000000L    # 2.0

    .line 28
    .line 29
    invoke-static {v0, v1}, Ljava/lang/Math;->log(D)D

    .line 30
    .line 31
    .line 32
    move-result-wide v0

    .line 33
    iget v3, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level:I

    .line 34
    .line 35
    int-to-double v3, v3

    .line 36
    invoke-static {v3, v4}, Ljava/lang/Math;->log(D)D

    .line 37
    .line 38
    .line 39
    move-result-wide v3

    .line 40
    div-double/2addr v3, v0

    .line 41
    int-to-double v5, p2

    .line 42
    invoke-static {v5, v6}, Ljava/lang/Math;->log(D)D

    .line 43
    .line 44
    .line 45
    move-result-wide v5

    .line 46
    div-double/2addr v5, v0

    .line 47
    const-wide/high16 v0, 0x4024000000000000L    # 10.0

    .line 48
    .line 49
    sub-double/2addr v5, v3

    .line 50
    mul-double v5, v5, v0

    .line 51
    .line 52
    double-to-float v0, v5

    .line 53
    const/high16 v1, 0x43800000    # 256.0f

    .line 54
    .line 55
    mul-float v1, v1, v0

    .line 56
    .line 57
    float-to-int v1, v1

    .line 58
    iget v3, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->max:I

    .line 59
    .line 60
    if-le v1, v3, :cond_3

    .line 61
    .line 62
    move v1, v3

    .line 63
    :cond_3
    iget p1, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->min:I

    .line 64
    .line 65
    if-ge v1, p1, :cond_4

    .line 66
    .line 67
    move v1, p1

    .line 68
    :cond_4
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    new-instance v3, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 75
    .line 76
    .line 77
    const-string v4, "vol_db emu "

    .line 78
    .line 79
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    const/4 v5, 0x1

    .line 87
    new-array v5, v5, [Ljava/lang/Object;

    .line 88
    .line 89
    aput-object v4, v5, v2

    .line 90
    .line 91
    const-string v2, "%08x"

    .line 92
    .line 93
    invoke-static {v2, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    const-string v2, ", level "

    .line 101
    .line 102
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    const-string p2, ", vol "

    .line 109
    .line 110
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    return v1

    .line 124
    :cond_5
    return v2
.end method

.method public uvmap_to_level(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;I)I
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->getType()Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    sget-object v2, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->DAC_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    if-ne v1, v2, :cond_2

    .line 10
    .line 11
    iget v1, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->min:I

    .line 12
    .line 13
    if-gt p2, v1, :cond_0

    .line 14
    .line 15
    return v3

    .line 16
    :cond_0
    iget v2, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->max:I

    .line 17
    .line 18
    if-lt p2, v2, :cond_1

    .line 19
    .line 20
    iget p1, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level:I

    .line 21
    .line 22
    return p1

    .line 23
    :cond_1
    sub-int v4, p2, v1

    .line 24
    .line 25
    iget p1, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level:I

    .line 26
    .line 27
    mul-int v4, v4, p1

    .line 28
    .line 29
    sub-int/2addr v2, v1

    .line 30
    div-int/2addr v4, v2

    .line 31
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    new-instance v1, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string v2, "vol_level dac "

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    new-array v0, v0, [Ljava/lang/Object;

    .line 50
    .line 51
    aput-object v2, v0, v3

    .line 52
    .line 53
    const-string v2, "%08x"

    .line 54
    .line 55
    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v0, ", db "

    .line 63
    .line 64
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    return v4

    .line 78
    :cond_2
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->getType()Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    sget-object v2, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->EMU_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    .line 83
    .line 84
    if-ne v1, v2, :cond_5

    .line 85
    .line 86
    shl-int/lit8 p2, p2, 0x10

    .line 87
    .line 88
    shr-int/lit8 p2, p2, 0x10

    .line 89
    .line 90
    iget v1, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->min:I

    .line 91
    .line 92
    if-gt p2, v1, :cond_3

    .line 93
    .line 94
    return v3

    .line 95
    :cond_3
    iget v2, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->max:I

    .line 96
    .line 97
    if-lt p2, v2, :cond_4

    .line 98
    .line 99
    iget p1, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level:I

    .line 100
    .line 101
    sub-int/2addr p1, v0

    .line 102
    return p1

    .line 103
    :cond_4
    sub-int p2, v2, p2

    .line 104
    .line 105
    sub-int/2addr v2, v1

    .line 106
    int-to-double v0, v2

    .line 107
    const-wide/high16 v2, 0x4070000000000000L    # 256.0

    .line 108
    .line 109
    div-double/2addr v0, v2

    .line 110
    const-wide/high16 v4, 0x4000000000000000L    # 2.0

    .line 111
    .line 112
    invoke-static {v4, v5}, Ljava/lang/Math;->log(D)D

    .line 113
    .line 114
    .line 115
    move-result-wide v6

    .line 116
    iget p1, p1, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level:I

    .line 117
    .line 118
    int-to-double v8, p1

    .line 119
    invoke-static {v8, v9}, Ljava/lang/Math;->log(D)D

    .line 120
    .line 121
    .line 122
    move-result-wide v8

    .line 123
    div-double/2addr v8, v6

    .line 124
    int-to-double p1, p2

    .line 125
    div-double/2addr p1, v2

    .line 126
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 127
    .line 128
    .line 129
    move-result-wide v0

    .line 130
    div-double/2addr p1, v0

    .line 131
    sub-double/2addr v8, p1

    .line 132
    invoke-static {v4, v5, v8, v9}, Ljava/lang/Math;->pow(DD)D

    .line 133
    .line 134
    .line 135
    move-result-wide p1

    .line 136
    double-to-int p1, p1

    .line 137
    return p1

    .line 138
    :cond_5
    return v3
.end method

.method public volDown()V
    .locals 9

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;->mIsVolCtrlEnable:Z

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mForceUseVolCtl:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->EMU_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    if-ne v0, v1, :cond_1

    .line 3
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mEmuVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    invoke-direct {p0, v0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->volDown(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;)V

    goto :goto_0

    .line 4
    :cond_1
    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->DAC_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    if-ne v0, v1, :cond_2

    .line 5
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHardwareVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    invoke-direct {p0, v0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->volDown(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;)V

    goto :goto_0

    .line 6
    :cond_2
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mVolMode:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    if-ne v0, v1, :cond_5

    .line 7
    iget-object v3, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHardwareVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    iget v0, v3, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_3

    .line 8
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->getHardwareStreamVolMin()I

    move-result v4

    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->getHardwareStreamVolMax()I

    move-result v5

    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    const/16 v1, 0x10

    invoke-static {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->access$200(Lcom/hiby/music/sdk/MediaPlayer;I)I

    move-result v8

    const/4 v6, 0x1

    const/16 v7, 0x20

    move-object v2, p0

    invoke-virtual/range {v2 .. v8}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->uvmap_init(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;IIIII)V

    .line 9
    :cond_3
    iget-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->hasHardwareVolControl:Z

    if-nez v0, :cond_4

    .line 10
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->changeToEmuVolMode()V

    return-void

    .line 11
    :cond_4
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    move-result-object v0

    const-string v1, "vol hardware down"

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 12
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHardwareVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    invoke-direct {p0, v0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->volDown(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;)V

    goto :goto_0

    .line 13
    :cond_5
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    move-result-object v0

    const-string v1, "vol emu down"

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 14
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mEmuVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    invoke-direct {p0, v0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->volDown(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;)V

    :goto_0
    return-void
.end method

.method public volUp()V
    .locals 9

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;->mIsVolCtrlEnable:Z

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mForceUseVolCtl:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->EMU_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    if-ne v0, v1, :cond_1

    .line 3
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mEmuVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    invoke-direct {p0, v0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->volUp(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;)V

    goto :goto_1

    .line 4
    :cond_1
    sget-object v1, Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;->DAC_VOL:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    if-ne v0, v1, :cond_2

    .line 5
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHardwareVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    invoke-direct {p0, v0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->volUp(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;)V

    goto :goto_1

    .line 6
    :cond_2
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mVolMode:Lcom/hiby/music/sdk/MediaPlayer$VolCtlMethod;

    if-ne v0, v1, :cond_6

    .line 7
    iget-object v3, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHardwareVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    iget v0, v3, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;->level_cur:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_4

    .line 8
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->getHardwareStreamVolMin()I

    move-result v4

    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->getHardwareStreamVolMax()I

    move-result v5

    .line 9
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;->isVolCtrlEnable()Z

    move-result v0

    if-eqz v0, :cond_3

    const/16 v0, 0x20

    const/16 v8, 0x20

    goto :goto_0

    :cond_3
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    const/16 v1, 0x10

    invoke-static {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->access$200(Lcom/hiby/music/sdk/MediaPlayer;I)I

    move-result v0

    move v8, v0

    :goto_0
    const/4 v6, 0x1

    const/16 v7, 0x20

    move-object v2, p0

    .line 10
    invoke-virtual/range {v2 .. v8}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->uvmap_init(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;IIIII)V

    .line 11
    :cond_4
    iget-boolean v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->hasHardwareVolControl:Z

    if-nez v0, :cond_5

    .line 12
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->changeToEmuVolMode()V

    return-void

    .line 13
    :cond_5
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    move-result-object v0

    const-string v1, "vol hardware up"

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 14
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mHardwareVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    invoke-direct {p0, v0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->volUp(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;)V

    goto :goto_1

    .line 15
    :cond_6
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    move-result-object v0

    const-string v1, "vol emu up"

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 16
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->mEmuVolControl:Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;

    invoke-direct {p0, v0}, Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender;->volUp(Lcom/hiby/music/sdk/MediaPlayer$VolCtrlRender$VolControl;)V

    :goto_1
    return-void
.end method
