.class public Lcom/auraudio/music/smartplayer/DebugConfig;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final KEY_ADVERT_SERVER_URL:Ljava/lang/String; = "advert_server"

.field private static final KEY_DF_DEBUG_CONFIG:Ljava/lang/String; = "df_debug_config"

.field private static final KEY_EMAIL_INFO_SERVER:Ljava/lang/String; = "email_info_server"

.field private static final KEY_GOOGLE:Ljava/lang/String; = "google_server"

.field private static final KEY_HIBYSERVER_URL:Ljava/lang/String; = "hiby_server"

.field private static final KEY_OTA_FTP_HOST:Ljava/lang/String; = "ota_ftp_server_host"

.field private static final KEY_OTA_FTP_PORT:Ljava/lang/String; = "ota_ftp_server_port"

.field private static final KEY_OTA_FTP_PWD:Ljava/lang/String; = "ota_ftp_server_pwd"

.field private static final KEY_OTA_FTP_USR:Ljava/lang/String; = "ota_ftp_server_usr"

.field private static final KEY_OTA_HTTPS_SERVER:Ljava/lang/String; = "ota_https_server"

.field private static final KEY_OTA_HTTP_HOST:Ljava/lang/String; = "ota_http_host"

.field private static final KEY_PAYSERVER_HOST:Ljava/lang/String; = "pay_server"

.field private static final KEY_SONY_TEST:Ljava/lang/String; = "sony_test_mode"

.field private static isDebugMode:Z

.field private static isReadMode:Z

.field private static mPairs:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static sInited:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/smartplayer/DebugConfig;->mPairs:Ljava/util/HashMap;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    sput-boolean v0, Lcom/auraudio/music/smartplayer/DebugConfig;->sInited:Z

    .line 10
    .line 11
    sput-boolean v0, Lcom/auraudio/music/smartplayer/DebugConfig;->isReadMode:Z

    .line 12
    .line 13
    sput-boolean v0, Lcom/auraudio/music/smartplayer/DebugConfig;->isDebugMode:Z

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$002(Z)Z
    .locals 0

    .line 1
    sput-boolean p0, Lcom/auraudio/music/smartplayer/DebugConfig;->isReadMode:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$100()Ljava/util/HashMap;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/DebugConfig;->mPairs:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object v0
.end method

.method public static debugPayServerUrl()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "https://paytest.hiby.com/"

    .line 2
    .line 3
    return-object v0
.end method

.method public static debugServerUrl()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "https://auraudioservertest.hiby.com/"

    .line 2
    .line 3
    return-object v0
.end method

.method public static emailInfoServerUrl()Ljava/lang/String;
    .locals 2

    .line 1
    sget-boolean v0, Lcom/auraudio/music/smartplayer/DebugConfig;->sInited:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->loadConfig()V

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/DebugConfig;->mPairs:Ljava/util/HashMap;

    .line 9
    .line 10
    const-string v1, "email_info_server"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    :cond_1
    const-string v0, "https://auraudioserver.auraudio.com/"

    .line 27
    .line 28
    :cond_2
    return-object v0
.end method

.method public static getAdvertisementUrl()Ljava/lang/String;
    .locals 2

    .line 1
    sget-boolean v0, Lcom/auraudio/music/smartplayer/DebugConfig;->sInited:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->loadConfig()V

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/DebugConfig;->mPairs:Ljava/util/HashMap;

    .line 9
    .line 10
    const-string v1, "advert_server"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    :cond_1
    const-string v0, "https://advertserver.hiby.com/"

    .line 27
    .line 28
    :cond_2
    return-object v0
.end method

.method public static googleServerUrl()Ljava/lang/String;
    .locals 3

    .line 1
    sget-boolean v0, Lcom/auraudio/music/smartplayer/DebugConfig;->sInited:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->loadConfig()V

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/DebugConfig;->mPairs:Ljava/util/HashMap;

    .line 9
    .line 10
    const-string v1, "google_server"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    :cond_1
    const-string v0, "https://googleorder.hiby.com/"

    .line 27
    .line 28
    :cond_2
    const-string v1, "/"

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_3

    .line 35
    .line 36
    new-instance v2, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    :cond_3
    return-object v0
.end method

.method public static auraudioServerUrlV3()Ljava/lang/String;
    .locals 3

    .line 1
    sget-boolean v0, Lcom/auraudio/music/smartplayer/DebugConfig;->sInited:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->loadConfig()V

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/DebugConfig;->mPairs:Ljava/util/HashMap;

    .line 9
    .line 10
    const-string v1, "hiby_server"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_4

    .line 25
    .line 26
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->isSonyTestMode()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_3

    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->isDfDebugConfig()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    const-string v0, "https://auraudioserver.auraudio.com/"

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_3
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->debugServerUrl()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    :cond_4
    :goto_1
    const-string v1, "/"

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-nez v2, :cond_5

    .line 53
    .line 54
    new-instance v2, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    :cond_5
    return-object v0
.end method

.method public static isDebugMode()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/smartplayer/DebugConfig;->isDebugMode:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isDfDebugConfig()Z
    .locals 2

    .line 1
    sget-boolean v0, Lcom/auraudio/music/smartplayer/DebugConfig;->sInited:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->loadConfig()V

    .line 6
    .line 7
    .line 8
    :cond_0
    :try_start_0
    sget-object v0, Lcom/auraudio/music/smartplayer/DebugConfig;->mPairs:Ljava/util/HashMap;

    .line 9
    .line 10
    const-string v1, "df_debug_config"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    const/4 v1, 0x1

    .line 25
    if-ne v0, v1, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catch_0
    :cond_1
    const/4 v1, 0x0

    .line 29
    :goto_0
    return v1
.end method

.method public static isIsReadMode()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/auraudio/music/smartplayer/DebugConfig;->isReadMode:Z

    .line 2
    .line 3
    return v0
.end method

.method public static isPayDebugMode()Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->payServerUrl()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->debugPayServerUrl()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public static isServerDebugMode()Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->auraudioServerUrlV3()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->debugServerUrl()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public static isSonyTestMode()Z
    .locals 2

    .line 1
    sget-boolean v0, Lcom/auraudio/music/smartplayer/DebugConfig;->sInited:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->loadConfig()V

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/DebugConfig;->mPairs:Ljava/util/HashMap;

    .line 9
    .line 10
    const-string v1, "sony_test_mode"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    const-string v1, "1"

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v0, 0x0

    .line 31
    :goto_0
    return v0
.end method

.method private static loadConfig()V
    .locals 3

    .line 1
    sget-boolean v0, Lcom/auraudio/music/smartplayer/DebugConfig;->isDebugMode:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Ljava/io/File;

    .line 11
    .line 12
    const-string v2, "hiby_test_env"

    .line 13
    .line 14
    invoke-direct {v1, v0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance v0, Lcom/auraudio/music/smartplayer/DebugConfig$1;

    .line 18
    .line 19
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/DebugConfig$1;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/IniConfigurationScriptPraser;->prase(Ljava/io/File;Lcom/auraudio/music/smartplayer/utils/IniConfigurationScriptPraser$CallBack;)V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    sput-boolean v0, Lcom/auraudio/music/smartplayer/DebugConfig;->sInited:Z

    .line 27
    .line 28
    return-void
.end method

.method public static otaHost()Ljava/lang/String;
    .locals 2

    .line 1
    sget-boolean v0, Lcom/auraudio/music/smartplayer/DebugConfig;->sInited:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->loadConfig()V

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/DebugConfig;->mPairs:Ljava/util/HashMap;

    .line 9
    .line 10
    const-string v1, "ota_ftp_server_host"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    :cond_1
    const-string v0, "112.74.98.62"

    .line 27
    .line 28
    :cond_2
    return-object v0
.end method

.method public static otaHttpHost()Ljava/lang/String;
    .locals 2

    .line 1
    sget-boolean v0, Lcom/auraudio/music/smartplayer/DebugConfig;->sInited:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->loadConfig()V

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/DebugConfig;->mPairs:Ljava/util/HashMap;

    .line 9
    .line 10
    const-string v1, "ota_http_host"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/String;

    .line 17
    .line 18
    return-object v0
.end method

.method public static otaPort()I
    .locals 2

    .line 1
    sget-boolean v0, Lcom/auraudio/music/smartplayer/DebugConfig;->sInited:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->loadConfig()V

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/DebugConfig;->mPairs:Ljava/util/HashMap;

    .line 9
    .line 10
    const-string v1, "ota_ftp_server_port"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/String;

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    const-string v0, "21"

    .line 21
    .line 22
    :cond_1
    :try_start_0
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 23
    .line 24
    .line 25
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    goto :goto_0

    .line 27
    :catch_0
    const/16 v0, 0x15

    .line 28
    .line 29
    :goto_0
    return v0
.end method

.method public static otaPwd()Ljava/lang/String;
    .locals 2

    .line 1
    sget-boolean v0, Lcom/auraudio/music/smartplayer/DebugConfig;->sInited:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->loadConfig()V

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/DebugConfig;->mPairs:Ljava/util/HashMap;

    .line 9
    .line 10
    const-string v1, "ota_ftp_server_pwd"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    :cond_1
    const-string v0, "cayin2016"

    .line 27
    .line 28
    :cond_2
    return-object v0
.end method

.method public static otaServerUrl()Ljava/lang/String;
    .locals 3

    .line 1
    sget-boolean v0, Lcom/auraudio/music/smartplayer/DebugConfig;->sInited:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->loadConfig()V

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/DebugConfig;->mPairs:Ljava/util/HashMap;

    .line 9
    .line 10
    const-string v1, "ota_https_server"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    :cond_1
    const-string v0, "https://otaserver.hiby.com/"

    .line 27
    .line 28
    :cond_2
    const-string v1, "/"

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_3

    .line 35
    .line 36
    new-instance v2, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    :cond_3
    return-object v0
.end method

.method public static otaUsr()Ljava/lang/String;
    .locals 2

    .line 1
    sget-boolean v0, Lcom/auraudio/music/smartplayer/DebugConfig;->sInited:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->loadConfig()V

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/DebugConfig;->mPairs:Ljava/util/HashMap;

    .line 9
    .line 10
    const-string v1, "ota_ftp_server_usr"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    :cond_1
    const-string v0, "firmware"

    .line 27
    .line 28
    :cond_2
    return-object v0
.end method

.method public static payServerUrl()Ljava/lang/String;
    .locals 3

    .line 1
    sget-boolean v0, Lcom/auraudio/music/smartplayer/DebugConfig;->sInited:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->loadConfig()V

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/DebugConfig;->mPairs:Ljava/util/HashMap;

    .line 9
    .line 10
    const-string v1, "pay_server"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_4

    .line 25
    .line 26
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->isSonyTestMode()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_3

    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->isDfDebugConfig()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    const-string v0, "https://pay.hiby.com/"

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_3
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->debugPayServerUrl()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    :cond_4
    :goto_1
    const-string v1, "/"

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-nez v2, :cond_5

    .line 53
    .line 54
    new-instance v2, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    :cond_5
    return-object v0
.end method

.method public static setDebugMode(Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "debug_mode"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    sput-boolean p0, Lcom/auraudio/music/smartplayer/DebugConfig;->isDebugMode:Z

    .line 13
    .line 14
    return-void
.end method
