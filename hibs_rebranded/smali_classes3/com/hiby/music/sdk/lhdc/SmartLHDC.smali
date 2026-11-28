.class public Lcom/hiby/music/sdk/lhdc/SmartLHDC;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibEventNotify;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/sdk/lhdc/SmartLHDC$VolumeChange;
    }
.end annotation


# static fields
.field public static final LHDC_BUTTON_ACTION:Ljava/lang/String; = "UPDATE_LHDC_BUTTON"

.field public static final LHDC_BUTTON_VALUE:Ljava/lang/String; = "button_value"

.field public static final LHDC_CONNECTED:I = 0x1

.field public static final LHDC_DISCONNECTED:I = 0x0

.field public static final LHDC_SESSION_OPENED:I = 0x2

.field public static final LHDC_STREAM_STARTED:I = 0x3

.field private static currentSate:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

.field private static instance:Lcom/hiby/music/sdk/lhdc/SmartLHDC;

.field private static isOpenLHDC:Ljava/lang/Object;

.field private static lhdcLib:Lcom/savitech_ic/lhdclib/LHDCLib;

.field private static localDev:Lcom/savitech_ic/lhdclib/LHDCDevice;

.field private static mContext:Landroid/content/Context;


# instance fields
.field private final LHDC_SAMPLE_44100:I

.field private final LHDC_SAMPLE_48000:I

.field private final LHDC_SAMPLE_88200:I

.field private final LHDC_SAMPLE_96000:I

.field private audioManager:Landroid/media/AudioManager;

.field private encRate:I

.field private localVolume:I

.field private max:I

.field private volumeChange:Lcom/hiby/music/sdk/lhdc/SmartLHDC$VolumeChange;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;->Disconnected:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 2
    .line 3
    sput-object v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->currentSate:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 4
    .line 5
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x1f4

    .line 5
    .line 6
    iput v0, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->encRate:I

    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    iput v0, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->localVolume:I

    .line 10
    .line 11
    iput v0, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->max:I

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    iput v0, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->LHDC_SAMPLE_44100:I

    .line 15
    .line 16
    const/4 v0, 0x2

    .line 17
    iput v0, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->LHDC_SAMPLE_48000:I

    .line 18
    .line 19
    const/4 v0, 0x4

    .line 20
    iput v0, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->LHDC_SAMPLE_88200:I

    .line 21
    .line 22
    const/16 v0, 0x8

    .line 23
    .line 24
    iput v0, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->LHDC_SAMPLE_96000:I

    .line 25
    .line 26
    sget-object v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->mContext:Landroid/content/Context;

    .line 27
    .line 28
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->init(Landroid/content/Context;)V

    .line 29
    .line 30
    .line 31
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->sharedLib()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->lhdcLib:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 36
    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    invoke-virtual {v0, p0}, Lcom/savitech_ic/lhdclib/LHDCLib;->setEventCallback(Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibEventNotify;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public static Initialization(Landroid/content/Context;)V
    .locals 1

    .line 1
    sput-object p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    sget-object v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->instance:Lcom/hiby/music/sdk/lhdc/SmartLHDC;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->isOpenLhdc(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-static {}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->hasLhdc()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    new-instance p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;

    .line 20
    .line 21
    invoke-direct {p0}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;-><init>()V

    .line 22
    .line 23
    .line 24
    sput-object p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->instance:Lcom/hiby/music/sdk/lhdc/SmartLHDC;

    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public static synthetic access$000(Lcom/hiby/music/sdk/lhdc/SmartLHDC;)Landroid/media/AudioManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->audioManager:Landroid/media/AudioManager;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$002(Lcom/hiby/music/sdk/lhdc/SmartLHDC;Landroid/media/AudioManager;)Landroid/media/AudioManager;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->audioManager:Landroid/media/AudioManager;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$100()Landroid/content/Context;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$200(Lcom/hiby/music/sdk/lhdc/SmartLHDC;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->max:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$202(Lcom/hiby/music/sdk/lhdc/SmartLHDC;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->max:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$300(Lcom/hiby/music/sdk/lhdc/SmartLHDC;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->localVolume:I

    .line 2
    .line 3
    return p0
.end method

.method private formatConv(III)Lcom/savitech_ic/lhdclib/LHDCConf;
    .locals 1

    .line 1
    new-instance v0, Lcom/savitech_ic/lhdclib/LHDCConf;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/savitech_ic/lhdclib/LHDCConf;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, v0, Lcom/savitech_ic/lhdclib/LHDCConf;->Channels:I

    .line 7
    .line 8
    iput p1, v0, Lcom/savitech_ic/lhdclib/LHDCConf;->SampleRate:I

    .line 9
    .line 10
    iput p3, v0, Lcom/savitech_ic/lhdclib/LHDCConf;->BitsPerSample:I

    .line 11
    .line 12
    iget p1, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->encRate:I

    .line 13
    .line 14
    iput p1, v0, Lcom/savitech_ic/lhdclib/LHDCConf;->DataRate:I

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    iput-object p1, v0, Lcom/savitech_ic/lhdclib/LHDCConf;->QualityTable:[B

    .line 18
    .line 19
    return-object v0
.end method

.method public static getInstance()Lcom/hiby/music/sdk/lhdc/SmartLHDC;
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->instance:Lcom/hiby/music/sdk/lhdc/SmartLHDC;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->instance:Lcom/hiby/music/sdk/lhdc/SmartLHDC;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/hiby/music/sdk/lhdc/SmartLHDC;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->instance:Lcom/hiby/music/sdk/lhdc/SmartLHDC;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->instance:Lcom/hiby/music/sdk/lhdc/SmartLHDC;

    .line 27
    .line 28
    return-object v0
.end method

.method private static hasLhdc()Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/uat/SmartUAT;->getProductName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "app"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    const-string v1, "APP"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 25
    :goto_1
    return v0
.end method

.method private initLhdcSample(Lcom/savitech_ic/lhdclib/LHDCDevice;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/savitech_ic/lhdclib/LHDCDevice;->getDeviceName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_3

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x2

    .line 12
    const/4 v2, 0x1

    .line 13
    const/4 v3, -0x1

    .line 14
    sparse-switch v0, :sswitch_data_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :sswitch_0
    const-string v0, "TempoTec-61f3"

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v3, 0x2

    .line 28
    goto :goto_0

    .line 29
    :sswitch_1
    const-string v0, "FiiO BTR3"

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v3, 0x1

    .line 39
    goto :goto_0

    .line 40
    :sswitch_2
    const-string v0, "SAVI-9911-4715-53de"

    .line 41
    .line 42
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_2

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    const/4 v3, 0x0

    .line 50
    :goto_0
    packed-switch v3, :pswitch_data_0

    .line 51
    .line 52
    .line 53
    new-instance v0, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    const-string v1, "unKnow HWA Device: "

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    const-string v0, "LHDC"

    .line 71
    .line 72
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :pswitch_0
    const/4 v1, 0x1

    .line 77
    goto :goto_2

    .line 78
    :pswitch_1
    const/16 v1, 0x8

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_3
    :goto_1
    const/16 v1, 0xf

    .line 82
    .line 83
    :goto_2
    :pswitch_2
    invoke-static {v1}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->native_lhdc_set_sample_rate(I)I

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :sswitch_data_0
    .sparse-switch
        0xa1d1f44 -> :sswitch_2
        0x61311e8a -> :sswitch_1
        0x7b7d6d7e -> :sswitch_0
    .end sparse-switch

    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
        :pswitch_2
    .end packed-switch
.end method

.method private initVolume()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->volumeChange:Lcom/hiby/music/sdk/lhdc/SmartLHDC$VolumeChange;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC$VolumeChange;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/hiby/music/sdk/lhdc/SmartLHDC$VolumeChange;-><init>(Lcom/hiby/music/sdk/lhdc/SmartLHDC;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->volumeChange:Lcom/hiby/music/sdk/lhdc/SmartLHDC$VolumeChange;

    .line 11
    .line 12
    :cond_0
    new-instance v0, Landroid/content/IntentFilter;

    .line 13
    .line 14
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v1, "android.media.VOLUME_CHANGED_ACTION"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    sget-object v1, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->mContext:Landroid/content/Context;

    .line 23
    .line 24
    iget-object v2, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->volumeChange:Lcom/hiby/music/sdk/lhdc/SmartLHDC$VolumeChange;

    .line 25
    .line 26
    invoke-static {v1, v2, v0}, Lcom/hiby/music/sdk/Util;->registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public static isLHDCDevice()Z
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->currentSate:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 2
    .line 3
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;->SessionOpened:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    sget-object v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->currentSate:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 8
    .line 9
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;->StreamStarted:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 17
    :goto_1
    return v0
.end method

.method private static isOpenLhdc(Landroid/content/Context;)Z
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->isOpenLHDC:Ljava/lang/Object;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "OPTION"

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string v0, "LHDC_SEETTING"

    .line 13
    .line 14
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    sput-object p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->isOpenLHDC:Ljava/lang/Object;

    .line 23
    .line 24
    :cond_0
    sget-object p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->isOpenLHDC:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p0, Ljava/lang/Boolean;

    .line 27
    .line 28
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    return p0
.end method

.method public static native native_lhdc_read(I)[B
.end method

.method public static native native_lhdc_set_sample_rate(I)I
.end method

.method public static native native_notify_status_changed(I)I
.end method

.method public static setOpenLHDC(Z)V
    .locals 1

    .line 1
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->isOpenLHDC:Ljava/lang/Object;

    .line 6
    .line 7
    const/16 v0, 0xe7

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->getInstance()Lcom/hiby/music/sdk/lhdc/SmartLHDC;

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->isLHDCDevice()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    invoke-static {}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->getInstance()Lcom/hiby/music/sdk/lhdc/SmartLHDC;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p0}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->openSession()I

    .line 25
    .line 26
    .line 27
    const/4 p0, 0x2

    .line 28
    invoke-static {p0}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->native_notify_status_changed(I)I

    .line 29
    .line 30
    .line 31
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0, v0}, Lcom/hiby/music/sdk/MediaPlayer;->changeRender(I)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    if-ne p0, v0, :cond_1

    .line 52
    .line 53
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    const/16 v0, 0xdf

    .line 58
    .line 59
    invoke-virtual {p0, v0}, Lcom/hiby/music/sdk/MediaPlayer;->changeRender(I)V

    .line 60
    .line 61
    .line 62
    const/4 p0, 0x0

    .line 63
    invoke-static {p0}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->native_notify_status_changed(I)I

    .line 64
    .line 65
    .line 66
    :cond_1
    :goto_0
    return-void
.end method

.method private unInitVolume()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->volumeChange:Lcom/hiby/music/sdk/lhdc/SmartLHDC$VolumeChange;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method private updateRender(I)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    sget-object v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->mContext:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->isOpenLhdc(Landroid/content/Context;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const/16 v0, 0xe7

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lcom/hiby/music/sdk/MediaPlayer;->changeRender(I)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    if-nez p1, :cond_1

    .line 23
    .line 24
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->updateRender()V

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method public Destroy()V
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->lhdcLib:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->stopStream()V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->lhdcLib:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->closeSession()V

    .line 11
    .line 12
    .line 13
    sget-object v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->lhdcLib:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Lcom/savitech_ic/lhdclib/LHDCLib;->removeEventCallback(Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibEventNotify;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public StreamEventNotify(Lcom/savitech_ic/lhdclib/LHDCLib$Events;Landroid/os/Bundle;)V
    .locals 6

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC$1;->$SwitchMap$com$savitech_ic$lhdclib$LHDCLib$Events:[I

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    aget p1, v0, p1

    .line 9
    .line 10
    const/4 v0, 0x3

    .line 11
    if-eq p1, v0, :cond_d

    .line 12
    .line 13
    const/4 v1, 0x4

    .line 14
    if-eq p1, v1, :cond_3

    .line 15
    .line 16
    const/4 v0, 0x5

    .line 17
    if-eq p1, v0, :cond_2

    .line 18
    .line 19
    const/4 v0, 0x6

    .line 20
    if-eq p1, v0, :cond_1

    .line 21
    .line 22
    const/4 v0, 0x7

    .line 23
    if-eq p1, v0, :cond_0

    .line 24
    .line 25
    goto/16 :goto_3

    .line 26
    .line 27
    :cond_0
    sget-object p1, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->ButtonCode:Lcom/savitech_ic/lhdclib/LHDCLib$Keys;

    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    new-instance p2, Landroid/content/Intent;

    .line 38
    .line 39
    const-string v0, "UPDATE_LHDC_BUTTON"

    .line 40
    .line 41
    invoke-direct {p2, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const-string v0, "button_value"

    .line 45
    .line 46
    invoke-virtual {p2, v0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 47
    .line 48
    .line 49
    sget-object p1, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->mContext:Landroid/content/Context;

    .line 50
    .line 51
    invoke-virtual {p1, p2}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    .line 52
    .line 53
    .line 54
    goto/16 :goto_3

    .line 55
    .line 56
    :catchall_0
    move-exception p1

    .line 57
    goto/16 :goto_4

    .line 58
    .line 59
    :cond_1
    sget-object p1, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->DataSize:Lcom/savitech_ic/lhdclib/LHDCLib$Keys;

    .line 60
    .line 61
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    invoke-static {p1}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->native_lhdc_read(I)[B

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    sget-object p2, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->lhdcLib:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 74
    .line 75
    if-eqz p2, :cond_e

    .line 76
    .line 77
    array-length v0, p1

    .line 78
    if-lez v0, :cond_e

    .line 79
    .line 80
    array-length v0, p1

    .line 81
    invoke-virtual {p2, p1, v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->writeStream([BI)V

    .line 82
    .line 83
    .line 84
    goto/16 :goto_3

    .line 85
    .line 86
    :cond_2
    sget-object p1, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->BTDevice:Lcom/savitech_ic/lhdclib/LHDCLib$Keys;

    .line 87
    .line 88
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p2, p1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    check-cast p1, Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 97
    .line 98
    if-eqz p1, :cond_e

    .line 99
    .line 100
    sput-object p1, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->localDev:Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 101
    .line 102
    goto/16 :goto_3

    .line 103
    .line 104
    :cond_3
    sget-object p1, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->BTDevice:Lcom/savitech_ic/lhdclib/LHDCLib$Keys;

    .line 105
    .line 106
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p2, p1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    check-cast p1, Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 115
    .line 116
    sget-object v2, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->StreamState:Lcom/savitech_ic/lhdclib/LHDCLib$Keys;

    .line 117
    .line 118
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    invoke-virtual {p2, v2}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 123
    .line 124
    .line 125
    move-result-object p2

    .line 126
    check-cast p2, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 127
    .line 128
    if-eqz p2, :cond_e

    .line 129
    .line 130
    sget-object v2, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->currentSate:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 131
    .line 132
    if-ne v2, p2, :cond_4

    .line 133
    .line 134
    monitor-exit p0

    .line 135
    return-void

    .line 136
    :cond_4
    sget-object v2, Lcom/hiby/music/sdk/lhdc/SmartLHDC$1;->$SwitchMap$com$savitech_ic$lhdclib$LHDCLib$LHDCStatus:[I

    .line 137
    .line 138
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    aget v2, v2, v3

    .line 143
    .line 144
    const/4 v3, 0x1

    .line 145
    const/4 v4, -0x1

    .line 146
    if-eq v2, v3, :cond_8

    .line 147
    .line 148
    const/4 v5, 0x2

    .line 149
    if-eq v2, v5, :cond_6

    .line 150
    .line 151
    if-eq v2, v0, :cond_5

    .line 152
    .line 153
    if-eq v2, v1, :cond_b

    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_5
    sget-object p1, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->lhdcLib:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 157
    .line 158
    if-eqz p1, :cond_a

    .line 159
    .line 160
    sget-object p1, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->mContext:Landroid/content/Context;

    .line 161
    .line 162
    invoke-static {p1}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->isOpenLhdc(Landroid/content/Context;)Z

    .line 163
    .line 164
    .line 165
    move-result p1

    .line 166
    if-eqz p1, :cond_a

    .line 167
    .line 168
    sget-object p1, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->lhdcLib:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 169
    .line 170
    invoke-virtual {p1}, Lcom/savitech_ic/lhdclib/LHDCLib;->queryDeviceInfo()V

    .line 171
    .line 172
    .line 173
    invoke-direct {p0}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->initVolume()V

    .line 174
    .line 175
    .line 176
    const/4 v0, 0x2

    .line 177
    goto :goto_2

    .line 178
    :cond_6
    if-eqz p1, :cond_a

    .line 179
    .line 180
    sput-object p1, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->localDev:Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 181
    .line 182
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->initLhdcSample(Lcom/savitech_ic/lhdclib/LHDCDevice;)V

    .line 183
    .line 184
    .line 185
    sget-object p1, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->lhdcLib:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 186
    .line 187
    if-eqz p1, :cond_7

    .line 188
    .line 189
    const-string v0, "com.savitech-ic.bt00"

    .line 190
    .line 191
    invoke-virtual {p1, v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->openSession(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    :cond_7
    const/4 v0, 0x1

    .line 195
    goto :goto_2

    .line 196
    :cond_8
    if-eqz p1, :cond_a

    .line 197
    .line 198
    sget-object v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->localDev:Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 199
    .line 200
    if-eqz v0, :cond_9

    .line 201
    .line 202
    if-ne v0, p1, :cond_9

    .line 203
    .line 204
    const/4 p1, 0x0

    .line 205
    sput-object p1, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->localDev:Lcom/savitech_ic/lhdclib/LHDCDevice;

    .line 206
    .line 207
    const/4 p1, 0x0

    .line 208
    const/4 v0, 0x0

    .line 209
    goto :goto_0

    .line 210
    :cond_9
    const/4 v0, -0x1

    .line 211
    :goto_0
    invoke-direct {p0}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->unInitVolume()V

    .line 212
    .line 213
    .line 214
    goto :goto_2

    .line 215
    :cond_a
    :goto_1
    const/4 v0, -0x1

    .line 216
    :cond_b
    :goto_2
    sput-object p2, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->currentSate:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 217
    .line 218
    if-eq v4, v0, :cond_c

    .line 219
    .line 220
    invoke-static {v0}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->native_notify_status_changed(I)I

    .line 221
    .line 222
    .line 223
    :cond_c
    invoke-direct {p0, v0}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->updateRender(I)V

    .line 224
    .line 225
    .line 226
    goto :goto_3

    .line 227
    :cond_d
    sget-object p1, Lcom/savitech_ic/lhdclib/LHDCLib$Keys;->VolumeValue:Lcom/savitech_ic/lhdclib/LHDCLib$Keys;

    .line 228
    .line 229
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 234
    .line 235
    .line 236
    move-result p1

    .line 237
    iput p1, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->localVolume:I

    .line 238
    .line 239
    const-string p1, "HWA"

    .line 240
    .line 241
    new-instance p2, Ljava/lang/StringBuilder;

    .line 242
    .line 243
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 244
    .line 245
    .line 246
    const-string v0, "hardVolume: "

    .line 247
    .line 248
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 249
    .line 250
    .line 251
    iget v0, p0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->localVolume:I

    .line 252
    .line 253
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 254
    .line 255
    .line 256
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object p2

    .line 260
    invoke-static {p1, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 261
    .line 262
    .line 263
    :cond_e
    :goto_3
    monitor-exit p0

    .line 264
    return-void

    .line 265
    :goto_4
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 266
    throw p1
.end method

.method public closeSession()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->lhdcLib:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    const/4 v0, -0x1

    .line 8
    return v0

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->closeSession()V

    .line 12
    .line 13
    .line 14
    monitor-exit p0

    .line 15
    const/4 v0, 0x0

    .line 16
    return v0

    .line 17
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    throw v0
.end method

.method public getDeviceInfo()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->lhdcLib:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    const/4 v0, -0x1

    .line 8
    return v0

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->queryDeviceInfo()V

    .line 12
    .line 13
    .line 14
    monitor-exit p0

    .line 15
    const/4 v0, 0x0

    .line 16
    return v0

    .line 17
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    throw v0
.end method

.method public getVolume()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->lhdcLib:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    const/4 v0, -0x1

    .line 8
    return v0

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->getVolume()V

    .line 12
    .line 13
    .line 14
    monitor-exit p0

    .line 15
    const/4 v0, 0x0

    .line 16
    return v0

    .line 17
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    throw v0
.end method

.method public openSession()I
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->lhdcLib:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    const/4 v0, -0x1

    .line 8
    return v0

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const-string v1, "com.savitech-ic.bt00"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/savitech_ic/lhdclib/LHDCLib;->openSession(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    monitor-exit p0

    .line 17
    const/4 v0, 0x0

    .line 18
    return v0

    .line 19
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    throw v0
.end method

.method public setVolume(I)I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->lhdcLib:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    const/4 p1, -0x1

    .line 8
    return p1

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {v0, p1}, Lcom/savitech_ic/lhdclib/LHDCLib;->setVolume(I)V

    .line 12
    .line 13
    .line 14
    monitor-exit p0

    .line 15
    const/4 p1, 0x0

    .line 16
    return p1

    .line 17
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    throw p1
.end method

.method public startStream(III)I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->lhdcLib:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    const/4 p1, -0x1

    .line 8
    return p1

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->formatConv(III)Lcom/savitech_ic/lhdclib/LHDCConf;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, p1}, Lcom/savitech_ic/lhdclib/LHDCLib;->startStream(Lcom/savitech_ic/lhdclib/LHDCConf;)V

    .line 16
    .line 17
    .line 18
    monitor-exit p0

    .line 19
    const/4 p1, 0x0

    .line 20
    return p1

    .line 21
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw p1
.end method

.method public stopStream()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcom/hiby/music/sdk/lhdc/SmartLHDC;->lhdcLib:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    const/4 v0, -0x1

    .line 8
    return v0

    .line 9
    :catchall_0
    move-exception v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->stopStream()V

    .line 12
    .line 13
    .line 14
    monitor-exit p0

    .line 15
    const/4 v0, 0x0

    .line 16
    return v0

    .line 17
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    throw v0
.end method
