.class public Lcom/hiby/music/sdk/uat/SmartUAT;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/uatlib/UATlib$UATlibEventNotify;


# static fields
.field public static final NATIVE_UAT_CONNECTED:I = 0x1

.field public static final NATIVE_UAT_DISCONNECTED:I = 0x0

.field public static final NATIVE_UAT_SESSION_CLOSED:I = 0x3

.field public static final NATIVE_UAT_SESSION_OPENED:I = 0x2

.field public static final NATIVE_UAT_STREAM_STARTED:I = 0x4

.field public static final NATIVE_UAT_STREAM_STOP:I = 0x5

.field public static final QUALITY_AUDIO:I = 0x0

.field public static final QUALITY_BALANCE:I = 0x2

.field public static final QUALITY_CONNECTION:I = 0x1

.field private static final TAG:Ljava/lang/String; = "SmartUAT"

.field private static audioQualityRate:I = 0x258

.field private static balanceQualityRate:I = 0x1f4

.field private static connectionQualityRate:I = 0x15e

.field private static currentDevice:Lcom/hiby/uatlib/UATlibDevice; = null

.field private static currentStatus:Lcom/hiby/uatlib/UATlib$UATlibStatus; = null

.field private static instance:Lcom/hiby/music/sdk/uat/SmartUAT; = null

.field private static isOpenUat:Ljava/lang/Object; = null

.field private static localVolume:I = -0x1

.field private static mContext:Landroid/content/Context; = null

.field private static mSupportVolume:Z = false

.field public static prouctName:Ljava/lang/String; = "app"

.field private static uatlib:Lcom/hiby/uatlib/UATlib;


# instance fields
.field private mMaxVolume:I

.field private mQuality:I

.field private mSampleRateaFlag:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib$UATlibStatus;->Disconnected:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 2
    .line 3
    sput-object v0, Lcom/hiby/music/sdk/uat/SmartUAT;->currentStatus:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 4
    .line 5
    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/hiby/music/sdk/uat/SmartUAT;->mMaxVolume:I

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    iput v0, p0, Lcom/hiby/music/sdk/uat/SmartUAT;->mQuality:I

    .line 9
    .line 10
    iput v0, p0, Lcom/hiby/music/sdk/uat/SmartUAT;->mSampleRateaFlag:I

    .line 11
    .line 12
    sget-object v0, Lcom/hiby/music/sdk/uat/SmartUAT;->mContext:Landroid/content/Context;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/hiby/music/sdk/uat/SmartUAT;->getUatQualityValue(Landroid/content/Context;)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iput v0, p0, Lcom/hiby/music/sdk/uat/SmartUAT;->mQuality:I

    .line 19
    .line 20
    sget-object v0, Lcom/hiby/music/sdk/uat/SmartUAT;->mContext:Landroid/content/Context;

    .line 21
    .line 22
    invoke-static {v0}, Lcom/hiby/uatlib/UATlib;->init(Landroid/content/Context;)V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->getInstance()Lcom/hiby/uatlib/UATlib;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sput-object v0, Lcom/hiby/music/sdk/uat/SmartUAT;->uatlib:Lcom/hiby/uatlib/UATlib;

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    invoke-virtual {v0, p0}, Lcom/hiby/uatlib/UATlib;->setEventCallback(Lcom/hiby/uatlib/UATlib$UATlibEventNotify;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sget v1, Lcom/hiby/music/sdk/uat/SmartUAT;->connectionQualityRate:I

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Lcom/hiby/uatlib/UATlibJNI;->native_uatlib_set_max_kbps(I)I

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public static Initialization(Landroid/content/Context;)V
    .locals 1

    .line 1
    sput-object p0, Lcom/hiby/music/sdk/uat/SmartUAT;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    sget-object v0, Lcom/hiby/music/sdk/uat/SmartUAT;->instance:Lcom/hiby/music/sdk/uat/SmartUAT;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lcom/hiby/music/sdk/uat/SmartUAT;->isOpenUAT(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-static {}, Lcom/hiby/music/sdk/uat/SmartUAT;->hasUat()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    new-instance p0, Lcom/hiby/music/sdk/uat/SmartUAT;

    .line 20
    .line 21
    invoke-direct {p0}, Lcom/hiby/music/sdk/uat/SmartUAT;-><init>()V

    .line 22
    .line 23
    .line 24
    sput-object p0, Lcom/hiby/music/sdk/uat/SmartUAT;->instance:Lcom/hiby/music/sdk/uat/SmartUAT;

    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method private formatConv(III)Lcom/hiby/uatlib/UATlibConf;
    .locals 1

    .line 1
    new-instance v0, Lcom/hiby/uatlib/UATlibConf;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p3}, Lcom/hiby/uatlib/UATlibConf;-><init>(III)V

    .line 4
    .line 5
    .line 6
    sget p1, Lcom/hiby/music/sdk/uat/SmartUAT;->connectionQualityRate:I

    .line 7
    .line 8
    iput p1, v0, Lcom/hiby/uatlib/UATlibConf;->DataRate:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iput-object p1, v0, Lcom/hiby/uatlib/UATlibConf;->QualityTable:[B

    .line 12
    .line 13
    return-object v0
.end method

.method public static getInstance()Lcom/hiby/music/sdk/uat/SmartUAT;
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/uat/SmartUAT;->instance:Lcom/hiby/music/sdk/uat/SmartUAT;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/hiby/music/sdk/uat/SmartUAT;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/hiby/music/sdk/uat/SmartUAT;->instance:Lcom/hiby/music/sdk/uat/SmartUAT;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/hiby/music/sdk/uat/SmartUAT;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/hiby/music/sdk/uat/SmartUAT;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/hiby/music/sdk/uat/SmartUAT;->instance:Lcom/hiby/music/sdk/uat/SmartUAT;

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
    sget-object v0, Lcom/hiby/music/sdk/uat/SmartUAT;->instance:Lcom/hiby/music/sdk/uat/SmartUAT;

    .line 27
    .line 28
    return-object v0
.end method

.method public static getProductName()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/uat/SmartUAT;->prouctName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static getUatQualityValue(Landroid/content/Context;)I
    .locals 2

    .line 1
    const-string v0, "OPTION"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    const-string v0, "Uat_Quality"

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public static getVolume()I
    .locals 1

    .line 1
    sget v0, Lcom/hiby/music/sdk/uat/SmartUAT;->localVolume:I

    .line 2
    .line 3
    return v0
.end method

.method private static hasUat()Z
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/uat/SmartUAT;->prouctName:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "app"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    sget-object v0, Lcom/hiby/music/sdk/uat/SmartUAT;->prouctName:Ljava/lang/String;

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

.method public static isOpenUAT(Landroid/content/Context;)Z
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/uat/SmartUAT;->isOpenUat:Ljava/lang/Object;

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
    const-string v0, "UAT_SWITCH"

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
    sput-object p0, Lcom/hiby/music/sdk/uat/SmartUAT;->isOpenUat:Ljava/lang/Object;

    .line 23
    .line 24
    :cond_0
    sget-object p0, Lcom/hiby/music/sdk/uat/SmartUAT;->isOpenUat:Ljava/lang/Object;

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

.method public static isSupportVolume()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/hiby/music/sdk/uat/SmartUAT;->mSupportVolume:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isUATConnect()Z
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/uat/SmartUAT;->currentStatus:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 2
    .line 3
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibStatus;->Connected:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    sget-object v0, Lcom/hiby/music/sdk/uat/SmartUAT;->currentStatus:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 8
    .line 9
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibStatus;->SessionClosed:Lcom/hiby/uatlib/UATlib$UATlibStatus;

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

.method public static isUATDevice()Z
    .locals 2

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/uat/SmartUAT;->currentStatus:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 2
    .line 3
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibStatus;->SessionOpened:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    sget-object v0, Lcom/hiby/music/sdk/uat/SmartUAT;->currentStatus:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 8
    .line 9
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibStatus;->StreamStarted:Lcom/hiby/uatlib/UATlib$UATlibStatus;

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

.method public static native native_uat_notify_status_changed(I)I
.end method

.method public static native native_uat_read(I)[B
.end method

.method public static native native_uat_request_data_timeout(I)I
.end method

.method public static native native_uat_set_sample_rate(I)I
.end method

.method public static setProductName(Ljava/lang/String;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/hiby/music/sdk/uat/SmartUAT;->prouctName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method private setQuality(I)V
    .locals 1

    .line 4
    iput p1, p0, Lcom/hiby/music/sdk/uat/SmartUAT;->mQuality:I

    if-eqz p1, :cond_1

    const/4 v0, 0x2

    if-eq p1, v0, :cond_0

    .line 5
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    move-result-object p1

    sget v0, Lcom/hiby/music/sdk/uat/SmartUAT;->connectionQualityRate:I

    invoke-virtual {p1, v0}, Lcom/hiby/uatlib/UATlibJNI;->native_uatlib_set_max_kbps(I)I

    .line 6
    sget-object p1, Lcom/hiby/music/sdk/uat/SmartUAT;->uatlib:Lcom/hiby/uatlib/UATlib;

    if-eqz p1, :cond_2

    const/4 p1, 0x1

    .line 7
    invoke-static {p1}, Lcom/hiby/music/sdk/uat/SmartUAT;->native_uat_set_sample_rate(I)I

    .line 8
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    move-result-object p1

    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->isUatRender()Z

    move-result p1

    if-eqz p1, :cond_2

    .line 9
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    move-result-object p1

    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->setRequestPathChanged()V

    goto :goto_0

    .line 10
    :cond_0
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    move-result-object p1

    sget v0, Lcom/hiby/music/sdk/uat/SmartUAT;->balanceQualityRate:I

    invoke-virtual {p1, v0}, Lcom/hiby/uatlib/UATlibJNI;->native_uatlib_set_max_kbps(I)I

    .line 11
    sget-object p1, Lcom/hiby/music/sdk/uat/SmartUAT;->uatlib:Lcom/hiby/uatlib/UATlib;

    if-eqz p1, :cond_2

    .line 12
    iget p1, p0, Lcom/hiby/music/sdk/uat/SmartUAT;->mSampleRateaFlag:I

    invoke-static {p1}, Lcom/hiby/music/sdk/uat/SmartUAT;->native_uat_set_sample_rate(I)I

    .line 13
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    move-result-object p1

    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->isUatRender()Z

    move-result p1

    if-eqz p1, :cond_2

    .line 14
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    move-result-object p1

    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->setRequestPathChanged()V

    goto :goto_0

    .line 15
    :cond_1
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    move-result-object p1

    sget v0, Lcom/hiby/music/sdk/uat/SmartUAT;->audioQualityRate:I

    invoke-virtual {p1, v0}, Lcom/hiby/uatlib/UATlibJNI;->native_uatlib_set_max_kbps(I)I

    .line 16
    sget-object p1, Lcom/hiby/music/sdk/uat/SmartUAT;->uatlib:Lcom/hiby/uatlib/UATlib;

    if-eqz p1, :cond_2

    .line 17
    iget p1, p0, Lcom/hiby/music/sdk/uat/SmartUAT;->mSampleRateaFlag:I

    invoke-static {p1}, Lcom/hiby/music/sdk/uat/SmartUAT;->native_uat_set_sample_rate(I)I

    .line 18
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    move-result-object p1

    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->isUatRender()Z

    move-result p1

    if-eqz p1, :cond_2

    .line 19
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    move-result-object p1

    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->setRequestPathChanged()V

    :cond_2
    :goto_0
    return-void
.end method

.method public static setQuality(Landroid/content/Context;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/hiby/music/sdk/uat/SmartUAT;->setUatQualityValue(Landroid/content/Context;I)V

    .line 2
    sget-object p0, Lcom/hiby/music/sdk/uat/SmartUAT;->instance:Lcom/hiby/music/sdk/uat/SmartUAT;

    if-eqz p0, :cond_0

    .line 3
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/uat/SmartUAT;->setQuality(I)V

    :cond_0
    return-void
.end method

.method private static setUatQualityValue(Landroid/content/Context;I)V
    .locals 2

    .line 1
    const-string v0, "OPTION"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string v0, "Uat_Quality"

    .line 13
    .line 14
    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public static setUatSwitch(ZLandroid/content/Context;)V
    .locals 2

    .line 1
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lcom/hiby/music/sdk/uat/SmartUAT;->isOpenUat:Ljava/lang/Object;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/hiby/music/sdk/uat/SmartUAT;->getInstance()Lcom/hiby/music/sdk/uat/SmartUAT;

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/hiby/music/sdk/uat/SmartUAT;->isUATConnect()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-static {}, Lcom/hiby/music/sdk/uat/SmartUAT;->getInstance()Lcom/hiby/music/sdk/uat/SmartUAT;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/hiby/music/sdk/uat/SmartUAT;->openSession()I

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    const/16 v1, 0xe8

    .line 39
    .line 40
    if-ne v0, v1, :cond_1

    .line 41
    .line 42
    sget-object v0, Lcom/hiby/music/sdk/uat/SmartUAT;->instance:Lcom/hiby/music/sdk/uat/SmartUAT;

    .line 43
    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/hiby/music/sdk/uat/SmartUAT;->closeSession()I

    .line 47
    .line 48
    .line 49
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const/16 v1, 0xdf

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->changeRender(I)V

    .line 56
    .line 57
    .line 58
    :cond_1
    :goto_0
    const-string v0, "OPTION"

    .line 59
    .line 60
    const/4 v1, 0x0

    .line 61
    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    const-string v0, "UAT_SWITCH"

    .line 70
    .line 71
    invoke-interface {p1, v0, p0}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method private updateRender(Lcom/hiby/uatlib/UATlib$UATlibStatus;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/uatlib/UATlib$UATlibStatus;->SessionOpened:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/hiby/music/sdk/uat/SmartUAT;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/hiby/music/sdk/uat/SmartUAT;->isOpenUAT(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/16 v0, 0xe8

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Lcom/hiby/music/sdk/MediaPlayer;->changeRender(I)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    sget-object v0, Lcom/hiby/uatlib/UATlib$UATlibStatus;->Disconnected:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 24
    .line 25
    if-ne p1, v0, :cond_1

    .line 26
    .line 27
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->updateRender()V

    .line 32
    .line 33
    .line 34
    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method public Destroy()V
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/sdk/uat/SmartUAT;->uatlib:Lcom/hiby/uatlib/UATlib;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/hiby/uatlib/UATlib;->stopStream()V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/hiby/music/sdk/uat/SmartUAT;->uatlib:Lcom/hiby/uatlib/UATlib;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/hiby/uatlib/UATlib;->closeSession()V

    .line 11
    .line 12
    .line 13
    sget-object v0, Lcom/hiby/music/sdk/uat/SmartUAT;->uatlib:Lcom/hiby/uatlib/UATlib;

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Lcom/hiby/uatlib/UATlib;->removeEventCallback(Lcom/hiby/uatlib/UATlib$UATlibEventNotify;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public StreamEventNotify(Lcom/hiby/uatlib/UATlib$Events;Landroid/os/Bundle;)V
    .locals 6

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcom/hiby/music/sdk/uat/SmartUAT$1;->$SwitchMap$com$hiby$uatlib$UATlib$Events:[I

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
    const/4 v0, 0x0

    .line 11
    const/4 v1, 0x3

    .line 12
    const/4 v2, 0x2

    .line 13
    const/4 v3, 0x1

    .line 14
    if-eq p1, v3, :cond_2

    .line 15
    .line 16
    if-eq p1, v2, :cond_1

    .line 17
    .line 18
    if-eq p1, v1, :cond_0

    .line 19
    .line 20
    goto/16 :goto_2

    .line 21
    .line 22
    :cond_0
    invoke-static {v0}, Lcom/hiby/music/sdk/uat/SmartUAT;->native_uat_request_data_timeout(I)I

    .line 23
    .line 24
    .line 25
    goto/16 :goto_2

    .line 26
    .line 27
    :catchall_0
    move-exception p1

    .line 28
    goto/16 :goto_3

    .line 29
    .line 30
    :cond_1
    sget-object p1, Lcom/hiby/uatlib/UATlib$Keys;->DataSize:Lcom/hiby/uatlib/UATlib$Keys;

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    invoke-static {p1}, Lcom/hiby/music/sdk/uat/SmartUAT;->native_uat_read(I)[B

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    sget-object p2, Lcom/hiby/music/sdk/uat/SmartUAT;->uatlib:Lcom/hiby/uatlib/UATlib;

    .line 45
    .line 46
    if-eqz p2, :cond_10

    .line 47
    .line 48
    if-eqz p1, :cond_10

    .line 49
    .line 50
    array-length v0, p1

    .line 51
    if-lez v0, :cond_10

    .line 52
    .line 53
    array-length v0, p1

    .line 54
    invoke-virtual {p2, p1, v0}, Lcom/hiby/uatlib/UATlib;->writeStream([BI)V

    .line 55
    .line 56
    .line 57
    goto/16 :goto_2

    .line 58
    .line 59
    :cond_2
    sget-object p1, Lcom/hiby/uatlib/UATlib$Keys;->BTDevice:Lcom/hiby/uatlib/UATlib$Keys;

    .line 60
    .line 61
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p2, p1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    check-cast p1, Lcom/hiby/uatlib/UATlibDevice;

    .line 73
    .line 74
    sget-object v4, Lcom/hiby/uatlib/UATlib$Keys;->StreamState:Lcom/hiby/uatlib/UATlib$Keys;

    .line 75
    .line 76
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    invoke-virtual {p2, v4}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    check-cast p2, Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 85
    .line 86
    if-eqz p2, :cond_10

    .line 87
    .line 88
    sget-object v4, Lcom/hiby/music/sdk/uat/SmartUAT;->currentStatus:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 89
    .line 90
    if-ne v4, p2, :cond_3

    .line 91
    .line 92
    monitor-exit p0

    .line 93
    return-void

    .line 94
    :cond_3
    sget-object v4, Lcom/hiby/music/sdk/uat/SmartUAT$1;->$SwitchMap$com$hiby$uatlib$UATlib$UATlibStatus:[I

    .line 95
    .line 96
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    aget v4, v4, v5

    .line 101
    .line 102
    const/4 v5, -0x1

    .line 103
    if-eq v4, v3, :cond_c

    .line 104
    .line 105
    if-eq v4, v2, :cond_9

    .line 106
    .line 107
    if-eq v4, v1, :cond_4

    .line 108
    .line 109
    const/4 v0, 0x4

    .line 110
    if-eq v4, v0, :cond_e

    .line 111
    .line 112
    const/4 v0, 0x5

    .line 113
    if-eq v4, v0, :cond_e

    .line 114
    .line 115
    const/4 v0, -0x1

    .line 116
    goto :goto_1

    .line 117
    :cond_4
    sget-object p1, Lcom/hiby/music/sdk/uat/SmartUAT;->uatlib:Lcom/hiby/uatlib/UATlib;

    .line 118
    .line 119
    if-eqz p1, :cond_8

    .line 120
    .line 121
    invoke-virtual {p1}, Lcom/hiby/uatlib/UATlib;->queryDeviceSampleRate()I

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    iput p1, p0, Lcom/hiby/music/sdk/uat/SmartUAT;->mSampleRateaFlag:I

    .line 126
    .line 127
    iget p1, p0, Lcom/hiby/music/sdk/uat/SmartUAT;->mQuality:I

    .line 128
    .line 129
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/uat/SmartUAT;->setQuality(I)V

    .line 130
    .line 131
    .line 132
    sget-object p1, Lcom/hiby/music/sdk/uat/SmartUAT;->uatlib:Lcom/hiby/uatlib/UATlib;

    .line 133
    .line 134
    invoke-virtual {p1}, Lcom/hiby/uatlib/UATlib;->getMaxVolume()I

    .line 135
    .line 136
    .line 137
    move-result p1

    .line 138
    iput p1, p0, Lcom/hiby/music/sdk/uat/SmartUAT;->mMaxVolume:I

    .line 139
    .line 140
    if-eqz p1, :cond_7

    .line 141
    .line 142
    sput-boolean v3, Lcom/hiby/music/sdk/uat/SmartUAT;->mSupportVolume:Z

    .line 143
    .line 144
    sget v0, Lcom/hiby/music/sdk/uat/SmartUAT;->localVolume:I

    .line 145
    .line 146
    if-eq v0, v5, :cond_5

    .line 147
    .line 148
    if-le v0, p1, :cond_6

    .line 149
    .line 150
    :cond_5
    div-int/2addr p1, v1

    .line 151
    sput p1, Lcom/hiby/music/sdk/uat/SmartUAT;->localVolume:I

    .line 152
    .line 153
    :cond_6
    sget p1, Lcom/hiby/music/sdk/uat/SmartUAT;->localVolume:I

    .line 154
    .line 155
    invoke-virtual {p0, p1}, Lcom/hiby/music/sdk/uat/SmartUAT;->setVolume(I)I

    .line 156
    .line 157
    .line 158
    goto :goto_0

    .line 159
    :cond_7
    sput-boolean v0, Lcom/hiby/music/sdk/uat/SmartUAT;->mSupportVolume:Z

    .line 160
    .line 161
    :cond_8
    :goto_0
    const/4 v0, 0x2

    .line 162
    goto :goto_1

    .line 163
    :cond_9
    if-eqz p1, :cond_a

    .line 164
    .line 165
    sput-object p1, Lcom/hiby/music/sdk/uat/SmartUAT;->currentDevice:Lcom/hiby/uatlib/UATlibDevice;

    .line 166
    .line 167
    :cond_a
    sget-object p1, Lcom/hiby/music/sdk/uat/SmartUAT;->mContext:Landroid/content/Context;

    .line 168
    .line 169
    invoke-static {p1}, Lcom/hiby/music/sdk/uat/SmartUAT;->isOpenUAT(Landroid/content/Context;)Z

    .line 170
    .line 171
    .line 172
    move-result p1

    .line 173
    if-eqz p1, :cond_b

    .line 174
    .line 175
    invoke-virtual {p0}, Lcom/hiby/music/sdk/uat/SmartUAT;->openSession()I

    .line 176
    .line 177
    .line 178
    :cond_b
    const/4 v0, 0x1

    .line 179
    goto :goto_1

    .line 180
    :cond_c
    if-eqz p1, :cond_d

    .line 181
    .line 182
    sget-object v1, Lcom/hiby/music/sdk/uat/SmartUAT;->currentDevice:Lcom/hiby/uatlib/UATlibDevice;

    .line 183
    .line 184
    if-eqz v1, :cond_d

    .line 185
    .line 186
    if-ne v1, p1, :cond_d

    .line 187
    .line 188
    const/4 p1, 0x0

    .line 189
    sput-object p1, Lcom/hiby/music/sdk/uat/SmartUAT;->currentDevice:Lcom/hiby/uatlib/UATlibDevice;

    .line 190
    .line 191
    :cond_d
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->isUatRender()Z

    .line 196
    .line 197
    .line 198
    move-result p1

    .line 199
    if-eqz p1, :cond_e

    .line 200
    .line 201
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->isPlaying()Z

    .line 206
    .line 207
    .line 208
    move-result p1

    .line 209
    if-eqz p1, :cond_e

    .line 210
    .line 211
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->pause()V

    .line 216
    .line 217
    .line 218
    :cond_e
    :goto_1
    if-eq v0, v5, :cond_f

    .line 219
    .line 220
    invoke-static {v0}, Lcom/hiby/music/sdk/uat/SmartUAT;->native_uat_notify_status_changed(I)I

    .line 221
    .line 222
    .line 223
    :cond_f
    sput-object p2, Lcom/hiby/music/sdk/uat/SmartUAT;->currentStatus:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 224
    .line 225
    invoke-direct {p0, p2}, Lcom/hiby/music/sdk/uat/SmartUAT;->updateRender(Lcom/hiby/uatlib/UATlib$UATlibStatus;)V

    .line 226
    .line 227
    .line 228
    :cond_10
    :goto_2
    monitor-exit p0

    .line 229
    return-void

    .line 230
    :goto_3
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 231
    throw p1
.end method

.method public closeSession()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcom/hiby/music/sdk/uat/SmartUAT;->uatlib:Lcom/hiby/uatlib/UATlib;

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
    invoke-virtual {v0}, Lcom/hiby/uatlib/UATlib;->closeSession()V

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

.method public getMaxVolume()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/sdk/uat/SmartUAT;->mMaxVolume:I

    .line 2
    .line 3
    return v0
.end method

.method public openSession()I
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcom/hiby/music/sdk/uat/SmartUAT;->uatlib:Lcom/hiby/uatlib/UATlib;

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
    const-string v1, "hibymusic"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/hiby/uatlib/UATlib;->openSession(Ljava/lang/String;)V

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

.method public setLowLatency(Z)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/uatlib/UATlibJNI;->setLowLatency(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setVolume(I)I
    .locals 1

    const/4 v0, 0x0

    .line 11
    invoke-virtual {p0, p1, v0}, Lcom/hiby/music/sdk/uat/SmartUAT;->setVolume(IZ)I

    move-result p1

    return p1
.end method

.method public setVolume(IZ)I
    .locals 2

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    .line 1
    sput p1, Lcom/hiby/music/sdk/uat/SmartUAT;->localVolume:I

    return v0

    .line 2
    :cond_0
    monitor-enter p0

    .line 3
    :try_start_0
    sget-object p2, Lcom/hiby/music/sdk/uat/SmartUAT;->uatlib:Lcom/hiby/uatlib/UATlib;

    const/4 v1, -0x1

    if-nez p2, :cond_1

    .line 4
    monitor-exit p0

    return v1

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_1
    if-ltz p1, :cond_2

    .line 5
    invoke-virtual {p0}, Lcom/hiby/music/sdk/uat/SmartUAT;->getMaxVolume()I

    move-result p2

    if-gt p1, p2, :cond_2

    .line 6
    sget-object p2, Lcom/hiby/music/sdk/uat/SmartUAT;->uatlib:Lcom/hiby/uatlib/UATlib;

    invoke-virtual {p2, p1}, Lcom/hiby/uatlib/UATlib;->setVolume(I)V

    .line 7
    sput p1, Lcom/hiby/music/sdk/uat/SmartUAT;->localVolume:I

    .line 8
    monitor-exit p0

    return v0

    .line 9
    :cond_2
    monitor-exit p0

    return v1

    .line 10
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public startStream(III)I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcom/hiby/music/sdk/uat/SmartUAT;->uatlib:Lcom/hiby/uatlib/UATlib;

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
    invoke-direct {p0, p1, p2, p3}, Lcom/hiby/music/sdk/uat/SmartUAT;->formatConv(III)Lcom/hiby/uatlib/UATlibConf;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, p1}, Lcom/hiby/uatlib/UATlib;->startStream(Lcom/hiby/uatlib/UATlibConf;)V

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
    sget-object v0, Lcom/hiby/music/sdk/uat/SmartUAT;->uatlib:Lcom/hiby/uatlib/UATlib;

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
    invoke-virtual {v0}, Lcom/hiby/uatlib/UATlib;->stopStream()V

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

.method public volumeDown()V
    .locals 1

    .line 1
    sget v0, Lcom/hiby/music/sdk/uat/SmartUAT;->localVolume:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lcom/hiby/music/sdk/uat/SmartUAT;->setVolume(I)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public volumeUp()V
    .locals 1

    .line 1
    sget v0, Lcom/hiby/music/sdk/uat/SmartUAT;->localVolume:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lcom/hiby/music/sdk/uat/SmartUAT;->setVolume(I)I

    .line 6
    .line 7
    .line 8
    return-void
.end method
