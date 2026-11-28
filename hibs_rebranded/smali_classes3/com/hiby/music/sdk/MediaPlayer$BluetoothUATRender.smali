.class Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;
.super Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/MediaPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "BluetoothUATRender"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;
    }
.end annotation


# static fields
.field private static final DIGITAL_DEFAULT_LEVEL:I = 0xa

.field private static final DIGITAL_MAX_LEVEL:I = 0x30

.field public static final MY_ID:Ljava/lang/String; = "Bluetooth_UAT_Render"


# instance fields
.field private mDigitalVolControl:Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;

.field final synthetic this$0:Lcom/hiby/music/sdk/MediaPlayer;


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/MediaPlayer;)V
    .locals 8

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    const/16 v0, 0xe8

    .line 4
    .line 5
    invoke-direct {p0, p1, v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;-><init>(Lcom/hiby/music/sdk/MediaPlayer;I)V

    .line 6
    .line 7
    .line 8
    new-instance v2, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;

    .line 9
    .line 10
    invoke-direct {v2, p0}, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;-><init>(Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;)V

    .line 11
    .line 12
    .line 13
    iput-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;->mDigitalVolControl:Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;

    .line 14
    .line 15
    const/16 v6, 0x30

    .line 16
    .line 17
    const/16 v7, 0xa

    .line 18
    .line 19
    const/16 v3, -0x7f00

    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    const/4 v5, 0x1

    .line 23
    move-object v1, p0

    .line 24
    invoke-virtual/range {v1 .. v7}, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;->uvmap_init(Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;IIIII)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const-string v0, "mediarendermanager"

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const-string v0, "uat_vol_level"

    .line 39
    .line 40
    const/4 v1, -0x1

    .line 41
    invoke-interface {p1, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;->mDigitalVolControl:Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;

    .line 46
    .line 47
    const-string v2, "uat_digital_vol_level"

    .line 48
    .line 49
    const/16 v3, 0xa

    .line 50
    .line 51
    invoke-interface {p1, v2, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    iput p1, v1, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;->level_cur:I

    .line 56
    .line 57
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-static {p1}, Lcom/hiby/music/sdk/uat/SmartUAT;->isOpenUAT(Landroid/content/Context;)Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-eqz p1, :cond_0

    .line 66
    .line 67
    invoke-static {}, Lcom/hiby/music/sdk/uat/SmartUAT;->getInstance()Lcom/hiby/music/sdk/uat/SmartUAT;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const/4 v1, 0x1

    .line 72
    invoke-virtual {p1, v0, v1}, Lcom/hiby/music/sdk/uat/SmartUAT;->setVolume(IZ)I

    .line 73
    .line 74
    .line 75
    :cond_0
    return-void
.end method

.method private digitalVolDown()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;->mDigitalVolControl:Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;

    .line 2
    .line 3
    iget v1, v0, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;->level_cur:I

    .line 4
    .line 5
    add-int/lit8 v1, v1, -0x1

    .line 6
    .line 7
    if-gtz v1, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    :cond_0
    iput v1, v0, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;->level_cur:I

    .line 11
    .line 12
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;->mDigitalVolControl:Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;

    .line 17
    .line 18
    iget v2, v1, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;->level_cur:I

    .line 19
    .line 20
    invoke-virtual {p0, v1, v2}, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;->uvmap_to_db(Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;I)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const-string v2, "set_digital_vol"

    .line 25
    .line 26
    invoke-virtual {v0, v2, v1}, Lcom/hiby/music/sdk/SmartAv;->native_setIntAttr(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method private digitalVolUp()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;->mDigitalVolControl:Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;

    .line 2
    .line 3
    iget v1, v0, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;->level_cur:I

    .line 4
    .line 5
    add-int/lit8 v1, v1, 0x1

    .line 6
    .line 7
    iget v2, v0, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;->level:I

    .line 8
    .line 9
    if-lt v1, v2, :cond_0

    .line 10
    .line 11
    move v1, v2

    .line 12
    :cond_0
    iput v1, v0, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;->level_cur:I

    .line 13
    .line 14
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;->mDigitalVolControl:Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;

    .line 19
    .line 20
    iget v2, v1, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;->level_cur:I

    .line 21
    .line 22
    invoke-virtual {p0, v1, v2}, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;->uvmap_to_db(Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;I)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const-string v2, "set_digital_vol"

    .line 27
    .line 28
    invoke-virtual {v0, v2, v1}, Lcom/hiby/music/sdk/SmartAv;->native_setIntAttr(Ljava/lang/String;I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private saveVolControl()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "mediarendermanager"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "uat_vol_level"

    .line 17
    .line 18
    invoke-static {}, Lcom/hiby/music/sdk/uat/SmartUAT;->getVolume()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;->mDigitalVolControl:Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;

    .line 26
    .line 27
    iget v1, v1, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;->level_cur:I

    .line 28
    .line 29
    const-string v2, "uat_digital_vol_level"

    .line 30
    .line 31
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 32
    .line 33
    .line 34
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 35
    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public getCurVolLevel()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/uat/SmartUAT;->isSupportVolume()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/sdk/uat/SmartUAT;->getInstance()Lcom/hiby/music/sdk/uat/SmartUAT;

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/hiby/music/sdk/uat/SmartUAT;->getVolume()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    return v0

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;->mDigitalVolControl:Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;

    .line 16
    .line 17
    iget v0, v0, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;->level_cur:I

    .line 18
    .line 19
    return v0
.end method

.method public getMaxVolLevel()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/uat/SmartUAT;->isSupportVolume()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/sdk/uat/SmartUAT;->getInstance()Lcom/hiby/music/sdk/uat/SmartUAT;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/hiby/music/sdk/uat/SmartUAT;->getMaxVolume()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;->mDigitalVolControl:Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;

    .line 17
    .line 18
    iget v0, v0, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;->level:I

    .line 19
    .line 20
    return v0
.end method

.method public hasVolCtrl()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public id()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "Bluetooth_UAT_Render"

    .line 2
    .line 3
    return-object v0
.end method

.method public init()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRenderCommon;->init()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/hiby/music/sdk/uat/SmartUAT;->isSupportVolume()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const-string v1, "set_digital_vol"

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;->mDigitalVolControl:Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;

    .line 17
    .line 18
    const/16 v3, 0x30

    .line 19
    .line 20
    invoke-virtual {p0, v2, v3}, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;->uvmap_to_db(Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;I)I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-virtual {v0, v1, v2}, Lcom/hiby/music/sdk/SmartAv;->native_setIntAttr(Ljava/lang/String;I)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v2, p0, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;->mDigitalVolControl:Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;

    .line 33
    .line 34
    iget v3, v2, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;->level_cur:I

    .line 35
    .line 36
    invoke-virtual {p0, v2, v3}, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;->uvmap_to_db(Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;I)I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    invoke-virtual {v0, v1, v2}, Lcom/hiby/music/sdk/SmartAv;->native_setIntAttr(Ljava/lang/String;I)V

    .line 41
    .line 42
    .line 43
    :goto_0
    return-void
.end method

.method public uvmap_init(Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;IIIII)V
    .locals 0

    .line 1
    iput p5, p1, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;->level:I

    .line 2
    .line 3
    shl-int/lit8 p2, p2, 0x10

    .line 4
    .line 5
    shr-int/lit8 p2, p2, 0x10

    .line 6
    .line 7
    iput p2, p1, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;->min:I

    .line 8
    .line 9
    shl-int/lit8 p2, p3, 0x10

    .line 10
    .line 11
    shr-int/lit8 p2, p2, 0x10

    .line 12
    .line 13
    iput p2, p1, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;->max:I

    .line 14
    .line 15
    shl-int/lit8 p2, p4, 0x10

    .line 16
    .line 17
    shr-int/lit8 p2, p2, 0x10

    .line 18
    .line 19
    iput p2, p1, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;->level_res:I

    .line 20
    .line 21
    iput p6, p1, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;->level_cur:I

    .line 22
    .line 23
    return-void
.end method

.method public uvmap_to_db(Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;I)I
    .locals 6

    .line 1
    const-wide/high16 v0, 0x4000000000000000L    # 2.0

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/Math;->log(D)D

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget v2, p1, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;->level:I

    .line 8
    .line 9
    int-to-double v2, v2

    .line 10
    invoke-static {v2, v3}, Ljava/lang/Math;->log(D)D

    .line 11
    .line 12
    .line 13
    move-result-wide v2

    .line 14
    div-double/2addr v2, v0

    .line 15
    int-to-double v4, p2

    .line 16
    invoke-static {v4, v5}, Ljava/lang/Math;->log(D)D

    .line 17
    .line 18
    .line 19
    move-result-wide v4

    .line 20
    div-double/2addr v4, v0

    .line 21
    const-wide/high16 v0, 0x4024000000000000L    # 10.0

    .line 22
    .line 23
    sub-double/2addr v4, v2

    .line 24
    mul-double v4, v4, v0

    .line 25
    .line 26
    double-to-float v0, v4

    .line 27
    const/high16 v1, 0x43800000    # 256.0f

    .line 28
    .line 29
    mul-float v1, v1, v0

    .line 30
    .line 31
    float-to-int v1, v1

    .line 32
    iget v2, p1, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;->max:I

    .line 33
    .line 34
    if-le v1, v2, :cond_0

    .line 35
    .line 36
    move v1, v2

    .line 37
    :cond_0
    iget p1, p1, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;->min:I

    .line 38
    .line 39
    if-ge v1, p1, :cond_1

    .line 40
    .line 41
    move v1, p1

    .line 42
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->access$100()Lorg/apache/log4j/Logger;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    new-instance v2, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v3, "vol_db emu "

    .line 52
    .line 53
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    const/4 v4, 0x1

    .line 61
    new-array v4, v4, [Ljava/lang/Object;

    .line 62
    .line 63
    const/4 v5, 0x0

    .line 64
    aput-object v3, v4, v5

    .line 65
    .line 66
    const-string v3, "%08x"

    .line 67
    .line 68
    invoke-static {v3, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string v3, ", level "

    .line 76
    .line 77
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string p2, ", vol "

    .line 84
    .line 85
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    return v1
.end method

.method public uvmap_to_level(Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;I)I
    .locals 10

    .line 1
    shl-int/lit8 p2, p2, 0x10

    .line 2
    .line 3
    shr-int/lit8 p2, p2, 0x10

    .line 4
    .line 5
    iget v0, p1, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;->min:I

    .line 6
    .line 7
    if-gt p2, v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_0
    iget v1, p1, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;->max:I

    .line 12
    .line 13
    if-lt p2, v1, :cond_1

    .line 14
    .line 15
    iget p1, p1, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;->level:I

    .line 16
    .line 17
    add-int/lit8 p1, p1, -0x1

    .line 18
    .line 19
    return p1

    .line 20
    :cond_1
    sub-int p2, v1, p2

    .line 21
    .line 22
    sub-int/2addr v1, v0

    .line 23
    int-to-double v0, v1

    .line 24
    const-wide/high16 v2, 0x4070000000000000L    # 256.0

    .line 25
    .line 26
    div-double/2addr v0, v2

    .line 27
    const-wide/high16 v4, 0x4000000000000000L    # 2.0

    .line 28
    .line 29
    invoke-static {v4, v5}, Ljava/lang/Math;->log(D)D

    .line 30
    .line 31
    .line 32
    move-result-wide v6

    .line 33
    iget p1, p1, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender$VolControl;->level:I

    .line 34
    .line 35
    int-to-double v8, p1

    .line 36
    invoke-static {v8, v9}, Ljava/lang/Math;->log(D)D

    .line 37
    .line 38
    .line 39
    move-result-wide v8

    .line 40
    div-double/2addr v8, v6

    .line 41
    int-to-double p1, p2

    .line 42
    div-double/2addr p1, v2

    .line 43
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 44
    .line 45
    .line 46
    move-result-wide v0

    .line 47
    div-double/2addr p1, v0

    .line 48
    sub-double/2addr v8, p1

    .line 49
    invoke-static {v4, v5, v8, v9}, Ljava/lang/Math;->pow(DD)D

    .line 50
    .line 51
    .line 52
    move-result-wide p1

    .line 53
    double-to-int p1, p1

    .line 54
    return p1
.end method

.method public volDown()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/uat/SmartUAT;->isSupportVolume()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/sdk/uat/SmartUAT;->getInstance()Lcom/hiby/music/sdk/uat/SmartUAT;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/hiby/music/sdk/uat/SmartUAT;->volumeDown()V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;->digitalVolDown()V

    .line 16
    .line 17
    .line 18
    :goto_0
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;->saveVolControl()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public volUp()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/uat/SmartUAT;->isSupportVolume()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/sdk/uat/SmartUAT;->getInstance()Lcom/hiby/music/sdk/uat/SmartUAT;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/hiby/music/sdk/uat/SmartUAT;->volumeUp()V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;->digitalVolUp()V

    .line 16
    .line 17
    .line 18
    :goto_0
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$BluetoothUATRender;->saveVolControl()V

    .line 19
    .line 20
    .line 21
    return-void
.end method
